/*    */ package net.minecraft.predicate.item;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*    */ import net.minecraft.predicate.component.ComponentSubPredicate;
/*    */ 
/*    */ public abstract class EnchantmentsPredicate implements ComponentSubPredicate<ItemEnchantmentsComponent> {
/*    */   private final List<EnchantmentPredicate> enchantments;
/*    */   
/*    */   protected EnchantmentsPredicate(List<EnchantmentPredicate> enchantments) {
/* 15 */     this.enchantments = enchantments;
/*    */   }
/*    */   
/*    */   public static <T extends EnchantmentsPredicate> Codec<T> createCodec(Function<List<EnchantmentPredicate>, T> predicateFunction) {
/* 19 */     return EnchantmentPredicate.CODEC.listOf().xmap(predicateFunction, EnchantmentsPredicate::getEnchantments);
/*    */   }
/*    */   
/*    */   protected List<EnchantmentPredicate> getEnchantments() {
/* 23 */     return this.enchantments;
/*    */   }
/*    */   
/*    */   public boolean test(ItemEnchantmentsComponent itemEnchantmentsComponent) {
/* 27 */     for (EnchantmentPredicate enchantmentPredicate : this.enchantments) {
/* 28 */       if (!enchantmentPredicate.test(itemEnchantmentsComponent)) {
/* 29 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 33 */     return true;
/*    */   }
/*    */   
/*    */   public static Enchantments enchantments(List<EnchantmentPredicate> enchantments) {
/* 37 */     return new Enchantments(enchantments);
/*    */   }
/*    */   
/*    */   public static StoredEnchantments storedEnchantments(List<EnchantmentPredicate> storedEnchantments) {
/* 41 */     return new StoredEnchantments(storedEnchantments);
/*    */   }
/*    */   
/*    */   public static class Enchantments extends EnchantmentsPredicate {
/*    */     public static final Codec<Enchantments> CODEC = createCodec(Enchantments::new);
/*    */     
/*    */     protected Enchantments(List<EnchantmentPredicate> list) {
/* 48 */       super(list);
/*    */     }
/*    */ 
/*    */     
/*    */     public ComponentType<ItemEnchantmentsComponent> getComponentType() {
/* 53 */       return DataComponentTypes.ENCHANTMENTS;
/*    */     }
/*    */   }
/*    */   
/*    */   public static class StoredEnchantments extends EnchantmentsPredicate {
/*    */     public static final Codec<StoredEnchantments> CODEC = createCodec(StoredEnchantments::new);
/*    */     
/*    */     protected StoredEnchantments(List<EnchantmentPredicate> list) {
/* 61 */       super(list);
/*    */     }
/*    */ 
/*    */     
/*    */     public ComponentType<ItemEnchantmentsComponent> getComponentType() {
/* 66 */       return DataComponentTypes.STORED_ENCHANTMENTS;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\EnchantmentsPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */