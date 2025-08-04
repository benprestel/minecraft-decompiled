/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.gson.JsonElement;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.JsonOps;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.LenientJsonParser;
/*    */ import net.minecraft.util.Util;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class UnflattenTextComponentFix
/*    */   extends DataFix {
/*    */   public UnflattenTextComponentFix(Schema outputSchema) {
/* 22 */     super(outputSchema, true);
/*    */   }
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 27 */     Type<Pair<String, String>> type = getInputSchema().getType(TypeReferences.TEXT_COMPONENT);
/* 28 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.TEXT_COMPONENT);
/* 29 */     return method_66142(type, type2);
/*    */   }
/*    */ 
/*    */   
/*    */   private <T> TypeRewriteRule method_66142(Type<Pair<String, String>> type, Type<T> type2) {
/* 34 */     return fixTypeEverywhere("UnflattenTextComponentFix", type, type2, dynamicOps -> ());
/*    */   }
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> method_66145(DynamicOps<T> dynamicOps, String string) {
/*    */     try {
/* 40 */       JsonElement jsonElement = LenientJsonParser.parse(string);
/* 41 */       if (!jsonElement.isJsonNull()) {
/* 42 */         return new Dynamic(dynamicOps, JsonOps.INSTANCE.convertTo(dynamicOps, jsonElement));
/*    */       }
/* 44 */     } catch (Exception exception) {
/* 45 */       LOGGER.error("Failed to unflatten text component json: {}", string, exception);
/*    */     } 
/*    */     
/* 48 */     return new Dynamic(dynamicOps, dynamicOps.createString(string));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\UnflattenTextComponentFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */