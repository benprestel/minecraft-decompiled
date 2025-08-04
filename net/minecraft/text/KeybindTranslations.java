/*    */ package net.minecraft.text;
/*    */ 
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Supplier;
/*    */ 
/*    */ public class KeybindTranslations {
/*    */   static Function<String, Supplier<Text>> factory = key -> ();
/*    */   
/*    */   public static void setFactory(Function<String, Supplier<Text>> factory) {
/* 10 */     KeybindTranslations.factory = factory;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\KeybindTranslations.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */