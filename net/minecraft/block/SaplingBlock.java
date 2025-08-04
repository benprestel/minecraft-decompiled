/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class SaplingBlock extends PlantBlock implements Fertilizable {
/* 18 */   public static final IntProperty STAGE = Properties.STAGE; public static final MapCodec<SaplingBlock> CODEC; private static final VoxelShape SHAPE = Block.createColumnShape(12.0D, 0.0D, 12.0D); protected final SaplingGenerator generator; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SaplingGenerator.CODEC.fieldOf("tree").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, SaplingBlock::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<? extends SaplingBlock> getCodec() {
/* 27 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SaplingBlock(SaplingGenerator generator, AbstractBlock.Settings settings) {
/* 31 */     super(settings);
/* 32 */     this.generator = generator;
/* 33 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)STAGE, Integer.valueOf(0)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 38 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 43 */     if (world.getLightLevel(pos.up()) >= 9 && random.nextInt(7) == 0) {
/* 44 */       generate(world, pos, state, random);
/*    */     }
/*    */   }
/*    */   
/*    */   public void generate(ServerWorld world, BlockPos pos, BlockState state, Random random) {
/* 49 */     if (((Integer)state.get((Property)STAGE)).intValue() == 0) {
/* 50 */       world.setBlockState(pos, (BlockState)state.cycle((Property)STAGE), 260);
/*    */     } else {
/* 52 */       this.generator.generate(world, world.getChunkManager().getChunkGenerator(), pos, state, random);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 58 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 63 */     return (world.random.nextFloat() < 0.45D);
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 68 */     generate(world, pos, state, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 73 */     builder.add(new Property[] { (Property)STAGE });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SaplingBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */