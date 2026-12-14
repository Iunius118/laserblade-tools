package com.github.iunius118.laserbladetools.mixin.client;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.function.Consumer;

@Mixin(value = RenderPipelines.class, remap = false)
public interface RenderPipelinesInvoker {

    // Allow access from the NeoForge and Forge versions
    @Invoker
    static RenderPipeline invokeFinishDynamicPipeline(
            RenderPipeline.Builder builder,
            String baseName,
            boolean supportsOit,
            @Nullable OitStage oitStage,
            @Nullable Consumer<RenderPipeline.Builder> nonOitSetup,
            @Nullable Consumer<RenderPipeline.Builder> oitSetup,
            @Nullable Consumer<RenderPipeline.Builder> oitAccumulateSetup,
            @Nullable Consumer<RenderPipeline.Builder> colorOutputSetup,
            @Nullable String locationPostfix
    ) {
        throw new AssertionError();
    }
}
