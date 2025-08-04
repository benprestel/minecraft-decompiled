/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.google.common.collect.Maps;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class PointOfInterestReorganizationFix extends DataFix {
/*    */   public PointOfInterestReorganizationFix(Schema schema, boolean bl) {
/* 19 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 24 */     Type<Pair<String, Dynamic<?>>> type = DSL.named(TypeReferences.POI_CHUNK.typeName(), DSL.remainderType());
/* 25 */     if (!Objects.equals(type, getInputSchema().getType(TypeReferences.POI_CHUNK))) {
/* 26 */       throw new IllegalStateException("Poi type is not what was expected.");
/*    */     }
/* 28 */     return fixTypeEverywhere("POI reorganization", type, dynamicOps -> ());
/*    */   }
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> reorganize(Dynamic<T> dynamic) {
/* 33 */     Map<Dynamic<T>, Dynamic<T>> map = Maps.newHashMap();
/*    */     
/* 35 */     for (int i = 0; i < 16; i++) {
/* 36 */       String string = String.valueOf(i);
/* 37 */       Optional<Dynamic<T>> optional = dynamic.get(string).result();
/* 38 */       if (optional.isPresent()) {
/* 39 */         Dynamic<T> dynamic2 = optional.get();
/* 40 */         Dynamic<T> dynamic3 = dynamic.createMap((Map)ImmutableMap.of(dynamic.createString("Records"), dynamic2));
/* 41 */         map.put(dynamic.createString(Integer.toString(i)), dynamic3);
/* 42 */         dynamic = dynamic.remove(string);
/*    */       } 
/*    */     } 
/*    */     
/* 46 */     return dynamic.set("Sections", dynamic.createMap(map));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\PointOfInterestReorganizationFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */