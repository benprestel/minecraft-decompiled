/*     */ package net.minecraft.datafixer.fix;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.FieldFinder;
/*     */ import com.mojang.datafixers.OpticFinder;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.datafixers.types.templates.CompoundList;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.datafixers.util.Unit;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*     */ 
/*     */ public class MissingDimensionFix extends DataFix {
/*     */   public MissingDimensionFix(Schema schema, boolean bl) {
/*  23 */     super(schema, bl);
/*     */   }
/*     */   
/*     */   protected static <A> Type<Pair<A, Dynamic<?>>> extract1(String field, Type<A> type) {
/*  27 */     return DSL.and((Type)DSL.field(field, type), DSL.remainderType());
/*     */   }
/*     */   
/*     */   protected static <A> Type<Pair<Either<A, Unit>, Dynamic<?>>> extract1Opt(String field, Type<A> type) {
/*  31 */     return DSL.and(DSL.optional((Type)DSL.field(field, type)), DSL.remainderType());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected static <A1, A2> Type<Pair<Either<A1, Unit>, Pair<Either<A2, Unit>, Dynamic<?>>>> extract2Opt(String field1, Type<A1> type1, String field2, Type<A2> type2) {
/*  37 */     return DSL.and(DSL.optional((Type)DSL.field(field1, type1)), DSL.optional((Type)DSL.field(field2, type2)), DSL.remainderType());
/*     */   }
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/*  42 */     Schema schema = getInputSchema();
/*     */ 
/*     */ 
/*     */     
/*  46 */     Type<?> type = DSL.taggedChoiceType("type", DSL.string(), (Map)ImmutableMap.of("minecraft:debug", 
/*     */           
/*  48 */           DSL.remainderType(), "minecraft:flat", 
/*     */           
/*  50 */           flatGeneratorType(schema), "minecraft:noise", 
/*     */           
/*  52 */           extract2Opt("biome_source", 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  57 */             DSL.taggedChoiceType("type", DSL.string(), (Map)ImmutableMap.of("minecraft:fixed", 
/*     */                 
/*  59 */                 extract1("biome", schema.getType(TypeReferences.BIOME)), "minecraft:multi_noise", 
/*     */                 
/*  61 */                 DSL.list(extract1("biome", schema.getType(TypeReferences.BIOME))), "minecraft:checkerboard", 
/*     */                 
/*  63 */                 extract1("biomes", (Type<?>)DSL.list(schema.getType(TypeReferences.BIOME))), "minecraft:vanilla_layered", 
/*     */                 
/*  65 */                 DSL.remainderType(), "minecraft:the_end", 
/*     */                 
/*  67 */                 DSL.remainderType())), "settings", 
/*     */ 
/*     */ 
/*     */             
/*  71 */             DSL.or(DSL.string(), extract2Opt("default_block", schema.getType(TypeReferences.BLOCK_NAME), "default_fluid", schema.getType(TypeReferences.BLOCK_NAME))))));
/*     */ 
/*     */ 
/*     */     
/*  75 */     CompoundList.CompoundListType<String, ?> compoundListType = DSL.compoundList(IdentifierNormalizingSchema.getIdentifierType(), extract1("generator", type));
/*  76 */     Type<?> type2 = DSL.and((Type)compoundListType, DSL.remainderType());
/*  77 */     Type<?> type3 = schema.getType(TypeReferences.WORLD_GEN_SETTINGS);
/*  78 */     FieldFinder<?> fieldFinder = new FieldFinder("dimensions", type2);
/*  79 */     if (!type3.findFieldType("dimensions").equals(type2)) {
/*  80 */       throw new IllegalStateException();
/*     */     }
/*  82 */     OpticFinder<? extends List<? extends Pair<String, ?>>> opticFinder = compoundListType.finder();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  87 */     return fixTypeEverywhereTyped("MissingDimensionFix", type3, worldGenSettingsTyped -> worldGenSettingsTyped.updateTyped((OpticFinder)fieldFinder, ()));
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static Type<? extends Pair<? extends Either<? extends Pair<? extends Either<?, Unit>, ? extends Pair<? extends Either<? extends List<? extends Pair<? extends Either<?, Unit>, Dynamic<?>>>, Unit>, Dynamic<?>>>, Unit>, Dynamic<?>>> flatGeneratorType(Schema schema) {
/* 107 */     return (Type)extract1Opt("settings", extract2Opt("biome", schema.getType(TypeReferences.BIOME), "layers", (Type<?>)DSL.list(extract1Opt("block", schema.getType(TypeReferences.BLOCK_NAME)))));
/*     */   }
/*     */ 
/*     */   
/*     */   private <T> Dynamic<T> method_29912(Dynamic<T> worldGenSettingsDynamic) {
/* 112 */     long l = worldGenSettingsDynamic.get("seed").asLong(0L);
/*     */     
/* 114 */     return new Dynamic(worldGenSettingsDynamic.getOps(), StructureSeparationDataFix.createDimensionSettings(worldGenSettingsDynamic, l, StructureSeparationDataFix.createDefaultOverworldGeneratorSettings(worldGenSettingsDynamic, l), false));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\MissingDimensionFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */