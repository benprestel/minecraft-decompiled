/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class EntityArmorStandSilentFix extends ChoiceFix {
/*    */   public EntityArmorStandSilentFix(Schema schema, boolean bl) {
/* 11 */     super(schema, bl, "EntityArmorStandSilentFix", TypeReferences.ENTITY, "ArmorStand");
/*    */   }
/*    */   
/*    */   public Dynamic<?> fixSilent(Dynamic<?> armorStandDynamic) {
/* 15 */     if (armorStandDynamic.get("Silent").asBoolean(false) && !armorStandDynamic.get("Marker").asBoolean(false))
/* 16 */       return armorStandDynamic.remove("Silent"); 
/* 17 */     return armorStandDynamic;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 22 */     return inputTyped.update(DSL.remainderFinder(), this::fixSilent);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityArmorStandSilentFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */