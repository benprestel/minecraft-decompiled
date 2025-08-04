/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class EntityShulkerRotationFix extends ChoiceFix {
/*    */   public EntityShulkerRotationFix(Schema outputSchema) {
/* 12 */     super(outputSchema, false, "EntityShulkerRotationFix", TypeReferences.ENTITY, "minecraft:shulker");
/*    */   }
/*    */   
/*    */   public Dynamic<?> fixRotation(Dynamic<?> shulkerDynamic) {
/* 16 */     List<Double> list = shulkerDynamic.get("Rotation").asList(rotationDynamic -> Double.valueOf(rotationDynamic.asDouble(180.0D)));
/* 17 */     if (!list.isEmpty()) {
/* 18 */       list.set(0, Double.valueOf(((Double)list.get(0)).doubleValue() - 180.0D));
/* 19 */       Objects.requireNonNull(shulkerDynamic); return shulkerDynamic.set("Rotation", shulkerDynamic.createList(list.stream().map(shulkerDynamic::createDouble)));
/*    */     } 
/* 21 */     return shulkerDynamic;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 27 */     return inputTyped.update(DSL.remainderFinder(), this::fixRotation);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityShulkerRotationFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */