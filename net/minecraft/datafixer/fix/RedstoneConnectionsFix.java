/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class RedstoneConnectionsFix extends DataFix {
/*    */   public RedstoneConnectionsFix(Schema outputSchema) {
/* 12 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 17 */     Schema schema = getInputSchema();
/*    */ 
/*    */ 
/*    */     
/* 21 */     return fixTypeEverywhereTyped("RedstoneConnectionsFix", schema.getType(TypeReferences.BLOCK_STATE), blockStateTyped -> blockStateTyped.update(DSL.remainderFinder(), this::updateBlockState));
/*    */   }
/*    */ 
/*    */   
/*    */   private <T> Dynamic<T> updateBlockState(Dynamic<T> blockStateDynamic) {
/* 26 */     boolean bl = blockStateDynamic.get("Name").asString().result().filter("minecraft:redstone_wire"::equals).isPresent();
/* 27 */     if (!bl)
/* 28 */       return blockStateDynamic; 
/* 29 */     return blockStateDynamic.update("Properties", propertiesDynamic -> {
/*    */           String string = propertiesDynamic.get("east").asString("none");
/*    */           
/*    */           String string2 = propertiesDynamic.get("west").asString("none");
/*    */           
/*    */           String string3 = propertiesDynamic.get("north").asString("none");
/*    */           String string4 = propertiesDynamic.get("south").asString("none");
/* 36 */           boolean bl = (hasObsoleteValue(string) || hasObsoleteValue(string2));
/* 37 */           boolean bl2 = (hasObsoleteValue(string3) || hasObsoleteValue(string4));
/* 38 */           String string5 = (!hasObsoleteValue(string) && !bl2) ? "side" : string;
/* 39 */           String string6 = (!hasObsoleteValue(string2) && !bl2) ? "side" : string2;
/* 40 */           String string7 = (!hasObsoleteValue(string3) && !bl) ? "side" : string3;
/* 41 */           String string8 = (!hasObsoleteValue(string4) && !bl) ? "side" : string4;
/*    */           return propertiesDynamic.update("east", ()).update("west", ()).update("north", ()).update("south", ());
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static boolean hasObsoleteValue(String value) {
/* 51 */     return !"none".equals(value);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RedstoneConnectionsFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */