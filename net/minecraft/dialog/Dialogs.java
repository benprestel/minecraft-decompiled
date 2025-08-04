/*    */ package net.minecraft.dialog;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.dialog.type.Dialog;
/*    */ import net.minecraft.dialog.type.DialogListDialog;
/*    */ import net.minecraft.dialog.type.ServerLinksDialog;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.tag.DialogTags;
/*    */ import net.minecraft.screen.ScreenTexts;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ public class Dialogs
/*    */ {
/*    */   public static final RegistryKey<Dialog> SERVER_LINKS = of("server_links");
/*    */   public static final RegistryKey<Dialog> CUSTOM_OPTIONS = of("custom_options");
/*    */   
/*    */   private static RegistryKey<Dialog> of(String id) {
/* 25 */     return RegistryKey.of(RegistryKeys.DIALOG, Identifier.ofVanilla(id));
/*    */   }
/*    */   public static final RegistryKey<Dialog> QUICK_ACTIONS = of("quick_actions"); public static final int BUTTON_WIDTH = 310; private static final DialogActionButtonData BACK_BUTTON = new DialogActionButtonData(new DialogButtonData(ScreenTexts.BACK, 200), Optional.empty());
/*    */   public static void bootstrap(Registerable<Dialog> registry) {
/* 29 */     RegistryEntryLookup<Dialog> registryEntryLookup = registry.getRegistryLookup(RegistryKeys.DIALOG);
/* 30 */     registry.register(SERVER_LINKS, new ServerLinksDialog(new DialogCommonData(
/*    */ 
/*    */ 
/*    */             
/* 34 */             (Text)Text.translatable("menu.server_links.title"), (Optional)Optional.of(Text.translatable("menu.server_links")), true, true, AfterAction.CLOSE, List.of(), List.of()), 
/*    */           
/* 36 */           Optional.of(BACK_BUTTON), 1, 310));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 41 */     registry.register(CUSTOM_OPTIONS, new DialogListDialog(new DialogCommonData(
/*    */ 
/*    */ 
/*    */             
/* 45 */             (Text)Text.translatable("menu.custom_options.title"), (Optional)Optional.of(Text.translatable("menu.custom_options")), true, true, AfterAction.CLOSE, List.of(), List.of()), (RegistryEntryList)registryEntryLookup
/*    */           
/* 47 */           .getOrThrow(DialogTags.PAUSE_SCREEN_ADDITIONS), 
/* 48 */           Optional.of(BACK_BUTTON), 1, 310));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 53 */     registry.register(QUICK_ACTIONS, new DialogListDialog(new DialogCommonData(
/*    */ 
/*    */ 
/*    */             
/* 57 */             (Text)Text.translatable("menu.quick_actions.title"), (Optional)Optional.of(Text.translatable("menu.quick_actions")), true, true, AfterAction.CLOSE, List.of(), List.of()), (RegistryEntryList)registryEntryLookup
/*    */           
/* 59 */           .getOrThrow(DialogTags.QUICK_ACTIONS), 
/* 60 */           Optional.of(BACK_BUTTON), 1, 310));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\Dialogs.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */