/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class OxidizableGrateBlock extends GrateBlock implements Oxidizable {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Oxidizable.OxidationLevel.CODEC.fieldOf("weathering_state").forGetter(OxidizableGrateBlock::getDegradationLevel), (App)createSettingsCodec()).apply((Applicative)instance, OxidizableGrateBlock::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<OxidizableGrateBlock> CODEC;
/*    */   
/*    */   private final Oxidizable.OxidationLevel oxidationLevel;
/*    */   
/*    */   protected MapCodec<OxidizableGrateBlock> getCodec() {
/* 20 */     return CODEC;
/*    */   }
/*    */   
/*    */   public OxidizableGrateBlock(Oxidizable.OxidationLevel oxidationLevel, AbstractBlock.Settings settings) {
/* 24 */     super(settings);
/* 25 */     this.oxidationLevel = oxidationLevel;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 30 */     tickDegradation(state, world, pos, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean hasRandomTicks(BlockState state) {
/* 35 */     return Oxidizable.getIncreasedOxidationBlock(state.getBlock()).isPresent();
/*    */   }
/*    */   
/*    */   public Oxidizable.OxidationLevel getDegradationLevel() {
/* 39 */     return this.oxidationLevel;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\OxidizableGrateBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */