package com.g4mesoft.ui.renderer;

import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

public final class GSRenderLayers {

	public static final RenderType GUI = RenderType.create(
		"gs_gui",
		RenderSetup.builder(RenderPipelines.GUI)
			.createRenderSetup()
	);
	
	public static final RenderType POSITION_COLOR_QUADS = RenderType.create(
		"gs_ui_position_color_quads",
		RenderSetup.builder(RenderPipelines.DEBUG_QUADS)
			.setOitPipelines(RenderPipelines.OIT_DEBUG_QUADS)
			.createRenderSetup()
	);

	public static final RenderType POSITION_COLOR_NORMAL_LINE_WIDTH_LINES = RenderType.create(
		"gs_ui_position_color_lines",
		RenderSetup.builder(RenderPipelines.LINES_TRANSLUCENT)
			.setOitPipelines(RenderPipelines.OIT_LINES_TRANSLUCENT)
			.setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
			.createRenderSetup()
	);
	
	private GSRenderLayers() {
	}
}
