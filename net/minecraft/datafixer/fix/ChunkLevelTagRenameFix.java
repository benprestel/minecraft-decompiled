/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.datafixers.util.Unit;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.MapLike;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class ChunkLevelTagRenameFix extends DataFix {
/*    */   public ChunkLevelTagRenameFix(Schema outputSchema) {
/* 21 */     super(outputSchema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 26 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/* 27 */     OpticFinder<?> opticFinder = type.findField("Level");
/* 28 */     OpticFinder<?> opticFinder2 = opticFinder.type().findField("Structures");
/* 29 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.CHUNK);
/* 30 */     Type<?> type3 = type2.findFieldType("structures");
/* 31 */     return fixTypeEverywhereTyped("Chunk Renames; purge Level-tag", type, type2, chunkTyped -> {
/*    */           Typed<?> typed = chunkTyped.getTyped(opticFinder);
/*    */           Typed<?> typed2 = labelWithChunk(typed);
/*    */           typed2 = typed2.set(DSL.remainderFinder(), method_39270(chunkTyped, (Dynamic)typed.get(DSL.remainderFinder())));
/*    */           typed2 = rename(typed2, "TileEntities", "block_entities");
/*    */           typed2 = rename(typed2, "TileTicks", "block_ticks");
/*    */           typed2 = rename(typed2, "Entities", "entities");
/*    */           typed2 = rename(typed2, "Sections", "sections");
/*    */           typed2 = typed2.updateTyped(opticFinder2, type, ());
/*    */           typed2 = rename(typed2, "Structures", "structures");
/*    */           return typed2.update(DSL.remainderFinder(), ());
/*    */         });
/*    */   }
/*    */   
/*    */   private static Typed<?> rename(Typed<?> typed, String oldKey, String newKey) {
/* 46 */     return rename(typed, oldKey, newKey, typed.getType().findFieldType(oldKey)).update(DSL.remainderFinder(), dynamic -> dynamic.remove(string));
/*    */   }
/*    */   
/*    */   private static <A> Typed<?> rename(Typed<?> typed, String oldKey, String newKey, Type<A> type) {
/* 50 */     Type<Either<A, Unit>> type2 = DSL.optional((Type)DSL.field(oldKey, type));
/* 51 */     Type<Either<A, Unit>> type3 = DSL.optional((Type)DSL.field(newKey, type));
/* 52 */     return typed.update(type2.finder(), type3, Function.identity());
/*    */   }
/*    */   
/*    */   private static <A> Typed<Pair<String, A>> labelWithChunk(Typed<A> outputTyped) {
/* 56 */     return new Typed(DSL.named("chunk", outputTyped.getType()), outputTyped.getOps(), Pair.of("chunk", outputTyped.getValue()));
/*    */   }
/*    */   
/*    */   private static <T> Dynamic<T> method_39270(Typed<?> chunkTyped, Dynamic<T> chunkDynamic) {
/* 60 */     DynamicOps<T> dynamicOps = chunkDynamic.getOps();
/* 61 */     Dynamic<T> dynamic = ((Dynamic)chunkTyped.get(DSL.remainderFinder())).convert(dynamicOps);
/* 62 */     DataResult<T> dataResult = dynamicOps.getMap(chunkDynamic.getValue()).flatMap(mapLike -> dynamicOps.mergeToMap(dynamic.getValue(), mapLike));
/* 63 */     return dataResult.result().map(object -> new Dynamic(dynamicOps, object)).orElse(chunkDynamic);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChunkLevelTagRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */