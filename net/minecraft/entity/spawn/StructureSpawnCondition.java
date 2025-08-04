/*    */ package net.minecraft.entity.spawn;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.world.gen.structure.Structure;
/*    */ 
/*    */ public final class StructureSpawnCondition extends Record implements SpawnCondition {
/*    */   private final RegistryEntryList<Structure> requiredStructures;
/*    */   
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.STRUCTURE).fieldOf("structures").forGetter(StructureSpawnCondition::requiredStructures)).apply((Applicative)instance, StructureSpawnCondition::new));
/*    */   }
/*    */   public static final MapCodec<StructureSpawnCondition> CODEC;
/*    */   
/*    */   public boolean test(SpawnContext spawnContext) {
/* 17 */     return spawnContext.world().toServerWorld().getStructureAccessor().getStructureContaining(spawnContext.pos(), this.requiredStructures).hasChildren();
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<StructureSpawnCondition> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   
/*    */   public StructureSpawnCondition(RegistryEntryList<Structure> registryEntryList) {
/*    */     this.requiredStructures = registryEntryList;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/spawn/StructureSpawnCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/spawn/StructureSpawnCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/spawn/StructureSpawnCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/spawn/StructureSpawnCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/spawn/StructureSpawnCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/spawn/StructureSpawnCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntryList<Structure> requiredStructures() {
/*    */     return this.requiredStructures;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\spawn\StructureSpawnCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */