/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class StriderGravityFix extends ChoiceFix {
/*    */   public StriderGravityFix(Schema schema, boolean bl) {
/* 11 */     super(schema, bl, "StriderGravityFix", TypeReferences.ENTITY, "minecraft:strider");
/*    */   }
/*    */   
/*    */   public Dynamic<?> updateNoGravityNbt(Dynamic<?> striderDynamic) {
/* 15 */     return striderDynamic.get("NoGravity").asBoolean(false) ? striderDynamic.set("NoGravity", striderDynamic.createBoolean(false)) : striderDynamic;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 20 */     return inputTyped.update(DSL.remainderFinder(), this::updateNoGravityNbt);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\StriderGravityFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */