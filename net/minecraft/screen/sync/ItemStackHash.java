/*    */ package net.minecraft.screen.sync;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public interface ItemStackHash {
/*    */   public static final ItemStackHash EMPTY = new ItemStackHash() {
/*    */       public String toString() {
/* 16 */         return "<empty>";
/*    */       }
/*    */ 
/*    */       
/*    */       public boolean hashEquals(ItemStack stack, ComponentChangesHash.ComponentHasher hasher) {
/* 21 */         return stack.isEmpty();
/*    */       }
/*    */     };
/*    */   public static final PacketCodec<RegistryByteBuf, ItemStackHash> PACKET_CODEC; static {
/*    */     PACKET_CODEC = PacketCodecs.optional(Impl.PACKET_CODEC).xmap(hash -> (ItemStackHash)DataFixUtils.orElse(hash, EMPTY), hash -> {
/*    */           Impl impl = (Impl)hash;
/*    */           return (hash instanceof Impl) ? Optional.<Impl>of(impl) : Optional.empty();
/*    */         });
/*    */   } boolean hashEquals(ItemStack paramItemStack, ComponentChangesHash.ComponentHasher paramComponentHasher);
/* 30 */   static ItemStackHash fromItemStack(ItemStack stack, ComponentChangesHash.ComponentHasher hasher) { if (stack.isEmpty())
/* 31 */       return EMPTY; 
/* 32 */     return new Impl(stack.getRegistryEntry(), stack.getCount(), 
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
/* 51 */         ComponentChangesHash.fromComponents(stack.getComponentChanges(), hasher)); } public static final class Impl extends Record implements ItemStackHash { public boolean hashEquals(ItemStack stack, ComponentChangesHash.ComponentHasher hasher) { if (this.count != stack.getCount()) return false;  return !this.item.equals(stack.getRegistryEntry()) ? false : this.components.hashEquals(stack.getComponentChanges(), hasher); }
/*    */ 
/*    */     
/*    */     private final RegistryEntry<Item> item;
/*    */     private final int count;
/*    */     private final ComponentChangesHash components;
/*    */     public static final PacketCodec<RegistryByteBuf, Impl> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.registryEntry(RegistryKeys.ITEM), Impl::item, PacketCodecs.VAR_INT, Impl::count, ComponentChangesHash.PACKET_CODEC, Impl::components, Impl::new);
/*    */     
/*    */     public Impl(RegistryEntry<Item> registryEntry, int i, ComponentChangesHash componentChangesHash) {
/*    */       this.item = registryEntry;
/*    */       this.count = i;
/*    */       this.components = componentChangesHash;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/screen/sync/ItemStackHash$Impl;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/screen/sync/ItemStackHash$Impl;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/screen/sync/ItemStackHash$Impl;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/screen/sync/ItemStackHash$Impl;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/screen/sync/ItemStackHash$Impl;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/screen/sync/ItemStackHash$Impl;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public RegistryEntry<Item> item() {
/*    */       return this.item;
/*    */     }
/*    */     
/*    */     public int count() {
/*    */       return this.count;
/*    */     }
/*    */     
/*    */     public ComponentChangesHash components() {
/*    */       return this.components;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\sync\ItemStackHash.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */