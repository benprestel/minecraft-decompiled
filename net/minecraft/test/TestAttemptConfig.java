/*    */ package net.minecraft.test;
/*    */ 
/*    */ public final class TestAttemptConfig extends Record {
/*    */   private final int numberOfTries;
/*    */   private final boolean haltOnFailure;
/*    */   
/*  7 */   public static TestAttemptConfig once() { return ONCE; } private static final TestAttemptConfig ONCE = new TestAttemptConfig(1, true); public TestAttemptConfig(int i, boolean bl) {
/*    */     this.numberOfTries = i;
/*    */     this.haltOnFailure = bl;
/*    */   } public boolean isDisabled() {
/* 11 */     return (this.numberOfTries < 1);
/*    */   }
/*    */   
/*    */   public boolean shouldTestAgain(int attempt, int successes) {
/* 15 */     boolean bl = (attempt != successes);
/* 16 */     boolean bl2 = (isDisabled() || attempt < this.numberOfTries);
/* 17 */     return (bl2 && (!bl || !this.haltOnFailure));
/*    */   }
/*    */   
/*    */   public boolean needsMultipleAttempts() {
/* 21 */     return (this.numberOfTries != 1);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestAttemptConfig;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/test/TestAttemptConfig;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestAttemptConfig;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/test/TestAttemptConfig;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestAttemptConfig;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/test/TestAttemptConfig;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int numberOfTries() {
/*    */     return this.numberOfTries;
/*    */   }
/*    */   
/*    */   public boolean haltOnFailure() {
/*    */     return this.haltOnFailure;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestAttemptConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */