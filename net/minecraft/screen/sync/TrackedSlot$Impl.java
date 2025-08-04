/*    */ package net.minecraft.screen.sync;
/*    */ 
/*    */ import net.minecraft.item.ItemStack;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ public class Impl
/*    */   implements TrackedSlot
/*    */ {
/*    */   private final ComponentChangesHash.ComponentHasher hasher;
/*    */   @Nullable
/*    */   private ItemStack receivedStack;
/*    */   @Nullable
/*    */   private ItemStackHash receivedHash;
/*    */   
/*    */   public Impl(ComponentChangesHash.ComponentHasher hasher) {
/* 36 */     this.receivedStack = null; this.receivedHash = null; this.hasher = hasher;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setReceivedStack(ItemStack receivedStack) {
/* 41 */     this.receivedStack = receivedStack.copy();
/* 42 */     this.receivedHash = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setReceivedHash(ItemStackHash receivedHash) {
/* 47 */     this.receivedStack = null;
/* 48 */     this.receivedHash = receivedHash;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isInSync(ItemStack actualStack) {
/* 53 */     if (this.receivedStack != null)
/* 54 */       return ItemStack.areEqual(this.receivedStack, actualStack); 
/* 55 */     if (this.receivedHash != null && this.receivedHash.hashEquals(actualStack, this.hasher)) {
/* 56 */       this.receivedStack = actualStack.copy();
/* 57 */       return true;
/*    */     } 
/* 59 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void copyFrom(Impl slot) {
/* 64 */     this.receivedStack = slot.receivedStack;
/* 65 */     this.receivedHash = slot.receivedHash;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\sync\TrackedSlot$Impl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */