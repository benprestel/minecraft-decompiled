/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.google.common.collect.Lists;
/*    */ import com.google.common.collect.Maps;
/*    */ import com.google.common.collect.Streams;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.List;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class BedBlockEntityFix extends DataFix {
/*    */   public BedBlockEntityFix(Schema schema, boolean bl) {
/* 23 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 28 */     Type<?> type = getOutputSchema().getType(TypeReferences.CHUNK);
/* 29 */     Type<?> type2 = type.findFieldType("Level");
/* 30 */     Type<?> type3 = type2.findFieldType("TileEntities"); if (!(type3 instanceof List.ListType))
/* 31 */       throw new IllegalStateException("Tile entity type is not a list type."); 
/*    */     List.ListType<?> listType = (List.ListType)type3;
/* 33 */     return fix(type2, listType);
/*    */   }
/*    */ 
/*    */   
/*    */   private <TE> TypeRewriteRule fix(Type<?> level, List.ListType<TE> blockEntities) {
/* 38 */     Type<TE> type = blockEntities.getElement();
/* 39 */     OpticFinder<?> opticFinder = DSL.fieldFinder("Level", level);
/* 40 */     OpticFinder<List<TE>> opticFinder2 = DSL.fieldFinder("TileEntities", (Type)blockEntities);
/* 41 */     int i = 416;
/* 42 */     return TypeRewriteRule.seq(
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 47 */         fixTypeEverywhere("InjectBedBlockEntityType", (Type)getInputSchema().findChoiceType(TypeReferences.BLOCK_ENTITY), (Type)getOutputSchema().findChoiceType(TypeReferences.BLOCK_ENTITY), dynamicOps -> ()), 
/*    */ 
/*    */ 
/*    */         
/* 51 */         fixTypeEverywhereTyped("BedBlockEntityInjecter", getOutputSchema().getType(TypeReferences.CHUNK), typed -> {
/*    */             Typed<?> typed2 = typed.getTyped(opticFinder);
/*    */             Dynamic<?> dynamic = (Dynamic)typed2.get(DSL.remainderFinder());
/*    */             int i = dynamic.get("xPos").asInt(0);
/*    */             int j = dynamic.get("zPos").asInt(0);
/*    */             List<TE> list = Lists.newArrayList((Iterable)typed2.getOrCreate(opticFinder2));
/*    */             List<? extends Dynamic<?>> list2 = dynamic.get("Sections").asList(Function.identity());
/*    */             for (Dynamic<?> dynamic2 : list2) {
/*    */               int k = dynamic2.get("Y").asInt(0);
/*    */               Streams.mapWithIndex(dynamic2.get("Blocks").asIntStream(), ()).forEachOrdered(());
/*    */             } 
/*    */             return !list.isEmpty() ? typed.set(opticFinder, typed2.set(opticFinder2, list)) : typed;
/*    */           }));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BedBlockEntityFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */