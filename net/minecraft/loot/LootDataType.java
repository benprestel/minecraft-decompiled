/*    */ package net.minecraft.loot;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContextAware;
/*    */ import net.minecraft.loot.function.LootFunction;
/*    */ import net.minecraft.loot.function.LootFunctionTypes;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ 
/*    */ public final class LootDataType<T> extends Record {
/*    */   private final RegistryKey<Registry<T>> registryKey;
/*    */   private final Codec<T> codec;
/*    */   private final Validator<T> validator;
/*    */   
/*    */   public void validate(LootTableReporter reporter, RegistryKey<T> key, T value) {
/* 20 */     this.validator.run(reporter, key, value);
/*    */   }
/*    */   public static final LootDataType<LootCondition> PREDICATES = new LootDataType(RegistryKeys.PREDICATE, LootCondition.CODEC, (Validator)simpleValidator()); public static final LootDataType<LootFunction> ITEM_MODIFIERS = new LootDataType(RegistryKeys.ITEM_MODIFIER, LootFunctionTypes.CODEC, (Validator)simpleValidator()); public static final LootDataType<LootTable> LOOT_TABLES = new LootDataType(RegistryKeys.LOOT_TABLE, (Codec)LootTable.CODEC, (Validator)tableValidator());
/*    */   public static Stream<LootDataType<?>> stream() {
/* 24 */     return Stream.of((LootDataType<?>[])new LootDataType[] { PREDICATES, ITEM_MODIFIERS, LOOT_TABLES });
/*    */   }
/*    */   
/*    */   private static <T extends LootContextAware> Validator<T> simpleValidator() {
/* 28 */     return (reporter, key, value) -> value.validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.LootTableContext(key), key));
/*    */   }
/*    */   
/*    */   private static Validator<LootTable> tableValidator() {
/* 32 */     return (reporter, key, value) -> value.validate(reporter.withContextType(value.getType()).makeChild((ErrorReporter.Context)new ErrorReporter.LootTableContext(key), key));
/*    */   }
/*    */   
/*    */   public LootDataType(RegistryKey<Registry<T>> registryKey, Codec<T> codec, Validator<T> validator) {
/*    */     this.registryKey = registryKey;
/*    */     this.codec = codec;
/*    */     this.validator = validator;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/LootDataType;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/LootDataType;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/loot/LootDataType<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/LootDataType;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/LootDataType;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/loot/LootDataType<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/LootDataType;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/LootDataType;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/loot/LootDataType<TT;>;
/*    */   }
/*    */   
/*    */   public RegistryKey<Registry<T>> registryKey() {
/*    */     return this.registryKey;
/*    */   }
/*    */   
/*    */   public Codec<T> codec() {
/*    */     return this.codec;
/*    */   }
/*    */   
/*    */   public Validator<T> validator() {
/*    */     return this.validator;
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface Validator<T> {
/*    */     void run(LootTableReporter param1LootTableReporter, RegistryKey<T> param1RegistryKey, T param1T);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\LootDataType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */