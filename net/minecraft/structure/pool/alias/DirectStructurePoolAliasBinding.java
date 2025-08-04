/*    */ package net.minecraft.structure.pool.alias;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.structure.pool.StructurePool;
/*    */ 
/*    */ public final class DirectStructurePoolAliasBinding extends Record implements StructurePoolAliasBinding {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryKey.createCodec(RegistryKeys.TEMPLATE_POOL).fieldOf("alias").forGetter(DirectStructurePoolAliasBinding::alias), (App)RegistryKey.createCodec(RegistryKeys.TEMPLATE_POOL).fieldOf("target").forGetter(DirectStructurePoolAliasBinding::target)).apply((Applicative)instance, DirectStructurePoolAliasBinding::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final RegistryKey<StructurePool> alias;
/*    */   private final RegistryKey<StructurePool> target;
/*    */   static MapCodec<DirectStructurePoolAliasBinding> CODEC;
/*    */   
/*    */   public void forEach(Random random, BiConsumer<RegistryKey<StructurePool>, RegistryKey<StructurePool>> aliasConsumer) {
/* 23 */     aliasConsumer.accept(this.alias, this.target);
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<RegistryKey<StructurePool>> streamTargets() {
/* 28 */     return Stream.of(this.target);
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<DirectStructurePoolAliasBinding> getCodec() {
/* 33 */     return CODEC;
/*    */   }
/*    */   
/*    */   public DirectStructurePoolAliasBinding(RegistryKey<StructurePool> registryKey, RegistryKey<StructurePool> registryKey2) {
/*    */     this.alias = registryKey;
/*    */     this.target = registryKey2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/structure/pool/alias/DirectStructurePoolAliasBinding;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/pool/alias/DirectStructurePoolAliasBinding;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/pool/alias/DirectStructurePoolAliasBinding;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/pool/alias/DirectStructurePoolAliasBinding;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/structure/pool/alias/DirectStructurePoolAliasBinding;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/structure/pool/alias/DirectStructurePoolAliasBinding;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryKey<StructurePool> alias() {
/*    */     return this.alias;
/*    */   }
/*    */   
/*    */   public RegistryKey<StructurePool> target() {
/*    */     return this.target;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\alias\DirectStructurePoolAliasBinding.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */