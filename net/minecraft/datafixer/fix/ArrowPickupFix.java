/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArrowPickupFix
/*    */   extends DataFix
/*    */ {
/*    */   public ArrowPickupFix(Schema outputSchema) {
/* 22 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 27 */     Schema schema = getInputSchema();
/* 28 */     return fixTypeEverywhereTyped("AbstractArrowPickupFix", schema.getType(TypeReferences.ENTITY), this::update);
/*    */   }
/*    */   
/*    */   private Typed<?> update(Typed<?> typed) {
/* 32 */     typed = updateEntity(typed, "minecraft:arrow", ArrowPickupFix::update);
/* 33 */     typed = updateEntity(typed, "minecraft:spectral_arrow", ArrowPickupFix::update);
/* 34 */     return updateEntity(typed, "minecraft:trident", ArrowPickupFix::update);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Dynamic<?> update(Dynamic<?> arrowData) {
/* 42 */     if (arrowData.get("pickup").result().isPresent()) {
/* 43 */       return arrowData;
/*    */     }
/* 45 */     boolean bl = arrowData.get("player").asBoolean(true);
/* 46 */     return arrowData.set("pickup", arrowData.createByte((byte)(bl ? 1 : 0))).remove("player");
/*    */   }
/*    */ 
/*    */   
/*    */   private Typed<?> updateEntity(Typed<?> typed, String choiceName, Function<Dynamic<?>, Dynamic<?>> updater) {
/* 51 */     Type<?> type = getInputSchema().getChoiceType(TypeReferences.ENTITY, choiceName);
/* 52 */     Type<?> type2 = getOutputSchema().getChoiceType(TypeReferences.ENTITY, choiceName);
/* 53 */     return typed.updateTyped(DSL.namedChoice(choiceName, type), type2, t -> t.update(DSL.remainderFinder(), function));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ArrowPickupFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */