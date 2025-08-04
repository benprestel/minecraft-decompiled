/*    */ package net.minecraft.server.dedicated.gui;
/*    */ 
/*    */ import java.awt.event.WindowAdapter;
/*    */ import java.awt.event.WindowEvent;
/*    */ import javax.swing.JFrame;
/*    */ import net.minecraft.server.dedicated.MinecraftDedicatedServer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends WindowAdapter
/*    */ {
/*    */   null(DedicatedServerGui dedicatedServerGui, JFrame jFrame, MinecraftDedicatedServer minecraftDedicatedServer) {}
/*    */   
/*    */   public void windowClosing(WindowEvent event) {
/* 58 */     if (!this.field_16857.stopped.getAndSet(true)) {
/* 59 */       this.field_16856.setTitle("Minecraft server - shutting down!");
/* 60 */       this.field_13841.stop(true);
/* 61 */       this.field_16857.runStopTasks();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\gui\DedicatedServerGui$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */