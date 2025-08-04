/*    */ package net.minecraft.world.gen.stateprovider;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*    */ 
/*    */ public final class Rule
/*    */   extends Record {
/*    */   private final BlockPredicate ifTrue;
/*    */   private final BlockStateProvider then;
/*    */   public static final Codec<Rule> CODEC;
/*    */   
/*    */   public Rule(BlockPredicate blockPredicate, BlockStateProvider blockStateProvider) {
/*    */     this.ifTrue = blockPredicate;
/*    */     this.then = blockStateProvider;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPredicate ifTrue() {
/*    */     return this.ifTrue;
/*    */   }
/*    */   
/*    */   public BlockStateProvider then() {
/*    */     return this.then;
/*    */   }
/*    */   
/*    */   static {
/* 42 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockPredicate.BASE_CODEC.fieldOf("if_true").forGetter(Rule::ifTrue), (App)BlockStateProvider.TYPE_CODEC.fieldOf("then").forGetter(Rule::then)).apply((Applicative)instance, Rule::new));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\stateprovider\PredicatedStateProvider$Rule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */