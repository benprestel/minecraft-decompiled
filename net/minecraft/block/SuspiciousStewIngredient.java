/*    */ package net.minecraft.block;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.component.type.SuspiciousStewEffectsComponent;
/*    */ import net.minecraft.item.BlockItem;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.registry.Registries;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface SuspiciousStewIngredient
/*    */ {
/*    */   static List<SuspiciousStewIngredient> getAll() {
/* 16 */     return (List<SuspiciousStewIngredient>)Registries.ITEM.stream().map(SuspiciousStewIngredient::of).filter(Objects::nonNull).collect(Collectors.toList());
/*    */   }
/*    */   SuspiciousStewEffectsComponent getStewEffects();
/*    */   @Nullable
/*    */   static SuspiciousStewIngredient of(ItemConvertible item) {
/* 21 */     Item item2 = item.asItem(); if (item2 instanceof BlockItem) { BlockItem blockItem = (BlockItem)item2; Block block = blockItem.getBlock(); if (block instanceof SuspiciousStewIngredient) { SuspiciousStewIngredient suspiciousStewIngredient = (SuspiciousStewIngredient)block;
/* 22 */         return suspiciousStewIngredient; }
/*    */        }
/* 24 */      Item item1 = item.asItem(); return (item1 instanceof SuspiciousStewIngredient) ? (SuspiciousStewIngredient)item1 : null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SuspiciousStewIngredient.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */