/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class EntityMinecartIdentifiersFix extends EntityTransformFix {
/*    */   public EntityMinecartIdentifiersFix(Schema outputSchema) {
/* 13 */     super("EntityMinecartIdentifiersFix", outputSchema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Pair<String, Typed<?>> transform(String choice, Typed<?> entityTyped) {
/* 18 */     if (!choice.equals("Minecart")) {
/* 19 */       return Pair.of(choice, entityTyped);
/*    */     }
/* 21 */     int i = ((Dynamic)entityTyped.getOrCreate(DSL.remainderFinder())).get("Type").asInt(0);
/*    */     
/* 23 */     switch (i) { default: 
/*    */       case 1: 
/* 25 */       case 2: break; }  String string = "MinecartFurnace";
/*    */ 
/*    */     
/* 28 */     Type<?> type = (Type)getOutputSchema().findChoiceType(TypeReferences.ENTITY).types().get(string);
/* 29 */     return Pair.of(string, Util.apply(entityTyped, type, entityDynamic -> entityDynamic.remove("Type")));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityMinecartIdentifiersFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */