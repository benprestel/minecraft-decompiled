/*     */ package net.minecraft.datafixer.fix;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.datafixers.util.Unit;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ 
/*     */ public class EntityEquipmentToArmorAndHandFix extends DataFix {
/*     */   public EntityEquipmentToArmorAndHandFix(Schema schema) {
/*  22 */     super(schema, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public TypeRewriteRule makeRule() {
/*  27 */     return fixEquipment(getInputSchema().getTypeRaw(TypeReferences.ITEM_STACK), getOutputSchema().getTypeRaw(TypeReferences.ITEM_STACK));
/*     */   }
/*     */ 
/*     */   
/*     */   private <ItemStackOld, ItemStackNew> TypeRewriteRule fixEquipment(Type<ItemStackOld> type, Type<ItemStackNew> type2) {
/*  32 */     Type<Pair<String, Either<List<ItemStackOld>, Unit>>> type3 = DSL.named(TypeReferences.ENTITY_EQUIPMENT.typeName(), DSL.optional((Type)DSL.field("Equipment", (Type)DSL.list(type))));
/*     */ 
/*     */ 
/*     */     
/*  36 */     Type<Pair<String, Pair<Either<List<ItemStackNew>, Unit>, Pair<Either<List<ItemStackNew>, Unit>, Pair<Either<ItemStackNew, Unit>, Either<ItemStackNew, Unit>>>>>> type4 = DSL.named(TypeReferences.ENTITY_EQUIPMENT.typeName(), DSL.and(
/*  37 */           DSL.optional((Type)DSL.field("ArmorItems", (Type)DSL.list(type2))), 
/*  38 */           DSL.optional((Type)DSL.field("HandItems", (Type)DSL.list(type2))), 
/*  39 */           DSL.optional((Type)DSL.field("body_armor_item", type2)), 
/*  40 */           DSL.optional((Type)DSL.field("saddle", type2))));
/*     */ 
/*     */     
/*  43 */     if (!type3.equals(getInputSchema().getType(TypeReferences.ENTITY_EQUIPMENT)))
/*  44 */       throw new IllegalStateException("Input entity_equipment type does not match expected"); 
/*  45 */     if (!type4.equals(getOutputSchema().getType(TypeReferences.ENTITY_EQUIPMENT))) {
/*  46 */       throw new IllegalStateException("Output entity_equipment type does not match expected");
/*     */     }
/*  48 */     return TypeRewriteRule.seq(
/*     */ 
/*     */         
/*  51 */         fixTypeEverywhereTyped("EntityEquipmentToArmorAndHandFix - drop chances", getInputSchema().getType(TypeReferences.ENTITY), typed -> typed.update(DSL.remainderFinder(), EntityEquipmentToArmorAndHandFix::method_66596)), 
/*     */ 
/*     */         
/*  54 */         fixTypeEverywhere("EntityEquipmentToArmorAndHandFix - equipment", type3, type4, dynamicOps -> {
/*     */             ItemStackNew object = (ItemStackNew)((Pair)type.read((new Dynamic(dynamicOps)).emptyMap()).result().orElseThrow(())).getFirst();
/*     */             Either<ItemStackNew, Unit> either = Either.right(DSL.unit());
/*     */             return ();
/*     */           }));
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
/*     */   private static Dynamic<?> method_66596(Dynamic<?> dynamic) {
/*  91 */     Optional<? extends Stream<? extends Dynamic<?>>> optional = dynamic.get("DropChances").asStreamOpt().result();
/*  92 */     dynamic = dynamic.remove("DropChances");
/*  93 */     if (optional.isPresent()) {
/*  94 */       Iterator<Float> iterator = Stream.<Float>concat(((Stream)optional.get()).map(dynamic -> Float.valueOf(dynamic.asFloat(0.0F))), Stream.generate(() -> Float.valueOf(0.0F))).iterator();
/*  95 */       float f = ((Float)iterator.next()).floatValue();
/*  96 */       if (dynamic.get("HandDropChances").result().isEmpty()) {
/*  97 */         Objects.requireNonNull(dynamic); dynamic = dynamic.set("HandDropChances", dynamic.createList(Stream.<Float>of(new Float[] { Float.valueOf(f), Float.valueOf(0.0F) }).map(dynamic::createFloat)));
/*     */       } 
/*     */       
/* 100 */       if (dynamic.get("ArmorDropChances").result().isEmpty()) {
/*     */ 
/*     */         
/* 103 */         Objects.requireNonNull(dynamic); dynamic = dynamic.set("ArmorDropChances", dynamic.createList(Stream.<Float>of(new Float[] { iterator.next(), iterator.next(), iterator.next(), iterator.next() }).map(dynamic::createFloat)));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 108 */     return dynamic;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityEquipmentToArmorAndHandFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */