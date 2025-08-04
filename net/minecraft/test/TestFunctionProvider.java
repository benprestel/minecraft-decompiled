/*    */ package net.minecraft.test;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ 
/*    */ public abstract class TestFunctionProvider
/*    */ {
/*    */   public static void addProvider(TestFunctionProvider provider) {
/* 14 */     PROVIDERS.add(provider);
/*    */   }
/*    */   private static final List<TestFunctionProvider> PROVIDERS = new ArrayList<>();
/*    */   public static void registerAll(Registry<Consumer<TestContext>> registry) {
/* 18 */     for (Iterator<TestFunctionProvider> iterator = PROVIDERS.iterator(); iterator.hasNext(); ) { TestFunctionProvider testFunctionProvider = iterator.next();
/* 19 */       testFunctionProvider.register((key, value) -> Registry.register(registry, key, value)); }
/*    */   
/*    */   }
/*    */   
/*    */   public abstract void register(BiConsumer<RegistryKey<Consumer<TestContext>>, Consumer<TestContext>> paramBiConsumer);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestFunctionProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */