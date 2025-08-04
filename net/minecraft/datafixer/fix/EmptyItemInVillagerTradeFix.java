/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class EmptyItemInVillagerTradeFix extends DataFix {
/*    */   public EmptyItemInVillagerTradeFix(Schema outputSchema) {
/* 13 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 18 */     Type<?> type = getInputSchema().getType(TypeReferences.VILLAGER_TRADE);
/* 19 */     return writeFixAndRead("EmptyItemInVillagerTradeFix", type, type, villagerTradeDynamic -> {
/*    */           Dynamic<?> dynamic = villagerTradeDynamic.get("buyB").orElseEmptyMap();
/*    */           String string = IdentifierNormalizingSchema.normalize(dynamic.get("id").asString("minecraft:air"));
/*    */           int i = dynamic.get("count").asInt(0);
/* 23 */           return (string.equals("minecraft:air") || i == 0) ? villagerTradeDynamic.remove("buyB") : villagerTradeDynamic;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EmptyItemInVillagerTradeFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */