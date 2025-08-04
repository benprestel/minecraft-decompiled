/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class TicksInWrongChunkFix extends DataFix {
/*    */   public TicksInWrongChunkFix(Schema outputSchema) {
/* 17 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 22 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/* 23 */     OpticFinder<?> opticFinder = type.findField("block_ticks");
/* 24 */     return fixTypeEverywhereTyped("Handle ticks saved in the wrong chunk", type, chunkTyped -> {
/*    */           Optional<? extends Typed<?>> optional = chunkTyped.getOptionalTyped(opticFinder);
/*    */           Optional<? extends Dynamic<?>> optional2 = optional.isPresent() ? ((Typed)optional.get()).write().result() : Optional.<Dynamic<?>>empty();
/*    */           return chunkTyped.update(DSL.remainderFinder(), ());
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Dynamic<?> putNeighborTicks(Dynamic<?> chunkTag, int chunkX, int chunkZ, Optional<? extends Dynamic<?>> ticks, String upgradeDataKey) {
/* 38 */     if (ticks.isPresent()) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 45 */       List<? extends Dynamic<?>> list = ((Dynamic)ticks.get()).asStream().filter(tickDynamic -> { int k = tickDynamic.get("x").asInt(0); int l = tickDynamic.get("z").asInt(0); int m = Math.abs(i - (k >> 4)); int n = Math.abs(j - (l >> 4)); return ((m != 0 || n != 0) && m <= 1 && n <= 1); }).toList();
/* 46 */       if (!list.isEmpty()) {
/* 47 */         chunkTag = chunkTag.set("UpgradeData", chunkTag.get("UpgradeData").orElseEmptyMap().set(upgradeDataKey, chunkTag.createList(list.stream())));
/*    */       }
/*    */     } 
/*    */     
/* 51 */     return chunkTag;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\TicksInWrongChunkFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */