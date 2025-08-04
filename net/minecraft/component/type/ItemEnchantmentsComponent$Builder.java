/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */ {
/*     */   private final Object2IntOpenHashMap<RegistryEntry<Enchantment>> enchantments;
/*     */   
/*     */   public Builder(ItemEnchantmentsComponent enchantmentsComponent) {
/* 126 */     this.enchantments = new Object2IntOpenHashMap(); this.enchantments.putAll((Map)enchantmentsComponent.enchantments);
/*     */   }
/*     */   
/*     */   public void set(RegistryEntry<Enchantment> enchantment, int level) {
/* 130 */     if (level <= 0) {
/* 131 */       this.enchantments.removeInt(enchantment);
/*     */     } else {
/* 133 */       this.enchantments.put(enchantment, Math.min(level, 255));
/*     */     } 
/*     */   }
/*     */   
/*     */   public void add(RegistryEntry<Enchantment> enchantment, int level) {
/* 138 */     if (level > 0) {
/* 139 */       this.enchantments.merge(enchantment, Math.min(level, 255), Integer::max);
/*     */     }
/*     */   }
/*     */   
/*     */   public void remove(Predicate<RegistryEntry<Enchantment>> predicate) {
/* 144 */     this.enchantments.keySet().removeIf(predicate);
/*     */   }
/*     */   
/*     */   public int getLevel(RegistryEntry<Enchantment> enchantment) {
/* 148 */     return this.enchantments.getOrDefault(enchantment, 0);
/*     */   }
/*     */   
/*     */   public Set<RegistryEntry<Enchantment>> getEnchantments() {
/* 152 */     return (Set<RegistryEntry<Enchantment>>)this.enchantments.keySet();
/*     */   }
/*     */   
/*     */   public ItemEnchantmentsComponent build() {
/* 156 */     return new ItemEnchantmentsComponent(this.enchantments);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\ItemEnchantmentsComponent$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */