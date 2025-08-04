/*    */ package net.minecraft.structure.pool.alias;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.structure.pool.StructurePool;
/*    */ import net.minecraft.structure.pool.StructurePools;
/*    */ import net.minecraft.util.collection.Pool;
/*    */ import net.minecraft.util.collection.Weighted;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface StructurePoolAliasBinding
/*    */ {
/*    */   public static final Codec<StructurePoolAliasBinding> CODEC = Registries.POOL_ALIAS_BINDING.getCodec().dispatch(StructurePoolAliasBinding::getCodec, Function.identity());
/*    */   
/*    */   static DirectStructurePoolAliasBinding direct(String alias, String target) {
/* 24 */     return direct(StructurePools.ofVanilla(alias), StructurePools.ofVanilla(target));
/*    */   }
/*    */   
/*    */   static DirectStructurePoolAliasBinding direct(RegistryKey<StructurePool> alias, RegistryKey<StructurePool> target) {
/* 28 */     return new DirectStructurePoolAliasBinding(alias, target);
/*    */   }
/*    */   
/*    */   static RandomStructurePoolAliasBinding random(String alias, Pool<String> targets) {
/* 32 */     Pool.Builder<RegistryKey<StructurePool>> builder = Pool.builder();
/* 33 */     targets.getEntries().forEach(target -> builder.add(StructurePools.ofVanilla((String)target.value()), target.weight()));
/* 34 */     return random(StructurePools.ofVanilla(alias), builder.build());
/*    */   }
/*    */   
/*    */   static RandomStructurePoolAliasBinding random(RegistryKey<StructurePool> alias, Pool<RegistryKey<StructurePool>> targets) {
/* 38 */     return new RandomStructurePoolAliasBinding(alias, targets);
/*    */   }
/*    */   
/*    */   static RandomGroupStructurePoolAliasBinding randomGroup(Pool<List<StructurePoolAliasBinding>> groups) {
/* 42 */     return new RandomGroupStructurePoolAliasBinding(groups);
/*    */   }
/*    */   
/*    */   void forEach(Random paramRandom, BiConsumer<RegistryKey<StructurePool>, RegistryKey<StructurePool>> paramBiConsumer);
/*    */   
/*    */   Stream<RegistryKey<StructurePool>> streamTargets();
/*    */   
/*    */   MapCodec<? extends StructurePoolAliasBinding> getCodec();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\alias\StructurePoolAliasBinding.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */