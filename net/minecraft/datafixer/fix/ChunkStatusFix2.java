/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ChunkStatusFix2
/*    */   extends DataFix
/*    */ {
/*    */   private static final Map<String, String> STATUS_MAP = (Map<String, String>)ImmutableMap.builder().put("structure_references", "empty").put("biomes", "empty").put("base", "surface").put("carved", "carvers").put("liquid_carved", "liquid_carvers").put("decorated", "features").put("lighted", "light").put("mobs_spawned", "spawn").put("finalized", "heightmaps").put("fullchunk", "full").build();
/*    */   
/*    */   public ChunkStatusFix2(Schema schema, boolean bl) {
/* 30 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 35 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/* 36 */     Type<?> type2 = type.findFieldType("Level");
/* 37 */     OpticFinder<?> opticFinder = DSL.fieldFinder("Level", type2);
/*    */     
/* 39 */     return fixTypeEverywhereTyped("ChunkStatusFix2", type, getOutputSchema().getType(TypeReferences.CHUNK), typed -> typed.updateTyped(opticFinder, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChunkStatusFix2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */