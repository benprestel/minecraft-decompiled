/*    */ package net.minecraft.structure.pool.alias;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.structure.pool.StructurePool;
/*    */ import net.minecraft.util.collection.Pool;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public final class RandomStructurePoolAliasBinding extends Record implements StructurePoolAliasBinding {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryKey.createCodec(RegistryKeys.TEMPLATE_POOL).fieldOf("alias").forGetter(RandomStructurePoolAliasBinding::alias), (App)Pool.createNonEmptyCodec(RegistryKey.createCodec(RegistryKeys.TEMPLATE_POOL)).fieldOf("targets").forGetter(RandomStructurePoolAliasBinding::targets)).apply((Applicative)instance, RandomStructurePoolAliasBinding::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final RegistryKey<StructurePool> alias;
/*    */   private final Pool<RegistryKey<StructurePool>> targets;
/*    */   static MapCodec<RandomStructurePoolAliasBinding> CODEC;
/*    */   
/*    */   public void forEach(Random random, BiConsumer<RegistryKey<StructurePool>, RegistryKey<StructurePool>> aliasConsumer) {
/* 25 */     this.targets.getOrEmpty(random).ifPresent(target -> biConsumer.accept(this.alias, target));
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<RegistryKey<StructurePool>> streamTargets() {
/* 30 */     return this.targets.getEntries().stream().map(Weighted::value);
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<RandomStructurePoolAliasBinding> getCodec() {
/* 35 */     return CODEC;
/*    */   }
/*    */   
/*    */   public RandomStructurePoolAliasBinding(RegistryKey<StructurePool> registryKey, Pool<RegistryKey<StructurePool>> pool) {
/*    */     this.alias = registryKey;
/*    */     this.targets = pool;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/structure/pool/alias/RandomStructurePoolAliasBinding;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/pool/alias/RandomStructurePoolAliasBinding;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/pool/alias/RandomStructurePoolAliasBinding;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/pool/alias/RandomStructurePoolAliasBinding;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/structure/pool/alias/RandomStructurePoolAliasBinding;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/structure/pool/alias/RandomStructurePoolAliasBinding;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryKey<StructurePool> alias() {
/*    */     return this.alias;
/*    */   }
/*    */   
/*    */   public Pool<RegistryKey<StructurePool>> targets() {
/*    */     return this.targets;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\alias\RandomStructurePoolAliasBinding.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */