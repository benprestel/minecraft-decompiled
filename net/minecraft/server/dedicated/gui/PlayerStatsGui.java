/*    */ package net.minecraft.server.dedicated.gui;
/*    */ import java.awt.Color;
/*    */ import java.awt.Dimension;
/*    */ import java.awt.Graphics;
/*    */ import java.awt.event.ActionEvent;
/*    */ import java.text.DecimalFormat;
/*    */ import java.text.DecimalFormatSymbols;
/*    */ import java.util.Locale;
/*    */ import javax.swing.JComponent;
/*    */ import javax.swing.Timer;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.util.TimeHelper;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class PlayerStatsGui extends JComponent {
/*    */   static {
/* 17 */     AVG_TICK_FORMAT = (DecimalFormat)Util.make(new DecimalFormat("########0.000"), decimalFormat -> decimalFormat.setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(Locale.ROOT)));
/*    */   }
/*    */ 
/*    */   
/*    */   private static final DecimalFormat AVG_TICK_FORMAT;
/*    */   private final int[] memoryUsePercentage;
/*    */   private int memoryUsePercentagePos;
/*    */   
/*    */   public PlayerStatsGui(MinecraftServer server) {
/* 26 */     this.memoryUsePercentage = new int[256]; this.lines = new String[11]; this.server = server;
/* 27 */     setPreferredSize(new Dimension(456, 246));
/* 28 */     setMinimumSize(new Dimension(456, 246));
/* 29 */     setMaximumSize(new Dimension(456, 246));
/* 30 */     this.timer = new Timer(500, event -> update());
/* 31 */     this.timer.start();
/* 32 */     setBackground(Color.BLACK);
/*    */   }
/*    */   private final String[] lines; private final MinecraftServer server; private final Timer timer;
/*    */   private void update() {
/* 36 */     long l = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
/* 37 */     this.lines[0] = "Memory use: " + l / 1024L / 1024L + " mb (" + Runtime.getRuntime().freeMemory() * 100L / Runtime.getRuntime().maxMemory() + "% free)";
/* 38 */     this.lines[1] = "Avg tick: " + AVG_TICK_FORMAT.format(this.server.getAverageNanosPerTick() / TimeHelper.MILLI_IN_NANOS) + " ms";
/* 39 */     this.memoryUsePercentage[this.memoryUsePercentagePos++ & 0xFF] = (int)(l * 100L / Runtime.getRuntime().maxMemory());
/* 40 */     repaint();
/*    */   }
/*    */   
/*    */   public void paint(Graphics graphics) {
/* 44 */     graphics.setColor(new Color(16777215));
/* 45 */     graphics.fillRect(0, 0, 456, 246);
/*    */     int i;
/* 47 */     for (i = 0; i < 256; i++) {
/* 48 */       int j = this.memoryUsePercentage[i + this.memoryUsePercentagePos & 0xFF];
/* 49 */       graphics.setColor(new Color(j + 28 << 16));
/* 50 */       graphics.fillRect(i, 100 - j, 1, j);
/*    */     } 
/*    */     
/* 53 */     graphics.setColor(Color.BLACK);
/*    */     
/* 55 */     for (i = 0; i < this.lines.length; i++) {
/* 56 */       String string = this.lines[i];
/* 57 */       if (string != null) {
/* 58 */         graphics.drawString(string, 32, 116 + i * 16);
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   public void stop() {
/* 64 */     this.timer.stop();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\gui\PlayerStatsGui.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */