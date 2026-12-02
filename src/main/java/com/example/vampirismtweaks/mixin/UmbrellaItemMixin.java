package com.example.vampirismtweaks.mixin;

import de.teamlapen.vampirism.items.UmbrellaItem;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = UmbrellaItem.class, remap = false)
public abstract class UmbrellaItemMixin extends Item {

    public UmbrellaItemMixin(Properties properties) {
        super(properties);
    }

    // Копируем родные модификаторы зонта (замедление -35%), но применяем их на обе руки (HAND)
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
}
