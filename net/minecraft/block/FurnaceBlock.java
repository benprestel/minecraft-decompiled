/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityTicker;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.block.entity.FurnaceBlockEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class FurnaceBlock extends AbstractFurnaceBlock {
/*    */   public MapCodec<FurnaceBlock> getCodec() {
/* 25 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<FurnaceBlock> CODEC = createCodec(FurnaceBlock::new);
/*    */   public FurnaceBlock(AbstractBlock.Settings settings) {
/* 29 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 34 */     return (BlockEntity)new FurnaceBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 40 */     return validateTicker(world, type, BlockEntityType.FURNACE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void openScreen(World world, BlockPos pos, PlayerEntity player) {
/* 45 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 46 */     if (blockEntity instanceof FurnaceBlockEntity) {
/* 47 */       player.openHandledScreen((NamedScreenHandlerFactory)blockEntity);
/* 48 */       player.incrementStat(Stats.INTERACT_WITH_FURNACE);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 54 */     if (!((Boolean)state.get((Property)LIT)).booleanValue())
/* 55 */       return;  double d = pos.getX() + 0.5D;
/* 56 */     double e = pos.getY();
/* 57 */     double f = pos.getZ() + 0.5D;
/* 58 */     if (random.nextDouble() < 0.1D) {
/* 59 */       world.playSoundClient(d, e, f, SoundEvents.BLOCK_FURNACE_FIRE_CRACKLE, SoundCategory.BLOCKS, 1.0F, 1.0F, false);
/*    */     }
/*    */     
/* 62 */     Direction direction = (Direction)state.get((Property)FACING);
/* 63 */     Direction.Axis axis = direction.getAxis();
/* 64 */     double g = 0.52D;
/* 65 */     double h = random.nextDouble() * 0.6D - 0.3D;
/* 66 */     double i = (axis == Direction.Axis.X) ? (direction.getOffsetX() * 0.52D) : h;
/* 67 */     double j = random.nextDouble() * 6.0D / 16.0D;
/* 68 */     double k = (axis == Direction.Axis.Z) ? (direction.getOffsetZ() * 0.52D) : h;
/* 69 */     world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, d + i, e + j, f + k, 0.0D, 0.0D, 0.0D);
/* 70 */     world.addParticleClient((ParticleEffect)ParticleTypes.FLAME, d + i, e + j, f + k, 0.0D, 0.0D, 0.0D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FurnaceBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */