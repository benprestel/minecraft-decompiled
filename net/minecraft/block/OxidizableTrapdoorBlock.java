/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class OxidizableTrapdoorBlock extends TrapdoorBlock implements Oxidizable {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockSetType.CODEC.fieldOf("block_set_type").forGetter(TrapdoorBlock::getBlockSetType), (App)Oxidizable.OxidationLevel.CODEC.fieldOf("weathering_state").forGetter(OxidizableTrapdoorBlock::getDegradationLevel), (App)createSettingsCodec()).apply((Applicative)instance, OxidizableTrapdoorBlock::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<OxidizableTrapdoorBlock> CODEC;
/*    */   
/*    */   private final Oxidizable.OxidationLevel oxidationLevel;
/*    */ 
/*    */   
/*    */   public MapCodec<OxidizableTrapdoorBlock> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   
/*    */   public OxidizableTrapdoorBlock(BlockSetType type, Oxidizable.OxidationLevel oxidationLevel, AbstractBlock.Settings settings) {
/* 26 */     super(type, settings);
/* 27 */     this.oxidationLevel = oxidationLevel;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 32 */     tickDegradation(state, world, pos, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean hasRandomTicks(BlockState state) {
/* 37 */     return Oxidizable.getIncreasedOxidationBlock(state.getBlock()).isPresent();
/*    */   }
/*    */   
/*    */   public Oxidizable.OxidationLevel getDegradationLevel() {
/* 41 */     return this.oxidationLevel;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\OxidizableTrapdoorBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */