/*     */ package net.minecraft.datafixer.fix;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.OpticFinder;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.datafixer.FixUtil;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ 
/*     */ public class InlineBlockPosFormatFix extends DataFix {
/*     */   public InlineBlockPosFormatFix(Schema outputSchema) {
/*  18 */     super(outputSchema, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public TypeRewriteRule makeRule() {
/*  23 */     OpticFinder<?> opticFinder = getEntityFinder("minecraft:vex");
/*  24 */     OpticFinder<?> opticFinder2 = getEntityFinder("minecraft:phantom");
/*  25 */     OpticFinder<?> opticFinder3 = getEntityFinder("minecraft:turtle");
/*  26 */     List<OpticFinder<?>> list = List.of(
/*  27 */         getEntityFinder("minecraft:item_frame"), 
/*  28 */         getEntityFinder("minecraft:glow_item_frame"), 
/*  29 */         getEntityFinder("minecraft:painting"), 
/*  30 */         getEntityFinder("minecraft:leash_knot"));
/*     */     
/*  32 */     return TypeRewriteRule.seq(
/*     */ 
/*     */         
/*  35 */         fixTypeEverywhereTyped("InlineBlockPosFormatFix - player", getInputSchema().getType(TypeReferences.PLAYER), playerTyped -> playerTyped.update(DSL.remainderFinder(), this::fixPlayerFields)), 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  40 */         fixTypeEverywhereTyped("InlineBlockPosFormatFix - entity", getInputSchema().getType(TypeReferences.ENTITY), entityTyped -> {
/*     */             entityTyped = entityTyped.update(DSL.remainderFinder(), this::fixSleeping).updateTyped(opticFinder, ()).updateTyped(opticFinder2, ()).updateTyped(opticFinder3, ());
/*     */             for (OpticFinder<?> opticFinder4 : (Iterable<OpticFinder<?>>)list) {
/*     */               entityTyped = entityTyped.updateTyped(opticFinder4, ());
/*     */             }
/*     */             return entityTyped;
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
/*     */   private OpticFinder<?> getEntityFinder(String entityId) {
/*  58 */     return DSL.namedChoice(entityId, getInputSchema().getChoiceType(TypeReferences.ENTITY, entityId));
/*     */   }
/*     */   
/*     */   private Dynamic<?> fixPlayerFields(Dynamic<?> dynamic) {
/*  62 */     dynamic = fixSleeping(dynamic);
/*  63 */     Optional<Number> optional = dynamic.get("SpawnX").asNumber().result();
/*  64 */     Optional<Number> optional2 = dynamic.get("SpawnY").asNumber().result();
/*  65 */     Optional<Number> optional3 = dynamic.get("SpawnZ").asNumber().result();
/*  66 */     if (optional.isPresent() && optional2.isPresent() && optional3.isPresent()) {
/*     */       
/*  68 */       Dynamic<?> dynamic2 = dynamic.createMap(Map.of(dynamic
/*  69 */             .createString("pos"), FixUtil.createBlockPos(dynamic, ((Number)optional.get()).intValue(), ((Number)optional2.get()).intValue(), ((Number)optional3.get()).intValue())));
/*     */ 
/*     */ 
/*     */       
/*  73 */       dynamic2 = Dynamic.copyField(dynamic, "SpawnAngle", dynamic2, "angle");
/*  74 */       dynamic2 = Dynamic.copyField(dynamic, "SpawnDimension", dynamic2, "dimension");
/*  75 */       dynamic2 = Dynamic.copyField(dynamic, "SpawnForced", dynamic2, "forced");
/*  76 */       dynamic = dynamic.remove("SpawnX").remove("SpawnY").remove("SpawnZ").remove("SpawnAngle").remove("SpawnDimension").remove("SpawnForced");
/*  77 */       dynamic = dynamic.set("respawn", dynamic2);
/*     */     } 
/*     */     
/*  80 */     Optional<? extends Dynamic<?>> optional4 = dynamic.get("enteredNetherPosition").result();
/*  81 */     if (optional4.isPresent())
/*     */     {
/*     */ 
/*     */ 
/*     */       
/*  86 */       dynamic = dynamic.remove("enteredNetherPosition").set("entered_nether_pos", dynamic.createList(Stream.of(new Dynamic[] { dynamic
/*  87 */                 .createDouble(((Dynamic)optional4.get()).get("x").asDouble(0.0D)), dynamic
/*  88 */                 .createDouble(((Dynamic)optional4.get()).get("y").asDouble(0.0D)), dynamic
/*  89 */                 .createDouble(((Dynamic)optional4.get()).get("z").asDouble(0.0D)) })));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  95 */     return dynamic;
/*     */   }
/*     */   
/*     */   private Dynamic<?> fixSleeping(Dynamic<?> dynamic) {
/*  99 */     return FixUtil.consolidateBlockPos(dynamic, "SleepingX", "SleepingY", "SleepingZ", "sleeping_pos");
/*     */   }
/*     */   
/*     */   private Dynamic<?> fixVexFields(Dynamic<?> dynamic) {
/* 103 */     return FixUtil.consolidateBlockPos(dynamic.renameField("LifeTicks", "life_ticks"), "BoundX", "BoundY", "BoundZ", "bound_pos");
/*     */   }
/*     */   
/*     */   private Dynamic<?> fixPhantomFields(Dynamic<?> dynamic) {
/* 107 */     return FixUtil.consolidateBlockPos(dynamic.renameField("Size", "size"), "AX", "AY", "AZ", "anchor_pos");
/*     */   }
/*     */   
/*     */   private Dynamic<?> fixTurtleFields(Dynamic<?> dynamic) {
/* 111 */     dynamic = dynamic.remove("TravelPosX").remove("TravelPosY").remove("TravelPosZ");
/* 112 */     dynamic = FixUtil.consolidateBlockPos(dynamic, "HomePosX", "HomePosY", "HomePosZ", "home_pos");
/* 113 */     return dynamic.renameField("HasEgg", "has_egg");
/*     */   }
/*     */   
/*     */   private Dynamic<?> fixDecorationFields(Dynamic<?> dynamic) {
/* 117 */     return FixUtil.consolidateBlockPos(dynamic, "TileX", "TileY", "TileZ", "block_pos");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\InlineBlockPosFormatFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */