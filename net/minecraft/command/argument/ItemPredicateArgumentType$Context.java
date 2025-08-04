/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.brigadier.ImmutableStringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.predicate.component.ComponentPredicate;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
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
/*     */ class Context
/*     */   implements ItemPredicateParsing.Callbacks<Predicate<ItemStack>, ItemPredicateArgumentType.ComponentCheck, ItemPredicateArgumentType.SubPredicateCheck>
/*     */ {
/*     */   private final RegistryWrapper.WrapperLookup registries;
/*     */   private final RegistryWrapper.Impl<Item> itemRegistryWrapper;
/*     */   private final RegistryWrapper.Impl<ComponentType<?>> dataComponentTypeRegistryWrapper;
/*     */   private final RegistryWrapper.Impl<ComponentPredicate.Type<?>> itemSubPredicateTypeRegistryWrapper;
/*     */   
/*     */   Context(RegistryWrapper.WrapperLookup registries) {
/* 115 */     this.registries = registries;
/* 116 */     this.itemRegistryWrapper = registries.getOrThrow(RegistryKeys.ITEM);
/* 117 */     this.dataComponentTypeRegistryWrapper = registries.getOrThrow(RegistryKeys.DATA_COMPONENT_TYPE);
/* 118 */     this.itemSubPredicateTypeRegistryWrapper = registries.getOrThrow(RegistryKeys.DATA_COMPONENT_PREDICATE_TYPE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Predicate<ItemStack> itemMatchPredicate(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException {
/* 124 */     RegistryEntry.Reference<Item> reference = (RegistryEntry.Reference<Item>)this.itemRegistryWrapper.getOptional(RegistryKey.of(RegistryKeys.ITEM, identifier)).orElseThrow(() -> ItemPredicateArgumentType.INVALID_ITEM_ID_EXCEPTION.createWithContext(immutableStringReader, identifier));
/* 125 */     return stack -> stack.itemMatches((RegistryEntry)reference);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Predicate<ItemStack> tagMatchPredicate(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException {
/* 131 */     RegistryEntryList<Item> registryEntryList = (RegistryEntryList<Item>)this.itemRegistryWrapper.getOptional(TagKey.of(RegistryKeys.ITEM, identifier)).orElseThrow(() -> ItemPredicateArgumentType.UNKNOWN_ITEM_TAG_EXCEPTION.createWithContext(immutableStringReader, identifier));
/* 132 */     return stack -> stack.isIn(registryEntryList);
/*     */   }
/*     */   
/*     */   public ItemPredicateArgumentType.ComponentCheck componentCheck(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException {
/* 136 */     ItemPredicateArgumentType.ComponentCheck componentCheck = ItemPredicateArgumentType.SPECIAL_COMPONENT_CHECKS.get(identifier);
/*     */     
/* 138 */     if (componentCheck != null) {
/* 139 */       return componentCheck;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 144 */     ComponentType<?> componentType = (ComponentType)this.dataComponentTypeRegistryWrapper.getOptional(RegistryKey.of(RegistryKeys.DATA_COMPONENT_TYPE, identifier)).map(RegistryEntry::value).orElseThrow(() -> ItemPredicateArgumentType.UNKNOWN_ITEM_COMPONENT_EXCEPTION.createWithContext(immutableStringReader, identifier));
/* 145 */     return ItemPredicateArgumentType.ComponentCheck.read(immutableStringReader, identifier, componentType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Predicate<ItemStack> componentMatchPredicate(ImmutableStringReader immutableStringReader, ItemPredicateArgumentType.ComponentCheck componentCheck, Dynamic<?> dynamic) throws CommandSyntaxException {
/* 152 */     return componentCheck.createPredicate(immutableStringReader, RegistryOps.withRegistry(dynamic, this.registries));
/*     */   }
/*     */   
/*     */   public Predicate<ItemStack> componentPresencePredicate(ImmutableStringReader immutableStringReader, ItemPredicateArgumentType.ComponentCheck componentCheck) {
/* 156 */     return componentCheck.presenceChecker;
/*     */   }
/*     */   
/*     */   public ItemPredicateArgumentType.SubPredicateCheck subPredicateCheck(ImmutableStringReader immutableStringReader, Identifier identifier) throws CommandSyntaxException {
/* 160 */     ItemPredicateArgumentType.SubPredicateCheck subPredicateCheck = ItemPredicateArgumentType.SPECIAL_SUB_PREDICATE_CHECKS.get(identifier);
/*     */     
/* 162 */     if (subPredicateCheck != null)
/* 163 */       return subPredicateCheck; 
/* 164 */     return (ItemPredicateArgumentType.SubPredicateCheck)this.itemSubPredicateTypeRegistryWrapper.getOptional(RegistryKey.of(RegistryKeys.DATA_COMPONENT_PREDICATE_TYPE, identifier))
/*     */       
/* 166 */       .map(SubPredicateCheck::new)
/* 167 */       .orElseThrow(() -> ItemPredicateArgumentType.UNKNOWN_ITEM_PREDICATE_EXCEPTION.createWithContext(immutableStringReader, identifier));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Predicate<ItemStack> subPredicatePredicate(ImmutableStringReader immutableStringReader, ItemPredicateArgumentType.SubPredicateCheck subPredicateCheck, Dynamic<?> dynamic) throws CommandSyntaxException {
/* 173 */     return subPredicateCheck.createPredicate(immutableStringReader, RegistryOps.withRegistry(dynamic, this.registries));
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<Identifier> streamItemIds() {
/* 178 */     return this.itemRegistryWrapper.streamKeys().map(RegistryKey::getValue);
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<Identifier> streamTags() {
/* 183 */     return this.itemRegistryWrapper.streamTagKeys().map(TagKey::id);
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<Identifier> streamComponentIds() {
/* 188 */     return Stream.concat(ItemPredicateArgumentType.SPECIAL_COMPONENT_CHECKS
/* 189 */         .keySet().stream(), this.dataComponentTypeRegistryWrapper
/*     */ 
/*     */ 
/*     */         
/* 193 */         .streamEntries().filter(entry -> !((ComponentType)entry.value()).shouldSkipSerialization()).map(entry -> entry.registryKey().getValue()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Stream<Identifier> streamSubPredicateIds() {
/* 199 */     return Stream.concat(ItemPredicateArgumentType.SPECIAL_SUB_PREDICATE_CHECKS
/* 200 */         .keySet().stream(), this.itemSubPredicateTypeRegistryWrapper.streamKeys().map(RegistryKey::getValue));
/*     */   }
/*     */ 
/*     */   
/*     */   public Predicate<ItemStack> negate(Predicate<ItemStack> predicate) {
/* 205 */     return predicate.negate();
/*     */   }
/*     */   
/*     */   public Predicate<ItemStack> anyOf(List<Predicate<ItemStack>> list) {
/* 209 */     return Util.anyOf(list);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemPredicateArgumentType$Context.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */