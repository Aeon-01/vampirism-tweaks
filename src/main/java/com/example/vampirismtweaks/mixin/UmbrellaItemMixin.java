package com.example.vampirismtweaks.mixin;

import de.teamlapen.vampirism.items.UmbrellaItem;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = UmbrellaItem.class, remap = false)
public class UmbrellaItemMixin {

    @ModifyVariable(
        method = "inventoryTick",
        at = @At("HEAD"),
        argsOnly = true
    )
    private boolean treatOffhandAsSelected(boolean isSelected, ItemStack stack, Level level, Entity entity, int slotId) {
        if (!isSelected && entity instanceof Player player) {
            if (player.getOffhandItem() == stack) {
                return true;
            }
        }
        return isSelected;
    }
}
