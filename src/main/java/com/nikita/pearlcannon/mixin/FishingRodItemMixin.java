package com.nikita.pearlcannon.mixin;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FishingRodItem.class)
public class FishingRodItemMixin {

    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void pearlCannon$onUse(
        Level level,
        Player player,
        InteractionHand hand,
        CallbackInfoReturnable<InteractionResult> cir
    ) {
        if (level.isClientSide()) {
            return;
        }
        // TODO:
        // 1. If item has active_pearl_cannon ("Automatic Pearl Cannon"):
        //    launch N fast ender pearls with varied distances and register throwerUuid teleport on hit.
        // 2. If item was carried through Nether -> Overworld portal after plate touch:
        //    set durability to 1 without sending any chat or screen message.
    }
}
