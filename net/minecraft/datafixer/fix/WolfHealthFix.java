/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*    */ 
/*    */ public class WolfHealthFix extends ChoiceFix {
/*    */   private static final String WOLF_ENTITY_ID = "minecraft:wolf";
/*    */   
/*    */   public WolfHealthFix(Schema outputSchema) {
/* 15 */     super(outputSchema, false, "FixWolfHealth", TypeReferences.ENTITY, "minecraft:wolf");
/*    */   }
/*    */   private static final String MAX_HEALTH_ATTRIBUTE_ID = "minecraft:generic.max_health";
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 20 */     return inputTyped.update(DSL.remainderFinder(), wolfDynamic -> {
/*    */           MutableBoolean mutableBoolean = new MutableBoolean(false);
/*    */           wolfDynamic = wolfDynamic.update("Attributes", ());
/*    */           if (mutableBoolean.isTrue())
/*    */             wolfDynamic = wolfDynamic.update("Health", ()); 
/*    */           return wolfDynamic;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\WolfHealthFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */