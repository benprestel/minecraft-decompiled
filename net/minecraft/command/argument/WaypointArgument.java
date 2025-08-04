/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import net.minecraft.command.EntitySelector;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.world.waypoint.ServerWaypoint;
/*    */ 
/*    */ public class WaypointArgument {
/*    */   public static ServerWaypoint getWaypoint(CommandContext<ServerCommandSource> context, String argument) throws CommandSyntaxException {
/* 15 */     Entity entity = ((EntitySelector)context.getArgument(argument, EntitySelector.class)).getEntity((ServerCommandSource)context.getSource()); if (entity instanceof ServerWaypoint) { ServerWaypoint serverWaypoint = (ServerWaypoint)entity;
/* 16 */       return serverWaypoint; }
/*    */     
/* 18 */     throw INVALID_WAYPOINT_EXCEPTION.create();
/*    */   }
/*    */   
/*    */   public static final SimpleCommandExceptionType INVALID_WAYPOINT_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.waypoint.invalid"));
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\WaypointArgument.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */