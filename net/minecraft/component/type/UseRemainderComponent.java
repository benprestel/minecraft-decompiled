/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public final class UseRemainderComponent
/*    */   extends Record {
/*    */   private final ItemStack convertInto;
/*    */   public static final Codec<UseRemainderComponent> CODEC = ItemStack.CODEC.xmap(UseRemainderComponent::new, UseRemainderComponent::convertInto);
/*    */   
/*    */   public ItemStack convert(ItemStack stack, int oldCount, boolean inCreative, StackInserter inserter) {
/* 15 */     if (inCreative)
/* 16 */       return stack; 
/* 17 */     if (stack.getCount() >= oldCount) {
/* 18 */       return stack;
/*    */     }
/* 20 */     ItemStack itemStack = this.convertInto.copy();
/* 21 */     if (stack.isEmpty()) {
/* 22 */       return itemStack;
/*    */     }
/* 24 */     inserter.apply(itemStack);
/* 25 */     return stack;
/*    */   } public static final PacketCodec<RegistryByteBuf, UseRemainderComponent> PACKET_CODEC = PacketCodec.tuple(ItemStack.PACKET_CODEC, UseRemainderComponent::convertInto, UseRemainderComponent::new);
/*    */   public UseRemainderComponent(ItemStack itemStack) {
/*    */     this.convertInto = itemStack;
/*    */   }
/*    */   public boolean equals(Object o) {
/* 31 */     if (this == o) return true;
/*    */     
/* 33 */     if (o == null || getClass() != o.getClass()) return false; 
/* 34 */     UseRemainderComponent useRemainderComponent = (UseRemainderComponent)o;
/* 35 */     return ItemStack.areEqual(this.convertInto, useRemainderComponent.convertInto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 42 */     return ItemStack.hashCode(this.convertInto);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/UseRemainderComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/UseRemainderComponent;
/*    */   }
/*    */   
/*    */   public ItemStack convertInto() {
/*    */     return this.convertInto;
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface StackInserter {
/*    */     void apply(ItemStack param1ItemStack);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\UseRemainderComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */