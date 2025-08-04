/*    */ package net.minecraft.structure.pool.alias;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.structure.pool.StructurePool;
/*    */ import net.minecraft.util.collection.Pool;
/*    */ import net.minecraft.util.collection.Weighted;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public final class RandomGroupStructurePoolAliasBinding extends Record implements StructurePoolAliasBinding {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Pool.createNonEmptyCodec(Codec.list(StructurePoolAliasBinding.CODEC)).fieldOf("groups").forGetter(RandomGroupStructurePoolAliasBinding::groups)).apply((Applicative)instance, RandomGroupStructurePoolAliasBinding::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Pool<List<StructurePoolAliasBinding>> groups;
/*    */   static MapCodec<RandomGroupStructurePoolAliasBinding> CODEC;
/*    */   
/*    */   public void forEach(Random random, BiConsumer<RegistryKey<StructurePool>, RegistryKey<StructurePool>> aliasConsumer) {
/* 24 */     this.groups.getOrEmpty(random).ifPresent(group -> group.forEach(()));
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<RegistryKey<StructurePool>> streamTargets() {
/* 29 */     return this.groups.getEntries().stream().flatMap(present -> ((List)present.value()).stream()).flatMap(StructurePoolAliasBinding::streamTargets);
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<RandomGroupStructurePoolAliasBinding> getCodec() {
/* 34 */     return CODEC;
/*    */   }
/*    */   
/*    */   public RandomGroupStructurePoolAliasBinding(Pool<List<StructurePoolAliasBinding>> pool) {
/*    */     this.groups = pool;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/structure/pool/alias/RandomGroupStructurePoolAliasBinding;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/pool/alias/RandomGroupStructurePoolAliasBinding;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/pool/alias/RandomGroupStructurePoolAliasBinding;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/pool/alias/RandomGroupStructurePoolAliasBinding;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/structure/pool/alias/RandomGroupStructurePoolAliasBinding;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/structure/pool/alias/RandomGroupStructurePoolAliasBinding;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Pool<List<StructurePoolAliasBinding>> groups() {
/*    */     return this.groups;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\alias\RandomGroupStructurePoolAliasBinding.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */