package com.playerhitboxfix.mixin;

import com.playerhitboxfix.core.SpecialPlacementRules;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public abstract class BlockItemMixin {
	@Shadow
	public abstract Block getBlock();

	@Shadow
	protected abstract BlockState getPlacementState(BlockPlaceContext context);

	@Unique
	private boolean playerhitboxfix$shouldIgnoreEntityHitbox(Block block) {
		return SpecialPlacementRules.shouldIgnoreEntityHitboxForBlock(BuiltInRegistries.BLOCK.getKey(block).toString());
	}

	@Inject(
		method = "place(Lnet/minecraft/world/item/context/BlockPlaceContext;)Lnet/minecraft/world/InteractionResult;",
		at = @At("HEAD"),
		cancellable = true
	)
	private void playerhitboxfix$allowPlacementThroughEntities(BlockPlaceContext context, CallbackInfoReturnable<InteractionResult> cir) {
		Block block = this.getBlock();
		if (!this.playerhitboxfix$shouldIgnoreEntityHitbox(block)) {
			return;
		}

		Level level = context.getLevel();
		BlockPos pos = context.getClickedPos();
		ItemStack stack = context.getItemInHand();

		BlockState existing = level.getBlockState(pos);
		if (!existing.canBeReplaced() && !existing.isAir()) {
			return;
		}

		BlockState placementState = this.getPlacementState(context);
		if (placementState == null) {
			placementState = block.defaultBlockState();
		}

		if (!placementState.canSurvive(level, pos)) {
			return;
		}

		if (level.setBlock(pos, placementState, 11)) {
			if (context.getPlayer() == null || !context.getPlayer().hasInfiniteMaterials()) {
				stack.shrink(1);
			}
			cir.setReturnValue(InteractionResult.SUCCESS);
		}
	}
}
