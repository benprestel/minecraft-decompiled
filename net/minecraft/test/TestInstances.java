/*    */ package net.minecraft.test;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public interface TestInstances {
/*    */   public static final RegistryKey<TestInstance> ALWAYS_PASS = of("always_pass");
/*    */   
/*    */   static void bootstrap(Registerable<TestInstance> registry) {
/* 14 */     RegistryEntryLookup<Consumer<TestContext>> registryEntryLookup = registry.getRegistryLookup(RegistryKeys.TEST_FUNCTION);
/* 15 */     RegistryEntryLookup<TestEnvironmentDefinition> registryEntryLookup2 = registry.getRegistryLookup(RegistryKeys.TEST_ENVIRONMENT);
/* 16 */     registry.register(ALWAYS_PASS, new FunctionTestInstance(BuiltinTestFunctions.ALWAYS_PASS, new TestData(registryEntryLookup2.getOrThrow(TestEnvironments.DEFAULT), Identifier.ofVanilla("empty"), 1, 1, false)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static RegistryKey<TestInstance> of(String id) {
/* 25 */     return RegistryKey.of(RegistryKeys.TEST_INSTANCE, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestInstances.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */