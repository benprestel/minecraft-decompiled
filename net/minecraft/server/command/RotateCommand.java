/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.command.argument.EntityAnchorArgumentType;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.command.argument.RotationArgumentType;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.Vec2f;
/*    */ 
/*    */ public class RotateCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 15 */     dispatcher.register(
/* 16 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("rotate")
/* 17 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 18 */         .then((
/* 19 */           (RequiredArgumentBuilder)CommandManager.<T>argument("target", (ArgumentType<T>)EntityArgumentType.entity())
/* 20 */           .then(
/* 21 */             CommandManager.<T>argument("rotation", (ArgumentType<T>)RotationArgumentType.rotation())
/*    */             
/* 23 */             .executes(context -> rotateToPos((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), RotationArgumentType.getRotation(context, "rotation")))))
/*    */ 
/*    */           
/* 26 */           .then((
/* 27 */             (LiteralArgumentBuilder)CommandManager.literal("facing")
/* 28 */             .then(
/* 29 */               CommandManager.literal("entity")
/* 30 */               .then((
/* 31 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("facingEntity", (ArgumentType<T>)EntityArgumentType.entity())
/*    */ 
/*    */                 
/* 34 */                 .executes(context -> rotateFacingLookTarget((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), new LookTarget.LookAtEntity(EntityArgumentType.getEntity(context, "facingEntity"), EntityAnchorArgumentType.EntityAnchor.FEET))))
/*    */ 
/*    */ 
/*    */ 
/*    */                 
/* 39 */                 .then(
/* 40 */                   CommandManager.<T>argument("facingAnchor", (ArgumentType<T>)EntityAnchorArgumentType.entityAnchor())
/*    */ 
/*    */                   
/* 43 */                   .executes(context -> rotateFacingLookTarget((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), new LookTarget.LookAtEntity(EntityArgumentType.getEntity(context, "facingEntity"), EntityAnchorArgumentType.getEntityAnchor(context, "facingAnchor"))))))))
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */             
/* 53 */             .then(
/* 54 */               CommandManager.<T>argument("facingLocation", (ArgumentType<T>)Vec3ArgumentType.vec3())
/*    */ 
/*    */               
/* 57 */               .executes(context -> rotateFacingLookTarget((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), new LookTarget.LookAtPosition(Vec3ArgumentType.getVec3(context, "facingLocation"))))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static int rotateToPos(ServerCommandSource source, Entity entity, PosArgument pos) {
/* 69 */     Vec2f vec2f = pos.getRotation(source);
/* 70 */     entity.rotate(vec2f.y, vec2f.x);
/* 71 */     source.sendFeedback(() -> Text.translatable("commands.rotate.success", new Object[] { entity.getDisplayName() }), true);
/* 72 */     return 1;
/*    */   }
/*    */   
/*    */   private static int rotateFacingLookTarget(ServerCommandSource source, Entity entity, LookTarget lookTarget) {
/* 76 */     lookTarget.look(source, entity);
/* 77 */     source.sendFeedback(() -> Text.translatable("commands.rotate.success", new Object[] { entity.getDisplayName() }), true);
/* 78 */     return 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\RotateCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */