/*    */ package net.minecraft.loot;
/*    */ 
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.ContainerComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements ContainerComponentModifier<ContainerComponent>
/*    */ {
/*    */   public ComponentType<ContainerComponent> getComponentType() {
/* 20 */     return DataComponentTypes.CONTAINER;
/*    */   }
/*    */   
/*    */   public Stream<ItemStack> stream(ContainerComponent containerComponent) {
/* 24 */     return containerComponent.stream();
/*    */   }
/*    */   
/*    */   public ContainerComponent getDefault() {
/* 28 */     return ContainerComponent.DEFAULT;
/*    */   }
/*    */   
/*    */   public ContainerComponent apply(ContainerComponent containerComponent, Stream<ItemStack> stream) {
/* 32 */     return ContainerComponent.fromStacks(stream.toList());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\ContainerComponentModifiers$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */