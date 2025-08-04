/*    */ package net.minecraft.dialog.action;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtString;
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
/*    */ class null
/*    */   implements DialogAction.ValueGetter
/*    */ {
/*    */   null(Supplier supplier) {}
/*    */   
/*    */   public String get() {
/* 48 */     return this.field_60975.get();
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtElement getAsNbt() {
/* 53 */     return (NbtElement)NbtString.of(this.field_60975.get());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\action\DialogAction$ValueGetter$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */