/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class PlayerEquipmentFix extends DataFix {
/*    */   private static final Map<Integer, String> SLOT_ID_MAP = Map.of(Integer.valueOf(100), "feet", Integer.valueOf(101), "legs", Integer.valueOf(102), "chest", Integer.valueOf(103), "head", Integer.valueOf(-106), "offhand");
/*    */   
/*    */   public PlayerEquipmentFix(Schema outputSchema) {
/* 16 */     super(outputSchema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 21 */     Type<?> type = getInputSchema().getTypeRaw(TypeReferences.PLAYER);
/* 22 */     Type<?> type2 = getOutputSchema().getTypeRaw(TypeReferences.PLAYER);
/* 23 */     return writeFixAndRead("Player Equipment Fix", type, type2, playerDynamic -> {
/*    */           Map<Dynamic<?>, Dynamic<?>> map = new HashMap<>();
/*    */           playerDynamic = playerDynamic.update("Inventory", ());
/*    */           return playerDynamic.set("equipment", playerDynamic.createMap(map));
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\PlayerEquipmentFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */