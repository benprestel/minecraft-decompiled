/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class VillagerTradeFix extends DataFix {
/*    */   public VillagerTradeFix(Schema outputSchema) {
/* 18 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 23 */     Type<?> type = getInputSchema().getType(TypeReferences.VILLAGER_TRADE);
/* 24 */     OpticFinder<?> opticFinder = type.findField("buy");
/* 25 */     OpticFinder<?> opticFinder2 = type.findField("buyB");
/* 26 */     OpticFinder<?> opticFinder3 = type.findField("sell");
/*    */     
/* 28 */     OpticFinder<Pair<String, String>> opticFinder4 = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 30 */     Function<Typed<?>, Typed<?>> function = itemTyped -> fixPumpkinTrade(opticFinder, itemTyped);
/* 31 */     return fixTypeEverywhereTyped("Villager trade fix", type, villagerTradeTyped -> villagerTradeTyped.updateTyped(opticFinder, function).updateTyped(opticFinder2, function).updateTyped(opticFinder3, function));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private Typed<?> fixPumpkinTrade(OpticFinder<Pair<String, String>> idOpticFinder, Typed<?> itemTyped) {
/* 39 */     return itemTyped.update(idOpticFinder, entry -> entry.mapSecond(()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\VillagerTradeFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */