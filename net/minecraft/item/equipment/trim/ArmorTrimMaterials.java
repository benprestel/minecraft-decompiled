/*    */ package net.minecraft.item.equipment.trim;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.ProvidesTrimMaterialComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Style;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArmorTrimMaterials
/*    */ {
/*    */   public static final RegistryKey<ArmorTrimMaterial> QUARTZ = of("quartz");
/*    */   public static final RegistryKey<ArmorTrimMaterial> IRON = of("iron");
/*    */   public static final RegistryKey<ArmorTrimMaterial> NETHERITE = of("netherite");
/*    */   public static final RegistryKey<ArmorTrimMaterial> REDSTONE = of("redstone");
/*    */   public static final RegistryKey<ArmorTrimMaterial> COPPER = of("copper");
/*    */   
/*    */   public static void bootstrap(Registerable<ArmorTrimMaterial> registry) {
/* 31 */     register(registry, QUARTZ, Style.EMPTY.withColor(14931140), ArmorTrimAssets.QUARTZ);
/* 32 */     register(registry, IRON, Style.EMPTY.withColor(15527148), ArmorTrimAssets.IRON);
/* 33 */     register(registry, NETHERITE, Style.EMPTY.withColor(6445145), ArmorTrimAssets.NETHERITE);
/* 34 */     register(registry, REDSTONE, Style.EMPTY.withColor(9901575), ArmorTrimAssets.REDSTONE);
/* 35 */     register(registry, COPPER, Style.EMPTY.withColor(11823181), ArmorTrimAssets.COPPER);
/* 36 */     register(registry, GOLD, Style.EMPTY.withColor(14594349), ArmorTrimAssets.GOLD);
/* 37 */     register(registry, EMERALD, Style.EMPTY.withColor(1155126), ArmorTrimAssets.EMERALD);
/* 38 */     register(registry, DIAMOND, Style.EMPTY.withColor(7269586), ArmorTrimAssets.DIAMOND);
/* 39 */     register(registry, LAPIS, Style.EMPTY.withColor(4288151), ArmorTrimAssets.LAPIS);
/* 40 */     register(registry, AMETHYST, Style.EMPTY.withColor(10116294), ArmorTrimAssets.AMETHYST);
/* 41 */     register(registry, RESIN, Style.EMPTY.withColor(16545810), ArmorTrimAssets.RESIN);
/*    */   }
/*    */   public static final RegistryKey<ArmorTrimMaterial> GOLD = of("gold"); public static final RegistryKey<ArmorTrimMaterial> EMERALD = of("emerald"); public static final RegistryKey<ArmorTrimMaterial> DIAMOND = of("diamond"); public static final RegistryKey<ArmorTrimMaterial> LAPIS = of("lapis"); public static final RegistryKey<ArmorTrimMaterial> AMETHYST = of("amethyst"); public static final RegistryKey<ArmorTrimMaterial> RESIN = of("resin");
/*    */   public static Optional<RegistryEntry<ArmorTrimMaterial>> get(RegistryWrapper.WrapperLookup registries, ItemStack stack) {
/* 45 */     ProvidesTrimMaterialComponent providesTrimMaterialComponent = (ProvidesTrimMaterialComponent)stack.get(DataComponentTypes.PROVIDES_TRIM_MATERIAL);
/* 46 */     return (providesTrimMaterialComponent != null) ? providesTrimMaterialComponent.getMaterial(registries) : Optional.<RegistryEntry<ArmorTrimMaterial>>empty();
/*    */   }
/*    */   
/*    */   private static void register(Registerable<ArmorTrimMaterial> registry, RegistryKey<ArmorTrimMaterial> key, Style style, ArmorTrimAssets assets) {
/* 50 */     MutableText mutableText = Text.translatable(Util.createTranslationKey("trim_material", key.getValue())).fillStyle(style);
/* 51 */     registry.register(key, new ArmorTrimMaterial(assets, (Text)mutableText));
/*    */   }
/*    */   
/*    */   private static RegistryKey<ArmorTrimMaterial> of(String id) {
/* 55 */     return RegistryKey.of(RegistryKeys.TRIM_MATERIAL, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\equipment\trim\ArmorTrimMaterials.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */