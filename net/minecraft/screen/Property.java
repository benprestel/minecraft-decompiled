/*    */ package net.minecraft.screen;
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
/*    */ public abstract class Property
/*    */ {
/*    */   private int oldValue;
/*    */   
/*    */   public static Property create(PropertyDelegate delegate, int index) {
/* 18 */     return new Property(delegate, index)
/*    */       {
/*    */         public int get() {
/* 21 */           return this.field_17308.get(this.field_17309);
/*    */         }
/*    */ 
/*    */         
/*    */         public void set(int value) {
/* 26 */           this.field_17308.set(this.field_17309, value);
/*    */         }
/*    */       };
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Property create(int[] array, int index) {
/* 35 */     return new Property(array, index)
/*    */       {
/*    */         public int get() {
/* 38 */           return this.field_17310[this.field_17311];
/*    */         }
/*    */ 
/*    */         
/*    */         public void set(int value) {
/* 43 */           this.field_17310[this.field_17311] = value;
/*    */         }
/*    */       };
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Property create() {
/* 52 */     return new Property()
/*    */       {
/*    */         private int value;
/*    */         
/*    */         public int get() {
/* 57 */           return this.value;
/*    */         }
/*    */ 
/*    */         
/*    */         public void set(int value) {
/* 62 */           this.value = value;
/*    */         }
/*    */       };
/*    */   }
/*    */ 
/*    */   
/*    */   public abstract int get();
/*    */ 
/*    */   
/*    */   public abstract void set(int paramInt);
/*    */ 
/*    */   
/*    */   public boolean hasChanged() {
/* 75 */     int i = get();
/* 76 */     boolean bl = (i != this.oldValue);
/* 77 */     this.oldValue = i;
/* 78 */     return bl;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\Property.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */