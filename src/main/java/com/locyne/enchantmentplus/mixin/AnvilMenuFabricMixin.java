package com.locyne.enchantmentplus.mixin;

import com.locyne.enchantmentplus.AnvilTweaks;
import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuFabricMixin {
    @ModifyConstant(method = "createResult", constant = @Constant(intValue = 40))
    private int enchantmentplus$raiseTooExpensive(int original) {
        return 1000000;
    }

    @Inject(method = "createResult", at = @At("TAIL"))
    private void enchantmentplus$anvilTweaks(CallbackInfo ci) {
        AnvilTweaks.apply((AnvilMenu) (Object) this);
    }
}
