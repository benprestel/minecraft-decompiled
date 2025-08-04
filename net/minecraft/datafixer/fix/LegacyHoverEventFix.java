/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.google.gson.JsonElement;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.datafixers.util.Unit;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.JavaOps;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.JsonHelper;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class LegacyHoverEventFix extends DataFix {
/*    */   public LegacyHoverEventFix(Schema outputSchema) {
/* 24 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 29 */     Type<? extends Pair<String, ?>> type = getInputSchema().getType(TypeReferences.TEXT_COMPONENT).findFieldType("hoverEvent");
/*    */ 
/*    */     
/* 32 */     return method_66084(getInputSchema().getTypeRaw(TypeReferences.TEXT_COMPONENT), type);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private <C, H extends Pair<String, ?>> TypeRewriteRule method_66084(Type<C> type, Type<H> type2) {
/* 38 */     Type<Pair<String, Either<Either<String, List<C>>, Pair<Either<List<C>, Unit>, Pair<Either<C, Unit>, Pair<Either<H, Unit>, Dynamic<?>>>>>>> type3 = DSL.named(TypeReferences.TEXT_COMPONENT.typeName(), DSL.or(
/* 39 */           DSL.or(DSL.string(), (Type)DSL.list(type)), 
/* 40 */           DSL.and(
/* 41 */             DSL.optional((Type)DSL.field("extra", (Type)DSL.list(type))), 
/* 42 */             DSL.optional((Type)DSL.field("separator", type)), 
/* 43 */             DSL.optional((Type)DSL.field("hoverEvent", type2)), 
/* 44 */             DSL.remainderType())));
/*    */ 
/*    */ 
/*    */     
/* 48 */     if (!type3.equals(getInputSchema().getType(TypeReferences.TEXT_COMPONENT)))
/*    */     {
/* 50 */       throw new IllegalStateException("Text component type did not match, expected " + String.valueOf(type3) + " but got " + String.valueOf(getInputSchema().getType(TypeReferences.TEXT_COMPONENT)));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 56 */     return fixTypeEverywhere("LegacyHoverEventFix", type3, dynamicOps -> ());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private <H> H method_66089(Type<H> type, String string, Dynamic<?> dynamic) {
/* 77 */     return "show_text".equals(string) ? method_66087(type, dynamic) : method_66092(type, dynamic);
/*    */   }
/*    */   
/*    */   private static <H> H method_66087(Type<H> type, Dynamic<?> dynamic) {
/* 81 */     Dynamic<?> dynamic2 = dynamic.renameField("value", "contents");
/* 82 */     return (H)Util.readTyped(type, dynamic2).getValue();
/*    */   }
/*    */   
/*    */   private static <H> H method_66092(Type<H> type, Dynamic<?> dynamic) {
/* 86 */     JsonElement jsonElement = (JsonElement)dynamic.convert((DynamicOps)JsonOps.INSTANCE).getValue();
/*    */     
/* 88 */     Dynamic<?> dynamic2 = new Dynamic((DynamicOps)JavaOps.INSTANCE, Map.of("action", "show_text", "contents", (String)Map.of("text", "Legacy hoverEvent: " + JsonHelper.toSortedString(jsonElement))));
/*    */     
/* 90 */     return (H)Util.readTyped(type, dynamic2).getValue();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\LegacyHoverEventFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */