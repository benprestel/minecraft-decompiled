/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class RemovePoiValidTagFix extends DataFix {
/*    */   public RemovePoiValidTagFix(Schema schema, boolean bl) {
/* 15 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 20 */     Type<Pair<String, Dynamic<?>>> type = DSL.named(TypeReferences.POI_CHUNK.typeName(), DSL.remainderType());
/* 21 */     if (!Objects.equals(type, getInputSchema().getType(TypeReferences.POI_CHUNK))) {
/* 22 */       throw new IllegalStateException("Poi type is not what was expected.");
/*    */     }
/* 24 */     return fixTypeEverywhere("POI rebuild", type, dynamicOps -> ());
/*    */   }
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> removeValidTag(Dynamic<T> dynamic) {
/* 29 */     return dynamic.update("Sections", dynamic -> dynamic.updateMapValues(()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RemovePoiValidTagFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */