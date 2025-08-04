/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.Streams;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class UpdateSignTextFormatFix
/*    */   extends ChoiceWriteReadFix
/*    */ {
/*    */   public static final List<String> field_55629 = List.of("Text1", "Text2", "Text3", "Text4", "FilteredText1", "FilteredText2", "FilteredText3", "FilteredText4", "Color", "GlowingText");
/*    */   public static final String FILTERED_CORRECT = "_filtered_correct";
/*    */   private static final String DEFAULT_COLOR = "black";
/*    */   
/*    */   public UpdateSignTextFormatFix(Schema outputSchema, String name, String blockEntityId) {
/* 19 */     super(outputSchema, true, name, TypeReferences.BLOCK_ENTITY, blockEntityId);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected <T> Dynamic<T> transform(Dynamic<T> data) {
/* 27 */     data = data.set("front_text", updateFront(data)).set("back_text", updateBack(data)).set("is_waxed", data.createBoolean(false)).set("_filtered_correct", data.createBoolean(true));
/*    */     
/* 29 */     for (String string : field_55629) {
/* 30 */       data = data.remove(string);
/*    */     }
/*    */     
/* 33 */     return data;
/*    */   }
/*    */   
/*    */   private static <T> Dynamic<T> updateFront(Dynamic<T> signData) {
/* 37 */     Dynamic<T> dynamic = TextFixes.empty(signData.getOps());
/* 38 */     List<Dynamic<T>> list = streamKeys(signData, "Text").map(text -> (Dynamic)text.orElse(dynamic)).toList();
/*    */ 
/*    */ 
/*    */     
/* 42 */     Dynamic<T> dynamic2 = signData.emptyMap().set("messages", signData.createList(list.stream())).set("color", signData.get("Color").result().orElse(signData.createString("black"))).set("has_glowing_text", signData.get("GlowingText").result().orElse(signData.createBoolean(false)));
/* 43 */     List<Optional<Dynamic<T>>> list2 = streamKeys(signData, "FilteredText").toList();
/* 44 */     if (list2.stream().anyMatch(Optional::isPresent)) {
/* 45 */       dynamic2 = dynamic2.set("filtered_messages", signData.createList(Streams.mapWithIndex(list2.stream(), (message, index) -> {
/*    */                 Dynamic<T> dynamic = list.get((int)index);
/*    */                 
/*    */                 return message.orElse(dynamic);
/*    */               })));
/*    */     }
/* 51 */     return dynamic2;
/*    */   }
/*    */   
/*    */   private static <T> Stream<Optional<Dynamic<T>>> streamKeys(Dynamic<T> signData, String prefix) {
/* 55 */     return Stream.of((Optional<Dynamic<T>>[])new Optional[] { signData
/* 56 */           .get(prefix + "1").result(), signData.get(prefix + "2").result(), signData.get(prefix + "3").result(), signData.get(prefix + "4").result() });
/*    */   }
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> updateBack(Dynamic<T> signData) {
/* 61 */     return signData.emptyMap()
/* 62 */       .set("messages", emptySignData(signData))
/* 63 */       .set("color", signData.createString("black"))
/* 64 */       .set("has_glowing_text", signData.createBoolean(false));
/*    */   }
/*    */   
/*    */   private static <T> Dynamic<T> emptySignData(Dynamic<T> signData) {
/* 68 */     Dynamic<T> dynamic = TextFixes.empty(signData.getOps());
/* 69 */     return signData.createList(Stream.of(new Dynamic[] { dynamic, dynamic, dynamic, dynamic }));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\UpdateSignTextFormatFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */