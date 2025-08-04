/*    */ package net.minecraft.entity.spawn;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.VariantSelectorProvider;
/*    */ 
/*    */ public final class SpawnConditionSelectors extends Record {
/*    */   private final List<VariantSelectorProvider.Selector<SpawnContext, SpawnCondition>> selectors;
/*    */   
/*    */   public SpawnConditionSelectors(List<VariantSelectorProvider.Selector<SpawnContext, SpawnCondition>> list) {
/*    */     this.selectors = list;
/*    */   }
/*    */   
/*    */   public static SpawnConditionSelectors createSingle(SpawnCondition condition, int priority) {
/* 14 */     return new SpawnConditionSelectors(VariantSelectorProvider.createSingle(condition, priority));
/*    */   }
/*    */ 
/*    */   
/* 18 */   public static final SpawnConditionSelectors EMPTY = new SpawnConditionSelectors(List.of()); public static final Codec<SpawnConditionSelectors> CODEC = VariantSelectorProvider.Selector.createCodec(SpawnCondition.CODEC).listOf().xmap(SpawnConditionSelectors::new, SpawnConditionSelectors::selectors); public static SpawnConditionSelectors createFallback(int priority) { return new SpawnConditionSelectors(VariantSelectorProvider.createFallback(priority)); }
/*    */ 
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/spawn/SpawnConditionSelectors;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/spawn/SpawnConditionSelectors;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/spawn/SpawnConditionSelectors;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/spawn/SpawnConditionSelectors;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/spawn/SpawnConditionSelectors;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/spawn/SpawnConditionSelectors;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<VariantSelectorProvider.Selector<SpawnContext, SpawnCondition>> selectors() {
/*    */     return this.selectors;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\spawn\SpawnConditionSelectors.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */