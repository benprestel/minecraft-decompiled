/*    */ package net.minecraft.test;
/*    */ 
/*    */ import java.util.Collection;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public final class GameTestBatch extends Record {
/*    */   public GameTestBatch(int i, Collection<GameTestState> testFunctions, RegistryEntry<TestEnvironmentDefinition> registryEntry) {
/*  8 */     if (testFunctions.isEmpty()) {
/*  9 */       throw new IllegalArgumentException("A GameTestBatch must include at least one GameTestInfo!");
/*    */     }
/* 11 */     this.index = i; this.states = testFunctions; this.environment = registryEntry;
/*    */   }
/*    */   
/*    */   private final int index;
/*    */   private final Collection<GameTestState> states;
/*    */   private final RegistryEntry<TestEnvironmentDefinition> environment;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/test/GameTestBatch;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/test/GameTestBatch;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/GameTestBatch;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/test/GameTestBatch;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/test/GameTestBatch;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/test/GameTestBatch;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int index() {
/*    */     return this.index;
/*    */   }
/*    */   
/*    */   public Collection<GameTestState> states() {
/*    */     return this.states;
/*    */   }
/*    */   
/*    */   public RegistryEntry<TestEnvironmentDefinition> environment() {
/*    */     return this.environment;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\GameTestBatch.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */