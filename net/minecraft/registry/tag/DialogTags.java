/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import net.minecraft.dialog.type.Dialog;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DialogTags
/*    */ {
/*    */   public static final TagKey<Dialog> PAUSE_SCREEN_ADDITIONS = of("pause_screen_additions");
/*    */   public static final TagKey<Dialog> QUICK_ACTIONS = of("quick_actions");
/*    */   
/*    */   private static TagKey<Dialog> of(String id) {
/* 15 */     return TagKey.of(RegistryKeys.DIALOG, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\DialogTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */