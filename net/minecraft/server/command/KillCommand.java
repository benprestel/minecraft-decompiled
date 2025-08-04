/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class KillCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 12 */     dispatcher.register(
/* 13 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("kill")
/* 14 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 15 */         .executes(context -> execute((ServerCommandSource)context.getSource(), (Collection<? extends Entity>)ImmutableList.of(((ServerCommandSource)context.getSource()).getEntityOrThrow()))))
/* 16 */         .then(
/* 17 */           CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities())
/* 18 */           .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets")))));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static int execute(ServerCommandSource source, Collection<? extends Entity> targets) {
/* 24 */     for (Entity entity : targets) {
/* 25 */       entity.kill(source.getWorld());
/*    */     }
/*    */     
/* 28 */     if (targets.size() == 1) {
/* 29 */       source.sendFeedback(() -> Text.translatable("commands.kill.success.single", new Object[] { ((Entity)collection.iterator().next()).getDisplayName() }), true);
/*    */     } else {
/* 31 */       source.sendFeedback(() -> Text.translatable("commands.kill.success.multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*    */     } 
/*    */     
/* 34 */     return targets.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\KillCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */