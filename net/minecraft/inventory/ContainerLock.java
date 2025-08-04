/*    */ package net.minecraft.inventory;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.predicate.item.ItemPredicate;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ 
/*    */ 
/*    */ public final class ContainerLock
/*    */   extends Record
/*    */ {
/*    */   private final ItemPredicate predicate;
/*    */   public static final ContainerLock EMPTY = new ContainerLock(ItemPredicate.Builder.create().build());
/*    */   public static final Codec<ContainerLock> CODEC = ItemPredicate.CODEC.xmap(ContainerLock::new, ContainerLock::predicate);
/*    */   public static final String LOCK_KEY = "lock";
/*    */   
/*    */   public ContainerLock(ItemPredicate itemPredicate) {
/*    */     this.predicate = itemPredicate;
/*    */   }
/*    */   
/*    */   public boolean canOpen(ItemStack stack) {
/* 24 */     return this.predicate.test(stack);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void write(WriteView view) {
/* 31 */     if (this != EMPTY) {
/* 32 */       view.put("lock", CODEC, this);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ContainerLock read(ReadView view) {
/* 42 */     return view.read("lock", CODEC).orElse(EMPTY);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/inventory/ContainerLock;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/inventory/ContainerLock;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/inventory/ContainerLock;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/inventory/ContainerLock;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/inventory/ContainerLock;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/inventory/ContainerLock;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ItemPredicate predicate() {
/*    */     return this.predicate;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\ContainerLock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */