/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public abstract class PointOfInterestFix extends DataFix {
/*    */   public PointOfInterestFix(Schema outputSchema, String name) {
/* 19 */     super(outputSchema, false);
/* 20 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 25 */     Type<Pair<String, Dynamic<?>>> type = DSL.named(TypeReferences.POI_CHUNK.typeName(), DSL.remainderType());
/* 26 */     if (!Objects.equals(type, getInputSchema().getType(TypeReferences.POI_CHUNK))) {
/* 27 */       throw new IllegalStateException("Poi type is not what was expected.");
/*    */     }
/* 29 */     return fixTypeEverywhere(this.name, type, ops -> ());
/*    */   }
/*    */   private final String name;
/*    */   
/*    */   private <T> Dynamic<T> fixSections(Dynamic<T> dynamic) {
/* 34 */     return dynamic.update("Sections", sections -> sections.updateMapValues(()));
/*    */   }
/*    */   
/*    */   private Dynamic<?> fixRecords(Dynamic<?> dynamic) {
/* 38 */     return dynamic.update("Records", this::fixRecord);
/*    */   }
/*    */   
/*    */   private <T> Dynamic<T> fixRecord(Dynamic<T> dynamic) {
/* 42 */     return (Dynamic<T>)DataFixUtils.orElse(dynamic.asStreamOpt().result().map(dynamics -> dynamic.createList(update(dynamics))), dynamic);
/*    */   }
/*    */   
/*    */   protected abstract <T> Stream<Dynamic<T>> update(Stream<Dynamic<T>> paramStream);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\PointOfInterestFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */