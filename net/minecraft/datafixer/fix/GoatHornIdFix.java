/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GoatHornIdFix
/*    */   extends SimpleItemNbtFix
/*    */ {
/*    */   private static final String[] GOAT_HORN_IDS = new String[] { "minecraft:ponder_goat_horn", "minecraft:sing_goat_horn", "minecraft:seek_goat_horn", "minecraft:feel_goat_horn", "minecraft:admire_goat_horn", "minecraft:call_goat_horn", "minecraft:yearn_goat_horn", "minecraft:dream_goat_horn" };
/*    */   
/*    */   public GoatHornIdFix(Schema outputSchema) {
/* 19 */     super(outputSchema, "GoatHornIdFix", itemId -> itemId.equals("minecraft:goat_horn"));
/*    */   }
/*    */ 
/*    */   
/*    */   protected <T> Dynamic<T> fixNbt(Dynamic<T> dynamic) {
/* 24 */     int i = dynamic.get("SoundVariant").asInt(0);
/* 25 */     String string = GOAT_HORN_IDS[(i >= 0 && i < GOAT_HORN_IDS.length) ? i : 0];
/* 26 */     return dynamic.remove("SoundVariant").set("instrument", dynamic.createString(string));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\GoatHornIdFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */