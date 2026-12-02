package com.github.kd_gaming1.skyblockenhancements.mixin.dropguard;

import com.github.kd_gaming1.skyblockenhancements.feature.dropguard.DropGuard;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Blocks the in-world drop key ({@code Q}) from throwing a high-rarity item. This is the no-GUI path
 * ({@link MultiPlayerGameMode#dropItem(LocalPlayer, boolean)}), which bypasses {@code slotClicked}; the GUI drop paths are
 * handled by {@code ContainerDropGuardMixin}. Cancelling at HEAD suppresses both the local prediction
 * and the packet send, exactly like the slot-lock drop block.
 */
@Mixin(MultiPlayerGameMode.class)
public class PlayerItemDropGuardMixin {

    @Inject(method = "dropItem", at = @At("HEAD"), cancellable = true)
    private void sbe$guardRareDrop(LocalPlayer player, boolean all, CallbackInfo ci) {
        ItemStack held = player.getMainHandItem();
        if (DropGuard.shouldBlockDrop(held, "q")) {
            ci.cancel();
        }
    }
}
