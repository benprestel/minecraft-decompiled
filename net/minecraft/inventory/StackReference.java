/*     */ package net.minecraft.inventory;
/*     */ 
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.ItemStack;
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
/*     */ public interface StackReference
/*     */ {
/*     */   public static final StackReference EMPTY = new StackReference()
/*     */     {
/*     */       public ItemStack get() {
/*  26 */         return ItemStack.EMPTY;
/*     */       }
/*     */ 
/*     */       
/*     */       public boolean set(ItemStack stack) {
/*  31 */         return false;
/*     */       }
/*     */     };
/*     */   
/*     */   static StackReference of(Supplier<ItemStack> getter, Consumer<ItemStack> setter) {
/*  36 */     return new StackReference(getter, setter)
/*     */       {
/*     */         public ItemStack get() {
/*  39 */           return this.field_51376.get();
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean set(ItemStack stack) {
/*  44 */           this.field_51377.accept(stack);
/*  45 */           return true;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static StackReference of(Inventory inventory, int index, Predicate<ItemStack> stackFilter) {
/*  57 */     return new StackReference(inventory, index, stackFilter)
/*     */       {
/*     */         public ItemStack get() {
/*  60 */           return this.field_27861.getStack(this.field_27862);
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean set(ItemStack stack) {
/*  65 */           if (!this.field_27863.test(stack)) {
/*  66 */             return false;
/*     */           }
/*  68 */           this.field_27861.setStack(this.field_27862, stack);
/*  69 */           return true;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static StackReference of(Inventory inventory, int index) {
/*  79 */     return of(inventory, index, stack -> true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static StackReference of(LivingEntity entity, EquipmentSlot slot, Predicate<ItemStack> filter) {
/*  89 */     return new StackReference(entity, slot, filter)
/*     */       {
/*     */         public ItemStack get() {
/*  92 */           return this.field_27864.getEquippedStack(this.field_27865);
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean set(ItemStack stack) {
/*  97 */           if (!this.field_27866.test(stack)) {
/*  98 */             return false;
/*     */           }
/* 100 */           this.field_27864.equipStack(this.field_27865, stack);
/* 101 */           return true;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static StackReference of(LivingEntity entity, EquipmentSlot slot) {
/* 112 */     return of(entity, slot, stack -> true);
/*     */   }
/*     */   
/*     */   ItemStack get();
/*     */   
/*     */   boolean set(ItemStack paramItemStack);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\StackReference.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */