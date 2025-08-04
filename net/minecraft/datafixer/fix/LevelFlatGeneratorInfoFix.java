/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import com.google.common.base.Splitter;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.StreamSupport;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import org.apache.commons.lang3.math.NumberUtils;
/*    */ 
/*    */ public class LevelFlatGeneratorInfoFix extends DataFix {
/*    */   private static final String GENERATOR_OPTIONS_KEY = "generatorOptions";
/*    */   @VisibleForTesting
/*    */   static final String SUPERFLAT_PRESET = "minecraft:bedrock,2*minecraft:dirt,minecraft:grass_block;1;village";
/*    */   private static final Splitter SPLIT_ON_SEMICOLON = Splitter.on(';').limit(5);
/*    */   private static final Splitter SPLIT_ON_COMMA = Splitter.on(',');
/*    */   private static final Splitter SPLIT_ON_LOWER_X = Splitter.on('x').limit(2);
/*    */   private static final Splitter SPLIT_ON_ASTERISK = Splitter.on('*').limit(2);
/*    */   private static final Splitter SPLIT_ON_COLON = Splitter.on(':').limit(3);
/*    */   
/*    */   public LevelFlatGeneratorInfoFix(Schema schema, boolean bl) {
/* 29 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 37 */     return fixTypeEverywhereTyped("LevelFlatGeneratorInfoFix", getInputSchema().getType(TypeReferences.LEVEL), levelTyped -> levelTyped.update(DSL.remainderFinder(), this::fixGeneratorOptions));
/*    */   }
/*    */ 
/*    */   
/*    */   private Dynamic<?> fixGeneratorOptions(Dynamic<?> levelDynamic) {
/* 42 */     if (levelDynamic.get("generatorName").asString("").equalsIgnoreCase("flat"))
/*    */     {
/*    */ 
/*    */       
/* 46 */       return levelDynamic.update("generatorOptions", generatorOptionsDynamic -> {
/*    */             Objects.requireNonNull(generatorOptionsDynamic); return (Dynamic)DataFixUtils.orElse(generatorOptionsDynamic.asString().map(this::fixFlatGeneratorOptions).map(generatorOptionsDynamic::createString).result(), generatorOptionsDynamic);
/*    */           }); } 
/* 49 */     return levelDynamic;
/*    */   } @VisibleForTesting
/*    */   String fixFlatGeneratorOptions(String generatorOptions) {
/*    */     int i;
/*    */     String string2;
/* 54 */     if (generatorOptions.isEmpty()) {
/* 55 */       return "minecraft:bedrock,2*minecraft:dirt,minecraft:grass_block;1;village";
/*    */     }
/* 57 */     Iterator<String> iterator = SPLIT_ON_SEMICOLON.split(generatorOptions).iterator();
/* 58 */     String string = iterator.next();
/*    */ 
/*    */     
/* 61 */     if (iterator.hasNext()) {
/* 62 */       i = NumberUtils.toInt(string, 0);
/* 63 */       string2 = iterator.next();
/*    */     } else {
/* 65 */       i = 0;
/* 66 */       string2 = string;
/*    */     } 
/*    */     
/* 69 */     if (i < 0 || i > 3)
/*    */     {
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
/* 99 */       return "minecraft:bedrock,2*minecraft:dirt,minecraft:grass_block;1;village"; }  StringBuilder stringBuilder = new StringBuilder(); Splitter splitter = (i < 3) ? SPLIT_ON_LOWER_X : SPLIT_ON_ASTERISK; stringBuilder.append(StreamSupport.stream(SPLIT_ON_COMMA.split(string2).spliterator(), false).map(string -> { int j; String string2; List<String> list = splitter.splitToList(string); if (list.size() == 2) { j = NumberUtils.toInt(list.get(0)); string2 = list.get(1); } else { j = 1; string2 = list.get(0); }  List<String> list2 = SPLIT_ON_COLON.splitToList(string2); int k = ((String)list2.get(0)).equals("minecraft") ? 1 : 0; String string3 = list2.get(k); int l = (i == 3) ? EntityBlockStateFix.getNumericalBlockId("minecraft:" + string3) : NumberUtils.toInt(string3, 0); int m = k + 1; int n = (list2.size() > m) ? NumberUtils.toInt(list2.get(m), 0) : 0; return ((j == 1) ? "" : ("" + j + "*")) + ((j == 1) ? "" : ("" + j + "*")); }).collect(Collectors.joining(","))); while (iterator.hasNext()) stringBuilder.append(';').append(iterator.next());  return stringBuilder.toString();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\LevelFlatGeneratorInfoFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */