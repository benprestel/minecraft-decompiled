/*    */ package net.minecraft.world.timer;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.server.function.CommandFunctionManager;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class FunctionTimerCallback extends Record implements TimerCallback<MinecraftServer> {
/*    */   private final Identifier name;
/*    */   
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.fieldOf("Name").forGetter(FunctionTimerCallback::name)).apply((Applicative)instance, FunctionTimerCallback::new));
/*    */   }
/*    */   public static final MapCodec<FunctionTimerCallback> CODEC;
/*    */   public void call(MinecraftServer minecraftServer, Timer<MinecraftServer> timer, long l) {
/* 15 */     CommandFunctionManager commandFunctionManager = minecraftServer.getCommandFunctionManager();
/*    */     
/* 17 */     commandFunctionManager.getFunction(this.name).ifPresent(function -> commandFunctionManager.execute(function, commandFunctionManager.getScheduledCommandSource()));
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<FunctionTimerCallback> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   
/*    */   public FunctionTimerCallback(Identifier name) {
/*    */     this.name = name;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/timer/FunctionTimerCallback;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/timer/FunctionTimerCallback;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/timer/FunctionTimerCallback;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/timer/FunctionTimerCallback;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/timer/FunctionTimerCallback;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/timer/FunctionTimerCallback;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier name() {
/*    */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\timer\FunctionTimerCallback.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */