/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.OpticFinder;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.datafixer.FixUtil;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlockPosFormatFix
/*     */   extends DataFix
/*     */ {
/*     */   private static final List<String> PATROL_TARGET_ENTITY_IDS = List.of("minecraft:witch", "minecraft:ravager", "minecraft:pillager", "minecraft:illusioner", "minecraft:evoker", "minecraft:vindicator");
/*     */   
/*     */   public BlockPosFormatFix(Schema outputSchema) {
/*  25 */     super(outputSchema, true);
/*     */   }
/*     */   
/*     */   private Typed<?> fixOldBlockPosFormat(Typed<?> typed, Map<String, String> oldToNewKey) {
/*  29 */     return typed.update(DSL.remainderFinder(), dynamic -> {
/*     */           for (Map.Entry<String, String> entry : (Iterable<Map.Entry<String, String>>)map.entrySet()) {
/*     */             dynamic = dynamic.renameAndFixField(entry.getKey(), entry.getValue(), FixUtil::fixBlockPos);
/*     */           }
/*     */           return dynamic;
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private <T> Dynamic<T> fixMapItemFrames(Dynamic<T> dynamic) {
/*  39 */     return dynamic.update("frames", frames -> frames.createList(frames.asStream().map(())))
/*     */ 
/*     */ 
/*     */       
/*  43 */       .update("banners", banners -> banners.createList(banners.asStream().map(())));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TypeRewriteRule makeRule() {
/*  52 */     List<TypeRewriteRule> list = new ArrayList<>();
/*  53 */     addEntityFixes(list);
/*  54 */     addBlockEntityFixes(list);
/*  55 */     list.add(writeFixAndRead("BlockPos format for map frames", getInputSchema().getType(TypeReferences.SAVED_DATA_MAP_DATA), getOutputSchema().getType(TypeReferences.SAVED_DATA_MAP_DATA), dynamic -> dynamic.update("data", this::fixMapItemFrames)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  63 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/*  64 */     list.add(fixTypeEverywhereTyped("BlockPos format for compass target", type, ItemNbtFix.fixNbt(type, "minecraft:compass"::equals, typed -> typed.update(DSL.remainderFinder(), ()))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  73 */     return TypeRewriteRule.seq(list);
/*     */   }
/*     */   
/*     */   private void addEntityFixes(List<TypeRewriteRule> rules) {
/*  77 */     rules.add(createFixRule(TypeReferences.ENTITY, "minecraft:bee", Map.of("HivePos", "hive_pos", "FlowerPos", "flower_pos")));
/*  78 */     rules.add(createFixRule(TypeReferences.ENTITY, "minecraft:end_crystal", Map.of("BeamTarget", "beam_target")));
/*  79 */     rules.add(createFixRule(TypeReferences.ENTITY, "minecraft:wandering_trader", Map.of("WanderTarget", "wander_target")));
/*     */     
/*  81 */     for (String string : PATROL_TARGET_ENTITY_IDS) {
/*  82 */       rules.add(createFixRule(TypeReferences.ENTITY, string, Map.of("PatrolTarget", "patrol_target")));
/*     */     }
/*     */     
/*  85 */     rules.add(fixTypeEverywhereTyped("BlockPos format in Leash for mobs", getInputSchema().getType(TypeReferences.ENTITY), typed -> typed.update(DSL.remainderFinder(), ())));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void addBlockEntityFixes(List<TypeRewriteRule> rules) {
/*  95 */     rules.add(createFixRule(TypeReferences.BLOCK_ENTITY, "minecraft:beehive", Map.of("FlowerPos", "flower_pos")));
/*  96 */     rules.add(createFixRule(TypeReferences.BLOCK_ENTITY, "minecraft:end_gateway", Map.of("ExitPortal", "exit_portal")));
/*     */   }
/*     */   
/*     */   private TypeRewriteRule createFixRule(DSL.TypeReference typeReference, String id, Map<String, String> oldToNewKey) {
/* 100 */     String string = "BlockPos format in " + String.valueOf(oldToNewKey.keySet()) + " for " + id + " (" + typeReference.typeName() + ")";
/* 101 */     OpticFinder<?> opticFinder = DSL.namedChoice(id, getInputSchema().getChoiceType(typeReference, id));
/* 102 */     return fixTypeEverywhereTyped(string, getInputSchema().getType(typeReference), typed -> typed.updateTyped(opticFinder, ()));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockPosFormatFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */