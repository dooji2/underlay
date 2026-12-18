package com.dooji.underlay.mixin.client;

import com.dooji.underlay.UnderlayRenderer;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import me.jellysquid.mods.sodium.client.world.WorldSlice;

import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(value = WorldSlice.class, remap = false)
public class SodiumWorldSliceMixin {
    @ModifyExpressionValue(method = "prepare", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/ChunkSection;isEmpty()Z", remap = true))
    private static boolean isEmpty(boolean empty, World world, ChunkSectionPos origin) {
        return empty && !UnderlayRenderer.hasSectionOverlays(origin.asLong());
    }
}
