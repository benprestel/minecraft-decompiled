/*    */ package net.minecraft.structure;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.world.gen.chunk.placement.StructurePlacement;
/*    */ import net.minecraft.world.gen.structure.Structure;
/*    */ 
/*    */ public final class StructureSet extends Record {
/*    */   private final List<WeightedEntry> structures;
/*    */   private final StructurePlacement placement;
/*    */   public static final Codec<StructureSet> CODEC;
/* 15 */   public static final Codec<RegistryEntry<StructureSet>> REGISTRY_CODEC = (Codec<RegistryEntry<StructureSet>>)RegistryElementCodec.of(RegistryKeys.STRUCTURE_SET, CODEC); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)WeightedEntry.CODEC.listOf().fieldOf("structures").forGetter(StructureSet::structures), (App)StructurePlacement.TYPE_CODEC.fieldOf("placement").forGetter(StructureSet::placement)).apply((Applicative)instance, StructureSet::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public StructureSet(RegistryEntry<Structure> structure, StructurePlacement placement) {
/* 24 */     this(List.of(new WeightedEntry(structure, 1)), placement);
/*    */   }
/*    */   
/*    */   public static WeightedEntry createEntry(RegistryEntry<Structure> structure, int weight) {
/* 28 */     return new WeightedEntry(structure, weight);
/*    */   }
/*    */   public static final class WeightedEntry extends Record {
/*    */     private final RegistryEntry<Structure> structure; private final int weight; public static final Codec<WeightedEntry> CODEC;
/*    */     public WeightedEntry(RegistryEntry<Structure> registryEntry, int i) {
/*    */       this.structure = registryEntry;
/*    */       this.weight = i;
/*    */     }
/*    */     
/* 37 */     static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Structure.ENTRY_CODEC.fieldOf("structure").forGetter(WeightedEntry::structure), (App)Codecs.POSITIVE_INT.fieldOf("weight").forGetter(WeightedEntry::weight)).apply((Applicative)instance, WeightedEntry::new)); }
/*    */     public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/structure/StructureSet$WeightedEntry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/structure/StructureSet$WeightedEntry; }
/*    */     public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/StructureSet$WeightedEntry;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/structure/StructureSet$WeightedEntry; }
/*    */     public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/structure/StructureSet$WeightedEntry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/structure/StructureSet$WeightedEntry;
/*    */       //   0	8	1	object	Ljava/lang/Object; } public RegistryEntry<Structure> structure() { return this.structure; } public int weight() { return this.weight; }
/* 41 */   } public static WeightedEntry createEntry(RegistryEntry<Structure> structure) { return new WeightedEntry(structure, 1); }
/*    */ 
/*    */   
/*    */   public StructureSet(List<WeightedEntry> list, StructurePlacement structurePlacement) {
/*    */     this.structures = list;
/*    */     this.placement = structurePlacement;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/structure/StructureSet;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/StructureSet;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/StructureSet;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/StructureSet;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/structure/StructureSet;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/structure/StructureSet;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<WeightedEntry> structures() {
/*    */     return this.structures;
/*    */   }
/*    */   
/*    */   public StructurePlacement placement() {
/*    */     return this.placement;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructureSet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */