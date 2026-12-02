package com.example.vampirismtweaks.mixin;

import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.entity.player.vampire.VampirePlayer;
import de.teamlapen.vampirism.items.UmbrellaItem;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = VampirePlayer.class, remap = false)
public class VampirePlayerMixin {

    @Inject(
        method = "gettingSundamage",
        at = @At("HEAD"),
        cancellable = true,
        require = 0
    )
    private void protectWithOffhandUmbrella(CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof IVampirePlayer vampirePlayer) {
            Player player = vampirePlayer.getRepresentingPlayer();
            if (player != null && player.getOffhandItem().getItem() instanceof UmbrellaItem) {
                cir.setReturnValue(false);
            }
        }
    }
}
