/*     */ package net.minecraft.world;
/*     */ 
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.command.CommandOutput;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class CommandBlockExecutor
/*     */   implements CommandOutput
/*     */ {
/*     */   private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("HH:mm:ss");
/*     */   private static final Text DEFAULT_NAME = (Text)Text.literal("@");
/*     */   private static final int DEFAULT_LAST_EXECUTION = -1;
/*     */   private long lastExecution = -1L;
/*     */   private boolean updateLastExecution = true;
/*     */   private int successCount;
/*     */   private boolean trackOutput = true;
/*     */   @Nullable
/*     */   private Text lastOutput;
/*     */   private String command = "";
/*     */   @Nullable
/*     */   private Text customName;
/*     */   
/*     */   public int getSuccessCount() {
/*  46 */     return this.successCount;
/*     */   }
/*     */   
/*     */   public void setSuccessCount(int successCount) {
/*  50 */     this.successCount = successCount;
/*     */   }
/*     */   
/*     */   public Text getLastOutput() {
/*  54 */     return (this.lastOutput == null) ? ScreenTexts.EMPTY : this.lastOutput;
/*     */   }
/*     */   
/*     */   public void writeData(WriteView view) {
/*  58 */     view.putString("Command", this.command);
/*  59 */     view.putInt("SuccessCount", this.successCount);
/*  60 */     view.putNullable("CustomName", TextCodecs.CODEC, this.customName);
/*  61 */     view.putBoolean("TrackOutput", this.trackOutput);
/*  62 */     if (this.trackOutput) {
/*  63 */       view.putNullable("LastOutput", TextCodecs.CODEC, this.lastOutput);
/*     */     }
/*     */     
/*  66 */     view.putBoolean("UpdateLastExecution", this.updateLastExecution);
/*  67 */     if (this.updateLastExecution && this.lastExecution != -1L) {
/*  68 */       view.putLong("LastExecution", this.lastExecution);
/*     */     }
/*     */   }
/*     */   
/*     */   public void readData(ReadView view) {
/*  73 */     this.command = view.getString("Command", "");
/*  74 */     this.successCount = view.getInt("SuccessCount", 0);
/*  75 */     setCustomName(BlockEntity.tryParseCustomName(view, "CustomName"));
/*  76 */     this.trackOutput = view.getBoolean("TrackOutput", true);
/*  77 */     if (this.trackOutput) {
/*  78 */       this.lastOutput = BlockEntity.tryParseCustomName(view, "LastOutput");
/*     */     } else {
/*  80 */       this.lastOutput = null;
/*     */     } 
/*     */     
/*  83 */     this.updateLastExecution = view.getBoolean("UpdateLastExecution", true);
/*  84 */     if (this.updateLastExecution) {
/*  85 */       this.lastExecution = view.getLong("LastExecution", -1L);
/*     */     } else {
/*  87 */       this.lastExecution = -1L;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setCommand(String command) {
/*  92 */     this.command = command;
/*  93 */     this.successCount = 0;
/*     */   }
/*     */   
/*     */   public String getCommand() {
/*  97 */     return this.command;
/*     */   }
/*     */   
/*     */   public boolean execute(World world) {
/* 101 */     if (world.isClient || world.getTime() == this.lastExecution)
/* 102 */       return false; 
/* 103 */     if ("Searge".equalsIgnoreCase(this.command)) {
/* 104 */       this.lastOutput = (Text)Text.literal("#itzlipofutzli");
/* 105 */       this.successCount = 1;
/* 106 */       return true;
/*     */     } 
/* 108 */     this.successCount = 0;
/* 109 */     MinecraftServer minecraftServer = getWorld().getServer();
/* 110 */     if (minecraftServer.areCommandBlocksEnabled() && !StringHelper.isEmpty(this.command)) {
/*     */       try {
/* 112 */         this.lastOutput = null;
/* 113 */         ServerCommandSource serverCommandSource = getSource().withReturnValueConsumer((successful, returnValue) -> {
/*     */               if (successful) {
/*     */                 this.successCount++;
/*     */               }
/*     */             });
/* 118 */         minecraftServer.getCommandManager().executeWithPrefix(serverCommandSource, this.command);
/* 119 */       } catch (Throwable throwable) {
/* 120 */         CrashReport crashReport = CrashReport.create(throwable, "Executing command block");
/* 121 */         CrashReportSection crashReportSection = crashReport.addElement("Command to be executed");
/* 122 */         crashReportSection.add("Command", this::getCommand);
/* 123 */         crashReportSection.add("Name", () -> getName().getString());
/* 124 */         throw new CrashException(crashReport);
/*     */       } 
/*     */     }
/*     */     
/* 128 */     if (this.updateLastExecution) {
/* 129 */       this.lastExecution = world.getTime();
/*     */     } else {
/* 131 */       this.lastExecution = -1L;
/*     */     } 
/*     */     
/* 134 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Text getName() {
/* 139 */     return (this.customName != null) ? this.customName : DEFAULT_NAME;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Text getCustomName() {
/* 144 */     return this.customName;
/*     */   }
/*     */   
/*     */   public void setCustomName(@Nullable Text customName) {
/* 148 */     this.customName = customName;
/*     */   }
/*     */ 
/*     */   
/*     */   public void sendMessage(Text message) {
/* 153 */     if (this.trackOutput) {
/* 154 */       this.lastOutput = (Text)Text.literal("[" + DATE_FORMAT.format(new Date()) + "] ").append(message);
/* 155 */       markDirty();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLastOutput(@Nullable Text lastOutput) {
/* 164 */     this.lastOutput = lastOutput;
/*     */   }
/*     */   
/*     */   public void setTrackOutput(boolean trackOutput) {
/* 168 */     this.trackOutput = trackOutput;
/*     */   }
/*     */   
/*     */   public boolean isTrackingOutput() {
/* 172 */     return this.trackOutput;
/*     */   }
/*     */   
/*     */   public ActionResult interact(PlayerEntity player) {
/* 176 */     if (!player.isCreativeLevelTwoOp()) {
/* 177 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/* 179 */     if ((player.getWorld()).isClient) {
/* 180 */       player.openCommandBlockMinecartScreen(this);
/*     */     }
/*     */     
/* 183 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldReceiveFeedback() {
/* 193 */     return (getWorld().getGameRules().getBoolean(GameRules.SEND_COMMAND_FEEDBACK) && this.trackOutput);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldTrackOutput() {
/* 198 */     return this.trackOutput;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldBroadcastConsoleToOps() {
/* 203 */     return getWorld().getGameRules().getBoolean(GameRules.COMMAND_BLOCK_OUTPUT);
/*     */   }
/*     */   
/*     */   public abstract ServerWorld getWorld();
/*     */   
/*     */   public abstract void markDirty();
/*     */   
/*     */   public abstract Vec3d getPos();
/*     */   
/*     */   public abstract ServerCommandSource getSource();
/*     */   
/*     */   public abstract boolean isEditable();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\CommandBlockExecutor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */