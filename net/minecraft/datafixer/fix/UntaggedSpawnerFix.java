/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.List;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class UntaggedSpawnerFix extends DataFix {
/*    */   public UntaggedSpawnerFix(Schema outputSchema) {
/* 17 */     super(outputSchema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 22 */     Type<?> type = getInputSchema().getType(TypeReferences.UNTAGGED_SPAWNER);
/* 23 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.UNTAGGED_SPAWNER);
/* 24 */     OpticFinder<?> opticFinder = type.findField("SpawnData");
/* 25 */     Type<?> type3 = type2.findField("SpawnData").type();
/* 26 */     OpticFinder<?> opticFinder2 = type.findField("SpawnPotentials");
/* 27 */     Type<?> type4 = type2.findField("SpawnPotentials").type();
/* 28 */     return fixTypeEverywhereTyped("Fix mob spawner data structure", type, type2, untaggedSpawnerTyped -> untaggedSpawnerTyped.updateTyped(opticFinder, type, ()).updateTyped(opticFinder2, type2, ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private <T> Typed<T> fixSpawnDataTyped(Type<T> spawnDataType, Typed<?> spawnDataTyped) {
/* 38 */     DynamicOps<?> dynamicOps = spawnDataTyped.getOps();
/* 39 */     return new Typed(spawnDataType, dynamicOps, Pair.of(spawnDataTyped.getValue(), new Dynamic(dynamicOps)));
/*    */   }
/*    */   
/*    */   private <T> Typed<T> fixSpawner(Type<T> spawnPotentialsType, Typed<?> spawnPotentialsTyped) {
/* 43 */     DynamicOps<?> dynamicOps = spawnPotentialsTyped.getOps();
/* 44 */     List<?> list = (List)spawnPotentialsTyped.getValue();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 52 */     List<?> list2 = list.stream().map(object -> { Pair<Object, Dynamic<?>> pair = (Pair<Object, Dynamic<?>>)object; int i = ((Number)((Dynamic)pair.getSecond()).get("Weight").asNumber().result().orElse(Integer.valueOf(1))).intValue(); Dynamic<?> dynamic = new Dynamic(dynamicOps); dynamic = dynamic.set("weight", dynamic.createInt(i)); Dynamic<?> dynamic2 = ((Dynamic)pair.getSecond()).remove("Weight").remove("Entity"); return Pair.of(Pair.of(pair.getFirst(), dynamic2), dynamic); }).toList();
/* 53 */     return new Typed(spawnPotentialsType, dynamicOps, list2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\UntaggedSpawnerFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */