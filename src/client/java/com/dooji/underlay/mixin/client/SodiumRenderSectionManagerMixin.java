package com.dooji.underlay.mixin.client;

import com.dooji.underlay.UnderlayRenderer;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.caffeinemc.mods.sodium.client.render.chunk.RenderSectionManager;

import net.minecraft.util.math.ChunkSectionPos;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(value = RenderSectionManager.class, remap = false)
public class SodiumRenderSectionManagerMixin {
    @ModifyExpressionValue(method = "onSectionAdded", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/ChunkSection;isEmpty()Z", remap = true))
    private boolean isEmpty(boolean empty, int x, int y, int z) {
        return empty && !UnderlayRenderer.hasSectionOverlays(ChunkSectionPos.asLong(x, y, z));
    }
}
