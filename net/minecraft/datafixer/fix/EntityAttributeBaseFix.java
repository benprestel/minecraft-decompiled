/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.function.DoubleUnaryOperator;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class EntityAttributeBaseFix extends ChoiceFix {
/*    */   private final String attributeId;
/*    */   private final DoubleUnaryOperator fixOperator;
/*    */   
/*    */   public EntityAttributeBaseFix(Schema outputSchema, String name, String entityId, String attributeId, DoubleUnaryOperator fixOperator) {
/* 16 */     super(outputSchema, false, name, TypeReferences.ENTITY, entityId);
/* 17 */     this.attributeId = attributeId;
/* 18 */     this.fixOperator = fixOperator;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 23 */     return inputTyped.update(DSL.remainderFinder(), this::fix);
/*    */   }
/*    */   
/*    */   private Dynamic<?> fix(Dynamic<?> dynamic) {
/* 27 */     return dynamic.update("attributes", attributesDynamic -> dynamic.createList(attributesDynamic.asStream().map(())));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityAttributeBaseFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */