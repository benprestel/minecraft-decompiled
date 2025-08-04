/*    */ package net.minecraft.loot;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.BundleContentsComponent;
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
/*    */ class null
/*    */   implements ContainerComponentModifier<BundleContentsComponent>
/*    */ {
/*    */   public ComponentType<BundleContentsComponent> getComponentType() {
/* 38 */     return DataComponentTypes.BUNDLE_CONTENTS;
/*    */   }
/*    */   
/*    */   public BundleContentsComponent getDefault() {
/* 42 */     return BundleContentsComponent.DEFAULT;
/*    */   }
/*    */   
/*    */   public Stream<ItemStack> stream(BundleContentsComponent bundleContentsComponent) {
/* 46 */     return bundleContentsComponent.stream();
/*    */   }
/*    */   
/*    */   public BundleContentsComponent apply(BundleContentsComponent bundleContentsComponent, Stream<ItemStack> stream) {
/* 50 */     BundleContentsComponent.Builder builder = (new BundleContentsComponent.Builder(bundleContentsComponent)).clear();
/* 51 */     Objects.requireNonNull(builder); stream.forEach(builder::add);
/* 52 */     return builder.build();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\ContainerComponentModifiers$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */