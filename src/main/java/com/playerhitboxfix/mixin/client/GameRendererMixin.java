package com.playerhitboxfix.mixin.client;

import com.playerhitboxfix.core.SpecialPlacementRules;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
	@Shadow
	@Final
	Minecraft minecraft;

	@Unique
	private boolean playerhitboxfix$shouldIgnoreEntityHitbox(ItemStack stack) {
		if (stack.isEmpty()) {
			return false;
		}
		return SpecialPlacementRules.shouldIgnoreEntityHitboxForItem(BuiltInRegistries.ITEM.getKey(stack.getItem()).toString());
	}

	@Inject(method = "pick(F)V", at = @At("TAIL"))
	private void playerhitboxfix$ignoreEntityHitForSpecialItems(float partialTicks, CallbackInfo ci) {
		if (this.minecraft.player == null) {
			return;
		}

		ItemStack mainHand = this.minecraft.player.getMainHandItem();
		ItemStack offHand = this.minecraft.player.getOffhandItem();
		boolean holdingSpecial = this.playerhitboxfix$shouldIgnoreEntityHitbox(mainHand)
			|| this.playerhitboxfix$shouldIgnoreEntityHitbox(offHand);
		if (!holdingSpecial) {
			return;
		}

		if (this.minecraft.hitResult != null && this.minecraft.hitResult.getType() == HitResult.Type.ENTITY) {
			double range = this.minecraft.player.blockInteractionRange();
			HitResult blockHit = this.minecraft.player.pick(range, partialTicks, false);
			if (blockHit.getType() == HitResult.Type.BLOCK) {
				this.minecraft.hitResult = blockHit;
			}
		}
	}
}
