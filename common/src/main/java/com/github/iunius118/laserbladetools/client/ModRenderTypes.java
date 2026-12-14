package com.github.iunius118.laserbladetools.client;

import com.github.iunius118.laserbladetools.Constants;
import com.github.iunius118.laserbladetools.mixin.client.RenderPipelinesInvoker;
import com.github.iunius118.laserbladetools.mixin.client.RenderTypeInvoker;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

import java.util.function.BiFunction;
import java.util.function.Function;

public class ModRenderTypes {
    // Unlit render pipeline using entity shader
    public static final RenderPipeline.Snippet UNLIT_TRANSLUCENT_SNIPPET = RenderPipeline.builder()
            .withBindGroupLayout(BindGroupLayouts.GLOBALS)
            .withBindGroupLayout(BindGroupLayouts.PROJECTION)
            .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
            .withBindGroupLayout(BindGroupLayouts.FOG)
            .withVertexShader("core/entity")
            .withFragmentShader("core/entity")
            .withVertexBinding(0, DefaultVertexFormat.ENTITY)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
            .withShaderDefine("NO_CARDINAL_LIGHTING")
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .buildSnippet();
    public static final Function<@Nullable OitStage, RenderPipeline> UNLIT_TRANSLUCENT_PIPELINE = oitStage ->
            RenderPipelines.dynamicPipeline(oitStage, "lb_unlit_translucent", ModRenderTypes::getUnlitPipeline);
    private static final BiFunction<String, Identifier, RenderType> UNLIT_TRANSLUCENT = Util.memoize(
            (name, texture) -> {
                RenderSetup renderSetup = RenderSetup.builder(UNLIT_TRANSLUCENT_PIPELINE)
                        .withTexture("Sampler0", texture)
                        .sortOnUpload()
                        .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                        .createRenderSetup();
                return RenderTypeInvoker.invokeCreate(name, renderSetup);
            }
    );

    private static RenderPipeline getUnlitPipeline(@Nullable OitStage oitStage) {
        return RenderPipelinesInvoker.invokeFinishDynamicPipeline(
                RenderPipeline.builder(UNLIT_TRANSLUCENT_SNIPPET),
                "lb_unlit_translucent",
                true,
                oitStage,
                nonOitBuilder -> nonOitBuilder
                        .withDepthStencilState(DepthStencilState.DEFAULT)
                        .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)),
                null,
                oitAccumulateBuilder -> oitAccumulateBuilder
                        .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)),
                colorOutputBuilder -> colorOutputBuilder
                        .withShaderDefine("EMISSIVE")
                        .withShaderDefine("NO_OVERLAY"),
                null
        );
    }

    public static RenderType unlit(Identifier texture) {
        return UNLIT_TRANSLUCENT.apply(Constants.MOD_ID + ":lb_unlit", texture);
    }

    @SuppressWarnings("deprecation")
    public static RenderType unlitItem() {
        return unlit(TextureAtlas.LOCATION_ITEMS);
    }
}
