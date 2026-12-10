package com.nikita.pearlcannon;

import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class PearlCannonMod implements ModInitializer {
    public static final String MOD_ID = "pearl_cannon";

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                Commands.literal("giveplate")
                    .executes(PearlCannonMod::givePlate)
            );
            dispatcher.register(
                Commands.literal("givepearl")
                    .executes(PearlCannonMod::givePearl)
            );
        });
    }

    private static int givePlate(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            return 0;
        }
        ItemStack stack = new ItemStack(Items.OAK_SLAB);
        // TODO: attach cannon_plate DataComponentType here
        player.getInventory().add(stack);
        return 1;
    }

    private static int givePearl(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player == null) {
            return 0;
        }
        ItemStack stack = new ItemStack(Items.ENDER_PEARL);
        // TODO: attach stasis_pearl DataComponentType here
        player.getInventory().add(stack);
        return 1;
    }
}
