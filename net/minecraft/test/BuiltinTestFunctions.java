/*    */ package net.minecraft.test;
/*    */ 
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class BuiltinTestFunctions extends TestFunctionProvider {
/*    */   public static final RegistryKey<Consumer<TestContext>> ALWAYS_PASS = of("always_pass");
/*    */   public static final Consumer<TestContext> ALWAYS_PASS_FUNCTION = TestContext::complete;
/*    */   
/*    */   private static RegistryKey<Consumer<TestContext>> of(String id) {
/* 15 */     return RegistryKey.of(RegistryKeys.TEST_FUNCTION, Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   public static Consumer<TestContext> registerAndGetDefault(Registry<Consumer<TestContext>> registry) {
/* 19 */     addProvider(new BuiltinTestFunctions());
/* 20 */     registerAll(registry);
/* 21 */     return ALWAYS_PASS_FUNCTION;
/*    */   }
/*    */ 
/*    */   
/*    */   public void register(BiConsumer<RegistryKey<Consumer<TestContext>>, Consumer<TestContext>> registry) {
/* 26 */     registry.accept(ALWAYS_PASS, ALWAYS_PASS_FUNCTION);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\BuiltinTestFunctions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */