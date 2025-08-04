/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.mojang.brigadier.suggestion.SuggestionProvider;
/*     */ import com.mojang.brigadier.tree.ArgumentCommandNode;
/*     */ import com.mojang.brigadier.tree.CommandNode;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.PermissionLevelPredicate;
/*     */ import net.minecraft.command.suggestion.SuggestionProviders;
/*     */ import net.minecraft.network.packet.s2c.play.CommandTreeS2CPacket;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ class null
/*     */   implements CommandTreeS2CPacket.CommandNodeInspector<ServerCommandSource>
/*     */ {
/*     */   @Nullable
/*     */   public Identifier getSuggestionProviderId(ArgumentCommandNode<ServerCommandSource, ?> node) {
/*  91 */     SuggestionProvider<ServerCommandSource> suggestionProvider = node.getCustomSuggestions();
/*  92 */     return (suggestionProvider != null) ? SuggestionProviders.computeId(suggestionProvider) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isExecutable(CommandNode<ServerCommandSource> node) {
/*  97 */     return (node.getCommand() != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasRequiredLevel(CommandNode<ServerCommandSource> node) {
/* 102 */     Predicate predicate = node.getRequirement(); if (predicate instanceof PermissionLevelPredicate) { PermissionLevelPredicate<?> permissionLevelPredicate = (PermissionLevelPredicate)predicate; if (permissionLevelPredicate.requiredLevel() > 0); }  return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\CommandManager$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */