/*     */ package net.minecraft.command;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.brigadier.Command;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.RedirectModifier;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.context.ContextChain;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import net.minecraft.server.command.AbstractServerCommandSource;
/*     */ import net.minecraft.server.function.Tracer;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class SingleCommandAction<T extends AbstractServerCommandSource<T>>
/*     */ {
/*     */   static {
/*  21 */     FORK_LIMIT_EXCEPTION = new DynamicCommandExceptionType(count -> Text.stringifiedTranslatable("command.forkLimit", new Object[] { count }));
/*     */   }
/*     */   @VisibleForTesting
/*     */   public static final DynamicCommandExceptionType FORK_LIMIT_EXCEPTION; private final String command; private final ContextChain<T> contextChain;
/*     */   
/*     */   public SingleCommandAction(String command, ContextChain<T> contextChain) {
/*  27 */     this.command = command;
/*  28 */     this.contextChain = contextChain;
/*     */   }
/*     */   protected void execute(T baseSource, List<T> sources, CommandExecutionContext<T> context, Frame frame, ExecutionFlags flags) {
/*     */     ObjectArrayList<T> objectArrayList;
/*  32 */     ContextChain<T> contextChain = this.contextChain;
/*  33 */     ExecutionFlags executionFlags = flags;
/*  34 */     List<T> list = sources;
/*  35 */     if (contextChain.getStage() != ContextChain.Stage.EXECUTE) {
/*  36 */       context.getProfiler().push(() -> "prepare " + this.command);
/*     */       
/*     */       try {
/*  39 */         for (int i = context.getForkLimit(); contextChain.getStage() != ContextChain.Stage.EXECUTE; contextChain = contextChain.nextStage()) {
/*  40 */           CommandContext<T> commandContext = contextChain.getTopContext();
/*  41 */           if (commandContext.isForked()) {
/*  42 */             executionFlags = executionFlags.setSilent();
/*     */           }
/*     */           
/*  45 */           RedirectModifier<T> redirectModifier = commandContext.getRedirectModifier();
/*  46 */           if (redirectModifier instanceof Forkable) { Forkable<T> forkable = (Forkable<T>)redirectModifier;
/*  47 */             forkable.execute(baseSource, list, contextChain, executionFlags, ExecutionControl.of(context, frame));
/*     */             
/*     */             return; }
/*     */           
/*  51 */           if (redirectModifier != null) {
/*  52 */             context.decrementCommandQuota();
/*  53 */             boolean bl = executionFlags.isSilent();
/*  54 */             ObjectArrayList<T> objectArrayList1 = new ObjectArrayList();
/*     */             
/*  56 */             for (AbstractServerCommandSource abstractServerCommandSource : list) {
/*     */               try {
/*  58 */                 Collection<T> collection = ContextChain.runModifier(commandContext, abstractServerCommandSource, (context, successful, returnValue) -> {  }bl);
/*  59 */                 if (objectArrayList1.size() + collection.size() >= i) {
/*  60 */                   baseSource.handleException(FORK_LIMIT_EXCEPTION.create(Integer.valueOf(i)), bl, context.getTracer());
/*     */                   
/*     */                   return;
/*     */                 } 
/*  64 */                 objectArrayList1.addAll(collection);
/*  65 */               } catch (CommandSyntaxException commandSyntaxException) {
/*  66 */                 abstractServerCommandSource.handleException(commandSyntaxException, bl, context.getTracer());
/*  67 */                 if (!bl) {
/*     */                   return;
/*     */                 }
/*     */               } 
/*     */             } 
/*     */             
/*  73 */             objectArrayList = objectArrayList1;
/*     */           } 
/*     */         } 
/*     */       } finally {
/*  77 */         context.getProfiler().pop();
/*     */       } 
/*     */     } 
/*     */     
/*  81 */     if (objectArrayList.isEmpty()) {
/*  82 */       if (executionFlags.isInsideReturnRun())
/*  83 */         context.enqueueCommand(new CommandQueueEntry<>(frame, FallthroughCommandAction.getInstance())); 
/*     */       return;
/*     */     } 
/*  86 */     CommandContext<T> commandContext2 = contextChain.getTopContext();
/*  87 */     Command<T> command = commandContext2.getCommand(); if (command instanceof ControlFlowAware) { ControlFlowAware<T> controlFlowAware = (ControlFlowAware<T>)command;
/*  88 */       ExecutionControl<T> executionControl = ExecutionControl.of(context, frame);
/*     */       
/*  90 */       for (AbstractServerCommandSource abstractServerCommandSource : objectArrayList)
/*  91 */         controlFlowAware.execute((T)abstractServerCommandSource, contextChain, executionFlags, executionControl);  }
/*     */     else
/*     */     { List<AbstractServerCommandSource> list1;
/*  94 */       if (executionFlags.isInsideReturnRun()) {
/*  95 */         AbstractServerCommandSource abstractServerCommandSource = (AbstractServerCommandSource)objectArrayList.get(0);
/*     */         
/*  97 */         abstractServerCommandSource = abstractServerCommandSource.withReturnValueConsumer(ReturnValueConsumer.chain(abstractServerCommandSource.getReturnValueConsumer(), frame.returnValueConsumer()));
/*     */         
/*  99 */         list1 = List.of(abstractServerCommandSource);
/*     */       } 
/*     */       
/* 102 */       FixedCommandAction<T> fixedCommandAction = new FixedCommandAction<>(this.command, executionFlags, commandContext2);
/* 103 */       SteppedCommandAction.enqueueCommands(context, frame, list1, (frame, source) -> new CommandQueueEntry(frame, fixedCommandAction.bind(source))); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   protected void traceCommandStart(CommandExecutionContext<T> context, Frame frame) {
/* 109 */     Tracer tracer = context.getTracer();
/* 110 */     if (tracer != null) {
/* 111 */       tracer.traceCommandStart(frame.depth(), this.command);
/*     */     }
/*     */   }
/*     */   
/*     */   public String toString() {
/* 116 */     return this.command;
/*     */   }
/*     */   
/*     */   public static class MultiSource<T extends AbstractServerCommandSource<T>> extends SingleCommandAction<T> implements CommandAction<T> {
/*     */     private final ExecutionFlags flags;
/*     */     private final T baseSource;
/*     */     private final List<T> sources;
/*     */     
/*     */     public MultiSource(String command, ContextChain<T> contextChain, ExecutionFlags flags, T baseSource, List<T> sources) {
/* 125 */       super(command, contextChain);
/* 126 */       this.baseSource = baseSource;
/* 127 */       this.sources = sources;
/* 128 */       this.flags = flags;
/*     */     }
/*     */ 
/*     */     
/*     */     public void execute(CommandExecutionContext<T> commandExecutionContext, Frame frame) {
/* 133 */       execute(this.baseSource, this.sources, commandExecutionContext, frame, this.flags);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class SingleSource<T extends AbstractServerCommandSource<T>> extends SingleCommandAction<T> implements CommandAction<T> {
/*     */     private final T source;
/*     */     
/*     */     public SingleSource(String command, ContextChain<T> contextChain, T source) {
/* 141 */       super(command, contextChain);
/* 142 */       this.source = source;
/*     */     }
/*     */ 
/*     */     
/*     */     public void execute(CommandExecutionContext<T> commandExecutionContext, Frame frame) {
/* 147 */       traceCommandStart(commandExecutionContext, frame);
/* 148 */       execute(this.source, List.of(this.source), commandExecutionContext, frame, ExecutionFlags.NONE);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Sourced<T extends AbstractServerCommandSource<T>> extends SingleCommandAction<T> implements SourcedCommandAction<T> {
/*     */     public Sourced(String string, ContextChain<T> contextChain) {
/* 154 */       super(string, contextChain);
/*     */     }
/*     */     
/*     */     public void execute(T abstractServerCommandSource, CommandExecutionContext<T> commandExecutionContext, Frame frame) {
/* 158 */       traceCommandStart(commandExecutionContext, frame);
/* 159 */       execute(abstractServerCommandSource, List.of(abstractServerCommandSource), commandExecutionContext, frame, ExecutionFlags.NONE);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\SingleCommandAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */