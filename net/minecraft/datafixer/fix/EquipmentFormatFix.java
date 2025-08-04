/*     */ package net.minecraft.datafixer.fix;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.OpticFinder;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.datafixers.util.Unit;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ 
/*     */ public class EquipmentFormatFix extends DataFix {
/*     */   public EquipmentFormatFix(Schema outputSchema) {
/*  21 */     super(outputSchema, true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/*  26 */     Type<?> type = getInputSchema().getTypeRaw(TypeReferences.ITEM_STACK);
/*  27 */     Type<?> type2 = getOutputSchema().getTypeRaw(TypeReferences.ITEM_STACK);
/*  28 */     OpticFinder<?> opticFinder = type.findField("id");
/*  29 */     return method_66619(type, type2, opticFinder);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private <ItemStackOld, ItemStackNew> TypeRewriteRule method_66619(Type<ItemStackOld> type, Type<ItemStackNew> type2, OpticFinder<?> opticFinder) {
/*  35 */     Type<Pair<String, Pair<Either<List<ItemStackOld>, Unit>, Pair<Either<List<ItemStackOld>, Unit>, Pair<Either<ItemStackOld, Unit>, Either<ItemStackOld, Unit>>>>>> type3 = DSL.named(TypeReferences.ENTITY_EQUIPMENT.typeName(), DSL.and(
/*  36 */           DSL.optional((Type)DSL.field("ArmorItems", (Type)DSL.list(type))), 
/*  37 */           DSL.optional((Type)DSL.field("HandItems", (Type)DSL.list(type))), 
/*  38 */           DSL.optional((Type)DSL.field("body_armor_item", type)), 
/*  39 */           DSL.optional((Type)DSL.field("saddle", type))));
/*     */ 
/*     */     
/*  42 */     Type<Pair<String, Either<Pair<Either<ItemStackNew, Unit>, Pair<Either<ItemStackNew, Unit>, Pair<Either<ItemStackNew, Unit>, Pair<Either<ItemStackNew, Unit>, Pair<Either<ItemStackNew, Unit>, Pair<Either<ItemStackNew, Unit>, Pair<Either<ItemStackNew, Unit>, Pair<Either<ItemStackNew, Unit>, Dynamic<?>>>>>>>>>, Unit>>> type4 = DSL.named(TypeReferences.ENTITY_EQUIPMENT.typeName(), 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  47 */         DSL.optional((Type)DSL.field("equipment", DSL.and(
/*  48 */               DSL.optional((Type)DSL.field("mainhand", type2)), 
/*  49 */               DSL.optional((Type)DSL.field("offhand", type2)), 
/*  50 */               DSL.optional((Type)DSL.field("feet", type2)), 
/*  51 */               DSL.and(
/*  52 */                 DSL.optional((Type)DSL.field("legs", type2)), 
/*  53 */                 DSL.optional((Type)DSL.field("chest", type2)), 
/*  54 */                 DSL.optional((Type)DSL.field("head", type2)), 
/*  55 */                 DSL.and(DSL.optional((Type)DSL.field("body", type2)), DSL.optional((Type)DSL.field("saddle", type2)), DSL.remainderType()))))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  61 */     if (!type3.equals(getInputSchema().getType(TypeReferences.ENTITY_EQUIPMENT)))
/*  62 */       throw new IllegalStateException("Input entity_equipment type does not match expected"); 
/*  63 */     if (!type4.equals(getOutputSchema().getType(TypeReferences.ENTITY_EQUIPMENT))) {
/*  64 */       throw new IllegalStateException("Output entity_equipment type does not match expected");
/*     */     }
/*  66 */     return fixTypeEverywhere("EquipmentFormatFix", type3, type4, dynamicOps -> {
/*     */           Predicate<ItemStackOld> predicate = ();
/*     */           return ();
/*     */         });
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @SafeVarargs
/*     */   private static boolean method_66623(Either<?, Unit>... eithers) {
/* 107 */     for (Either<?, Unit> either : eithers) {
/* 108 */       if (either.right().isEmpty()) {
/* 109 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 113 */     return true;
/*     */   }
/*     */   
/*     */   private static <ItemStack> Either<ItemStack, Unit> method_66617(int i, List<ItemStack> list, Predicate<ItemStack> predicate) {
/* 117 */     if (i >= list.size()) {
/* 118 */       return Either.right(Unit.INSTANCE);
/*     */     }
/* 120 */     ItemStack object = list.get(i);
/* 121 */     return predicate.test(object) ? Either.right(Unit.INSTANCE) : Either.left(object);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EquipmentFormatFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */