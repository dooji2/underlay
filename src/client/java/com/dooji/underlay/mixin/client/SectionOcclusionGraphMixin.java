package com.dooji.underlay.mixin.client;

import com.dooji.underlay.UnderlayRenderer;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;

import net.minecraft.client.renderer.SectionOcclusionGraph;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SectionOcclusionGraph.class)
public class SectionOcclusionGraphMixin {
    @WrapOperation(method = "runUpdates", at = @At(value = "INVOKE", target = "Lit/unimi/dsi/fastutil/longs/LongOpenHashSet;contains(J)Z", ordinal = 1))
    private boolean isSectionEmpty(LongOpenHashSet emptySections, long sectionNode, Operation<Boolean> original) {
        return original.call(emptySections, sectionNode) && !UnderlayRenderer.hasSectionOverlays(sectionNode);
    }
}
