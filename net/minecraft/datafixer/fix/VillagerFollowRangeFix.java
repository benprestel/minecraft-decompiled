/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class VillagerFollowRangeFix extends ChoiceFix {
/*    */   private static final double OLD_RANGE = 16.0D;
/*    */   private static final double NEW_RANGE = 48.0D;
/*    */   
/*    */   public VillagerFollowRangeFix(Schema outputSchema) {
/* 14 */     super(outputSchema, false, "Villager Follow Range Fix", TypeReferences.ENTITY, "minecraft:villager");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 19 */     return inputTyped.update(DSL.remainderFinder(), VillagerFollowRangeFix::fix);
/*    */   }
/*    */   
/*    */   private static Dynamic<?> fix(Dynamic<?> villagerDynamic) {
/* 23 */     return villagerDynamic.update("Attributes", attributesDynamic -> dynamic.createList(attributesDynamic.asStream().map(())));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\VillagerFollowRangeFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */