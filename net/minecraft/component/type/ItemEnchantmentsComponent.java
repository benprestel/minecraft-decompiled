/*     */ package net.minecraft.component.type;
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Collections;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.IntFunction;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.tooltip.TooltipAppender;
/*     */ import net.minecraft.item.tooltip.TooltipType;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.EnchantmentTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.text.Text;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ItemEnchantmentsComponent implements TooltipAppender {
/*  34 */   public static final ItemEnchantmentsComponent DEFAULT = new ItemEnchantmentsComponent(new Object2IntOpenHashMap()); private static final Codec<Integer> ENCHANTMENT_LEVEL_CODEC = Codec.intRange(1, 255); static { CODEC = Codec.unboundedMap(Enchantment.ENTRY_CODEC, ENCHANTMENT_LEVEL_CODEC).xmap(map -> new ItemEnchantmentsComponent(new Object2IntOpenHashMap(map)), itemEnchantmentsComponent -> itemEnchantmentsComponent.enchantments);
/*     */ 
/*     */     
/*  37 */     PACKET_CODEC = PacketCodec.tuple(PacketCodecs.map(Object2IntOpenHashMap::new, Enchantment.ENTRY_PACKET_CODEC, PacketCodecs.VAR_INT), component -> component.enchantments, ItemEnchantmentsComponent::new); }
/*     */   
/*     */   public static final Codec<ItemEnchantmentsComponent> CODEC; public static final PacketCodec<RegistryByteBuf, ItemEnchantmentsComponent> PACKET_CODEC;
/*     */   final Object2IntOpenHashMap<RegistryEntry<Enchantment>> enchantments;
/*     */   
/*     */   ItemEnchantmentsComponent(Object2IntOpenHashMap<RegistryEntry<Enchantment>> enchantments) {
/*  43 */     this.enchantments = enchantments;
/*     */     
/*  45 */     for (ObjectIterator<Object2IntMap.Entry<RegistryEntry<Enchantment>>> objectIterator = enchantments.object2IntEntrySet().iterator(); objectIterator.hasNext(); ) { Object2IntMap.Entry<RegistryEntry<Enchantment>> entry = objectIterator.next();
/*  46 */       int i = entry.getIntValue();
/*  47 */       if (i < 0 || i > 255) {
/*  48 */         throw new IllegalArgumentException("Enchantment " + String.valueOf(entry.getKey()) + " has invalid level " + i);
/*     */       } }
/*     */   
/*     */   }
/*     */   
/*     */   public int getLevel(RegistryEntry<Enchantment> enchantment) {
/*  54 */     return this.enchantments.getInt(enchantment);
/*     */   }
/*     */ 
/*     */   
/*     */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/*  59 */     RegistryWrapper.WrapperLookup wrapperLookup = context.getRegistryLookup();
/*  60 */     RegistryEntryList<Enchantment> registryEntryList = getTooltipOrderList(wrapperLookup, RegistryKeys.ENCHANTMENT, EnchantmentTags.TOOLTIP_ORDER);
/*     */     
/*  62 */     for (RegistryEntry<Enchantment> registryEntry : registryEntryList) {
/*  63 */       int i = this.enchantments.getInt(registryEntry);
/*  64 */       if (i > 0) {
/*  65 */         textConsumer.accept(Enchantment.getName(registryEntry, i));
/*     */       }
/*     */     } 
/*     */     
/*  69 */     for (ObjectIterator<Object2IntMap.Entry<RegistryEntry<Enchantment>>> objectIterator = this.enchantments.object2IntEntrySet().iterator(); objectIterator.hasNext(); ) { Object2IntMap.Entry<RegistryEntry<Enchantment>> entry = objectIterator.next();
/*  70 */       RegistryEntry<Enchantment> registryEntry2 = (RegistryEntry<Enchantment>)entry.getKey();
/*  71 */       if (!registryEntryList.contains(registryEntry2)) {
/*  72 */         textConsumer.accept(Enchantment.getName((RegistryEntry)entry.getKey(), entry.getIntValue()));
/*     */       } }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> RegistryEntryList<T> getTooltipOrderList(@Nullable RegistryWrapper.WrapperLookup registries, RegistryKey<Registry<T>> registryRef, TagKey<T> tooltipOrderTag) {
/*  80 */     if (registries != null) {
/*  81 */       Optional<RegistryEntryList.Named<T>> optional = registries.getOrThrow(registryRef).getOptional(tooltipOrderTag);
/*  82 */       if (optional.isPresent()) {
/*  83 */         return (RegistryEntryList<T>)optional.get();
/*     */       }
/*     */     } 
/*     */     
/*  87 */     return (RegistryEntryList<T>)RegistryEntryList.of(new RegistryEntry[0]);
/*     */   }
/*     */   
/*     */   public Set<RegistryEntry<Enchantment>> getEnchantments() {
/*  91 */     return Collections.unmodifiableSet((Set<? extends RegistryEntry<Enchantment>>)this.enchantments.keySet());
/*     */   }
/*     */   
/*     */   public Set<Object2IntMap.Entry<RegistryEntry<Enchantment>>> getEnchantmentEntries() {
/*  95 */     return Collections.unmodifiableSet((Set<? extends Object2IntMap.Entry<RegistryEntry<Enchantment>>>)this.enchantments.object2IntEntrySet());
/*     */   }
/*     */   
/*     */   public int getSize() {
/*  99 */     return this.enchantments.size();
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/* 103 */     return this.enchantments.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 107 */     if (this == o) {
/* 108 */       return true;
/*     */     }
/* 110 */     if (o instanceof ItemEnchantmentsComponent) { ItemEnchantmentsComponent itemEnchantmentsComponent = (ItemEnchantmentsComponent)o; return this.enchantments.equals(itemEnchantmentsComponent.enchantments); }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 115 */     return this.enchantments.hashCode();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 119 */     return "ItemEnchantments{enchantments=" + String.valueOf(this.enchantments) + "}";
/*     */   }
/*     */   
/*     */   public static class Builder {
/*     */     private final Object2IntOpenHashMap<RegistryEntry<Enchantment>> enchantments;
/*     */     
/*     */     public Builder(ItemEnchantmentsComponent enchantmentsComponent) {
/* 126 */       this.enchantments = new Object2IntOpenHashMap(); this.enchantments.putAll((Map)enchantmentsComponent.enchantments);
/*     */     }
/*     */     
/*     */     public void set(RegistryEntry<Enchantment> enchantment, int level) {
/* 130 */       if (level <= 0) {
/* 131 */         this.enchantments.removeInt(enchantment);
/*     */       } else {
/* 133 */         this.enchantments.put(enchantment, Math.min(level, 255));
/*     */       } 
/*     */     }
/*     */     
/*     */     public void add(RegistryEntry<Enchantment> enchantment, int level) {
/* 138 */       if (level > 0) {
/* 139 */         this.enchantments.merge(enchantment, Math.min(level, 255), Integer::max);
/*     */       }
/*     */     }
/*     */     
/*     */     public void remove(Predicate<RegistryEntry<Enchantment>> predicate) {
/* 144 */       this.enchantments.keySet().removeIf(predicate);
/*     */     }
/*     */     
/*     */     public int getLevel(RegistryEntry<Enchantment> enchantment) {
/* 148 */       return this.enchantments.getOrDefault(enchantment, 0);
/*     */     }
/*     */     
/*     */     public Set<RegistryEntry<Enchantment>> getEnchantments() {
/* 152 */       return (Set<RegistryEntry<Enchantment>>)this.enchantments.keySet();
/*     */     }
/*     */     
/*     */     public ItemEnchantmentsComponent build() {
/* 156 */       return new ItemEnchantmentsComponent(this.enchantments);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\ItemEnchantmentsComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */