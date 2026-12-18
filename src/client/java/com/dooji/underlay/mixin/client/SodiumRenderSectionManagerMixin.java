package com.dooji.underlay.mixin.client;

import com.dooji.underlay.UnderlayRenderer;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.caffeinemc.mods.sodium.client.render.chunk.RenderSectionManager;

import net.minecraft.core.SectionPos;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = RenderSectionManager.class, remap = false)
public class SodiumRenderSectionManagerMixin {
    @ModifyExpressionValue(method = "onSectionAdded", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/chunk/LevelChunkSection;hasOnlyAir()Z"))
    private boolean hasOnlyAir(boolean empty, int x, int y, int z) {
        return empty && !UnderlayRenderer.hasSectionOverlays(SectionPos.asLong(x, y, z));
    }
}
