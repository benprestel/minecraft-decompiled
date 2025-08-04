/*    */ package net.minecraft.loot;
/*    */ 
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.ChargedProjectilesComponent;
/*    */ import net.minecraft.item.ItemStack;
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
/*    */   implements ContainerComponentModifier<ChargedProjectilesComponent>
/*    */ {
/*    */   public ComponentType<ChargedProjectilesComponent> getComponentType() {
/* 58 */     return DataComponentTypes.CHARGED_PROJECTILES;
/*    */   }
/*    */   
/*    */   public ChargedProjectilesComponent getDefault() {
/* 62 */     return ChargedProjectilesComponent.DEFAULT;
/*    */   }
/*    */   
/*    */   public Stream<ItemStack> stream(ChargedProjectilesComponent chargedProjectilesComponent) {
/* 66 */     return chargedProjectilesComponent.getProjectiles().stream();
/*    */   }
/*    */   
/*    */   public ChargedProjectilesComponent apply(ChargedProjectilesComponent chargedProjectilesComponent, Stream<ItemStack> stream) {
/* 70 */     return ChargedProjectilesComponent.of(stream.toList());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\ContainerComponentModifiers$3.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */