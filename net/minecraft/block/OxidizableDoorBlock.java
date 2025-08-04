/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class OxidizableDoorBlock extends DoorBlock implements Oxidizable {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockSetType.CODEC.fieldOf("block_set_type").forGetter(DoorBlock::getBlockSetType), (App)Oxidizable.OxidationLevel.CODEC.fieldOf("weathering_state").forGetter(OxidizableDoorBlock::getDegradationLevel), (App)createSettingsCodec()).apply((Applicative)instance, OxidizableDoorBlock::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<OxidizableDoorBlock> CODEC;
/*    */   
/*    */   private final Oxidizable.OxidationLevel oxidationLevel;
/*    */ 
/*    */   
/*    */   public MapCodec<OxidizableDoorBlock> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */   
/*    */   public OxidizableDoorBlock(BlockSetType type, Oxidizable.OxidationLevel oxidationLevel, AbstractBlock.Settings settings) {
/* 27 */     super(type, settings);
/* 28 */     this.oxidationLevel = oxidationLevel;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 33 */     if (state.get((Property)DoorBlock.HALF) == DoubleBlockHalf.LOWER) {
/* 34 */       tickDegradation(state, world, pos, random);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean hasRandomTicks(BlockState state) {
/* 40 */     return Oxidizable.getIncreasedOxidationBlock(state.getBlock()).isPresent();
/*    */   }
/*    */   
/*    */   public Oxidizable.OxidationLevel getDegradationLevel() {
/* 44 */     return this.oxidationLevel;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\OxidizableDoorBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */