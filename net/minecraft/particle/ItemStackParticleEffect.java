/*    */ package net.minecraft.particle;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public class ItemStackParticleEffect
/*    */   implements ParticleEffect {
/*    */   private static final Codec<ItemStack> ITEM_STACK_CODEC = Codec.withAlternative(ItemStack.UNCOUNTED_CODEC, Item.ENTRY_CODEC, ItemStack::new);
/*    */   
/*    */   public static MapCodec<ItemStackParticleEffect> createCodec(ParticleType<ItemStackParticleEffect> type) {
/* 16 */     return ITEM_STACK_CODEC.xmap(stack -> new ItemStackParticleEffect(particleType, stack), effect -> effect.stack).fieldOf("item");
/*    */   }
/*    */   private final ParticleType<ItemStackParticleEffect> type; private final ItemStack stack;
/*    */   public static PacketCodec<? super RegistryByteBuf, ItemStackParticleEffect> createPacketCodec(ParticleType<ItemStackParticleEffect> type) {
/* 20 */     return ItemStack.PACKET_CODEC.xmap(stack -> new ItemStackParticleEffect(particleType, stack), effect -> effect.stack);
/*    */   }
/*    */   
/*    */   public ItemStackParticleEffect(ParticleType<ItemStackParticleEffect> type, ItemStack stack) {
/* 24 */     if (stack.isEmpty()) {
/* 25 */       throw new IllegalArgumentException("Empty stacks are not allowed");
/*    */     }
/* 27 */     this.type = type;
/* 28 */     this.stack = stack;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ParticleType<ItemStackParticleEffect> getType() {
/* 34 */     return this.type;
/*    */   }
/*    */   
/*    */   public ItemStack getItemStack() {
/* 38 */     return this.stack;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\ItemStackParticleEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */