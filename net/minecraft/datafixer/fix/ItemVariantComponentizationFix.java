/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.OpticFinder;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.datafixer.FixUtil;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*     */ import net.minecraft.util.Util;
/*     */ 
/*     */ public class ItemVariantComponentizationFix extends DataFix {
/*     */   public ItemVariantComponentizationFix(Schema outputSchema) {
/*  21 */     super(outputSchema, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public final TypeRewriteRule makeRule() {
/*  26 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/*     */     
/*  28 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*     */     
/*  30 */     OpticFinder<?> opticFinder2 = type.findField("components");
/*  31 */     return fixTypeEverywhereTyped("ItemStack bucket_entity_data variants to separate components", type, typed -> {
/*     */           String string = typed.getOptional(opticFinder).map(Pair::getSecond).orElse("");
/*     */           switch (string) {
/*     */             case "minecraft:salmon_bucket":
/*     */             
/*     */             case "minecraft:axolotl_bucket":
/*     */             
/*     */             case "minecraft:tropical_fish_bucket":
/*     */             
/*     */             case "minecraft:painting":
/*     */             
/*     */           } 
/*     */           return typed;
/*     */         }); } private static String getTropicalFishBaseColorName(int variant) {
/*  45 */     return FixUtil.getColorName(variant >> 16 & 0xFF);
/*     */   }
/*     */   
/*     */   private static String getTropicalFishPatternColorName(int variant) {
/*  49 */     return FixUtil.getColorName(variant >> 24 & 0xFF);
/*     */   }
/*     */   
/*     */   private static String getTropicalFishPatternName(int variant) {
/*  53 */     switch (variant & 0xFFFF) { default: case 256: case 512: case 768: case 1024: case 1280: case 1: case 257: case 513: case 769: case 1025: case 1281: break; }  return 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  64 */       "clayfish";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> Dynamic<T> fixTropicalFishBucket(Dynamic<T> dynamic, Dynamic<T> dynamic2) {
/*  70 */     Optional<Number> optional = dynamic2.get("BucketVariantTag").asNumber().result();
/*  71 */     if (optional.isEmpty()) {
/*  72 */       return dynamic;
/*     */     }
/*  74 */     int i = ((Number)optional.get()).intValue();
/*  75 */     String string = getTropicalFishPatternName(i);
/*  76 */     String string2 = getTropicalFishBaseColorName(i);
/*  77 */     String string3 = getTropicalFishPatternColorName(i);
/*  78 */     return dynamic.update("minecraft:bucket_entity_data", dynamic -> dynamic.remove("BucketVariantTag"))
/*  79 */       .set("minecraft:tropical_fish/pattern", dynamic.createString(string))
/*  80 */       .set("minecraft:tropical_fish/base_color", dynamic.createString(string2))
/*  81 */       .set("minecraft:tropical_fish/pattern_color", dynamic.createString(string3));
/*     */   }
/*     */ 
/*     */   
/*     */   private static <T> Dynamic<T> fixAxolotlBucket(Dynamic<T> dynamic, Dynamic<T> dynamic2) {
/*  86 */     Optional<Number> optional = dynamic2.get("Variant").asNumber().result();
/*  87 */     if (optional.isEmpty()) {
/*  88 */       return dynamic;
/*     */     }
/*  90 */     switch (((Number)optional.get()).intValue()) { default: 
/*     */       case 1: 
/*     */       case 2: 
/*     */       case 3: 
/*  94 */       case 4: break; }  String string = "blue";
/*     */ 
/*     */     
/*  97 */     return dynamic.update("minecraft:bucket_entity_data", dynamic -> dynamic.remove("Variant")).set("minecraft:axolotl/variant", dynamic.createString(string));
/*     */   }
/*     */ 
/*     */   
/*     */   private static <T> Dynamic<T> fixSalmonBucket(Dynamic<T> dynamic, Dynamic<T> dynamic2) {
/* 102 */     Optional<Dynamic<T>> optional = dynamic2.get("type").result();
/* 103 */     if (optional.isEmpty())
/* 104 */       return dynamic; 
/* 105 */     return dynamic.update("minecraft:bucket_entity_data", dynamic -> dynamic.remove("type")).set("minecraft:salmon/size", optional.get());
/*     */   }
/*     */   
/*     */   private static <T> Dynamic<T> fixPainting(Dynamic<T> dynamic) {
/* 109 */     Optional<Dynamic<T>> optional = dynamic.get("minecraft:entity_data").result();
/* 110 */     if (optional.isEmpty())
/* 111 */       return dynamic; 
/* 112 */     if (((Dynamic)optional.get()).get("id").asString().result().filter(string -> string.equals("minecraft:painting")).isEmpty()) {
/* 113 */       return dynamic;
/*     */     }
/* 115 */     Optional<Dynamic<T>> optional2 = ((Dynamic)optional.get()).get("variant").result();
/* 116 */     Dynamic<T> dynamic2 = ((Dynamic)optional.get()).remove("variant");
/* 117 */     if (dynamic2.remove("id").equals(dynamic2.emptyMap())) {
/* 118 */       dynamic = dynamic.remove("minecraft:entity_data");
/*     */     } else {
/* 120 */       dynamic = dynamic.set("minecraft:entity_data", dynamic2);
/*     */     } 
/*     */     
/* 123 */     if (optional2.isPresent()) {
/* 124 */       dynamic = dynamic.set("minecraft:painting/variant", optional2.get());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 138 */     return dynamic; } @FunctionalInterface private static interface class_10622 extends Function<Typed<?>, Typed<?>> { default Typed<?> apply(Typed<?> typed) { return typed.update(DSL.remainderFinder(), this::fixRemainder); } default <T> Dynamic<T> fixRemainder(Dynamic<T> dynamic) { return dynamic.get("minecraft:bucket_entity_data").result().map(dynamic2 -> fixRemainder(dynamic, dynamic2)).orElse(dynamic); }
/*     */ 
/*     */     
/*     */     <T> Dynamic<T> fixRemainder(Dynamic<T> param1Dynamic1, Dynamic<T> param1Dynamic2); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemVariantComponentizationFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */