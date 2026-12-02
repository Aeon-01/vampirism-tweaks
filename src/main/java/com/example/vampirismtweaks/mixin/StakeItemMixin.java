package com.example.vampirismtweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import de.teamlapen.vampirism.items.StakeItem;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;

@Mixin(value = StakeItem.class, remap = false)
public class StakeItemMixin {

    @WrapOperation(
        method = "canKillInstant",
        constant = @Constant(classValue = Player.class),
        require = 0
    )
    private static boolean allowPlayerTarget(Object instance, Operation<Boolean> original) {
        if (instance instanceof Player) {
            return false; // Пропускаем игроков, как будто они не Player
        }
        return original.call(instance);
    }
}
