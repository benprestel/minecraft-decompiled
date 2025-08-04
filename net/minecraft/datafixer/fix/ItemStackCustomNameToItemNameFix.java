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
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.OptionalDynamic;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ItemStackCustomNameToItemNameFix
/*    */   extends DataFix
/*    */ {
/*    */   private static final Set<String> EXPLORER_MAP_NAMES = Set.of(new String[] { 
/*    */         "filled_map.buried_treasure", "filled_map.explorer_jungle", "filled_map.explorer_swamp", "filled_map.mansion", "filled_map.monument", "filled_map.trial_chambers", "filled_map.village_desert", "filled_map.village_plains", "filled_map.village_savanna", "filled_map.village_snowy", 
/*    */         "filled_map.village_taiga" });
/*    */   
/*    */   public ItemStackCustomNameToItemNameFix(Schema outputSchema) {
/* 35 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public final TypeRewriteRule makeRule() {
/* 40 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/*    */     
/* 42 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 44 */     OpticFinder<?> opticFinder2 = type.findField("components");
/* 45 */     return fixTypeEverywhereTyped("ItemStack custom_name to item_name component fix", type, itemStackTyped -> {
/*    */           Optional<Pair<String, String>> optional = itemStackTyped.getOptional(opticFinder);
/*    */           Optional<String> optional2 = optional.map(Pair::getSecond);
/*    */           return optional2.filter(()).isPresent() ? itemStackTyped.updateTyped(opticFinder2, ItemStackCustomNameToItemNameFix::fixOminousBanner) : (optional2.filter(()).isPresent() ? itemStackTyped.updateTyped(opticFinder2, ItemStackCustomNameToItemNameFix::fixExplorerMaps) : itemStackTyped);
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T> Typed<T> fixExplorerMaps(Typed<T> typed) {
/* 63 */     Objects.requireNonNull(EXPLORER_MAP_NAMES); return fix(typed, EXPLORER_MAP_NAMES::contains);
/*    */   }
/*    */   
/*    */   private static <T> Typed<T> fixOminousBanner(Typed<T> typed) {
/* 67 */     return fix(typed, name -> name.equals("block.minecraft.ominous_banner"));
/*    */   }
/*    */   
/*    */   private static <T> Typed<T> fix(Typed<T> typed, Predicate<String> namePredicate) {
/* 71 */     return Util.apply(typed, typed.getType(), dynamic -> {
/*    */           OptionalDynamic<?> optionalDynamic = dynamic.get("minecraft:custom_name");
/*    */           Optional<String> optional = optionalDynamic.asString().result().flatMap(TextFixes::getTranslate).filter(predicate);
/*    */           return optional.isPresent() ? dynamic.renameField("minecraft:custom_name", "minecraft:item_name") : dynamic;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemStackCustomNameToItemNameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */