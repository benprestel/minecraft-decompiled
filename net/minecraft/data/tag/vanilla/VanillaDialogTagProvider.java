/*    */ package net.minecraft.data.tag.vanilla;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.tag.SimpleTagProvider;
/*    */ import net.minecraft.dialog.type.Dialog;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.DialogTags;
/*    */ 
/*    */ public class VanillaDialogTagProvider extends SimpleTagProvider<Dialog> {
/*    */   public VanillaDialogTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 13 */     super(output, RegistryKeys.DIALOG, registriesFuture);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/* 18 */     builder(DialogTags.PAUSE_SCREEN_ADDITIONS);
/* 19 */     builder(DialogTags.QUICK_ACTIONS);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaDialogTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */