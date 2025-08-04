/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class EntitySalmonSizeFix extends ChoiceFix {
/*    */   public EntitySalmonSizeFix(Schema outputSchema) {
/* 10 */     super(outputSchema, false, "EntitySalmonSizeFix", TypeReferences.ENTITY, "minecraft:salmon");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 15 */     return inputTyped.update(DSL.remainderFinder(), dynamic -> {
/*    */           String string = dynamic.get("type").asString("medium");
/*    */           return string.equals("large") ? dynamic : dynamic.set("type", dynamic.createString("medium"));
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntitySalmonSizeFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */