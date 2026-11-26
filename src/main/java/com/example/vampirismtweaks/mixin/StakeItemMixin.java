package com.example.vampirismtweaks.mixin;

import de.teamlapen.vampirism.items.StakeItem;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = StakeItem.class, remap = false)
public class StakeItemMixin {

    @Redirect(
        method = "canKillInstant",
        at = @At(
            value = "CONSTANT",
            args = "classValue=net/minecraft/world/entity/player/Player"
        ),
        require = 0
    )
    private static boolean allowPlayerTarget(Object target, Class<?> clazz) {
        if (target instanceof Player) {
            return false;
        }
        return clazz.isInstance(target);
    }
}
