/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.List;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class SignTextStrictJsonFix
/*    */   extends ChoiceFix {
/*    */   private static final List<String> TEXT_KEYS = List.of("Text1", "Text2", "Text3", "Text4");
/*    */   
/*    */   public SignTextStrictJsonFix(Schema outputSchema) {
/* 16 */     super(outputSchema, false, "SignTextStrictJsonFix", TypeReferences.BLOCK_ENTITY, "Sign");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 21 */     for (String string : TEXT_KEYS) {
/* 22 */       OpticFinder<?> opticFinder = inputTyped.getType().findField(string);
/* 23 */       OpticFinder<Pair<String, String>> opticFinder2 = DSL.typeFinder(getInputSchema().getType(TypeReferences.TEXT_COMPONENT));
/* 24 */       inputTyped = inputTyped.updateTyped(opticFinder, typed -> typed.update(opticFinder, ()));
/*    */     } 
/*    */     
/* 27 */     return inputTyped;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\SignTextStrictJsonFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */