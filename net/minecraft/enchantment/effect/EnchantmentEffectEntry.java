/*    */ package net.minecraft.enchantment.effect;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import net.minecraft.util.context.ContextType;
/*    */ 
/*    */ public final class EnchantmentEffectEntry<T> extends Record {
/*    */   public static Codec<LootCondition> createRequirementsCodec(ContextType lootContextType) {
/* 15 */     return LootCondition.CODEC.validate(condition -> {
/*    */           ErrorReporter.Impl impl = new ErrorReporter.Impl();
/*    */           LootTableReporter lootTableReporter = new LootTableReporter((ErrorReporter)impl, contextType);
/*    */           condition.validate(lootTableReporter);
/*    */           return !impl.isEmpty() ? DataResult.error(()) : DataResult.success(condition);
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   private final T effect;
/*    */   
/*    */   private final Optional<LootCondition> requirements;
/*    */ 
/*    */   
/*    */   public static <T> Codec<EnchantmentEffectEntry<T>> createCodec(Codec<T> effectCodec, ContextType lootContextType) {
/* 30 */     return RecordCodecBuilder.create(instance -> instance.group((App)codec.fieldOf("effect").forGetter(EnchantmentEffectEntry::effect), (App)createRequirementsCodec(contextType).optionalFieldOf("requirements").forGetter(EnchantmentEffectEntry::requirements)).apply((Applicative)instance, EnchantmentEffectEntry::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(LootContext context) {
/* 39 */     return this.requirements.isEmpty() ? true : ((LootCondition)this.requirements.get()).test(context);
/*    */   }
/*    */   
/*    */   public EnchantmentEffectEntry(T object, Optional<LootCondition> optional) {
/*    */     this.effect = object;
/*    */     this.requirements = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/EnchantmentEffectEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/EnchantmentEffectEntry;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/EnchantmentEffectEntry<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/EnchantmentEffectEntry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/EnchantmentEffectEntry;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/EnchantmentEffectEntry<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/EnchantmentEffectEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/EnchantmentEffectEntry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/EnchantmentEffectEntry<TT;>;
/*    */   }
/*    */   
/*    */   public T effect() {
/*    */     return this.effect;
/*    */   }
/*    */   
/*    */   public Optional<LootCondition> requirements() {
/*    */     return this.requirements;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\EnchantmentEffectEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */