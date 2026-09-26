package com.g4mesoft.ui.mixin.client;

import org.joml.Matrix4fStack;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.g4mesoft.ui.G4mespeedUIMod;
import com.g4mesoft.ui.access.client.GSIPreparedFrameAccess;
import com.g4mesoft.ui.renderer.GSBasicRenderCollector3D;
import com.g4mesoft.ui.renderer.GSIRenderCollector3D;
import com.g4mesoft.ui.renderer.GSIRenderable3D;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.profiling.ProfilerFiller;

@Mixin(LevelRenderer.class)
public abstract class GSLevelRendererMixin {

	@Shadow @Final private SubmitNodeStorage submitNodeStorage;

	@Unique
	private GSIRenderCollector3D gs_renderCollector;
	@Unique
	private boolean gs_hasAlwaysOnTop;

	@Inject(
		method = "<init>",
		at = @At("RETURN")
	)
	private void onInitReturn(CallbackInfo ci) {
		gs_renderCollector = new GSBasicRenderCollector3D(submitNodeStorage);
	}

	@Inject(
		method = "render",
		at = @At(
			value = "INVOKE",
			shift = Shift.AFTER,
			target =
				"Lnet/minecraft/client/renderer/LevelRenderer;submitFeatures(" +
					"Lnet/minecraft/client/renderer/state/level/LevelRenderState;" +
					"Lnet/minecraft/client/renderer/SubmitNodeCollector;" +
					"Z" +
				")V"
		)
	)
	private void onRenderAfterSubmitFeatures(CallbackInfo ci) {
		for (GSIRenderable3D renderable : G4mespeedUIMod.getRenderables())
			renderable.render(gs_renderCollector);
	}

	@Inject(
		method = "render",
		locals = LocalCapture.CAPTURE_FAILHARD,
		at = @At(
			value = "INVOKE_ASSIGN",
			target =
				"Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;prepareFrame(" +
					"Lnet/minecraft/client/renderer/SubmitNodeStorage;" +
				")Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;"
		)
	)
	private void onRenderAfterPrepareFrameAssign(GraphicsResourceAllocator arg0, boolean renderOutline,
			CameraRenderState cameraState, GpuBufferSlice arg3, Vector4f arg4, boolean arg5, boolean arg6,
			CallbackInfo ci, ProfilerFiller profiler, Matrix4fStack modelViewStack,
			FeatureRenderDispatcher.PreparedFrame featureFrame) {

		gs_hasAlwaysOnTop = ((GSIPreparedFrameAccess)featureFrame).gs_hasAlwaysOnTop();
	}

	@Inject(
		method = "frameHasAlwaysOnTopGizmos",
		cancellable = true,
		at = @At("HEAD")
	)
	private void onFrameHasAlwaysOnTopGizmos(CallbackInfoReturnable<Boolean> cir) {
		if (gs_hasAlwaysOnTop)
			cir.setReturnValue(true);
	}
}
