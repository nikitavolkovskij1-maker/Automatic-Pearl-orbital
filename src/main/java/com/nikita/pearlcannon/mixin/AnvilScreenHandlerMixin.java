package com.nikita.pearlcannon.mixin;

import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public class AnvilScreenHandlerMixin {

    @Inject(method = "createResult", at = @At("TAIL"))
    private void pearlCannon$onCreateResult(CallbackInfo ci) {
        AnvilMenu menu = (AnvilMenu) (Object) this;
        // TODO: check if item has ready_cannon_rod state and is renamed to "Automatic Pearl Cannon",
        // then produce the active_pearl_cannon ("Automatic Pearl Cannon") result slot stack.
    }
}
