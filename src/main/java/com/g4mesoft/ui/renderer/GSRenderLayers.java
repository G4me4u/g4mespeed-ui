package com.g4mesoft.ui.renderer;

import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.DebugPrimitiveRenderPipelineVariant;
import net.minecraft.client.renderer.pipeline.variant.LineRenderPipelineVariant;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

public final class GSRenderLayers {
	
	public static final RenderType POSITION_COLOR_QUADS = RenderType.create(
		"gs_ui_position_color_quads",
		RenderSetup.builder(stage -> RenderPipelines.debugPrimitive(new RenderPipelines.DebugPrimitiveParameters(DebugPrimitiveRenderPipelineVariant.QUADS, stage)))
			.createRenderSetup()
	);

	public static final RenderType POSITION_COLOR_NORMAL_LINE_WIDTH_LINES = RenderType.create(
		"gs_ui_position_color_lines",
		RenderSetup.nonOitBuilder(RenderPipelines.lines(new RenderPipelines.LinesParameters(LineRenderPipelineVariant.TRANSLUCENT, null)))
			.setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
			.createRenderSetup()
	);
	
	private GSRenderLayers() {
	}
}
