/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class CatTypeFix extends ChoiceFix {
/*    */   public CatTypeFix(Schema schema, boolean bl) {
/* 11 */     super(schema, bl, "CatTypeFix", TypeReferences.ENTITY, "minecraft:cat");
/*    */   }
/*    */   
/*    */   public Dynamic<?> fixCatTypeData(Dynamic<?> catDynamic) {
/* 15 */     return (catDynamic.get("CatType").asInt(0) == 9) ? catDynamic.set("CatType", catDynamic.createInt(10)) : catDynamic;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 20 */     return inputTyped.update(DSL.remainderFinder(), this::fixCatTypeData);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\CatTypeFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */