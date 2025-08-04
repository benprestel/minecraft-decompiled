/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.google.common.collect.Streams;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class DropInvalidSignDatafixDataFix extends DataFix {
/*    */   private final String field_55637;
/*    */   
/*    */   public DropInvalidSignDatafixDataFix(Schema outputSchema, String name) {
/* 21 */     super(outputSchema, false);
/* 22 */     this.field_55637 = name;
/*    */   }
/*    */   
/*    */   private <T> Dynamic<T> dropInvalidDatafixData(Dynamic<T> dynamic) {
/* 26 */     dynamic = dynamic.update("front_text", DropInvalidSignDatafixDataFix::dropInvalidDatafixDataOnSide);
/* 27 */     dynamic = dynamic.update("back_text", DropInvalidSignDatafixDataFix::dropInvalidDatafixDataOnSide);
/*    */     
/* 29 */     for (String string : UpdateSignTextFormatFix.field_55629) {
/* 30 */       dynamic = dynamic.remove(string);
/*    */     }
/*    */     
/* 33 */     return dynamic;
/*    */   }
/*    */   
/*    */   private static <T> Dynamic<T> dropInvalidDatafixDataOnSide(Dynamic<T> textData) {
/* 37 */     Optional<Stream<Dynamic<T>>> optional = textData.get("filtered_messages").asStreamOpt().result();
/* 38 */     if (optional.isEmpty()) {
/* 39 */       return textData;
/*    */     }
/* 41 */     Dynamic<T> dynamic = TextFixes.empty(textData.getOps());
/* 42 */     List<Dynamic<T>> list = ((Stream<Dynamic<T>>)textData.get("messages").asStreamOpt().result().orElse(Stream.of((Dynamic<T>[])new Dynamic[0]))).toList();
/*    */ 
/*    */ 
/*    */     
/* 46 */     List<Dynamic<T>> list2 = Streams.mapWithIndex(optional.get(), (message, index) -> { Dynamic<T> dynamic2 = (index < list.size()) ? list.get((int)index) : dynamic; return message.equals(dynamic) ? dynamic2 : message; }).toList();
/* 47 */     return list2.equals(list) ? textData.remove("filtered_messages") : textData.set("filtered_messages", textData.createList(list2.stream()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 53 */     Type<?> type = getInputSchema().getType(TypeReferences.BLOCK_ENTITY);
/* 54 */     Type<?> type2 = getInputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, this.field_55637);
/* 55 */     OpticFinder<?> opticFinder = DSL.namedChoice(this.field_55637, type2);
/* 56 */     return fixTypeEverywhereTyped("DropInvalidSignDataFix for " + this.field_55637, type, typed -> typed.updateTyped(opticFinder, type, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\DropInvalidSignDatafixDataFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */