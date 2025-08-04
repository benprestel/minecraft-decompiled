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
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*     */ import net.minecraft.util.Util;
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
/*     */ 
/*     */ public class StatusEffectFix
/*     */   extends DataFix
/*     */ {
/*     */   private static final Int2ObjectMap<String> OLD_TO_NEW_IDS;
/*     */   private static final Set<String> POTION_ITEM_IDS = Set.of("minecraft:potion", "minecraft:splash_potion", "minecraft:lingering_potion", "minecraft:tipped_arrow");
/*     */   
/*     */   public StatusEffectFix(Schema outputSchema) {
/*  64 */     super(outputSchema, false);
/*     */   }
/*     */   
/*     */   private static <T> Optional<Dynamic<T>> updateId(Dynamic<T> dynamic, String idKey) {
/*  68 */     Objects.requireNonNull(dynamic); return dynamic.get(idKey).asNumber().result().map(oldId -> (String)OLD_TO_NEW_IDS.get(oldId.intValue())).map(dynamic::createString);
/*     */   }
/*     */   
/*     */   private static <T> Dynamic<T> renameKeyAndUpdateId(Dynamic<T> dynamic, String oldKey, Dynamic<T> dynamic2, String newKey) {
/*  72 */     Optional<Dynamic<T>> optional = updateId(dynamic, oldKey);
/*  73 */     return dynamic2.replaceField(oldKey, newKey, optional);
/*     */   }
/*     */   
/*     */   private static <T> Dynamic<T> renameKeyAndUpdateId(Dynamic<T> dynamic, String oldKey, String newKey) {
/*  77 */     return renameKeyAndUpdateId(dynamic, oldKey, dynamic, newKey);
/*     */   }
/*     */   
/*     */   private static <T> Dynamic<T> fixEffect(Dynamic<T> effectDynamic) {
/*  81 */     effectDynamic = renameKeyAndUpdateId(effectDynamic, "Id", "id");
/*  82 */     effectDynamic = effectDynamic.renameField("Ambient", "ambient");
/*  83 */     effectDynamic = effectDynamic.renameField("Amplifier", "amplifier");
/*  84 */     effectDynamic = effectDynamic.renameField("Duration", "duration");
/*  85 */     effectDynamic = effectDynamic.renameField("ShowParticles", "show_particles");
/*  86 */     effectDynamic = effectDynamic.renameField("ShowIcon", "show_icon");
/*  87 */     Optional<Dynamic<T>> optional = effectDynamic.get("HiddenEffect").result().map(StatusEffectFix::fixEffect);
/*  88 */     return effectDynamic.replaceField("HiddenEffect", "hidden_effect", optional);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> Dynamic<T> fixEffectList(Dynamic<T> dynamic, String oldEffectListKey, String newEffectListKey) {
/*  95 */     Optional<Dynamic<T>> optional = dynamic.get(oldEffectListKey).asStreamOpt().result().map(oldEffects -> dynamic.createList(oldEffects.map(StatusEffectFix::fixEffect)));
/*  96 */     return dynamic.replaceField(oldEffectListKey, newEffectListKey, optional);
/*     */   }
/*     */   
/*     */   private static <T> Dynamic<T> fixSuspiciousStewEffect(Dynamic<T> effectDynamicIn, Dynamic<T> effectDynamicOut) {
/* 100 */     effectDynamicOut = renameKeyAndUpdateId(effectDynamicIn, "EffectId", effectDynamicOut, "id");
/* 101 */     Optional<Dynamic<T>> optional = effectDynamicIn.get("EffectDuration").result();
/* 102 */     return effectDynamicOut.replaceField("EffectDuration", "duration", optional);
/*     */   }
/*     */   
/*     */   private static <T> Dynamic<T> fixSuspiciousStewEffect(Dynamic<T> effectDynamic) {
/* 106 */     return fixSuspiciousStewEffect(effectDynamic, effectDynamic);
/*     */   }
/*     */   
/*     */   private Typed<?> fixEntityEffects(Typed<?> entityTyped, DSL.TypeReference entityTypeReference, String entityId, Function<Dynamic<?>, Dynamic<?>> effectsFixer) {
/* 110 */     Type<?> type = getInputSchema().getChoiceType(entityTypeReference, entityId);
/* 111 */     Type<?> type2 = getOutputSchema().getChoiceType(entityTypeReference, entityId);
/* 112 */     return entityTyped.updateTyped(DSL.namedChoice(entityId, type), type2, matchingEntityTyped -> matchingEntityTyped.update(DSL.remainderFinder(), function));
/*     */   }
/*     */   
/*     */   private TypeRewriteRule makeBlockEntitiesRule() {
/* 116 */     Type<?> type = getInputSchema().getType(TypeReferences.BLOCK_ENTITY);
/* 117 */     return fixTypeEverywhereTyped("BlockEntityMobEffectIdFix", type, typed -> fixEntityEffects(typed, TypeReferences.BLOCK_ENTITY, "minecraft:beacon", ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> Dynamic<T> fixStewEffectsKey(Dynamic<T> dynamic) {
/* 126 */     Dynamic<T> dynamic2 = dynamic.emptyMap();
/* 127 */     Dynamic<T> dynamic3 = fixSuspiciousStewEffect(dynamic, dynamic2);
/* 128 */     if (!dynamic3.equals(dynamic2)) {
/* 129 */       dynamic = dynamic.set("stew_effects", dynamic.createList(Stream.of(dynamic3)));
/*     */     }
/*     */     
/* 132 */     return dynamic.remove("EffectId").remove("EffectDuration");
/*     */   }
/*     */   
/*     */   private static <T> Dynamic<T> fixCustomPotionEffectsKey(Dynamic<T> dynamic) {
/* 136 */     return fixEffectList(dynamic, "CustomPotionEffects", "custom_potion_effects");
/*     */   }
/*     */   
/*     */   private static <T> Dynamic<T> fixEffectsKey(Dynamic<T> dynamic) {
/* 140 */     return fixEffectList(dynamic, "Effects", "effects");
/*     */   }
/*     */   
/*     */   private static Dynamic<?> fixActiveEffectsKey(Dynamic<?> dynamic) {
/* 144 */     return fixEffectList(dynamic, "ActiveEffects", "active_effects");
/*     */   }
/*     */   
/*     */   private TypeRewriteRule makeEntitiesRule() {
/* 148 */     Type<?> type = getInputSchema().getType(TypeReferences.ENTITY);
/* 149 */     return fixTypeEverywhereTyped("EntityMobEffectIdFix", type, entityTyped -> {
/*     */           entityTyped = fixEntityEffects(entityTyped, TypeReferences.ENTITY, "minecraft:mooshroom", StatusEffectFix::fixStewEffectsKey);
/*     */           entityTyped = fixEntityEffects(entityTyped, TypeReferences.ENTITY, "minecraft:arrow", StatusEffectFix::fixCustomPotionEffectsKey);
/*     */           entityTyped = fixEntityEffects(entityTyped, TypeReferences.ENTITY, "minecraft:area_effect_cloud", StatusEffectFix::fixEffectsKey);
/*     */           return entityTyped.update(DSL.remainderFinder(), StatusEffectFix::fixActiveEffectsKey);
/*     */         });
/*     */   }
/*     */   
/*     */   private TypeRewriteRule makePlayersRule() {
/* 158 */     Type<?> type = getInputSchema().getType(TypeReferences.PLAYER);
/* 159 */     return fixTypeEverywhereTyped("PlayerMobEffectIdFix", type, typed -> typed.update(DSL.remainderFinder(), StatusEffectFix::fixActiveEffectsKey));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> Dynamic<T> fixSuspiciousStewEffects(Dynamic<T> tagTyped) {
/* 166 */     Optional<Dynamic<T>> optional = tagTyped.get("Effects").asStreamOpt().result().map(effects -> dynamic.createList(effects.map(StatusEffectFix::fixSuspiciousStewEffect)));
/* 167 */     return tagTyped.replaceField("Effects", "effects", optional);
/*     */   }
/*     */ 
/*     */   
/*     */   private TypeRewriteRule makeItemStacksRule() {
/* 172 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*     */     
/* 174 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/* 175 */     OpticFinder<?> opticFinder2 = type.findField("tag");
/* 176 */     return fixTypeEverywhereTyped("ItemStackMobEffectIdFix", type, itemStackTyped -> {
/*     */           Optional<Pair<String, String>> optional = itemStackTyped.getOptional(opticFinder);
/*     */           if (optional.isPresent()) {
/*     */             String string = (String)((Pair)optional.get()).getSecond();
/*     */             if (string.equals("minecraft:suspicious_stew")) {
/*     */               return itemStackTyped.updateTyped(opticFinder2, ());
/*     */             }
/*     */             if (POTION_ITEM_IDS.contains(string)) {
/*     */               return itemStackTyped.updateTyped(opticFinder2, ());
/*     */             }
/*     */           } 
/*     */           return itemStackTyped;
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
/*     */   protected TypeRewriteRule makeRule() {
/* 202 */     return TypeRewriteRule.seq(makeBlockEntitiesRule(), new TypeRewriteRule[] { makeEntitiesRule(), makePlayersRule(), makeItemStacksRule() });
/*     */   }
/*     */   
/*     */   static {
/*     */     OLD_TO_NEW_IDS = (Int2ObjectMap<String>)Util.make(new Int2ObjectOpenHashMap(), idMap -> {
/*     */           idMap.put(1, "minecraft:speed");
/*     */           idMap.put(2, "minecraft:slowness");
/*     */           idMap.put(3, "minecraft:haste");
/*     */           idMap.put(4, "minecraft:mining_fatigue");
/*     */           idMap.put(5, "minecraft:strength");
/*     */           idMap.put(6, "minecraft:instant_health");
/*     */           idMap.put(7, "minecraft:instant_damage");
/*     */           idMap.put(8, "minecraft:jump_boost");
/*     */           idMap.put(9, "minecraft:nausea");
/*     */           idMap.put(10, "minecraft:regeneration");
/*     */           idMap.put(11, "minecraft:resistance");
/*     */           idMap.put(12, "minecraft:fire_resistance");
/*     */           idMap.put(13, "minecraft:water_breathing");
/*     */           idMap.put(14, "minecraft:invisibility");
/*     */           idMap.put(15, "minecraft:blindness");
/*     */           idMap.put(16, "minecraft:night_vision");
/*     */           idMap.put(17, "minecraft:hunger");
/*     */           idMap.put(18, "minecraft:weakness");
/*     */           idMap.put(19, "minecraft:poison");
/*     */           idMap.put(20, "minecraft:wither");
/*     */           idMap.put(21, "minecraft:health_boost");
/*     */           idMap.put(22, "minecraft:absorption");
/*     */           idMap.put(23, "minecraft:saturation");
/*     */           idMap.put(24, "minecraft:glowing");
/*     */           idMap.put(25, "minecraft:levitation");
/*     */           idMap.put(26, "minecraft:luck");
/*     */           idMap.put(27, "minecraft:unluck");
/*     */           idMap.put(28, "minecraft:slow_falling");
/*     */           idMap.put(29, "minecraft:conduit_power");
/*     */           idMap.put(30, "minecraft:dolphins_grace");
/*     */           idMap.put(31, "minecraft:bad_omen");
/*     */           idMap.put(32, "minecraft:hero_of_the_village");
/*     */           idMap.put(33, "minecraft:darkness");
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\StatusEffectFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */