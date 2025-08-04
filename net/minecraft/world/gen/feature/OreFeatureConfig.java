/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.structure.rule.RuleTest;
/*    */ 
/*    */ public class OreFeatureConfig implements FeatureConfig {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.list(Target.CODEC).fieldOf("targets").forGetter(()), (App)Codec.intRange(0, 64).fieldOf("size").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("discard_chance_on_air_exposure").forGetter(())).apply((Applicative)instance, OreFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<OreFeatureConfig> CODEC;
/*    */   
/*    */   public final List<Target> targets;
/*    */   
/*    */   public final int size;
/*    */   public final float discardOnAirChance;
/*    */   
/*    */   public OreFeatureConfig(List<Target> targets, int size, float discardOnAirChance) {
/* 24 */     this.size = size;
/* 25 */     this.targets = targets;
/* 26 */     this.discardOnAirChance = discardOnAirChance;
/*    */   }
/*    */   
/*    */   public OreFeatureConfig(List<Target> targets, int size) {
/* 30 */     this(targets, size, 0.0F);
/*    */   }
/*    */   
/*    */   public OreFeatureConfig(RuleTest test, BlockState state, int size, float discardOnAirChance) {
/* 34 */     this((List<Target>)ImmutableList.of(new Target(test, state)), size, discardOnAirChance);
/*    */   }
/*    */   
/*    */   public OreFeatureConfig(RuleTest test, BlockState state, int size) {
/* 38 */     this((List<Target>)ImmutableList.of(new Target(test, state)), size, 0.0F);
/*    */   }
/*    */   
/*    */   public static Target createTarget(RuleTest test, BlockState state) {
/* 42 */     return new Target(test, state);
/*    */   }
/*    */   public static class Target { public static final Codec<Target> CODEC; public final RuleTest target; public final BlockState state;
/*    */     
/*    */     static {
/* 47 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RuleTest.TYPE_CODEC.fieldOf("target").forGetter(()), (App)BlockState.CODEC.fieldOf("state").forGetter(())).apply((Applicative)instance, Target::new));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     Target(RuleTest target, BlockState state) {
/* 56 */       this.target = target;
/* 57 */       this.state = state;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\OreFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */