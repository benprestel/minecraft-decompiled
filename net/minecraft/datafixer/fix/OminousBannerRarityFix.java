/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.TaggedChoice;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class OminousBannerRarityFix extends DataFix {
/*    */   public OminousBannerRarityFix(Schema outputSchema) {
/* 17 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 22 */     Type<?> type = getInputSchema().getType(TypeReferences.BLOCK_ENTITY);
/* 23 */     Type<?> type2 = getInputSchema().getType(TypeReferences.ITEM_STACK);
/* 24 */     TaggedChoice.TaggedChoiceType<?> taggedChoiceType = getInputSchema().findChoiceType(TypeReferences.BLOCK_ENTITY);
/*    */     
/* 26 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 28 */     OpticFinder<?> opticFinder2 = type.findField("components");
/* 29 */     OpticFinder<?> opticFinder3 = type2.findField("components");
/* 30 */     OpticFinder<?> opticFinder4 = opticFinder2.type().findField("minecraft:item_name");
/* 31 */     OpticFinder<Pair<String, String>> opticFinder5 = DSL.typeFinder(getInputSchema().getType(TypeReferences.TEXT_COMPONENT));
/* 32 */     return TypeRewriteRule.seq(fixTypeEverywhereTyped("Ominous Banner block entity common rarity to uncommon rarity fix", type, typed -> {
/*    */             Object object = ((Pair)typed.get(taggedChoiceType.finder())).getFirst();
/*    */             return object.equals("minecraft:banner") ? fixNameAndRarity(typed, opticFinder, opticFinder2, opticFinder3) : typed;
/* 35 */           }), fixTypeEverywhereTyped("Ominous Banner item stack common rarity to uncommon rarity fix", type2, typed -> {
/*    */             String string = typed.getOptional(opticFinder).map(Pair::getSecond).orElse("");
/*    */             return string.equals("minecraft:white_banner") ? fixNameAndRarity(typed, opticFinder2, opticFinder3, opticFinder4) : typed;
/*    */           }));
/*    */   }
/*    */   
/*    */   private Typed<?> fixNameAndRarity(Typed<?> typed, OpticFinder<?> opticFinder, OpticFinder<?> opticFinder2, OpticFinder<Pair<String, String>> opticFinder3) {
/* 42 */     return typed.updateTyped(opticFinder, typed -> {
/*    */           boolean bl = typed.getOptionalTyped(opticFinder).flatMap(()).map(Pair::getSecond).flatMap(TextFixes::getTranslate).filter(()).isPresent();
/*    */           return bl ? typed.updateTyped(opticFinder, ()).update(DSL.remainderFinder(), ()) : typed;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\OminousBannerRarityFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */