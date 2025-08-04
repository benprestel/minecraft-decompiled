/*    */ package net.minecraft.inventory;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.IntList;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public interface SlotRange extends StringIdentifiable {
/*    */   IntList getSlotIds();
/*    */   
/*    */   default int getSlotCount() {
/* 10 */     return getSlotIds().size();
/*    */   }
/*    */   
/*    */   static SlotRange create(String name, IntList slotIds) {
/* 14 */     return new SlotRange(slotIds, name)
/*    */       {
/*    */         public IntList getSlotIds() {
/* 17 */           return this.field_49742;
/*    */         }
/*    */ 
/*    */         
/*    */         public String asString() {
/* 22 */           return this.field_49743;
/*    */         }
/*    */         
/*    */         public String toString() {
/* 26 */           return this.field_49743;
/*    */         }
/*    */       };
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\SlotRange.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */