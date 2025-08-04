/*    */ package net.minecraft.world;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Arrays;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public final class GameModeList extends Record {
/*    */   private final List<GameMode> gameModes;
/*    */   public static final GameModeList ALL = of(GameMode.values());
/*    */   
/*    */   public static GameModeList of(GameMode... gameModes) {
/* 13 */     return new GameModeList(Arrays.<GameMode>stream(gameModes).toList());
/*    */   } public static final GameModeList SURVIVAL_LIKE = of(new GameMode[] { GameMode.SURVIVAL, GameMode.ADVENTURE }); public static final Codec<GameModeList> CODEC = GameMode.CODEC.listOf().xmap(GameModeList::new, GameModeList::gameModes); public GameModeList(List<GameMode> list) {
/*    */     this.gameModes = list;
/*    */   } public boolean contains(GameMode gameMode) {
/* 17 */     return this.gameModes.contains(gameMode);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/GameModeList;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/GameModeList;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/GameModeList;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/GameModeList;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/GameModeList;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/GameModeList;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<GameMode> gameModes() {
/*    */     return this.gameModes;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\GameModeList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */