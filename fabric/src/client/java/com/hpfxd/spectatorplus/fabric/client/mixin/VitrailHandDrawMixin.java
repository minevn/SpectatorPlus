package com.hpfxd.spectatorplus.fabric.client.mixin;

import com.hpfxd.spectatorplus.fabric.client.util.SpecUtil;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

// With a shader pack active, Vitrail renders hands itself and skips them in spectator mode
@Pseudo
@Mixin(targets = "dev.vitrail.render.HandDraw")
public abstract class VitrailHandDrawMixin {
    // require = 0: optional compat, a Vitrail update that changes shows must not crash the game
    @ModifyExpressionValue(method = "shows", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;getPlayerMode()Lnet/minecraft/world/level/GameType;"), require = 0)
    private static GameType spectatorplus$spoofPlayerMode(GameType original) {
        if (SpecUtil.getArmsRenderPlayer(Minecraft.getInstance()) != null) {
            return GameType.SURVIVAL;
        }
        return original;
    }
}
