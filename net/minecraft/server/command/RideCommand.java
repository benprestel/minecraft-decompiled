/*    */ package net.minecraft.server.command;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class RideCommand {
/*    */   private static final DynamicCommandExceptionType NOT_RIDING_EXCEPTION;
/*    */   
/* 15 */   static { NOT_RIDING_EXCEPTION = new DynamicCommandExceptionType(entity -> Text.stringifiedTranslatable("commands.ride.not_riding", new Object[] { entity }));
/*    */ 
/*    */     
/* 18 */     ALREADY_RIDING_EXCEPTION = new Dynamic2CommandExceptionType((rider, vehicle) -> Text.stringifiedTranslatable("commands.ride.already_riding", new Object[] { rider, vehicle }));
/*    */ 
/*    */     
/* 21 */     GENERIC_FAILURE_EXCEPTION = new Dynamic2CommandExceptionType((rider, vehicle) -> Text.stringifiedTranslatable("commands.ride.mount.failure.generic", new Object[] { rider, vehicle })); } private static final Dynamic2CommandExceptionType ALREADY_RIDING_EXCEPTION; private static final Dynamic2CommandExceptionType GENERIC_FAILURE_EXCEPTION; private static final SimpleCommandExceptionType CANT_RIDE_PLAYERS_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.ride.mount.failure.cant_ride_players")), RIDE_LOOP_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.ride.mount.failure.loop")), WRONG_DIMENSION_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.ride.mount.failure.wrong_dimension"));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 32 */     dispatcher.register(
/* 33 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("ride")
/* 34 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 35 */         .then((
/* 36 */           (RequiredArgumentBuilder)CommandManager.<T>argument("target", (ArgumentType<T>)EntityArgumentType.entity())
/* 37 */           .then(
/* 38 */             CommandManager.literal("mount")
/* 39 */             .then(
/* 40 */               CommandManager.<T>argument("vehicle", (ArgumentType<T>)EntityArgumentType.entity())
/*    */               
/* 42 */               .executes(context -> executeMount((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), EntityArgumentType.getEntity(context, "vehicle"))))))
/*    */ 
/*    */ 
/*    */           
/* 46 */           .then(CommandManager.literal("dismount").executes(context -> executeDismount((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"))))));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static int executeMount(ServerCommandSource source, Entity rider, Entity vehicle) throws CommandSyntaxException {
/* 52 */     Entity entity = rider.getVehicle();
/* 53 */     if (entity != null)
/* 54 */       throw ALREADY_RIDING_EXCEPTION.create(rider.getDisplayName(), entity.getDisplayName()); 
/* 55 */     if (vehicle.getType() == EntityType.PLAYER)
/* 56 */       throw CANT_RIDE_PLAYERS_EXCEPTION.create(); 
/* 57 */     if (rider.streamSelfAndPassengers().anyMatch(passenger -> (passenger == entity)))
/* 58 */       throw RIDE_LOOP_EXCEPTION.create(); 
/* 59 */     if (rider.getWorld() != vehicle.getWorld())
/* 60 */       throw WRONG_DIMENSION_EXCEPTION.create(); 
/* 61 */     if (!rider.startRiding(vehicle, true)) {
/* 62 */       throw GENERIC_FAILURE_EXCEPTION.create(rider.getDisplayName(), vehicle.getDisplayName());
/*    */     }
/* 64 */     source.sendFeedback(() -> Text.translatable("commands.ride.mount.success", new Object[] { entity.getDisplayName(), entity2.getDisplayName() }), true);
/* 65 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   private static int executeDismount(ServerCommandSource source, Entity rider) throws CommandSyntaxException {
/* 70 */     Entity entity = rider.getVehicle();
/* 71 */     if (entity == null) {
/* 72 */       throw NOT_RIDING_EXCEPTION.create(rider.getDisplayName());
/*    */     }
/* 74 */     rider.stopRiding();
/* 75 */     source.sendFeedback(() -> Text.translatable("commands.ride.dismount.success", new Object[] { entity.getDisplayName(), entity2.getDisplayName() }), true);
/* 76 */     return 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\RideCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */