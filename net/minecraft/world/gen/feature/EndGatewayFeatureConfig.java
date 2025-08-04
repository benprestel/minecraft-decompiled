/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class EndGatewayFeatureConfig implements FeatureConfig {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockPos.CODEC.optionalFieldOf("exit").forGetter(()), (App)Codec.BOOL.fieldOf("exact").forGetter(())).apply((Applicative)instance, EndGatewayFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<EndGatewayFeatureConfig> CODEC;
/*    */   private final Optional<BlockPos> exitPos;
/*    */   private final boolean exact;
/*    */   
/*    */   private EndGatewayFeatureConfig(Optional<BlockPos> exitPos, boolean exact) {
/* 19 */     this.exitPos = exitPos;
/* 20 */     this.exact = exact;
/*    */   }
/*    */   
/*    */   public static EndGatewayFeatureConfig createConfig(BlockPos exitPortalPosition, boolean exitsAtSpawn) {
/* 24 */     return new EndGatewayFeatureConfig(Optional.of(exitPortalPosition), exitsAtSpawn);
/*    */   }
/*    */   
/*    */   public static EndGatewayFeatureConfig createConfig() {
/* 28 */     return new EndGatewayFeatureConfig(Optional.empty(), false);
/*    */   }
/*    */   
/*    */   public Optional<BlockPos> getExitPos() {
/* 32 */     return this.exitPos;
/*    */   }
/*    */   
/*    */   public boolean isExact() {
/* 36 */     return this.exact;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EndGatewayFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */