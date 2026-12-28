package com.example.finder.mixin;

import com.example.finder.FinderMod;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    // In crowds, skip drawing players farther than 16 blocks (never the searched one).
    @Inject(method = "shouldRender(DDD)Z", at = @At("HEAD"), cancellable = true)
    private void simplefinder$antiLag(double x, double y, double z, CallbackInfoReturnable<Boolean> cir) {
        Minecraft mc = Minecraft.getInstance();
        if (FinderMod.antiLag && (Object) this instanceof Player other
                && mc.player != null && mc.level != null && other != mc.player
                && mc.level.players().size() > 20
                && mc.player.distanceToSqr(other) > 16 * 16
                && !other.getName().getString().equalsIgnoreCase(FinderMod.target)) {
            cir.setReturnValue(false);
        }
    }
}
