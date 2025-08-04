/*     */ package net.minecraft.advancement.criterion;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.advancement.AdvancementCriterion;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.predicate.component.ComponentsPredicate;
/*     */ import net.minecraft.predicate.entity.EntityPredicate;
/*     */ import net.minecraft.predicate.entity.LootContextPredicate;
/*     */ import net.minecraft.predicate.item.ItemPredicate;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ 
/*     */ public class InventoryChangedCriterion extends AbstractCriterion<InventoryChangedCriterion.Conditions> {
/*     */   public Codec<Conditions> getConditionsCodec() {
/*  24 */     return Conditions.CODEC;
/*     */   }
/*     */   
/*     */   public void trigger(ServerPlayerEntity player, PlayerInventory inventory, ItemStack stack) {
/*  28 */     int i = 0;
/*  29 */     int j = 0;
/*  30 */     int k = 0;
/*     */     
/*  32 */     for (int l = 0; l < inventory.size(); l++) {
/*  33 */       ItemStack itemStack = inventory.getStack(l);
/*  34 */       if (itemStack.isEmpty()) {
/*  35 */         j++;
/*     */       } else {
/*  37 */         k++;
/*  38 */         if (itemStack.getCount() >= itemStack.getMaxCount()) {
/*  39 */           i++;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  44 */     trigger(player, inventory, stack, i, j, k);
/*     */   }
/*     */   
/*     */   private void trigger(ServerPlayerEntity player, PlayerInventory inventory, ItemStack stack, int full, int empty, int occupied) {
/*  48 */     trigger(player, conditions -> conditions.matches(playerInventory, itemStack, i, j, k));
/*     */   }
/*     */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player; private final Slots slots; private final List<ItemPredicate> items;
/*     */     public static final Codec<Conditions> CODEC;
/*     */     
/*     */     static {
/*  54 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)Slots.CODEC.optionalFieldOf("slots", Slots.ANY).forGetter(Conditions::slots), (App)ItemPredicate.CODEC.listOf().optionalFieldOf("items", List.of()).forGetter(Conditions::items)).apply((Applicative)instance, Conditions::new));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> items(ItemPredicate.Builder... items) {
/*  65 */       return items((ItemPredicate[])Stream.<ItemPredicate.Builder>of(items).map(ItemPredicate.Builder::build).toArray(i -> new ItemPredicate[i]));
/*     */     }
/*     */     
/*     */     public static AdvancementCriterion<Conditions> items(ItemPredicate... items) {
/*  69 */       return Criteria.INVENTORY_CHANGED.create(new Conditions(Optional.empty(), Slots.ANY, List.of(items)));
/*     */     }
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> items(ItemConvertible... items) {
/*  74 */       ItemPredicate[] itemPredicates = new ItemPredicate[items.length];
/*     */       
/*  76 */       for (int i = 0; i < items.length; i++) {
/*  77 */         itemPredicates[i] = new ItemPredicate(Optional.of(RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)items[i].asItem().getRegistryEntry() }, )), NumberRange.IntRange.ANY, ComponentsPredicate.EMPTY);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  82 */       return items(itemPredicates); }
/*     */     public Conditions(Optional<LootContextPredicate> playerPredicate, Slots slots, List<ItemPredicate> list) { this.player = playerPredicate; this.slots = slots; this.items = list; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions;
/*  86 */       //   0	8	1	object	Ljava/lang/Object; } public boolean matches(PlayerInventory inventory, ItemStack stack, int full, int empty, int occupied) { if (!this.slots.test(full, empty, occupied))
/*  87 */         return false; 
/*  88 */       if (this.items.isEmpty())
/*  89 */         return true; 
/*  90 */       if (this.items.size() == 1)
/*     */       {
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
/* 107 */         return (!stack.isEmpty() && ((ItemPredicate)this.items.get(0)).test(stack)); }  ObjectArrayList objectArrayList = new ObjectArrayList(this.items); int i = inventory.size(); for (int j = 0; j < i; j++) { if (objectArrayList.isEmpty())
/*     */           return true;  ItemStack itemStack = inventory.getStack(j); if (!itemStack.isEmpty())
/*     */           objectArrayList.removeIf(item -> item.test(itemStack));  }
/*     */        return objectArrayList.isEmpty(); }
/*     */     public Optional<LootContextPredicate> player() { return this.player; } public Slots slots() { return this.slots; } public List<ItemPredicate> items() { return this.items; } public static final class Slots extends Record
/*     */     {
/* 113 */       private final NumberRange.IntRange occupied; private final NumberRange.IntRange full; private final NumberRange.IntRange empty; public static final Codec<Slots> CODEC; public static final Slots ANY = new Slots(NumberRange.IntRange.ANY, NumberRange.IntRange.ANY, NumberRange.IntRange.ANY); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NumberRange.IntRange.CODEC.optionalFieldOf("occupied", NumberRange.IntRange.ANY).forGetter(Slots::occupied), (App)NumberRange.IntRange.CODEC.optionalFieldOf("full", NumberRange.IntRange.ANY).forGetter(Slots::full), (App)NumberRange.IntRange.CODEC.optionalFieldOf("empty", NumberRange.IntRange.ANY).forGetter(Slots::empty)).apply((Applicative)instance, Slots::new)); } public NumberRange.IntRange empty() { return this.empty; } public NumberRange.IntRange full() {
/*     */         return this.full;
/*     */       } public NumberRange.IntRange occupied() {
/*     */         return this.occupied;
/*     */       } public final boolean equals(Object object) {
/*     */         // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;
/*     */         //   0	8	1	object	Ljava/lang/Object;
/*     */       } public final int hashCode() {
/*     */         // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;
/*     */       }
/*     */       public final String toString() {
/*     */         // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;
/*     */       }
/* 125 */       public boolean test(int full, int empty, int occupied) { if (!this.full.test(full)) {
/* 126 */           return false;
/*     */         }
/* 128 */         return !this.empty.test(empty) ? false : (!!this.occupied.test(occupied)); } public Slots(NumberRange.IntRange intRange, NumberRange.IntRange intRange2, NumberRange.IntRange intRange3) { this.occupied = intRange; this.full = intRange2; this.empty = intRange3; } } } public static final class Slots extends Record { private final NumberRange.IntRange occupied; private final NumberRange.IntRange full; private final NumberRange.IntRange empty; public static final Codec<Slots> CODEC; public static final Slots ANY = new Slots(NumberRange.IntRange.ANY, NumberRange.IntRange.ANY, NumberRange.IntRange.ANY); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NumberRange.IntRange.CODEC.optionalFieldOf("occupied", NumberRange.IntRange.ANY).forGetter(Slots::occupied), (App)NumberRange.IntRange.CODEC.optionalFieldOf("full", NumberRange.IntRange.ANY).forGetter(Slots::full), (App)NumberRange.IntRange.CODEC.optionalFieldOf("empty", NumberRange.IntRange.ANY).forGetter(Slots::empty)).apply((Applicative)instance, Slots::new)); } public boolean test(int full, int empty, int occupied) { if (!this.full.test(full)) return false;  return !this.empty.test(empty) ? false : (!!this.occupied.test(occupied)); }
/*     */ 
/*     */     
/*     */     public NumberRange.IntRange empty() {
/*     */       return this.empty;
/*     */     }
/*     */     
/*     */     public NumberRange.IntRange full() {
/*     */       return this.full;
/*     */     }
/*     */     
/*     */     public NumberRange.IntRange occupied() {
/*     */       return this.occupied;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/InventoryChangedCriterion$Conditions$Slots;
/*     */     }
/*     */     
/*     */     public Slots(NumberRange.IntRange intRange, NumberRange.IntRange intRange2, NumberRange.IntRange intRange3) {
/*     */       this.occupied = intRange;
/*     */       this.full = intRange2;
/*     */       this.empty = intRange3;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\InventoryChangedCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */