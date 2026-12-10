package com.nikita.pearlcannon.mixin;

import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThrownEnderpearl.class)
public class EnderPearlEntityMixin {

    @Inject(method = "onHit", at = @At("TAIL"))
    private void pearlCannon$onHit(HitResult hitResult, CallbackInfo ci) {
        ThrownEnderpearl pearl = (ThrownEnderpearl) (Object) this;
        if (pearl.level().isClientSide()) {
            return;
        }
        // TODO:
        // - Track stasis_pearl in stasis chamber with normal physics (throwerUuid, pearlUuid, world, pos).
        // - If this pearl belongs to a cannon volley, teleport the player by throwerUuid to hitResult.getLocation().
    }
}
