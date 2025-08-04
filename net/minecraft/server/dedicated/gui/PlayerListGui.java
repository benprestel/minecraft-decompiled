/*    */ package net.minecraft.server.dedicated.gui;
/*    */ 
/*    */ import java.util.Vector;
/*    */ import javax.swing.JList;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class PlayerListGui extends JList<String> {
/*    */   private final MinecraftServer server;
/*    */   private int tick;
/*    */   
/*    */   public PlayerListGui(MinecraftServer server) {
/* 13 */     this.server = server;
/* 14 */     server.addServerGuiTickable(this::tick);
/*    */   }
/*    */   
/*    */   public void tick() {
/* 18 */     if (this.tick++ % 20 == 0) {
/* 19 */       Vector<String> vector = new Vector<>();
/*    */       
/* 21 */       for (int i = 0; i < this.server.getPlayerManager().getPlayerList().size(); i++) {
/* 22 */         vector.add(((ServerPlayerEntity)this.server.getPlayerManager().getPlayerList().get(i)).getGameProfile().getName());
/*    */       }
/*    */       
/* 25 */       setListData(vector);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\gui\PlayerListGui.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */