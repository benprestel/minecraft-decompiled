/*    */ package net.minecraft.predicate.entity;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import it.unimi.dsi.fastutil.ints.IntList;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.inventory.SlotRange;
/*    */ import net.minecraft.inventory.SlotRanges;
/*    */ import net.minecraft.inventory.StackReference;
/*    */ import net.minecraft.predicate.item.ItemPredicate;
/*    */ 
/*    */ public final class SlotsPredicate extends Record {
/*    */   private final Map<SlotRange, ItemPredicate> slots;
/*    */   
/*    */   public boolean matches(Entity entity) {
/* 17 */     for (Map.Entry<SlotRange, ItemPredicate> entry : this.slots.entrySet()) {
/* 18 */       if (!matches(entity, entry.getValue(), ((SlotRange)entry.getKey()).getSlotIds())) {
/* 19 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 23 */     return true;
/*    */   } public static final Codec<SlotsPredicate> CODEC = Codec.unboundedMap(SlotRanges.CODEC, ItemPredicate.CODEC).xmap(SlotsPredicate::new, SlotsPredicate::slots); public SlotsPredicate(Map<SlotRange, ItemPredicate> map) {
/*    */     this.slots = map;
/*    */   } private static boolean matches(Entity entity, ItemPredicate itemPredicate, IntList slotIds) {
/* 27 */     for (int i = 0; i < slotIds.size(); i++) {
/* 28 */       int j = slotIds.getInt(i);
/* 29 */       StackReference stackReference = entity.getStackReference(j);
/* 30 */       if (itemPredicate.test(stackReference.get())) {
/* 31 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 35 */     return false;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/SlotsPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/SlotsPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/SlotsPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/SlotsPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/SlotsPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/SlotsPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Map<SlotRange, ItemPredicate> slots() {
/*    */     return this.slots;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\SlotsPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */