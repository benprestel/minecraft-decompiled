/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import net.minecraft.component.ComponentChanges;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import org.apache.commons.lang3.mutable.MutableObject;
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
/*    */   implements ItemStringReader.Callbacks
/*    */ {
/*    */   null(ItemStringReader itemStringReader, MutableObject mutableObject, ComponentChanges.Builder builder) {}
/*    */   
/*    */   public void onItem(RegistryEntry<Item> item) {
/* 77 */     this.field_48956.setValue(item);
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> void onComponentAdded(ComponentType<T> type, T value) {
/* 82 */     this.field_49571.add(type, value);
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> void onComponentRemoved(ComponentType<T> type) {
/* 87 */     this.field_49571.remove(type);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemStringReader$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */