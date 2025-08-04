/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class EndSpikeFeatureConfig implements FeatureConfig {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.BOOL.fieldOf("crystal_invulnerable").orElse(Boolean.valueOf(false)).forGetter(()), (App)EndSpikeFeature.Spike.CODEC.listOf().fieldOf("spikes").forGetter(()), (App)BlockPos.CODEC.optionalFieldOf("crystal_beam_target").forGetter(())).apply((Applicative)instance, EndSpikeFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<EndSpikeFeatureConfig> CODEC;
/*    */   
/*    */   private final boolean crystalInvulnerable;
/*    */   
/*    */   private final List<EndSpikeFeature.Spike> spikes;
/*    */   @Nullable
/*    */   private final BlockPos crystalBeamTarget;
/*    */   
/*    */   public EndSpikeFeatureConfig(boolean crystalInvulnerable, List<EndSpikeFeature.Spike> spikes, @Nullable BlockPos crystalBeamTarget) {
/* 25 */     this(crystalInvulnerable, spikes, Optional.ofNullable(crystalBeamTarget));
/*    */   }
/*    */   
/*    */   private EndSpikeFeatureConfig(boolean crystalInvulnerable, List<EndSpikeFeature.Spike> spikes, Optional<BlockPos> crystalBeamTarget) {
/* 29 */     this.crystalInvulnerable = crystalInvulnerable;
/* 30 */     this.spikes = spikes;
/* 31 */     this.crystalBeamTarget = crystalBeamTarget.orElse(null);
/*    */   }
/*    */   
/*    */   public boolean isCrystalInvulnerable() {
/* 35 */     return this.crystalInvulnerable;
/*    */   }
/*    */   
/*    */   public List<EndSpikeFeature.Spike> getSpikes() {
/* 39 */     return this.spikes;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public BlockPos getPos() {
/* 44 */     return this.crystalBeamTarget;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EndSpikeFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */