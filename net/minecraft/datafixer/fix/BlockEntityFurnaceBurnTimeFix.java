/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class BlockEntityFurnaceBurnTimeFix extends ChoiceFix {
/*    */   public BlockEntityFurnaceBurnTimeFix(Schema outputSchema, String blockEntityId) {
/* 11 */     super(outputSchema, false, "BlockEntityFurnaceBurnTimeFix" + blockEntityId, TypeReferences.BLOCK_ENTITY, blockEntityId);
/*    */   }
/*    */   
/*    */   public Dynamic<?> fix(Dynamic<?> dynamic) {
/* 15 */     dynamic = dynamic.renameField("CookTime", "cooking_time_spent");
/* 16 */     dynamic = dynamic.renameField("CookTimeTotal", "cooking_total_time");
/* 17 */     dynamic = dynamic.renameField("BurnTime", "lit_time_remaining");
/* 18 */     return dynamic.setFieldIfPresent("lit_total_time", dynamic.get("lit_time_remaining").result());
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 23 */     return inputTyped.update(DSL.remainderFinder(), this::fix);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockEntityFurnaceBurnTimeFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */