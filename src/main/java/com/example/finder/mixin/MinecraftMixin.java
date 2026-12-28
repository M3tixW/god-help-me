package com.example.finder.mixin;

import com.example.finder.FinderMod;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    // Glow only the named player, and only while you can actually see them.
    @Inject(method = "shouldEntityAppearGlowing", at = @At("HEAD"), cancellable = true)
    private void simplefinder$glow(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        Minecraft mc = (Minecraft) (Object) this;
        if (mc.player != null && entity != mc.player && entity instanceof Player other
                && !other.isInvisible()
                && other.getName().getString().equalsIgnoreCase(FinderMod.target)
                && mc.player.hasLineOfSight(other)) {
            cir.setReturnValue(true);
        }
    }
}
