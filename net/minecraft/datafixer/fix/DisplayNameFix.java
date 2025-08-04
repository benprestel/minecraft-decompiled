/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class DisplayNameFix extends DataFix {
/*    */   private final String name;
/*    */   private final DSL.TypeReference typeReference;
/*    */   
/*    */   public DisplayNameFix(Schema outputSchema, String name, DSL.TypeReference typeReference) {
/* 18 */     super(outputSchema, false);
/* 19 */     this.name = name;
/* 20 */     this.typeReference = typeReference;
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 25 */     Type<?> type = getInputSchema().getType(this.typeReference);
/* 26 */     OpticFinder<?> opticFinder = type.findField("DisplayName");
/* 27 */     OpticFinder<Pair<String, String>> opticFinder2 = DSL.typeFinder(getInputSchema().getType(TypeReferences.TEXT_COMPONENT));
/* 28 */     return fixTypeEverywhereTyped(this.name, type, typed -> typed.updateTyped(opticFinder, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\DisplayNameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */