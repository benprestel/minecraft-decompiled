/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class EntityHorseSplitFix extends EntityTransformFix {
/*    */   public EntityHorseSplitFix(Schema schema, boolean bl) {
/* 15 */     super("EntityHorseSplitFix", schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Pair<String, Typed<?>> transform(String choice, Typed<?> entityTyped) {
/* 20 */     if (Objects.equals("EntityHorse", choice)) {
/* 21 */       Dynamic<?> dynamic = (Dynamic)entityTyped.get(DSL.remainderFinder());
/* 22 */       int i = dynamic.get("Type").asInt(0);
/*    */       
/* 24 */       switch (i) { default: 
/*    */         case 1: 
/*    */         case 2: 
/*    */         case 3: 
/* 28 */         case 4: break; }  String string = "SkeletonHorse";
/*    */ 
/*    */       
/* 31 */       Type<?> type = (Type)getOutputSchema().findChoiceType(TypeReferences.ENTITY).types().get(string);
/* 32 */       return Pair.of(string, Util.apply(entityTyped, type, dynamic -> dynamic.remove("Type")));
/*    */     } 
/* 34 */     return Pair.of(choice, entityTyped);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityHorseSplitFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */