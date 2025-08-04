/*    */ package net.minecraft.world.gen.stateprovider;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*    */ 
/*    */ public final class PredicatedStateProvider extends Record {
/*    */   private final BlockStateProvider fallback;
/*    */   private final List<Rule> rules;
/*    */   public static final Codec<PredicatedStateProvider> CODEC;
/*    */   
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockStateProvider.TYPE_CODEC.fieldOf("fallback").forGetter(PredicatedStateProvider::fallback), (App)Rule.CODEC.listOf().fieldOf("rules").forGetter(PredicatedStateProvider::rules)).apply((Applicative)instance, PredicatedStateProvider::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static PredicatedStateProvider of(BlockStateProvider stateProvider) {
/* 23 */     return new PredicatedStateProvider(stateProvider, List.of());
/*    */   }
/*    */   
/*    */   public static PredicatedStateProvider of(Block block) {
/* 27 */     return of(BlockStateProvider.of(block));
/*    */   }
/*    */   public PredicatedStateProvider(BlockStateProvider blockStateProvider, List<Rule> list) { this.fallback = blockStateProvider;
/*    */     this.rules = list; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 31 */     //   0	7	0	this	Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider; } public BlockState getBlockState(StructureWorldAccess world, Random random, BlockPos pos) { for (Rule rule : this.rules) {
/* 32 */       if (rule.ifTrue().test(world, pos)) {
/* 33 */         return rule.then().get(random, pos);
/*    */       }
/*    */     } 
/*    */     
/* 37 */     return this.fallback.get(random, pos); } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object; } public BlockStateProvider fallback() { return this.fallback; } public List<Rule> rules() {
/*    */     return this.rules;
/*    */   } public static final class Rule extends Record
/*    */   {
/*    */     static {
/* 42 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockPredicate.BASE_CODEC.fieldOf("if_true").forGetter(Rule::ifTrue), (App)BlockStateProvider.TYPE_CODEC.fieldOf("then").forGetter(Rule::then)).apply((Applicative)instance, Rule::new));
/*    */     }
/*    */     
/*    */     private final BlockPredicate ifTrue;
/*    */     private final BlockStateProvider then;
/*    */     public static final Codec<Rule> CODEC;
/*    */     
/*    */     public Rule(BlockPredicate blockPredicate, BlockStateProvider blockStateProvider) {
/*    */       this.ifTrue = blockPredicate;
/*    */       this.then = blockStateProvider;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/world/gen/stateprovider/PredicatedStateProvider$Rule;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public BlockPredicate ifTrue() {
/*    */       return this.ifTrue;
/*    */     }
/*    */     
/*    */     public BlockStateProvider then() {
/*    */       return this.then;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\stateprovider\PredicatedStateProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */