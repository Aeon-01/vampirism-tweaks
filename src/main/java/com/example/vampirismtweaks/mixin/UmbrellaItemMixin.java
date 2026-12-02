package com.example.vampirismtweaks.mixin;

import de.teamlapen.vampirism.core.ModEffects;
import de.teamlapen.vampirism.items.UmbrellaItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = UmbrellaItem.class, remap = false)
public abstract class UmbrellaItemMixin extends Item {

    public UmbrellaItemMixin(Properties properties) {
        super(properties);
    }

    @Inject(
        method = "getDefaultAttributeModifiers",
        at = @At("RETURN"),
        cancellable = true,
        require = 0
    )
    private void applyModifiersToBothHands(CallbackInfoReturnable<ItemAttributeModifiers> cir) {
        ItemAttributeModifiers original = cir.getReturnValue();
        if (original == null) return;

        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
        for (ItemAttributeModifiers.Entry entry : original.modifiers()) {
            EquipmentSlotGroup slot = entry.slot() == EquipmentSlotGroup.MAINHAND
                ? EquipmentSlotGroup.HAND
                : entry.slot();
            builder.add(entry.attribute(), entry.modifier(), slot);
        }
        cir.setReturnValue(builder.build());
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        super.inventoryTick(stack, level, entity, slotId, isSelected);
        if (!level.isClientSide && entity instanceof Player player && player.getOffhandItem() == stack) {
            player.addEffect(new MobEffectInstance(ModEffects.SUNSCREEN, 5, 0, false, false, false));
        }
    }
}
