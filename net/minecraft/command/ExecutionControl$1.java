/*    */ package net.minecraft.command;
/*    */ 
/*    */ import net.minecraft.server.function.Tracer;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */   implements ExecutionControl<T>
/*    */ {
/*    */   null(CommandExecutionContext commandExecutionContext, Frame frame) {}
/*    */   
/*    */   public void enqueueAction(CommandAction<T> action) {
/* 21 */     this.field_46742.enqueueCommand(new CommandQueueEntry<>(this.field_47163, action));
/*    */   }
/*    */ 
/*    */   
/*    */   public void setTracer(@Nullable Tracer tracer) {
/* 26 */     this.field_46742.setTracer(tracer);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public Tracer getTracer() {
/* 32 */     return this.field_46742.getTracer();
/*    */   }
/*    */ 
/*    */   
/*    */   public Frame getFrame() {
/* 37 */     return this.field_47163;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\ExecutionControl$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */