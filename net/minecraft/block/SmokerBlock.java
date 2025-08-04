/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityTicker;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.block.entity.SmokerBlockEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SmokerBlock extends AbstractFurnaceBlock {
/*    */   public MapCodec<SmokerBlock> getCodec() {
/* 24 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<SmokerBlock> CODEC = createCodec(SmokerBlock::new);
/*    */   public SmokerBlock(AbstractBlock.Settings settings) {
/* 28 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 33 */     return (BlockEntity)new SmokerBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 39 */     return validateTicker(world, type, BlockEntityType.SMOKER);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void openScreen(World world, BlockPos pos, PlayerEntity player) {
/* 44 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 45 */     if (blockEntity instanceof SmokerBlockEntity) {
/* 46 */       player.openHandledScreen((NamedScreenHandlerFactory)blockEntity);
/* 47 */       player.incrementStat(Stats.INTERACT_WITH_SMOKER);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 53 */     if (!((Boolean)state.get((Property)LIT)).booleanValue())
/* 54 */       return;  double d = pos.getX() + 0.5D;
/* 55 */     double e = pos.getY();
/* 56 */     double f = pos.getZ() + 0.5D;
/* 57 */     if (random.nextDouble() < 0.1D) {
/* 58 */       world.playSoundClient(d, e, f, SoundEvents.BLOCK_SMOKER_SMOKE, SoundCategory.BLOCKS, 1.0F, 1.0F, false);
/*    */     }
/*    */     
/* 61 */     world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, d, e + 1.1D, f, 0.0D, 0.0D, 0.0D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SmokerBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */