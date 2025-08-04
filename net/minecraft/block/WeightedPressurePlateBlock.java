/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class WeightedPressurePlateBlock extends AbstractPressurePlateBlock {
/* 16 */   public static final IntProperty POWER = Properties.POWER; public static final MapCodec<WeightedPressurePlateBlock> CODEC; private final int weight; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.intRange(1, 1024).fieldOf("max_weight").forGetter(()), (App)BlockSetType.CODEC.fieldOf("block_set_type").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, WeightedPressurePlateBlock::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<WeightedPressurePlateBlock> getCodec() {
/* 28 */     return CODEC;
/*    */   }
/*    */   
/*    */   public WeightedPressurePlateBlock(int weight, BlockSetType type, AbstractBlock.Settings settings) {
/* 32 */     super(settings, type);
/* 33 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)POWER, Integer.valueOf(0)));
/* 34 */     this.weight = weight;
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getRedstoneOutput(World world, BlockPos pos) {
/* 39 */     int i = Math.min(getEntityCount(world, BOX.offset(pos), Entity.class), this.weight);
/* 40 */     if (i > 0) {
/* 41 */       float f = Math.min(this.weight, i) / this.weight;
/* 42 */       return MathHelper.ceil(f * 15.0F);
/*    */     } 
/* 44 */     return 0;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected int getRedstoneOutput(BlockState state) {
/* 50 */     return ((Integer)state.get((Property)POWER)).intValue();
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState setRedstoneOutput(BlockState state, int rsOut) {
/* 55 */     return (BlockState)state.with((Property)POWER, Integer.valueOf(rsOut));
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getTickRate() {
/* 60 */     return 10;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 65 */     builder.add(new Property[] { (Property)POWER });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WeightedPressurePlateBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */