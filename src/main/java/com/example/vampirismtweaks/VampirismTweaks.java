package com.example.vampirismtweaks;

import de.teamlapen.vampirism.core.ModEffects;
import de.teamlapen.vampirism.items.UmbrellaItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@Mod("vampirismtweaks")
public class VampirismTweaks {

    public VampirismTweaks(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(this::onPlayerTick);
    }

    private void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (!player.level().isClientSide && player.getOffhandItem().getItem() instanceof UmbrellaItem) {
            player.addEffect(new MobEffectInstance(ModEffects.SUNSCREEN, 5, 0, false, false, false));
        }
    }
}
