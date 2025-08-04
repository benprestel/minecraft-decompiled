/*    */ package net.minecraft.data.tag;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.EnchantmentTags;
/*    */ 
/*    */ public abstract class EnchantmentTagProvider extends SimpleTagProvider<Enchantment> {
/*    */   public EnchantmentTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 17 */     super(output, RegistryKeys.ENCHANTMENT, registriesFuture);
/*    */   }
/*    */   
/*    */   protected void createTooltipOrderTag(RegistryWrapper.WrapperLookup registries, RegistryKey<Enchantment>... enchantments) {
/* 21 */     builder(EnchantmentTags.TOOLTIP_ORDER).add(enchantments);
/* 22 */     Set<RegistryKey<Enchantment>> set = Set.of(enchantments);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 27 */     List<String> list = (List<String>)registries.getOrThrow(RegistryKeys.ENCHANTMENT).streamEntries().filter(entry -> !set.contains(entry.getKey().get())).map(RegistryEntry::getIdAsString).collect(Collectors.toList());
/* 28 */     if (!list.isEmpty())
/* 29 */       throw new IllegalStateException("Not all enchantments were registered for tooltip ordering. Missing: " + String.join(", ", list)); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\EnchantmentTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */