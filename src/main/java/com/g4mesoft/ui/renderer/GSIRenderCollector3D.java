package com.g4mesoft.ui.renderer;

import java.util.function.Consumer;

import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.vertex.VertexFormat;

import net.minecraft.client.renderer.rendertype.RenderType;

public interface GSIRenderCollector3D {

	public static final PrimitiveTopology LINES          = PrimitiveTopology.LINES;
	public static final PrimitiveTopology LINE_STRIP     = PrimitiveTopology.DEBUG_LINE_STRIP;
	public static final PrimitiveTopology TRIANGLES      = PrimitiveTopology.TRIANGLES;
	public static final PrimitiveTopology TRIANGLE_STRIP = PrimitiveTopology.TRIANGLE_STRIP;
	public static final PrimitiveTopology QUADS          = PrimitiveTopology.QUADS;

	default public void submit(PrimitiveTopology drawMode, VertexFormat format, Consumer<GSIRenderer3D> builder) {
		submit(drawMode, format, false, builder);
	}

	default public void submit(RenderType renderType, Consumer<GSIRenderer3D> builder) {
		submit(renderType, false, builder);
	}

	public void submit(PrimitiveTopology drawMode, VertexFormat format, boolean alwaysOnTop, Consumer<GSIRenderer3D> builder);
	
	public void submit(RenderType renderType, boolean alwaysOnTop, Consumer<GSIRenderer3D> builder);

}
