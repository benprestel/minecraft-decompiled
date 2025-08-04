/*    */ package net.minecraft.predicate.item;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.ItemEnchantmentsComponent;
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
/*    */ public class StoredEnchantments
/*    */   extends EnchantmentsPredicate
/*    */ {
/*    */   public static final Codec<StoredEnchantments> CODEC = createCodec(StoredEnchantments::new);
/*    */   
/*    */   protected StoredEnchantments(List<EnchantmentPredicate> list) {
/* 61 */     super(list);
/*    */   }
/*    */ 
/*    */   
/*    */   public ComponentType<ItemEnchantmentsComponent> getComponentType() {
/* 66 */     return DataComponentTypes.STORED_ENCHANTMENTS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\EnchantmentsPredicate$StoredEnchantments.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */