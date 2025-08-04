/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.StringArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Optional;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.command.argument.UuidArgumentType;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
/*    */ 
/*    */ public class ServerPackCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 15 */     dispatcher.register(
/* 16 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("serverpack")
/* 17 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 18 */         .then(
/* 19 */           CommandManager.literal("push")
/* 20 */           .then((
/* 21 */             (RequiredArgumentBuilder)CommandManager.<T>argument("url", (ArgumentType<T>)StringArgumentType.string())
/* 22 */             .then((
/* 23 */               (RequiredArgumentBuilder)CommandManager.<T>argument("uuid", (ArgumentType<T>)UuidArgumentType.uuid())
/* 24 */               .then(
/* 25 */                 CommandManager.<T>argument("hash", (ArgumentType<T>)StringArgumentType.word())
/*    */ 
/*    */                 
/* 28 */                 .executes(context -> executePush((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "url"), Optional.of(UuidArgumentType.getUuid(context, "uuid")), Optional.of(StringArgumentType.getString(context, "hash"))))))
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */               
/* 37 */               .executes(context -> executePush((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "url"), Optional.of(UuidArgumentType.getUuid(context, "uuid")), Optional.empty()))))
/*    */ 
/*    */ 
/*    */             
/* 41 */             .executes(context -> executePush((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "url"), Optional.empty(), Optional.empty())))))
/*    */ 
/*    */         
/* 44 */         .then(
/* 45 */           CommandManager.literal("pop")
/* 46 */           .then(
/* 47 */             CommandManager.<T>argument("uuid", (ArgumentType<T>)UuidArgumentType.uuid()).executes(context -> executePop((ServerCommandSource)context.getSource(), UuidArgumentType.getUuid(context, "uuid"))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void sendToAll(ServerCommandSource source, Packet<?> packet) {
/* 54 */     source.getServer().getNetworkIo().getConnections().forEach(connection -> connection.send(packet));
/*    */   }
/*    */   
/*    */   private static int executePush(ServerCommandSource source, String url, Optional<UUID> uuid, Optional<String> hash) {
/* 58 */     UUID uUID = uuid.orElseGet(() -> UUID.nameUUIDFromBytes(string.getBytes(StandardCharsets.UTF_8)));
/* 59 */     String string = hash.orElse("");
/* 60 */     ResourcePackSendS2CPacket resourcePackSendS2CPacket = new ResourcePackSendS2CPacket(uUID, url, string, false, null);
/* 61 */     sendToAll(source, (Packet<?>)resourcePackSendS2CPacket);
/* 62 */     return 0;
/*    */   }
/*    */   
/*    */   private static int executePop(ServerCommandSource source, UUID uuid) {
/* 66 */     ResourcePackRemoveS2CPacket resourcePackRemoveS2CPacket = new ResourcePackRemoveS2CPacket(Optional.of(uuid));
/* 67 */     sendToAll(source, (Packet<?>)resourcePackRemoveS2CPacket);
/* 68 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ServerPackCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */