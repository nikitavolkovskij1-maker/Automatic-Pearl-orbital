package com.nikita.pearlcannon.mixin;

import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FishingHook.class)
public class FishingBobberEntityMixin {

    @Inject(method = "tick", at = @At("TAIL"))
    private void pearlCannon$onTick(CallbackInfo ci) {
        FishingHook hook = (FishingHook) (Object) this;
        if (hook.level().isClientSide()) {
            return;
        }
        // TODO: check Overworld dimension and if hook touches a registered cannon_plate in CannonState,
        // mark the player's fishing rod as charged/staged without breaking it.
    }
}
