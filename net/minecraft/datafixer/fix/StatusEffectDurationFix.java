/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class StatusEffectDurationFix
/*    */   extends DataFix
/*    */ {
/*    */   private static final Set<String> POTION_ITEM_IDS = Set.of("minecraft:potion", "minecraft:splash_potion", "minecraft:lingering_potion", "minecraft:tipped_arrow");
/*    */   
/*    */   public StatusEffectDurationFix(Schema outputSchema) {
/* 23 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 28 */     Schema schema = getInputSchema();
/* 29 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/*    */     
/* 31 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 33 */     OpticFinder<?> opticFinder2 = type.findField("tag");
/* 34 */     return TypeRewriteRule.seq(
/*    */         
/* 36 */         fixTypeEverywhereTyped("EffectDurationEntity", schema.getType(TypeReferences.ENTITY), entityTyped -> entityTyped.update(DSL.remainderFinder(), this::fixEntityStatusEffects)), new TypeRewriteRule[] {
/*    */ 
/*    */           
/* 39 */           fixTypeEverywhereTyped("EffectDurationPlayer", schema.getType(TypeReferences.PLAYER), playerTyped -> playerTyped.update(DSL.remainderFinder(), this::fixEntityStatusEffects)), 
/*    */           
/* 41 */           fixTypeEverywhereTyped("EffectDurationItem", type, itemStackTyped -> {
/*    */               if (itemStackTyped.getOptional(opticFinder).filter(()).isPresent()) {
/*    */                 Optional<? extends Typed<?>> optional = itemStackTyped.getOptionalTyped(opticFinder2);
/*    */                 if (optional.isPresent()) {
/*    */                   Dynamic<?> dynamic = (Dynamic)((Typed)optional.get()).get(DSL.remainderFinder());
/*    */                   Typed<?> typed = ((Typed)optional.get()).set(DSL.remainderFinder(), dynamic.update("CustomPotionEffects", this::fixPotionEffects));
/*    */                   return itemStackTyped.set(opticFinder2, typed);
/*    */                 } 
/*    */               } 
/*    */               return itemStackTyped;
/*    */             })
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   private Dynamic<?> fixPotionEffect(Dynamic<?> effectDynamic) {
/* 57 */     return effectDynamic.update("FactorCalculationData", factorCalculationDataDynamic -> {
/*    */           int i = factorCalculationDataDynamic.get("effect_changed_timestamp").asInt(-1);
/*    */           factorCalculationDataDynamic = factorCalculationDataDynamic.remove("effect_changed_timestamp");
/*    */           int j = dynamic.get("Duration").asInt(-1);
/*    */           int k = i - j;
/*    */           return factorCalculationDataDynamic.set("ticks_active", factorCalculationDataDynamic.createInt(k));
/*    */         });
/*    */   }
/*    */   
/*    */   private Dynamic<?> fixPotionEffects(Dynamic<?> effectsDynamic) {
/* 67 */     return effectsDynamic.createList(effectsDynamic.asStream().map(this::fixPotionEffect));
/*    */   }
/*    */   
/*    */   private Dynamic<?> fixEntityStatusEffects(Dynamic<?> entityDynamic) {
/* 71 */     entityDynamic = entityDynamic.update("Effects", this::fixPotionEffects);
/* 72 */     entityDynamic = entityDynamic.update("ActiveEffects", this::fixPotionEffects);
/* 73 */     return entityDynamic.update("CustomPotionEffects", this::fixPotionEffects);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\StatusEffectDurationFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */