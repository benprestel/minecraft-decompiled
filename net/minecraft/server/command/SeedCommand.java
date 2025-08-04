/*   */ package net.minecraft.server.command;
/*   */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*   */ import com.mojang.brigadier.context.CommandContext;
/*   */ import net.minecraft.text.Text;
/*   */ import net.minecraft.text.Texts;
/*   */ 
/*   */ public class SeedCommand {
/*   */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, boolean dedicated) {
/* 9 */     dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("seed").requires((Predicate)CommandManager.requirePermissionLevel(dedicated ? 2 : 0))).executes(context -> {
/*   */             long l = ((ServerCommandSource)context.getSource()).getWorld().getSeed();
/*   */             MutableText mutableText = Texts.bracketedCopyable(String.valueOf(l));
/*   */             ((ServerCommandSource)context.getSource()).sendFeedback((), false);
/*   */             return (int)l;
/*   */           }));
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\SeedCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */