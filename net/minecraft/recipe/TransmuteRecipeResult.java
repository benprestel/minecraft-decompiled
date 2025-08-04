/*    */ package net.minecraft.recipe;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.component.ComponentChanges;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.recipe.display.SlotDisplay;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class TransmuteRecipeResult extends Record {
/*    */   private final RegistryEntry<Item> itemEntry;
/*    */   private final int count;
/* 18 */   public static final PacketCodec<RegistryByteBuf, TransmuteRecipeResult> PACKET_CODEC = PacketCodec.tuple(Item.ENTRY_PACKET_CODEC, TransmuteRecipeResult::itemEntry, PacketCodecs.VAR_INT, TransmuteRecipeResult::count, ComponentChanges.PACKET_CODEC, TransmuteRecipeResult::components, TransmuteRecipeResult::new); private final ComponentChanges components; private static final Codec<TransmuteRecipeResult> BASE_CODEC; public static final Codec<TransmuteRecipeResult> CODEC; static { BASE_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Item.ENTRY_CODEC.fieldOf("id").forGetter(TransmuteRecipeResult::itemEntry), (App)Codecs.rangedInt(1, 99).optionalFieldOf("count", Integer.valueOf(1)).forGetter(TransmuteRecipeResult::count), (App)ComponentChanges.CODEC.optionalFieldOf("components", ComponentChanges.EMPTY).forGetter(TransmuteRecipeResult::components)).apply((Applicative)instance, TransmuteRecipeResult::new)); CODEC = Codec.withAlternative(BASE_CODEC, Item.ENTRY_CODEC, itemEntry -> new TransmuteRecipeResult((Item)itemEntry.value())).validate(TransmuteRecipeResult::validate); }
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
/*    */   public TransmuteRecipeResult(Item item) {
/* 40 */     this((RegistryEntry<Item>)item.getRegistryEntry(), 1, ComponentChanges.EMPTY);
/*    */   }
/*    */   
/*    */   private static DataResult<TransmuteRecipeResult> validate(TransmuteRecipeResult result) {
/* 44 */     return ItemStack.validate(new ItemStack(result.itemEntry, result.count, result.components)).map(stack -> transmuteRecipeResult);
/*    */   }
/*    */   
/*    */   public ItemStack apply(ItemStack stack) {
/* 48 */     ItemStack itemStack = stack.copyComponentsToNewStack((ItemConvertible)this.itemEntry.value(), this.count);
/* 49 */     itemStack.applyUnvalidatedChanges(this.components);
/* 50 */     return itemStack;
/*    */   }
/*    */   
/*    */   public boolean isEqualToResult(ItemStack stack) {
/* 54 */     ItemStack itemStack = apply(stack);
/* 55 */     return (itemStack.getCount() == 1 && ItemStack.areItemsAndComponentsEqual(stack, itemStack));
/*    */   }
/*    */   
/*    */   public SlotDisplay createSlotDisplay() {
/* 59 */     return (SlotDisplay)new SlotDisplay.StackSlotDisplay(new ItemStack(this.itemEntry, this.count, this.components));
/*    */   }
/*    */   
/*    */   public TransmuteRecipeResult(RegistryEntry<Item> registryEntry, int i, ComponentChanges componentChanges) {
/*    */     this.itemEntry = registryEntry;
/*    */     this.count = i;
/*    */     this.components = componentChanges;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/TransmuteRecipeResult;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/TransmuteRecipeResult;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/TransmuteRecipeResult;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/TransmuteRecipeResult;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/TransmuteRecipeResult;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/TransmuteRecipeResult;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Item> itemEntry() {
/*    */     return this.itemEntry;
/*    */   }
/*    */   
/*    */   public int count() {
/*    */     return this.count;
/*    */   }
/*    */   
/*    */   public ComponentChanges components() {
/*    */     return this.components;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\TransmuteRecipeResult.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */