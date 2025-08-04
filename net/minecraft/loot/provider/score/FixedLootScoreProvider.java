/*    */ package net.minecraft.loot.provider.score;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Set;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.scoreboard.ScoreHolder;
/*    */ 
/*    */ public final class FixedLootScoreProvider extends Record implements LootScoreProvider {
/*    */   private final String name;
/*    */   
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.fieldOf("name").forGetter(FixedLootScoreProvider::name)).apply((Applicative)instance, FixedLootScoreProvider::new));
/*    */   }
/*    */   public static final MapCodec<FixedLootScoreProvider> CODEC;
/*    */   public static LootScoreProvider create(String name) {
/* 17 */     return new FixedLootScoreProvider(name);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootScoreProviderType getType() {
/* 22 */     return LootScoreProviderTypes.FIXED;
/*    */   }
/*    */ 
/*    */   
/*    */   public ScoreHolder getScoreHolder(LootContext context) {
/* 27 */     return ScoreHolder.fromName(this.name);
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getRequiredParameters() {
/* 32 */     return Set.of();
/*    */   }
/*    */   
/*    */   public FixedLootScoreProvider(String name) {
/*    */     this.name = name;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/provider/score/FixedLootScoreProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/score/FixedLootScoreProvider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/provider/score/FixedLootScoreProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/score/FixedLootScoreProvider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/provider/score/FixedLootScoreProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/provider/score/FixedLootScoreProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String name() {
/*    */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\score\FixedLootScoreProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */