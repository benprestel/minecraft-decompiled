/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class VillagerCanPickUpLootFix extends ChoiceFix {
/*    */   private static final String FIELD_NAME = "CanPickUpLoot";
/*    */   
/*    */   public VillagerCanPickUpLootFix(Schema schema) {
/* 13 */     super(schema, true, "Villager CanPickUpLoot default value", TypeReferences.ENTITY, "Villager");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 18 */     return inputTyped.update(DSL.remainderFinder(), VillagerCanPickUpLootFix::fix);
/*    */   }
/*    */   
/*    */   private static Dynamic<?> fix(Dynamic<?> dynamic) {
/* 22 */     return dynamic.set("CanPickUpLoot", dynamic.createBoolean(true));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\VillagerCanPickUpLootFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */