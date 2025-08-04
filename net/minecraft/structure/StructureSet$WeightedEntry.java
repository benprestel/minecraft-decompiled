/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.world.gen.structure.Structure;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class WeightedEntry
/*    */   extends Record
/*    */ {
/*    */   private final RegistryEntry<Structure> structure;
/*    */   private final int weight;
/*    */   public static final Codec<WeightedEntry> CODEC;
/*    */   
/*    */   public WeightedEntry(RegistryEntry<Structure> registryEntry, int i) {
/*    */     this.structure = registryEntry;
/*    */     this.weight = i;
/*    */   }
/*    */   
/*    */   static {
/* 37 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Structure.ENTRY_CODEC.fieldOf("structure").forGetter(WeightedEntry::structure), (App)Codecs.POSITIVE_INT.fieldOf("weight").forGetter(WeightedEntry::weight)).apply((Applicative)instance, WeightedEntry::new));
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/structure/StructureSet$WeightedEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/StructureSet$WeightedEntry;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/StructureSet$WeightedEntry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/StructureSet$WeightedEntry;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/structure/StructureSet$WeightedEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/structure/StructureSet$WeightedEntry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Structure> structure() {
/*    */     return this.structure;
/*    */   }
/*    */   
/*    */   public int weight() {
/*    */     return this.weight;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructureSet$WeightedEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */