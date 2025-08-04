/*    */ package net.minecraft.predicate.component;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.predicate.item.AttributeModifiersPredicate;
/*    */ import net.minecraft.predicate.item.BundleContentsPredicate;
/*    */ import net.minecraft.predicate.item.ContainerPredicate;
/*    */ import net.minecraft.predicate.item.DamagePredicate;
/*    */ import net.minecraft.predicate.item.EnchantmentsPredicate;
/*    */ import net.minecraft.predicate.item.FireworkExplosionPredicate;
/*    */ import net.minecraft.predicate.item.FireworksPredicate;
/*    */ import net.minecraft.predicate.item.JukeboxPlayablePredicate;
/*    */ import net.minecraft.predicate.item.PotionContentsPredicate;
/*    */ import net.minecraft.predicate.item.TrimPredicate;
/*    */ import net.minecraft.predicate.item.WritableBookContentPredicate;
/*    */ import net.minecraft.predicate.item.WrittenBookContentPredicate;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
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
/*    */ public class ComponentPredicateTypes
/*    */ {
/*    */   public static final ComponentPredicate.Type<DamagePredicate> DAMAGE = register("damage", DamagePredicate.CODEC);
/*    */   public static final ComponentPredicate.Type<EnchantmentsPredicate.Enchantments> ENCHANTMENTS = register("enchantments", EnchantmentsPredicate.Enchantments.CODEC);
/*    */   public static final ComponentPredicate.Type<EnchantmentsPredicate.StoredEnchantments> STORED_ENCHANTMENTS = register("stored_enchantments", EnchantmentsPredicate.StoredEnchantments.CODEC);
/*    */   public static final ComponentPredicate.Type<PotionContentsPredicate> POTION_CONTENTS = register("potion_contents", PotionContentsPredicate.CODEC);
/*    */   public static final ComponentPredicate.Type<CustomDataPredicate> CUSTOM_DATA = register("custom_data", CustomDataPredicate.CODEC);
/*    */   public static final ComponentPredicate.Type<ContainerPredicate> CONTAINER = register("container", ContainerPredicate.CODEC);
/*    */   public static final ComponentPredicate.Type<BundleContentsPredicate> BUNDLE_CONTENTS = register("bundle_contents", BundleContentsPredicate.CODEC);
/*    */   public static final ComponentPredicate.Type<FireworkExplosionPredicate> FIREWORK_EXPLOSION = register("firework_explosion", FireworkExplosionPredicate.CODEC);
/*    */   public static final ComponentPredicate.Type<FireworksPredicate> FIREWORKS = register("fireworks", FireworksPredicate.CODEC);
/*    */   public static final ComponentPredicate.Type<WritableBookContentPredicate> WRITABLE_BOOK_CONTENT = register("writable_book_content", WritableBookContentPredicate.CODEC);
/*    */   public static final ComponentPredicate.Type<WrittenBookContentPredicate> WRITTEN_BOOK_CONTENT = register("written_book_content", WrittenBookContentPredicate.CODEC);
/*    */   public static final ComponentPredicate.Type<AttributeModifiersPredicate> ATTRIBUTE_MODIFIERS = register("attribute_modifiers", AttributeModifiersPredicate.CODEC);
/*    */   public static final ComponentPredicate.Type<TrimPredicate> TRIM = register("trim", TrimPredicate.CODEC);
/*    */   public static final ComponentPredicate.Type<JukeboxPlayablePredicate> JUKEBOX_PLAYABLE = register("jukebox_playable", JukeboxPlayablePredicate.CODEC);
/*    */   
/*    */   private static <T extends ComponentPredicate> ComponentPredicate.Type<T> register(String id, Codec<T> codec) {
/* 46 */     return (ComponentPredicate.Type<T>)Registry.register(Registries.DATA_COMPONENT_PREDICATE_TYPE, id, new ComponentPredicate.Type<>(codec));
/*    */   }
/*    */   
/*    */   public static ComponentPredicate.Type<?> getDefault(Registry<ComponentPredicate.Type<?>> registry) {
/* 50 */     return DAMAGE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\component\ComponentPredicateTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */