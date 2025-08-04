/*    */ package net.minecraft.item;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.Hash;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet;
/*    */ import java.util.Set;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ItemStackSet {
/*    */   private static final Hash.Strategy<? super ItemStack> HASH_STRATEGY = new Hash.Strategy<ItemStack>() {
/*    */       public int hashCode(@Nullable ItemStack itemStack) {
/* 11 */         return ItemStack.hashCode(itemStack);
/*    */       }
/*    */       
/*    */       public boolean equals(@Nullable ItemStack itemStack, @Nullable ItemStack itemStack2) {
/* 15 */         return (itemStack == itemStack2 || (itemStack != null && itemStack2 != null && itemStack.isEmpty() == itemStack2.isEmpty() && ItemStack.areItemsAndComponentsEqual(itemStack, itemStack2)));
/*    */       }
/*    */     };
/*    */ 
/*    */   
/*    */   public static Set<ItemStack> create() {
/* 21 */     return (Set<ItemStack>)new ObjectLinkedOpenCustomHashSet(HASH_STRATEGY);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ItemStackSet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */