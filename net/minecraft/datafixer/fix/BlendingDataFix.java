/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.OptionalDynamic;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ 
/*    */ public class BlendingDataFix
/*    */   extends DataFix {
/*    */   private final String name;
/*    */   private static final Set<String> SKIP_BLENDING_STATUSES = Set.of("minecraft:empty", "minecraft:structure_starts", "minecraft:structure_references", "minecraft:biomes");
/*    */   
/*    */   public BlendingDataFix(Schema outputSchema) {
/* 24 */     super(outputSchema, false);
/* 25 */     this.name = "Blending Data Fix v" + outputSchema.getVersionKey();
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 30 */     Type<?> type = getOutputSchema().getType(TypeReferences.CHUNK);
/* 31 */     return fixTypeEverywhereTyped(this.name, type, typed -> typed.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */   
/*    */   private static Dynamic<?> update(Dynamic<?> chunk, OptionalDynamic<?> context) {
/* 35 */     chunk = chunk.remove("blending_data");
/* 36 */     boolean bl = "minecraft:overworld".equals(context.get("dimension").asString().result().orElse(""));
/* 37 */     Optional<? extends Dynamic<?>> optional = chunk.get("Status").result();
/* 38 */     if (bl && optional.isPresent()) {
/* 39 */       String string = IdentifierNormalizingSchema.normalize(((Dynamic)optional.get()).asString("empty"));
/* 40 */       Optional<? extends Dynamic<?>> optional2 = chunk.get("below_zero_retrogen").result();
/* 41 */       if (!SKIP_BLENDING_STATUSES.contains(string)) {
/* 42 */         chunk = setSections(chunk, 384, -64);
/* 43 */       } else if (optional2.isPresent()) {
/* 44 */         Dynamic<?> dynamic = optional2.get();
/* 45 */         String string2 = IdentifierNormalizingSchema.normalize(dynamic.get("target_status").asString("empty"));
/* 46 */         if (!SKIP_BLENDING_STATUSES.contains(string2)) {
/* 47 */           chunk = setSections(chunk, 256, 0);
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 52 */     return chunk;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Dynamic<?> setSections(Dynamic<?> dynamic, int height, int minY) {
/* 59 */     return dynamic.set("blending_data", dynamic.createMap(Map.of(dynamic
/* 60 */             .createString("min_section"), dynamic.createInt(ChunkSectionPos.getSectionCoord(minY)), dynamic
/*    */             
/* 62 */             .createString("max_section"), dynamic.createInt(ChunkSectionPos.getSectionCoord(minY + height)))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlendingDataFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */