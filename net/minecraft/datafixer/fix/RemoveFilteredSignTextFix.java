/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class RemoveFilteredSignTextFix extends ChoiceWriteReadFix {
/*    */   public RemoveFilteredSignTextFix(Schema outputSchema) {
/*  9 */     super(outputSchema, false, "Remove filtered text from signs", TypeReferences.BLOCK_ENTITY, "minecraft:sign");
/*    */   }
/*    */ 
/*    */   
/*    */   protected <T> Dynamic<T> transform(Dynamic<T> data) {
/* 14 */     return data.remove("FilteredText1").remove("FilteredText2").remove("FilteredText3").remove("FilteredText4");
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RemoveFilteredSignTextFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */