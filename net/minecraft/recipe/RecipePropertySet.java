/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ public class RecipePropertySet
/*    */ {
/*    */   public static final RegistryKey<? extends Registry<RecipePropertySet>> REGISTRY = RegistryKey.ofRegistry(Identifier.ofVanilla("recipe_property_set"));
/*    */   public static final RegistryKey<RecipePropertySet> SMITHING_BASE = register("smithing_base");
/*    */   public static final RegistryKey<RecipePropertySet> SMITHING_TEMPLATE = register("smithing_template");
/*    */   public static final RegistryKey<RecipePropertySet> SMITHING_ADDITION = register("smithing_addition");
/*    */   public static final RegistryKey<RecipePropertySet> FURNACE_INPUT = register("furnace_input");
/*    */   public static final RegistryKey<RecipePropertySet> BLAST_FURNACE_INPUT = register("blast_furnace_input");
/*    */   public static final RegistryKey<RecipePropertySet> SMOKER_INPUT = register("smoker_input");
/*    */   public static final RegistryKey<RecipePropertySet> CAMPFIRE_INPUT = register("campfire_input");
/*    */   public static final PacketCodec<RegistryByteBuf, RecipePropertySet> PACKET_CODEC;
/*    */   public static final RecipePropertySet EMPTY = new RecipePropertySet(Set.of());
/*    */   private final Set<RegistryEntry<Item>> usableItems;
/*    */   
/*    */   private RecipePropertySet(Set<RegistryEntry<Item>> usableItems) {
/* 33 */     this.usableItems = usableItems;
/*    */   }
/*    */   
/*    */   private static RegistryKey<RecipePropertySet> register(String id) {
/* 37 */     return RegistryKey.of(REGISTRY, Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   public boolean canUse(ItemStack stack) {
/* 41 */     return this.usableItems.contains(stack.getRegistryEntry());
/*    */   }
/*    */   
/*    */   static RecipePropertySet of(Collection<Ingredient> ingredients) {
/* 45 */     Set<RegistryEntry<Item>> set = (Set<RegistryEntry<Item>>)ingredients.stream().flatMap(Ingredient::getMatchingItems).collect(Collectors.toUnmodifiableSet());
/* 46 */     return new RecipePropertySet(set);
/*    */   }
/*    */   
/*    */   static {
/*    */     PACKET_CODEC = Item.ENTRY_PACKET_CODEC.collect(PacketCodecs.toList()).xmap(items -> new RecipePropertySet(Set.copyOf(items)), set -> List.copyOf(set.usableItems));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RecipePropertySet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */