/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.ItemEntity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class PumpkinBlock extends Block {
/*    */   public MapCodec<PumpkinBlock> getCodec() {
/* 25 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<PumpkinBlock> CODEC = createCodec(PumpkinBlock::new);
/*    */   public PumpkinBlock(AbstractBlock.Settings settings) {
/* 29 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/* 34 */     if (!stack.isOf(Items.SHEARS))
/* 35 */       return super.onUseWithItem(stack, state, world, pos, player, hand, hit); 
/* 36 */     if (world.isClient) {
/* 37 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     }
/* 39 */     Direction direction = hit.getSide();
/* 40 */     Direction direction2 = (direction.getAxis() == Direction.Axis.Y) ? player.getHorizontalFacing().getOpposite() : direction;
/* 41 */     world.playSound(null, pos, SoundEvents.BLOCK_PUMPKIN_CARVE, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 42 */     world.setBlockState(pos, (BlockState)Blocks.CARVED_PUMPKIN.getDefaultState().with((Property)CarvedPumpkinBlock.FACING, (Comparable)direction2), 11);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 47 */     ItemEntity itemEntity = new ItemEntity(world, pos.getX() + 0.5D + direction2.getOffsetX() * 0.65D, pos.getY() + 0.1D, pos.getZ() + 0.5D + direction2.getOffsetZ() * 0.65D, new ItemStack((ItemConvertible)Items.PUMPKIN_SEEDS, 4));
/*    */ 
/*    */     
/* 50 */     itemEntity.setVelocity(0.05D * direction2
/* 51 */         .getOffsetX() + world.random.nextDouble() * 0.02D, 0.05D, 0.05D * direction2.getOffsetZ() + world.random.nextDouble() * 0.02D);
/*    */     
/* 53 */     world.spawnEntity((Entity)itemEntity);
/* 54 */     stack.damage(1, (LivingEntity)player, LivingEntity.getSlotForHand(hand));
/* 55 */     world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.SHEAR, pos);
/* 56 */     player.incrementStat(Stats.USED.getOrCreateStat(Items.SHEARS));
/* 57 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PumpkinBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */