/*     */ package net.minecraft.server.network;
/*     */ 
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
/*     */ import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class DemoServerPlayerInteractionManager
/*     */   extends ServerPlayerInteractionManager
/*     */ {
/*     */   public static final int DEMO_DAYS = 5;
/*     */   public static final int DEMO_TIME = 120500;
/*     */   private boolean sentHelp;
/*     */   
/*     */   public DemoServerPlayerInteractionManager(ServerPlayerEntity serverPlayerEntity) {
/*  23 */     super(serverPlayerEntity);
/*     */   }
/*     */   private boolean demoEnded; private int reminderTicks; private int tick;
/*     */   
/*     */   public void update() {
/*  28 */     super.update();
/*  29 */     this.tick++;
/*  30 */     long l = this.world.getTime();
/*  31 */     long m = l / 24000L + 1L;
/*  32 */     if (!this.sentHelp && this.tick > 20) {
/*  33 */       this.sentHelp = true;
/*  34 */       this.player.networkHandler.sendPacket((Packet<?>)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.DEMO_MESSAGE_SHOWN, 0.0F));
/*     */     } 
/*     */     
/*  37 */     this.demoEnded = (l > 120500L);
/*  38 */     if (this.demoEnded) {
/*  39 */       this.reminderTicks++;
/*     */     }
/*     */     
/*  42 */     if (l % 24000L == 500L) {
/*  43 */       if (m <= 6L) {
/*  44 */         if (m == 6L) {
/*  45 */           this.player.networkHandler.sendPacket((Packet<?>)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.DEMO_MESSAGE_SHOWN, 104.0F));
/*     */         }
/*     */         else {
/*     */           
/*  49 */           this.player.sendMessage((Text)Text.translatable("demo.day." + m));
/*     */         } 
/*     */       }
/*  52 */     } else if (m == 1L) {
/*  53 */       if (l == 100L) {
/*  54 */         this.player.networkHandler.sendPacket((Packet<?>)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.DEMO_MESSAGE_SHOWN, 101.0F));
/*     */       
/*     */       }
/*  57 */       else if (l == 175L) {
/*  58 */         this.player.networkHandler.sendPacket((Packet<?>)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.DEMO_MESSAGE_SHOWN, 102.0F));
/*  59 */       } else if (l == 250L) {
/*  60 */         this.player.networkHandler.sendPacket((Packet<?>)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.DEMO_MESSAGE_SHOWN, 103.0F));
/*     */       }
/*     */     
/*     */     }
/*  64 */     else if (m == 5L && l % 24000L == 22000L) {
/*  65 */       this.player.sendMessage((Text)Text.translatable("demo.day.warning"));
/*     */     } 
/*     */   }
/*     */   
/*     */   private void sendDemoReminder() {
/*  70 */     if (this.reminderTicks > 100) {
/*  71 */       this.player.sendMessage((Text)Text.translatable("demo.reminder"));
/*  72 */       this.reminderTicks = 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void processBlockBreakingAction(BlockPos pos, PlayerActionC2SPacket.Action action, Direction direction, int worldHeight, int sequence) {
/*  78 */     if (this.demoEnded) {
/*  79 */       sendDemoReminder(); return;
/*     */     } 
/*  81 */     super.processBlockBreakingAction(pos, action, direction, worldHeight, sequence);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionResult interactItem(ServerPlayerEntity player, World world, ItemStack stack, Hand hand) {
/*  87 */     if (this.demoEnded) {
/*  88 */       sendDemoReminder();
/*  89 */       return (ActionResult)ActionResult.PASS;
/*     */     } 
/*  91 */     return super.interactItem(player, world, stack, hand);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionResult interactBlock(ServerPlayerEntity player, World world, ItemStack stack, Hand hand, BlockHitResult hitResult) {
/*  97 */     if (this.demoEnded) {
/*  98 */       sendDemoReminder();
/*  99 */       return (ActionResult)ActionResult.PASS;
/*     */     } 
/* 101 */     return super.interactBlock(player, world, stack, hand, hitResult);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\DemoServerPlayerInteractionManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */