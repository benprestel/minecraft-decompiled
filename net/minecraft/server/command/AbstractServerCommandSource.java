/*    */ package net.minecraft.server.command;
/*    */ 
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.ResultConsumer;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandExceptionType;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.command.PermissionLevelSource;
/*    */ import net.minecraft.command.ReturnValueConsumer;
/*    */ import net.minecraft.server.function.Tracer;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface AbstractServerCommandSource<T extends AbstractServerCommandSource<T>>
/*    */   extends PermissionLevelSource {
/*    */   T withReturnValueConsumer(ReturnValueConsumer paramReturnValueConsumer);
/*    */   
/*    */   default T withDummyReturnValueConsumer() {
/* 19 */     return withReturnValueConsumer(ReturnValueConsumer.EMPTY);
/*    */   }
/*    */   ReturnValueConsumer getReturnValueConsumer();
/*    */   CommandDispatcher<T> getDispatcher();
/*    */   
/*    */   void handleException(CommandExceptionType paramCommandExceptionType, Message paramMessage, boolean paramBoolean, @Nullable Tracer paramTracer);
/*    */   
/*    */   boolean isSilent();
/*    */   
/*    */   default void handleException(CommandSyntaxException exception, boolean silent, @Nullable Tracer tracer) {
/* 29 */     handleException(exception.getType(), exception.getRawMessage(), silent, tracer);
/*    */   }
/*    */   
/*    */   static <T extends AbstractServerCommandSource<T>> ResultConsumer<T> asResultConsumer() {
/* 33 */     return (context, success, result) -> ((AbstractServerCommandSource)context.getSource()).getReturnValueConsumer().onResult(success, result);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\AbstractServerCommandSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */