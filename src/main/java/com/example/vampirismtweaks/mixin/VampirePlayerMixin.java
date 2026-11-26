package com.example.vampirismtweaks.mixin;

import de.teamlapen.vampirism.entity.player.vampire.VampirePlayer;
import de.teamlapen.vampirism.items.UmbrellaItem;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = VampirePlayer.class, remap = false)
public abstract class VampirePlayerMixin {

    @Shadow
    public abstract Player asEntity();

    @Inject(
        method = "gettingSundamage",
        at = @At("HEAD"),
        cancellable = true
    )
    private void protectWithOffhandUmbrella(CallbackInfoReturnable<Boolean> cir) {
        Player player = this.asEntity();
        if (player != null && player.getOffhandItem().getItem() instanceof UmbrellaItem) {
            cir.setReturnValue(false);
        }
    }
}
