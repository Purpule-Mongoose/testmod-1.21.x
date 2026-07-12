package net.purpule.testmod.item.custom;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.ClipContext;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;

public class StaffItem extends Item {

    public StaffItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        // Check if the item is currently on cooldown
        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(itemstack);
        }

        if (!level.isClientSide()) {
            var server = level.getServer();
            if (server != null) {
                // 1. Calculate the player's look vector
                double maxDistance = 128.0;
                Vec3 eyePosition = player.getEyePosition();
                Vec3 lookVector = player.getLookAngle().scale(maxDistance);
                Vec3 traceEnd = eyePosition.add(lookVector);

                // 2. Perform the raycast to find the targeted block
                BlockHitResult hitResult = level.clip(new ClipContext(
                        eyePosition,
                        traceEnd,
                        ClipContext.Block.COLLIDER,
                        ClipContext.Fluid.NONE,
                        player
                ));

                // Only proceed if the raycast actually hit something
                if (hitResult.getType() == HitResult.Type.BLOCK) {
                    // Get the exact center or top surface position of the targeted block
                    Vec3 targetPos = hitResult.getLocation();

                    // 3. Build the Command Source Stack with the target position
                    CommandSourceStack source = server.createCommandSourceStack()
                            .withPosition(targetPos) // Sets ~ ~ ~ to the looked-at position
                            .withRotation(player.getRotationVector())
                            .withLevel((ServerLevel) level)
                            .withPermission(4)
                            .withSuppressedOutput();

                    // 4. Run the command using relative coordinates
                    String commandToRun = "summon lightning_bolt ~ ~ ~";
                    server.getCommands().performPrefixedCommand(source, commandToRun);

                    // Play the sound at the looked-at position
                    level.playSound(null, targetPos.x, targetPos.y, targetPos.z,
                            SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.HOSTILE);

                    int cooldownDurationInTicks = 100; // 5 seconds
                    player.getCooldowns().addCooldown(this, cooldownDurationInTicks);
                }
            }
        }

        // 3. Return success to consume the click and trigger the hand swing animation
        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }
}