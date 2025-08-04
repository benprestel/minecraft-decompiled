/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import net.minecraft.command.EntitySelector;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SelectorBacked
/*     */   implements GameProfileArgumentType.GameProfileArgument
/*     */ {
/*     */   private final EntitySelector selector;
/*     */   
/*     */   public SelectorBacked(EntitySelector selector) {
/* 102 */     this.selector = selector;
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<GameProfile> getNames(ServerCommandSource serverCommandSource) throws CommandSyntaxException {
/* 107 */     List<ServerPlayerEntity> list = this.selector.getPlayers(serverCommandSource);
/* 108 */     if (list.isEmpty()) {
/* 109 */       throw EntityArgumentType.PLAYER_NOT_FOUND_EXCEPTION.create();
/*     */     }
/* 111 */     List<GameProfile> list2 = Lists.newArrayList();
/*     */     
/* 113 */     for (ServerPlayerEntity serverPlayerEntity : list) {
/* 114 */       list2.add(serverPlayerEntity.getGameProfile());
/*     */     }
/*     */     
/* 117 */     return list2;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\GameProfileArgumentType$SelectorBacked.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */