/*     */ package net.minecraft.datafixer.schema;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.templates.Hook;
/*     */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public class Schema1451v6 extends IdentifierNormalizingSchema {
/*     */   public static final String SPECIAL_TYPE = "_special";
/*     */   
/*     */   protected static final Hook.HookFunction field_34014 = new Hook.HookFunction() {
/*     */       public <T> T apply(DynamicOps<T> ops, T value) {
/*  24 */         Dynamic<T> dynamic = new Dynamic(ops, value);
/*  25 */         return (T)((Dynamic)DataFixUtils.orElse(dynamic
/*  26 */             .get("CriteriaName").asString().result()
/*     */ 
/*     */             
/*  29 */             .map(criteriaName -> {
/*     */                 int i = criteriaName.indexOf(':');
/*     */                 if (i < 0) {
/*     */                   return Pair.of("_special", criteriaName);
/*     */                 }
/*     */                 try {
/*     */                   Identifier identifier = Identifier.splitOn(criteriaName.substring(0, i), '.');
/*     */                   Identifier identifier2 = Identifier.splitOn(criteriaName.substring(i + 1), '.');
/*     */                   return Pair.of(identifier.toString(), identifier2.toString());
/*  38 */                 } catch (Exception exception) {
/*     */                   
/*     */                   return Pair.of("_special", criteriaName);
/*     */                 }
/*     */               
/*  43 */               }).map(pair -> dynamic.set("CriteriaType", dynamic.createMap((Map)ImmutableMap.of(dynamic.createString("type"), dynamic.createString((String)pair.getFirst()), dynamic.createString("id"), dynamic.createString((String)pair.getSecond()))))), dynamic))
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
/*  58 */           .getValue();
/*     */       }
/*     */     };
/*     */   
/*     */   protected static final Hook.HookFunction field_34015 = new Hook.HookFunction()
/*     */     {
/*  64 */       public <T> T apply(DynamicOps<T> ops, T value) { Dynamic<T> dynamic = new Dynamic(ops, value);
/*  65 */         Optional<Dynamic<T>> optional = dynamic.get("CriteriaType").get().result().flatMap(dynamic2 -> {
/*     */               Optional<String> optional = dynamic2.get("type").asString().result();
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
/*     */               Optional<String> optional2 = dynamic2.get("id").asString().result();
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
/*     */               if (optional.isPresent() && optional2.isPresent()) {
/*     */                 String string = optional.get();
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
/*     */                 return string.equals("_special") ? Optional.of(dynamic.createString(optional2.get())) : Optional.of(dynamic2.createString(Schema1451v6.toDotSeparated(string) + ":" + Schema1451v6.toDotSeparated(string)));
/*     */               } 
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
/*     */               return Optional.empty();
/*     */             });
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
/* 144 */         return (T)((Dynamic)DataFixUtils.orElse(optional.map(criteriaName -> dynamic.set("CriteriaName", criteriaName).remove("CriteriaType")), dynamic)).getValue(); } }; public static String toDotSeparated(String id) { Identifier identifier = Identifier.tryParse(id); return (identifier != null) ? (identifier.getNamespace() + "." + identifier.getNamespace()) : id; }
/*     */ 
/*     */   
/*     */   public Schema1451v6(int i, Schema schema) {
/*     */     super(i, schema);
/*     */   }
/*     */   
/*     */   public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> entityTypes, Map<String, Supplier<TypeTemplate>> blockEntityTypes) {
/*     */     super.registerTypes(schema, entityTypes, blockEntityTypes);
/*     */     Supplier<TypeTemplate> supplier = () -> DSL.compoundList(TypeReferences.ITEM_NAME.in(schema), DSL.constType(DSL.intType()));
/*     */     schema.registerType(false, TypeReferences.STATS, () -> DSL.optionalFields("stats", DSL.optionalFields(new Pair[] { Pair.of("minecraft:mined", DSL.compoundList(TypeReferences.BLOCK_NAME.in(schema), DSL.constType(DSL.intType()))), Pair.of("minecraft:crafted", supplier.get()), Pair.of("minecraft:used", supplier.get()), Pair.of("minecraft:broken", supplier.get()), Pair.of("minecraft:picked_up", supplier.get()), Pair.of("minecraft:dropped", supplier.get()), Pair.of("minecraft:killed", DSL.compoundList(TypeReferences.ENTITY_NAME.in(schema), DSL.constType(DSL.intType()))), Pair.of("minecraft:killed_by", DSL.compoundList(TypeReferences.ENTITY_NAME.in(schema), DSL.constType(DSL.intType()))), Pair.of("minecraft:custom", DSL.compoundList(DSL.constType(getIdentifierType()), DSL.constType(DSL.intType()))) })));
/*     */     Map<String, Supplier<TypeTemplate>> map = method_37389(schema);
/*     */     schema.registerType(false, TypeReferences.OBJECTIVE, () -> DSL.hook(DSL.optionalFields("CriteriaType", (TypeTemplate)DSL.taggedChoiceLazy("type", DSL.string(), map), "DisplayName", TypeReferences.TEXT_COMPONENT.in(schema)), field_34014, field_34015));
/*     */   }
/*     */   
/*     */   protected static Map<String, Supplier<TypeTemplate>> method_37389(Schema schema) {
/*     */     Supplier<TypeTemplate> supplier = () -> DSL.optionalFields("id", TypeReferences.ITEM_NAME.in(schema));
/*     */     Supplier<TypeTemplate> supplier2 = () -> DSL.optionalFields("id", TypeReferences.BLOCK_NAME.in(schema));
/*     */     Supplier<TypeTemplate> supplier3 = () -> DSL.optionalFields("id", TypeReferences.ENTITY_NAME.in(schema));
/*     */     Map<String, Supplier<TypeTemplate>> map = Maps.newHashMap();
/*     */     map.put("minecraft:mined", supplier2);
/*     */     map.put("minecraft:crafted", supplier);
/*     */     map.put("minecraft:used", supplier);
/*     */     map.put("minecraft:broken", supplier);
/*     */     map.put("minecraft:picked_up", supplier);
/*     */     map.put("minecraft:dropped", supplier);
/*     */     map.put("minecraft:killed", supplier3);
/*     */     map.put("minecraft:killed_by", supplier3);
/*     */     map.put("minecraft:custom", () -> DSL.optionalFields("id", DSL.constType(getIdentifierType())));
/*     */     map.put("_special", () -> DSL.optionalFields("id", DSL.constType(DSL.string())));
/*     */     return map;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema1451v6.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */