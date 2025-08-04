/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.TaggedChoice;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class BannerCustomNameToItemNameFix extends DataFix {
/*    */   public BannerCustomNameToItemNameFix(Schema outputSchema) {
/* 20 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 25 */     Type<?> type = getInputSchema().getType(TypeReferences.BLOCK_ENTITY);
/* 26 */     TaggedChoice.TaggedChoiceType<?> taggedChoiceType = getInputSchema().findChoiceType(TypeReferences.BLOCK_ENTITY);
/* 27 */     OpticFinder<?> opticFinder = type.findField("CustomName");
/* 28 */     OpticFinder<Pair<String, String>> opticFinder2 = DSL.typeFinder(getInputSchema().getType(TypeReferences.TEXT_COMPONENT));
/* 29 */     return fixTypeEverywhereTyped("Banner entity custom_name to item_name component fix", type, typed -> {
/*    */           Object object = ((Pair)typed.get(taggedChoiceType.finder())).getFirst();
/*    */           return object.equals("minecraft:banner") ? fix(typed, opticFinder, opticFinder2) : typed;
/*    */         });
/*    */   }
/*    */   
/*    */   private Typed<?> fix(Typed<?> typed, OpticFinder<Pair<String, String>> opticFinder, OpticFinder<?> opticFinder2) {
/* 36 */     Optional<String> optional = typed.getOptionalTyped(opticFinder2).flatMap(typed -> typed.getOptional(opticFinder).map(Pair::getSecond));
/* 37 */     boolean bl = optional.flatMap(TextFixes::getTranslate).filter(name -> name.equals("block.minecraft.ominous_banner")).isPresent();
/* 38 */     if (bl)
/*    */     {
/* 40 */       return Util.apply(typed, typed.getType(), dynamic -> {
/*    */             Dynamic<?> dynamic2 = dynamic.createMap(Map.of(dynamic.createString("minecraft:item_name"), dynamic.createString(optional.get()), dynamic.createString("minecraft:hide_additional_tooltip"), dynamic.emptyMap()));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */             
/*    */             return dynamic.set("components", dynamic2).remove("CustomName");
/*    */           });
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 54 */     return typed;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BannerCustomNameToItemNameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */