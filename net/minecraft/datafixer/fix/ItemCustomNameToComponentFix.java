/*    */ package net.minecraft.datafixer.fix;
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
/*    */ public class ItemCustomNameToComponentFix extends DataFix {
/*    */   public ItemCustomNameToComponentFix(Schema schema) {
/* 14 */     super(schema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 19 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/* 20 */     Type<Pair<String, String>> type2 = getInputSchema().getType(TypeReferences.TEXT_COMPONENT);
/* 21 */     OpticFinder<?> opticFinder = type.findField("tag");
/* 22 */     OpticFinder<?> opticFinder2 = opticFinder.type().findField("display");
/* 23 */     OpticFinder<?> opticFinder3 = opticFinder2.type().findField("Name");
/* 24 */     OpticFinder<Pair<String, String>> opticFinder4 = DSL.typeFinder(type2);
/* 25 */     return fixTypeEverywhereTyped("ItemCustomNameToComponentFix", type, typed -> typed.updateTyped(opticFinder, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemCustomNameToComponentFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */