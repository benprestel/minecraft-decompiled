/*    */ package net.minecraft.test;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public interface TestEnvironments {
/*    */   public static final String DEFAULT_ID = "default";
/*    */   public static final RegistryKey<TestEnvironmentDefinition> DEFAULT = of("default");
/*    */   
/*    */   private static RegistryKey<TestEnvironmentDefinition> of(String id) {
/* 14 */     return RegistryKey.of(RegistryKeys.TEST_ENVIRONMENT, Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   static void bootstrap(Registerable<TestEnvironmentDefinition> registry) {
/* 18 */     registry.register(DEFAULT, new TestEnvironmentDefinition.AllOf(List.of()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestEnvironments.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */