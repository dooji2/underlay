package com.dooji.underlay.mixin.client;

import com.dooji.underlay.UnderlayRenderer;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.client.render.chunk.ChunkRendererRegionBuilder;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ChunkRendererRegionBuilder.class)
public class ChunkRendererRegionBuilderMixin {
    @ModifyExpressionValue(method = "build", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/WorldChunk;isSectionEmpty(I)Z"))
    private boolean isSectionEmpty(boolean empty, World world, ChunkSectionPos sectionPos) {
        return empty && !UnderlayRenderer.hasSectionOverlays(sectionPos.asLong());
    }
}
