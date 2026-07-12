package net.purpule.testmod.item.custom;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class MirrorItem extends Item {
    public MirrorItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        // Crucial: Only execute commands on the logical server side
        if (!level.isClientSide()) {
            // Get the server instance from the level
            var server = level.getServer();
            if (server != null) {
                // Option A: Execute as the Server (Bypasses player permissions)
                CommandSourceStack source = server.createCommandSourceStack()
                        .withPosition(player.position())
                        .withRotation(player.getRotationVector())
                        .withLevel(server.getLevel(level.dimension()))
                        .withPermission(4)
                        .withSuppressedOutput();


                // 2. Build the command string WITHOUT a leading "/"
                String commandToRun = "effect give @e[type=!minecraft:player] minecraft:glowing 30 1 true";

                // 3. Execute the command using the properly anchored source stack
                server.getCommands().performPrefixedCommand(source, commandToRun);

                level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.BEACON_ACTIVATE, SoundSource.HOSTILE);
            }
        }

        // Return success to trigger the swinging animation
        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());


    }
}

