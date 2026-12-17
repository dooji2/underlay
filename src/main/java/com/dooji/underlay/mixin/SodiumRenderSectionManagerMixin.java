package com.dooji.underlay.mixin;

import com.dooji.underlay.client.UnderlayRenderer;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.caffeinemc.mods.sodium.client.render.chunk.RenderSectionManager;

import net.minecraft.core.SectionPos;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(value = RenderSectionManager.class, remap = false)
public class SodiumRenderSectionManagerMixin {
    @ModifyExpressionValue(method = "onSectionAdded", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/chunk/LevelChunkSection;hasOnlyAir()Z"))
    private boolean hasOnlyAir(boolean empty, int x, int y, int z) {
        return empty && !UnderlayRenderer.hasSectionOverlays(SectionPos.asLong(x, y, z));
    }
}
