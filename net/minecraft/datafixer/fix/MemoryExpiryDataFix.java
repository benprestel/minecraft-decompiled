/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Map;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class MemoryExpiryDataFix extends ChoiceFix {
/*    */   public MemoryExpiryDataFix(Schema outputSchema, String choiceName) {
/* 13 */     super(outputSchema, false, "Memory expiry data fix (" + choiceName + ")", TypeReferences.ENTITY, choiceName);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 18 */     return inputTyped.update(DSL.remainderFinder(), this::updateBrain);
/*    */   }
/*    */   
/*    */   public Dynamic<?> updateBrain(Dynamic<?> entityDynamic) {
/* 22 */     return entityDynamic.update("Brain", this::updateMemories);
/*    */   }
/*    */   
/*    */   private Dynamic<?> updateMemories(Dynamic<?> brainDynamic) {
/* 26 */     return brainDynamic.update("memories", this::updateMemoryMap);
/*    */   }
/*    */   
/*    */   private Dynamic<?> updateMemoryMap(Dynamic<?> memoriesDynamic) {
/* 30 */     return memoriesDynamic.updateMapValues(this::updateMemoryMapValues);
/*    */   }
/*    */   
/*    */   private Pair<Dynamic<?>, Dynamic<?>> updateMemoryMapValues(Pair<Dynamic<?>, Dynamic<?>> memoryKv) {
/* 34 */     return memoryKv.mapSecond(this::updateMemoryMapValueEntry);
/*    */   }
/*    */   
/*    */   private Dynamic<?> updateMemoryMapValueEntry(Dynamic<?> memoryValue) {
/* 38 */     return memoryValue.createMap((Map)ImmutableMap.of(memoryValue.createString("value"), memoryValue));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\MemoryExpiryDataFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */