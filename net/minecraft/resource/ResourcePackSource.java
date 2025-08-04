/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.util.function.UnaryOperator;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface ResourcePackSource
/*    */ {
/*    */   public static final UnaryOperator<Text> NONE_SOURCE_TEXT_SUPPLIER = UnaryOperator.identity();
/*    */   public static final ResourcePackSource NONE = create(NONE_SOURCE_TEXT_SUPPLIER, true);
/*    */   public static final ResourcePackSource BUILTIN = create(getSourceTextSupplier("pack.source.builtin"), true);
/*    */   public static final ResourcePackSource FEATURE = create(getSourceTextSupplier("pack.source.feature"), false);
/*    */   
/*    */   static ResourcePackSource create(UnaryOperator<Text> sourceTextSupplier, boolean canBeEnabledLater) {
/* 20 */     return new ResourcePackSource(sourceTextSupplier, canBeEnabledLater)
/*    */       {
/*    */         public Text decorate(Text packDisplayName) {
/* 23 */           return this.field_40049.apply(packDisplayName);
/*    */         }
/*    */ 
/*    */         
/*    */         public boolean canBeEnabledLater() {
/* 28 */           return this.field_40050;
/*    */         }
/*    */       };
/*    */   } public static final ResourcePackSource WORLD = create(getSourceTextSupplier("pack.source.world"), true); public static final ResourcePackSource SERVER = create(getSourceTextSupplier("pack.source.server"), true); Text decorate(Text paramText);
/*    */   boolean canBeEnabledLater();
/*    */   private static UnaryOperator<Text> getSourceTextSupplier(String translationKey) {
/* 34 */     MutableText mutableText = Text.translatable(translationKey);
/* 35 */     return name -> Text.translatable("pack.nameAndSource", new Object[] { name, text }).formatted(Formatting.GRAY);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePackSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */