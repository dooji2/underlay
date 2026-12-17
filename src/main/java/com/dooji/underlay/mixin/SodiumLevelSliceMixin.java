package com.dooji.underlay.mixin;

import com.dooji.underlay.client.UnderlayRenderer;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.caffeinemc.mods.sodium.client.world.LevelSlice;

import net.minecraft.core.SectionPos;
import net.minecraft.world.level.Level;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(value = LevelSlice.class, remap = false)
public class SodiumLevelSliceMixin {
    @ModifyExpressionValue(method = "prepare", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/chunk/LevelChunkSection;hasOnlyAir()Z"))
    private static boolean hasOnlyAir(boolean empty, Level level, SectionPos pos) {
        return empty && !UnderlayRenderer.hasSectionOverlays(pos.asLong());
    }
}
