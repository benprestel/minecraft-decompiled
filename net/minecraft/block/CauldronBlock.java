/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.cauldron.CauldronBehavior;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ 
/*    */ public class CauldronBlock
/*    */   extends AbstractCauldronBlock
/*    */ {
/*    */   public static final MapCodec<CauldronBlock> CODEC = createCodec(CauldronBlock::new);
/*    */   private static final float FILL_WITH_RAIN_CHANCE = 0.05F;
/*    */   private static final float FILL_WITH_SNOW_CHANCE = 0.1F;
/*    */   
/*    */   public MapCodec<CauldronBlock> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */   
/*    */   public CauldronBlock(AbstractBlock.Settings settings) {
/* 27 */     super(settings, CauldronBehavior.EMPTY_CAULDRON_BEHAVIOR);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFull(BlockState state) {
/* 32 */     return false;
/*    */   }
/*    */   
/*    */   protected static boolean canFillWithPrecipitation(World world, Biome.Precipitation precipitation) {
/* 36 */     if (precipitation == Biome.Precipitation.RAIN) {
/* 37 */       return (world.getRandom().nextFloat() < 0.05F);
/*    */     }
/* 39 */     return (precipitation == Biome.Precipitation.SNOW) ? ((world.getRandom().nextFloat() < 0.1F)) : false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void precipitationTick(BlockState state, World world, BlockPos pos, Biome.Precipitation precipitation) {
/* 45 */     if (!canFillWithPrecipitation(world, precipitation))
/* 46 */       return;  if (precipitation == Biome.Precipitation.RAIN) {
/* 47 */       world.setBlockState(pos, Blocks.WATER_CAULDRON.getDefaultState());
/* 48 */       world.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos);
/* 49 */     } else if (precipitation == Biome.Precipitation.SNOW) {
/* 50 */       world.setBlockState(pos, Blocks.POWDER_SNOW_CAULDRON.getDefaultState());
/* 51 */       world.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean canBeFilledByDripstone(Fluid fluid) {
/* 58 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void fillFromDripstone(BlockState state, World world, BlockPos pos, Fluid fluid) {
/* 63 */     if (fluid == Fluids.WATER) {
/* 64 */       BlockState blockState = Blocks.WATER_CAULDRON.getDefaultState();
/* 65 */       world.setBlockState(pos, blockState);
/* 66 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(blockState));
/* 67 */       world.syncWorldEvent(1047, pos, 0);
/* 68 */     } else if (fluid == Fluids.LAVA) {
/* 69 */       BlockState blockState = Blocks.LAVA_CAULDRON.getDefaultState();
/* 70 */       world.setBlockState(pos, blockState);
/* 71 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(blockState));
/* 72 */       world.syncWorldEvent(1046, pos, 0);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CauldronBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */