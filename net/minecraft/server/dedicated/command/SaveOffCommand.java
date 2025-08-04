/*    */ package net.minecraft.server.dedicated.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class SaveOffCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 14 */     dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("save-off").requires((Predicate)CommandManager.requirePermissionLevel(4))).executes(context -> {
/*    */             ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/*    */             boolean bl = false;
/*    */             for (ServerWorld serverWorld : serverCommandSource.getServer().getWorlds()) {
/*    */               if (serverWorld != null && !serverWorld.savingDisabled) {
/*    */                 serverWorld.savingDisabled = true;
/*    */                 bl = true;
/*    */               } 
/*    */             } 
/*    */             if (!bl)
/*    */               throw ALREADY_OFF_EXCEPTION.create(); 
/*    */             serverCommandSource.sendFeedback((), true);
/*    */             return 1;
/*    */           }));
/*    */   }
/*    */   
/*    */   private static final SimpleCommandExceptionType ALREADY_OFF_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.save.alreadyOff"));
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\SaveOffCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */