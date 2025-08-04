/*    */ package net.minecraft.test;
/*    */ 
/*    */ import java.util.Map;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class TestEntry extends Record {
/*    */   private final Map<Identifier, TestData<RegistryKey<TestEnvironmentDefinition>>> tests;
/*    */   
/*    */   public TestEntry(Map<Identifier, TestData<RegistryKey<TestEnvironmentDefinition>>> tests, Identifier functionId, Consumer<TestContext> function) {
/* 13 */     this(tests, RegistryKey.of(RegistryKeys.TEST_FUNCTION, functionId), function);
/*    */   }
/*    */   private final RegistryKey<Consumer<TestContext>> functionKey; private final Consumer<TestContext> function;
/*    */   public TestEntry(Identifier id, TestData<RegistryKey<TestEnvironmentDefinition>> data, Consumer<TestContext> function) {
/* 17 */     this(Map.of(id, data), id, function);
/*    */   }
/*    */   
/*    */   public TestEntry(Map<Identifier, TestData<RegistryKey<TestEnvironmentDefinition>>> map, RegistryKey<Consumer<TestContext>> registryKey, Consumer<TestContext> function) {
/*    */     this.tests = map;
/*    */     this.functionKey = registryKey;
/*    */     this.function = function;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/test/TestEntry;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestEntry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/test/TestEntry;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/test/TestEntry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Map<Identifier, TestData<RegistryKey<TestEnvironmentDefinition>>> tests() {
/*    */     return this.tests;
/*    */   }
/*    */   
/*    */   public RegistryKey<Consumer<TestContext>> functionKey() {
/*    */     return this.functionKey;
/*    */   }
/*    */   
/*    */   public Consumer<TestContext> function() {
/*    */     return this.function;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */