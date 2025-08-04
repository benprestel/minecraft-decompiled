/*     */ package net.minecraft.server.dedicated.gui;
/*     */ import com.mojang.logging.LogQueues;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.awt.BorderLayout;
/*     */ import java.awt.Component;
/*     */ import java.awt.Dimension;
/*     */ import java.awt.Font;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.FocusAdapter;
/*     */ import java.awt.event.FocusEvent;
/*     */ import java.awt.event.WindowAdapter;
/*     */ import java.awt.event.WindowEvent;
/*     */ import java.util.Collection;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.atomic.AtomicBoolean;
/*     */ import javax.swing.JComponent;
/*     */ import javax.swing.JFrame;
/*     */ import javax.swing.JList;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.JScrollBar;
/*     */ import javax.swing.JScrollPane;
/*     */ import javax.swing.JTextArea;
/*     */ import javax.swing.JTextField;
/*     */ import javax.swing.SwingUtilities;
/*     */ import javax.swing.UIManager;
/*     */ import javax.swing.border.EtchedBorder;
/*     */ import javax.swing.border.TitledBorder;
/*     */ import javax.swing.text.BadLocationException;
/*     */ import javax.swing.text.Document;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.dedicated.MinecraftDedicatedServer;
/*     */ import net.minecraft.util.logging.UncaughtExceptionLogger;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class DedicatedServerGui extends JComponent {
/*     */   private static final Font FONT_MONOSPACE = new Font("Monospaced", 0, 12);
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String TITLE = "Minecraft server";
/*     */   private static final String SHUTTING_DOWN_TITLE = "Minecraft server - shutting down!";
/*     */   private final MinecraftDedicatedServer server;
/*     */   private Thread consoleUpdateThread;
/*     */   
/*     */   public static DedicatedServerGui create(MinecraftDedicatedServer server) {
/*     */     try {
/*  45 */       UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
/*  46 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/*  49 */     JFrame jFrame = new JFrame("Minecraft server");
/*  50 */     DedicatedServerGui dedicatedServerGui = new DedicatedServerGui(server);
/*  51 */     jFrame.setDefaultCloseOperation(2);
/*  52 */     jFrame.add(dedicatedServerGui);
/*  53 */     jFrame.pack();
/*  54 */     jFrame.setLocationRelativeTo((Component)null);
/*  55 */     jFrame.setVisible(true);
/*  56 */     jFrame.addWindowListener(new WindowAdapter(dedicatedServerGui, jFrame, server) {
/*     */           public void windowClosing(WindowEvent event) {
/*  58 */             if (!this.field_16857.stopped.getAndSet(true)) {
/*  59 */               this.field_16856.setTitle("Minecraft server - shutting down!");
/*  60 */               this.field_13841.stop(true);
/*  61 */               this.field_16857.runStopTasks();
/*     */             } 
/*     */           }
/*     */         });
/*  65 */     Objects.requireNonNull(jFrame); dedicatedServerGui.addStopTask(jFrame::dispose);
/*  66 */     dedicatedServerGui.start();
/*  67 */     return dedicatedServerGui;
/*     */   }
/*     */ 
/*     */   
/*  71 */   private final Collection<Runnable> stopTasks = Lists.newArrayList(); final AtomicBoolean stopped = new AtomicBoolean(); private DedicatedServerGui(MinecraftDedicatedServer server) { this.server = server;
/*  72 */     setPreferredSize(new Dimension(854, 480));
/*  73 */     setLayout(new BorderLayout());
/*     */     
/*     */     try {
/*  76 */       add(createLogPanel(), "Center");
/*  77 */       add(createStatsPanel(), "West");
/*  78 */     } catch (Exception exception) {
/*  79 */       LOGGER.error("Couldn't build server GUI", exception);
/*     */     }  }
/*     */ 
/*     */   
/*     */   public void addStopTask(Runnable task) {
/*  84 */     this.stopTasks.add(task);
/*     */   }
/*     */   
/*     */   private JComponent createStatsPanel() {
/*  88 */     JPanel jPanel = new JPanel(new BorderLayout());
/*  89 */     PlayerStatsGui playerStatsGui = new PlayerStatsGui((MinecraftServer)this.server);
/*  90 */     Objects.requireNonNull(playerStatsGui); this.stopTasks.add(playerStatsGui::stop);
/*  91 */     jPanel.add(playerStatsGui, "North");
/*  92 */     jPanel.add(createPlaysPanel(), "Center");
/*  93 */     jPanel.setBorder(new TitledBorder(new EtchedBorder(), "Stats"));
/*  94 */     return jPanel;
/*     */   }
/*     */   
/*     */   private JComponent createPlaysPanel() {
/*  98 */     JList<?> jList = new PlayerListGui((MinecraftServer)this.server);
/*  99 */     JScrollPane jScrollPane = new JScrollPane(jList, 22, 30);
/* 100 */     jScrollPane.setBorder(new TitledBorder(new EtchedBorder(), "Players"));
/* 101 */     return jScrollPane;
/*     */   }
/*     */   
/*     */   private JComponent createLogPanel() {
/* 105 */     JPanel jPanel = new JPanel(new BorderLayout());
/* 106 */     JTextArea jTextArea = new JTextArea();
/* 107 */     JScrollPane jScrollPane = new JScrollPane(jTextArea, 22, 30);
/* 108 */     jTextArea.setEditable(false);
/* 109 */     jTextArea.setFont(FONT_MONOSPACE);
/* 110 */     JTextField jTextField = new JTextField();
/* 111 */     jTextField.addActionListener(event -> {
/*     */           String string = jTextField.getText().trim();
/*     */           
/*     */           if (!string.isEmpty()) {
/*     */             this.server.enqueueCommand(string, this.server.getCommandSource());
/*     */           }
/*     */           jTextField.setText("");
/*     */         });
/* 119 */     jTextArea.addFocusListener(new FocusAdapter(this)
/*     */         {
/*     */           public void focusGained(FocusEvent event) {}
/*     */         });
/* 123 */     jPanel.add(jScrollPane, "Center");
/* 124 */     jPanel.add(jTextField, "South");
/* 125 */     jPanel.setBorder(new TitledBorder(new EtchedBorder(), "Log and chat"));
/* 126 */     this.consoleUpdateThread = new Thread(() -> {
/*     */           String string;
/*     */           while ((string = LogQueues.getNextLogEvent("ServerGuiConsole")) != null) {
/*     */             appendToConsole(jTextArea, jScrollPane, string);
/*     */           }
/*     */         });
/* 132 */     this.consoleUpdateThread.setUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new UncaughtExceptionLogger(LOGGER));
/* 133 */     this.consoleUpdateThread.setDaemon(true);
/* 134 */     return jPanel;
/*     */   }
/*     */   
/*     */   public void start() {
/* 138 */     this.consoleUpdateThread.start();
/*     */   }
/*     */   
/*     */   public void stop() {
/* 142 */     if (!this.stopped.getAndSet(true)) {
/* 143 */       runStopTasks();
/*     */     }
/*     */   }
/*     */   
/*     */   void runStopTasks() {
/* 148 */     this.stopTasks.forEach(Runnable::run);
/*     */   }
/*     */   
/*     */   public void appendToConsole(JTextArea textArea, JScrollPane scrollPane, String message) {
/* 152 */     if (!SwingUtilities.isEventDispatchThread()) {
/* 153 */       SwingUtilities.invokeLater(() -> appendToConsole(jTextArea, jScrollPane, string)); return;
/*     */     } 
/* 155 */     Document document = textArea.getDocument();
/* 156 */     JScrollBar jScrollBar = scrollPane.getVerticalScrollBar();
/* 157 */     boolean bl = false;
/* 158 */     if (scrollPane.getViewport().getView() == textArea) {
/* 159 */       bl = (jScrollBar.getValue() + jScrollBar.getSize().getHeight() + (FONT_MONOSPACE.getSize() * 4) > jScrollBar.getMaximum());
/*     */     }
/*     */     
/*     */     try {
/* 163 */       document.insertString(document.getLength(), message, null);
/* 164 */     } catch (BadLocationException badLocationException) {}
/*     */ 
/*     */     
/* 167 */     if (bl)
/* 168 */       jScrollBar.setValue(2147483647); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\gui\DedicatedServerGui.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */