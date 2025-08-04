/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ItemStackEnchantmentFix
/*    */   extends DataFix
/*    */ {
/*    */   private static final Int2ObjectMap<String> ID_TO_ENCHANTMENTS_MAP;
/*    */   
/*    */   public ItemStackEnchantmentFix(Schema schema, boolean bl) {
/* 55 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 60 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/* 61 */     OpticFinder<?> opticFinder = type.findField("tag");
/*    */ 
/*    */ 
/*    */     
/* 65 */     return fixTypeEverywhereTyped("ItemStackEnchantmentFix", type, itemStackTyped -> itemStackTyped.updateTyped(opticFinder, ()));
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
/*    */   private Dynamic<?> fixEnchantments(Dynamic<?> tagDynamic) {
/* 77 */     Objects.requireNonNull(tagDynamic); Optional<? extends Dynamic<?>> optional = tagDynamic.get("ench").asStreamOpt().map(enchantments -> enchantments.map(())).map(tagDynamic::createList).result();
/*    */     
/* 79 */     if (optional.isPresent()) {
/* 80 */       tagDynamic = tagDynamic.remove("ench").set("Enchantments", optional.get());
/*    */     }
/*    */ 
/*    */ 
/*    */     
/* 85 */     return tagDynamic.update("StoredEnchantments", storedEnchantmentsDynamic -> {
/*    */           Objects.requireNonNull(storedEnchantmentsDynamic);
/*    */           return (Dynamic)DataFixUtils.orElse(storedEnchantmentsDynamic.asStreamOpt().map(()).map(storedEnchantmentsDynamic::createList).result(), storedEnchantmentsDynamic);
/*    */         });
/*    */   }
/*    */   
/*    */   static {
/*    */     ID_TO_ENCHANTMENTS_MAP = (Int2ObjectMap<String>)DataFixUtils.make(new Int2ObjectOpenHashMap(), map -> {
/*    */           map.put(0, "minecraft:protection");
/*    */           map.put(1, "minecraft:fire_protection");
/*    */           map.put(2, "minecraft:feather_falling");
/*    */           map.put(3, "minecraft:blast_protection");
/*    */           map.put(4, "minecraft:projectile_protection");
/*    */           map.put(5, "minecraft:respiration");
/*    */           map.put(6, "minecraft:aqua_affinity");
/*    */           map.put(7, "minecraft:thorns");
/*    */           map.put(8, "minecraft:depth_strider");
/*    */           map.put(9, "minecraft:frost_walker");
/*    */           map.put(10, "minecraft:binding_curse");
/*    */           map.put(16, "minecraft:sharpness");
/*    */           map.put(17, "minecraft:smite");
/*    */           map.put(18, "minecraft:bane_of_arthropods");
/*    */           map.put(19, "minecraft:knockback");
/*    */           map.put(20, "minecraft:fire_aspect");
/*    */           map.put(21, "minecraft:looting");
/*    */           map.put(22, "minecraft:sweeping");
/*    */           map.put(32, "minecraft:efficiency");
/*    */           map.put(33, "minecraft:silk_touch");
/*    */           map.put(34, "minecraft:unbreaking");
/*    */           map.put(35, "minecraft:fortune");
/*    */           map.put(48, "minecraft:power");
/*    */           map.put(49, "minecraft:punch");
/*    */           map.put(50, "minecraft:flame");
/*    */           map.put(51, "minecraft:infinity");
/*    */           map.put(61, "minecraft:luck_of_the_sea");
/*    */           map.put(62, "minecraft:lure");
/*    */           map.put(65, "minecraft:loyalty");
/*    */           map.put(66, "minecraft:impaling");
/*    */           map.put(67, "minecraft:riptide");
/*    */           map.put(68, "minecraft:channeling");
/*    */           map.put(70, "minecraft:mending");
/*    */           map.put(71, "minecraft:vanishing_curse");
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemStackEnchantmentFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */