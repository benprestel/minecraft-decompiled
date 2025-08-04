/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class WrittenBookPagesStrictJsonFix extends ItemNbtFix {
/*    */   public WrittenBookPagesStrictJsonFix(Schema outputSchema) {
/* 13 */     super(outputSchema, "WrittenBookPagesStrictJsonFix", string -> string.equals("minecraft:written_book"));
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> fix(Typed<?> typed) {
/* 18 */     Type<Pair<String, String>> type = getInputSchema().getType(TypeReferences.TEXT_COMPONENT);
/* 19 */     Type<?> type2 = getInputSchema().getType(TypeReferences.ITEM_STACK);
/* 20 */     OpticFinder<?> opticFinder = type2.findField("tag");
/* 21 */     OpticFinder<?> opticFinder2 = opticFinder.type().findField("pages");
/* 22 */     OpticFinder<Pair<String, String>> opticFinder3 = DSL.typeFinder(type);
/* 23 */     return typed.updateTyped(opticFinder2, typed -> typed.update(opticFinder, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\WrittenBookPagesStrictJsonFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */