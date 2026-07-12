package net.purpule.testmod.item.custom;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;

public class TrowelItem extends Item {
    public TrowelItem(Properties properties) {
        super(properties);
    }

    @NotNull
    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;

        InteractionHand hand = context.getHand();
        Inventory inventory = player.getInventory();

        List<Integer> targets = new ArrayList<>();
        for (int i = 0; i < Inventory.getSelectionSize(); i++) {
            ItemStack stack = inventory.getItem(i);

            // Check that the slot is not empty, is not the trowel, and contains a valid Block
            if (!stack.isEmpty() && stack != player.getItemInHand(hand) && stack.getItem() instanceof BlockItem) {
                targets.add(i);
            }
        }

        if (targets.isEmpty()) return InteractionResult.PASS;

        // Randomly select a valid block slot from the hotbar targets
        int randomSlot = targets.get(new Random().nextInt(targets.size()));
        ItemStack selectedStack = inventory.getItem(randomSlot);

// FIX: Use the factory method .at() to duplicate the context flawlessly without breaking visibility
        BlockHitResult customHitResult = new BlockHitResult(
                context.getClickLocation(),
                context.getClickedFace(),
                context.getClickedPos(),
                context.isInside()
        );

        BlockPlaceContext placeContext = new BlockPlaceContext(
                context.getLevel(),
                player,
                hand,
                selectedStack,
                customHitResult
        );

// Temporarily swap the player's active hand item to trick the placement logic
        ItemStack originalHandItem = player.getItemInHand(hand);
        player.setItemInHand(hand, selectedStack);

// Try to place the block using the BlockItem's logic
        InteractionResult result = ((BlockItem) selectedStack.getItem()).place(placeContext);

// Revert the player's hand back to holding the trowel
        player.setItemInHand(hand, originalHandItem);

// If the placement succeeded, consume the item from its slot
        if (result.consumesAction()) {
            if (!player.getAbilities().instabuild) {
                selectedStack.shrink(1);
            }
            // Return standard success to make the trowel play its swinging animation
            return InteractionResult.sidedSuccess(context.getLevel().isClientSide());
        }

        return InteractionResult.PASS;
}}