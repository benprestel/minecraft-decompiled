/*    */ package net.minecraft.predicate.item;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.BundleContentsComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.predicate.collection.CollectionPredicate;
/*    */ import net.minecraft.predicate.component.ComponentSubPredicate;
/*    */ 
/*    */ public final class BundleContentsPredicate extends Record implements ComponentSubPredicate<BundleContentsComponent> {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)CollectionPredicate.createCodec(ItemPredicate.CODEC).optionalFieldOf("items").forGetter(BundleContentsPredicate::items)).apply((Applicative)instance, BundleContentsPredicate::new));
/*    */   }
/*    */   private final Optional<CollectionPredicate<ItemStack, ItemPredicate>> items;
/*    */   public static final Codec<BundleContentsPredicate> CODEC;
/*    */   
/*    */   public ComponentType<BundleContentsComponent> getComponentType() {
/* 21 */     return DataComponentTypes.BUNDLE_CONTENTS;
/*    */   }
/*    */   
/*    */   public boolean test(BundleContentsComponent bundleContentsComponent) {
/* 25 */     return !(this.items.isPresent() && !((CollectionPredicate)this.items.get()).test(bundleContentsComponent.iterate()));
/*    */   }
/*    */   
/*    */   public BundleContentsPredicate(Optional<CollectionPredicate<ItemStack, ItemPredicate>> optional) {
/*    */     this.items = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/BundleContentsPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/BundleContentsPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/BundleContentsPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/BundleContentsPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/BundleContentsPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/BundleContentsPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<CollectionPredicate<ItemStack, ItemPredicate>> items() {
/*    */     return this.items;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\BundleContentsPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */