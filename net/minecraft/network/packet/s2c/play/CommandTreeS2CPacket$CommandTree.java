/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.tree.CommandNode;
/*     */ import com.mojang.brigadier.tree.RootCommandNode;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.command.CommandRegistryAccess;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class CommandTree<S>
/*     */ {
/*     */   private final CommandRegistryAccess commandRegistryAccess;
/*     */   private final CommandTreeS2CPacket.NodeFactory<S> nodeFactory;
/*     */   private final List<CommandTreeS2CPacket.CommandNodeData> nodeDatas;
/*     */   private final List<CommandNode<S>> nodes;
/*     */   
/*     */   CommandTree(CommandRegistryAccess commandRegistryAccess, CommandTreeS2CPacket.NodeFactory<S> nodeFactory, List<CommandTreeS2CPacket.CommandNodeData> nodeDatas) {
/* 280 */     this.commandRegistryAccess = commandRegistryAccess;
/* 281 */     this.nodeFactory = nodeFactory;
/* 282 */     this.nodeDatas = nodeDatas;
/* 283 */     ObjectArrayList<CommandNode<S>> objectArrayList = new ObjectArrayList();
/* 284 */     objectArrayList.size(nodeDatas.size());
/* 285 */     this.nodes = (List<CommandNode<S>>)objectArrayList;
/*     */   }
/*     */   
/*     */   public CommandNode<S> getNode(int index) {
/* 289 */     CommandNode<S> commandNode2, commandNode = this.nodes.get(index);
/* 290 */     if (commandNode != null) {
/* 291 */       return commandNode;
/*     */     }
/* 293 */     CommandTreeS2CPacket.CommandNodeData commandNodeData = this.nodeDatas.get(index);
/*     */     
/* 295 */     if (commandNodeData.suggestableNode == null) {
/* 296 */       RootCommandNode rootCommandNode = new RootCommandNode();
/*     */     } else {
/* 298 */       ArgumentBuilder<S, ?> argumentBuilder = commandNodeData.suggestableNode.createArgumentBuilder(this.commandRegistryAccess, this.nodeFactory);
/* 299 */       if ((commandNodeData.flags & 0x8) != 0) {
/* 300 */         argumentBuilder.redirect(getNode(commandNodeData.redirectNodeIndex));
/*     */       }
/*     */       
/* 303 */       boolean bl = ((commandNodeData.flags & 0x4) != 0);
/* 304 */       boolean bl2 = ((commandNodeData.flags & 0x20) != 0);
/* 305 */       commandNode2 = this.nodeFactory.modifyNode(argumentBuilder, bl, bl2).build();
/*     */     } 
/*     */     
/* 308 */     this.nodes.set(index, commandNode2);
/*     */     
/* 310 */     for (int i : commandNodeData.childNodeIndices) {
/* 311 */       CommandNode<S> commandNode3 = getNode(i);
/* 312 */       if (!(commandNode3 instanceof RootCommandNode)) {
/* 313 */         commandNode2.addChild(commandNode3);
/*     */       }
/*     */     } 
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
/* 331 */     return commandNode2;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\CommandTreeS2CPacket$CommandTree.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */