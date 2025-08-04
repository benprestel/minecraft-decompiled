/*     */ package net.minecraft.command;
/*     */ 
/*     */ import com.google.common.collect.Queues;
/*     */ import com.mojang.brigadier.context.ContextChain;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.Deque;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.server.function.Procedure;
/*     */ import net.minecraft.server.function.Tracer;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class CommandExecutionContext<T> implements AutoCloseable {
/*     */   private static final int MAX_COMMAND_QUEUE_LENGTH = 10000000;
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final int maxCommandChainLength;
/*     */   private final int forkLimit;
/*     */   private final Profiler profiler;
/*     */   @Nullable
/*     */   private Tracer tracer;
/*     */   private int commandsRemaining;
/*     */   private boolean queueOverflowed;
/*     */   private final Deque<CommandQueueEntry<T>> commandQueue;
/*     */   private final List<CommandQueueEntry<T>> pendingCommands;
/*     */   private int currentDepth;
/*     */   
/*     */   public CommandExecutionContext(int maxCommandChainLength, int maxCommandForkCount, Profiler profiler) {
/*  31 */     this.commandQueue = Queues.newArrayDeque(); this.pendingCommands = (List<CommandQueueEntry<T>>)new ObjectArrayList(); this.maxCommandChainLength = maxCommandChainLength;
/*  32 */     this.forkLimit = maxCommandForkCount;
/*  33 */     this.profiler = profiler;
/*  34 */     this.commandsRemaining = maxCommandChainLength;
/*     */   }
/*     */   
/*     */   private static <T extends net.minecraft.server.command.AbstractServerCommandSource<T>> Frame frame(CommandExecutionContext<T> context, ReturnValueConsumer returnValueConsumer) {
/*  38 */     if (context.currentDepth == 0) {
/*  39 */       Objects.requireNonNull(context.commandQueue); return new Frame(0, returnValueConsumer, context.commandQueue::clear);
/*     */     } 
/*  41 */     int i = context.currentDepth + 1;
/*  42 */     return new Frame(i, returnValueConsumer, context.getEscapeControl(i));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends net.minecraft.server.command.AbstractServerCommandSource<T>> void enqueueProcedureCall(CommandExecutionContext<T> context, Procedure<T> procedure, T source, ReturnValueConsumer returnValueConsumer) {
/*  49 */     context.enqueueCommand(new CommandQueueEntry<>(frame(context, returnValueConsumer), (new CommandFunctionAction<>(procedure, source.getReturnValueConsumer(), false)).bind(source)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends net.minecraft.server.command.AbstractServerCommandSource<T>> void enqueueCommand(CommandExecutionContext<T> context, String command, ContextChain<T> contextChain, T source, ReturnValueConsumer returnValueConsumer) {
/*  57 */     context.enqueueCommand(new CommandQueueEntry<>(frame(context, returnValueConsumer), new SingleCommandAction.SingleSource<>(command, contextChain, source)));
/*     */   }
/*     */   
/*     */   private void markQueueOverflowed() {
/*  61 */     this.queueOverflowed = true;
/*  62 */     this.pendingCommands.clear();
/*  63 */     this.commandQueue.clear();
/*     */   }
/*     */   
/*     */   public void enqueueCommand(CommandQueueEntry<T> entry) {
/*  67 */     if (this.pendingCommands.size() + this.commandQueue.size() > 10000000) {
/*  68 */       markQueueOverflowed();
/*     */     }
/*     */     
/*  71 */     if (!this.queueOverflowed) {
/*  72 */       this.pendingCommands.add(entry);
/*     */     }
/*     */   }
/*     */   
/*     */   public void escape(int depth) {
/*  77 */     while (!this.commandQueue.isEmpty() && ((CommandQueueEntry)this.commandQueue.peek()).frame().depth() >= depth) {
/*  78 */       this.commandQueue.removeFirst();
/*     */     }
/*     */   }
/*     */   
/*     */   public Frame.Control getEscapeControl(int depth) {
/*  83 */     return () -> escape(i);
/*     */   }
/*     */   
/*     */   public void run() {
/*  87 */     queuePendingCommands();
/*     */     
/*     */     while (true) {
/*  90 */       if (this.commandsRemaining <= 0) {
/*  91 */         LOGGER.info("Command execution stopped due to limit (executed {} commands)", Integer.valueOf(this.maxCommandChainLength));
/*     */         
/*     */         break;
/*     */       } 
/*  95 */       CommandQueueEntry<T> commandQueueEntry = this.commandQueue.pollFirst();
/*  96 */       if (commandQueueEntry == null) {
/*     */         return;
/*     */       }
/*     */       
/* 100 */       this.currentDepth = commandQueueEntry.frame().depth();
/* 101 */       commandQueueEntry.execute(this);
/* 102 */       if (this.queueOverflowed) {
/* 103 */         LOGGER.error("Command execution stopped due to command queue overflow (max {})", Integer.valueOf(10000000));
/*     */         
/*     */         break;
/*     */       } 
/* 107 */       queuePendingCommands();
/*     */     } 
/*     */     
/* 110 */     this.currentDepth = 0;
/*     */   }
/*     */   
/*     */   private void queuePendingCommands() {
/* 114 */     for (int i = this.pendingCommands.size() - 1; i >= 0; i--) {
/* 115 */       this.commandQueue.addFirst(this.pendingCommands.get(i));
/*     */     }
/*     */     
/* 118 */     this.pendingCommands.clear();
/*     */   }
/*     */   
/*     */   public void setTracer(@Nullable Tracer tracer) {
/* 122 */     this.tracer = tracer;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Tracer getTracer() {
/* 127 */     return this.tracer;
/*     */   }
/*     */   
/*     */   public Profiler getProfiler() {
/* 131 */     return this.profiler;
/*     */   }
/*     */   
/*     */   public int getForkLimit() {
/* 135 */     return this.forkLimit;
/*     */   }
/*     */   
/*     */   public void decrementCommandQuota() {
/* 139 */     this.commandsRemaining--;
/*     */   }
/*     */   
/*     */   public void close() {
/* 143 */     if (this.tracer != null)
/* 144 */       this.tracer.close(); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\CommandExecutionContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */