/*    */ package net.minecraft.loot.provider.score;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Set;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.scoreboard.ScoreHolder;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class ContextLootScoreProvider extends Record implements LootScoreProvider {
/*    */   private final LootContext.EntityTarget target;
/* 14 */   public static final Codec<ContextLootScoreProvider> INLINE_CODEC = LootContext.EntityTarget.CODEC.xmap(ContextLootScoreProvider::new, ContextLootScoreProvider::target); public static final MapCodec<ContextLootScoreProvider> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)LootContext.EntityTarget.CODEC.fieldOf("target").forGetter(ContextLootScoreProvider::target)).apply((Applicative)instance, ContextLootScoreProvider::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static LootScoreProvider create(LootContext.EntityTarget target) {
/* 21 */     return new ContextLootScoreProvider(target);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootScoreProviderType getType() {
/* 26 */     return LootScoreProviderTypes.CONTEXT;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public ScoreHolder getScoreHolder(LootContext context) {
/* 32 */     return (ScoreHolder)context.get(this.target.getParameter());
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getRequiredParameters() {
/* 37 */     return Set.of(this.target.getParameter());
/*    */   }
/*    */   
/*    */   public ContextLootScoreProvider(LootContext.EntityTarget target) {
/*    */     this.target = target;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/provider/score/ContextLootScoreProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/score/ContextLootScoreProvider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/provider/score/ContextLootScoreProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/score/ContextLootScoreProvider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/provider/score/ContextLootScoreProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/provider/score/ContextLootScoreProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public LootContext.EntityTarget target() {
/*    */     return this.target;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\score\ContextLootScoreProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */