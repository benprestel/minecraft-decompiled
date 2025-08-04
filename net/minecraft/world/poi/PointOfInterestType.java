/*    */ package net.minecraft.world.poi;
/*    */ 
/*    */ import java.util.Set;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public final class PointOfInterestType extends Record {
/*    */   private final Set<BlockState> blockStates;
/*    */   
/*    */   public PointOfInterestType(Set<BlockState> set, int i, int j) {
/* 12 */     set = Set.copyOf(set);
/* 13 */     this.blockStates = set; this.ticketCount = i; this.searchDistance = j;
/*    */   }
/*    */   private final int ticketCount; private final int searchDistance;
/*    */   public static final Predicate<RegistryEntry<PointOfInterestType>> NONE = type -> false;
/*    */   
/*    */   public boolean contains(BlockState state) {
/* 19 */     return this.blockStates.contains(state);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/poi/PointOfInterestType;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/poi/PointOfInterestType;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/poi/PointOfInterestType;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/poi/PointOfInterestType;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/poi/PointOfInterestType;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/poi/PointOfInterestType;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Set<BlockState> blockStates() {
/*    */     return this.blockStates;
/*    */   }
/*    */   
/*    */   public int ticketCount() {
/*    */     return this.ticketCount;
/*    */   }
/*    */   
/*    */   public int searchDistance() {
/*    */     return this.searchDistance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\poi\PointOfInterestType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */