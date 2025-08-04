/*    */ package net.minecraft.screen.sync;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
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
/*    */ public final class Impl
/*    */   extends Record
/*    */   implements ItemStackHash
/*    */ {
/*    */   private final RegistryEntry<Item> item;
/*    */   private final int count;
/*    */   private final ComponentChangesHash components;
/*    */   public static final PacketCodec<RegistryByteBuf, Impl> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.registryEntry(RegistryKeys.ITEM), Impl::item, PacketCodecs.VAR_INT, Impl::count, ComponentChangesHash.PACKET_CODEC, Impl::components, Impl::new);
/*    */   
/*    */   public Impl(RegistryEntry<Item> registryEntry, int i, ComponentChangesHash componentChangesHash) {
/*    */     this.item = registryEntry;
/*    */     this.count = i;
/*    */     this.components = componentChangesHash;
/*    */   }
/*    */   
/*    */   public boolean hashEquals(ItemStack stack, ComponentChangesHash.ComponentHasher hasher) {
/* 48 */     if (this.count != stack.getCount()) {
/* 49 */       return false;
/*    */     }
/* 51 */     return !this.item.equals(stack.getRegistryEntry()) ? false : this.components.hashEquals(stack.getComponentChanges(), hasher);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/screen/sync/ItemStackHash$Impl;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/screen/sync/ItemStackHash$Impl;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/screen/sync/ItemStackHash$Impl;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/screen/sync/ItemStackHash$Impl;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/screen/sync/ItemStackHash$Impl;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/screen/sync/ItemStackHash$Impl;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Item> item() {
/*    */     return this.item;
/*    */   }
/*    */   
/*    */   public int count() {
/*    */     return this.count;
/*    */   }
/*    */   
/*    */   public ComponentChangesHash components() {
/*    */     return this.components;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\sync\ItemStackHash$Impl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */