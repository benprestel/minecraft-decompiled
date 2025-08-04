/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class MobSpawnerEntityIdentifiersFix extends DataFix {
/*    */   public MobSpawnerEntityIdentifiersFix(Schema schema, boolean bl) {
/* 19 */     super(schema, bl);
/*    */   }
/*    */   
/*    */   private Dynamic<?> fixSpawner(Dynamic<?> spawnerDynamic) {
/* 23 */     if (!"MobSpawner".equals(spawnerDynamic.get("id").asString(""))) {
/* 24 */       return spawnerDynamic;
/*    */     }
/* 26 */     Optional<String> optional = spawnerDynamic.get("EntityId").asString().result();
/* 27 */     if (optional.isPresent()) {
/* 28 */       Dynamic<?> dynamic = (Dynamic)DataFixUtils.orElse(spawnerDynamic.get("SpawnData").result(), spawnerDynamic.emptyMap());
/* 29 */       dynamic = dynamic.set("id", dynamic.createString(((String)optional.get()).isEmpty() ? "Pig" : optional.get()));
/* 30 */       spawnerDynamic = spawnerDynamic.set("SpawnData", dynamic);
/* 31 */       spawnerDynamic = spawnerDynamic.remove("EntityId");
/*    */     } 
/*    */     
/* 34 */     Optional<? extends Stream<? extends Dynamic<?>>> optional2 = spawnerDynamic.get("SpawnPotentials").asStreamOpt().result();
/* 35 */     if (optional2.isPresent()) {
/* 36 */       spawnerDynamic = spawnerDynamic.set("SpawnPotentials", spawnerDynamic.createList(((Stream)optional2.get()).map(spawnPotentialsDynamic -> {
/*    */                 Optional<String> optional = spawnPotentialsDynamic.get("Type").asString().result();
/*    */ 
/*    */ 
/*    */                 
/*    */                 if (optional.isPresent()) {
/*    */                   Dynamic<?> dynamic = ((Dynamic)DataFixUtils.orElse(spawnPotentialsDynamic.get("Properties").result(), spawnPotentialsDynamic.emptyMap())).set("id", spawnPotentialsDynamic.createString(optional.get()));
/*    */ 
/*    */ 
/*    */                   
/*    */                   return spawnPotentialsDynamic.set("Entity", dynamic).remove("Type").remove("Properties");
/*    */                 } 
/*    */ 
/*    */ 
/*    */                 
/*    */                 return spawnPotentialsDynamic;
/*    */               })));
/*    */     }
/*    */ 
/*    */     
/* 56 */     return spawnerDynamic;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 62 */     Type<?> type = getOutputSchema().getType(TypeReferences.UNTAGGED_SPAWNER);
/* 63 */     return fixTypeEverywhereTyped("MobSpawnerEntityIdentifiersFix", getInputSchema().getType(TypeReferences.UNTAGGED_SPAWNER), type, untaggedSpawnerTyped -> {
/*    */           Dynamic<?> dynamic = (Dynamic)untaggedSpawnerTyped.get(DSL.remainderFinder());
/*    */           dynamic = dynamic.set("id", dynamic.createString("MobSpawner"));
/*    */           DataResult<? extends Pair<? extends Typed<?>, ?>> dataResult = type.readTyped(fixSpawner(dynamic));
/*    */           return dataResult.result().isEmpty() ? untaggedSpawnerTyped : (Typed)((Pair)dataResult.result().get()).getFirst();
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\MobSpawnerEntityIdentifiersFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */