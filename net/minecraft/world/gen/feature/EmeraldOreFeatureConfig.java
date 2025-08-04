/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ 
/*    */ public class EmeraldOreFeatureConfig implements FeatureConfig {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.list(OreFeatureConfig.Target.CODEC).fieldOf("targets").forGetter(())).apply((Applicative)instance, EmeraldOreFeatureConfig::new));
/*    */   }
/*    */   public static final Codec<EmeraldOreFeatureConfig> CODEC;
/*    */   public final List<OreFeatureConfig.Target> targets;
/*    */   
/*    */   public EmeraldOreFeatureConfig(BlockState target, BlockState state) {
/* 18 */     this((List<OreFeatureConfig.Target>)ImmutableList.of(OreFeatureConfig.createTarget((RuleTest)new BlockStateMatchRuleTest(target), state)));
/*    */   }
/*    */   
/*    */   public EmeraldOreFeatureConfig(List<OreFeatureConfig.Target> targets) {
/* 22 */     this.targets = targets;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EmeraldOreFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */