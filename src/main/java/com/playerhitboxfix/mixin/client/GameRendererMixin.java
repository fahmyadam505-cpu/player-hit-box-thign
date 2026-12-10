package com.playerhitboxfix.mixin.client;

import com.playerhitboxfix.core.SpecialPlacementRules;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * In 1.21.11 this hooked GameRenderer.pick(float). Since 26.1 the crosshair
 * picking code lives in Minecraft.pick(float), so the mixin now targets Minecraft.
 * (File keeps its old name so the mixin config does not need to change.)
 */
@Environment(EnvType.CLIENT)
@Mixin(Minecraft.class)
public abstract class GameRendererMixin {
	@Shadow
	public LocalPlayer player;

	@Shadow
	public HitResult hitResult;

	@Unique
	private boolean playerhitboxfix$shouldIgnoreEntityHitbox(ItemStack stack) {
		if (stack.isEmpty()) {
			return false;
		}
		return SpecialPlacementRules.shouldIgnoreEntityHitboxForItem(BuiltInRegistries.ITEM.getKey(stack.getItem()).toString());
	}

	// require = 0: if a future version moves this method again, the mod simply
	// skips the crosshair fix instead of crashing the game on startup.
	@Inject(method = "pick(F)V", at = @At("TAIL"), require = 0)
	private void playerhitboxfix$ignoreEntityHitForSpecialItems(float partialTicks, CallbackInfo ci) {
		if (this.player == null) {
			return;
		}

		ItemStack mainHand = this.player.getMainHandItem();
		ItemStack offHand = this.player.getOffhandItem();
		boolean holdingSpecial = this.playerhitboxfix$shouldIgnoreEntityHitbox(mainHand)
			|| this.playerhitboxfix$shouldIgnoreEntityHitbox(offHand);
		if (!holdingSpecial) {
			return;
		}

		if (this.hitResult != null && this.hitResult.getType() == HitResult.Type.ENTITY) {
			double range = this.player.blockInteractionRange();
			HitResult blockHit = this.player.pick(range, partialTicks, false);
			if (blockHit.getType() == HitResult.Type.BLOCK) {
				this.hitResult = blockHit;
			}
		}
	}
}
