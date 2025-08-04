/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.FloatArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.Collection;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.ParticleEffectArgumentType;
/*     */ import net.minecraft.command.argument.Vec3ArgumentType;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ public class ParticleCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  23 */     dispatcher.register(
/*  24 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("particle")
/*  25 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  26 */         .then((
/*  27 */           (RequiredArgumentBuilder)CommandManager.<T>argument("name", (ArgumentType<T>)ParticleEffectArgumentType.particleEffect(registryAccess))
/*     */ 
/*     */           
/*  30 */           .executes(context -> execute((ServerCommandSource)context.getSource(), ParticleEffectArgumentType.getParticle(context, "name"), ((ServerCommandSource)context.getSource()).getPosition(), Vec3d.ZERO, 0.0F, 0, false, ((ServerCommandSource)context.getSource()).getServer().getPlayerManager().getPlayerList())))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  40 */           .then((
/*  41 */             (RequiredArgumentBuilder)CommandManager.<T>argument("pos", (ArgumentType<T>)Vec3ArgumentType.vec3())
/*     */ 
/*     */             
/*  44 */             .executes(context -> execute((ServerCommandSource)context.getSource(), ParticleEffectArgumentType.getParticle(context, "name"), Vec3ArgumentType.getVec3(context, "pos"), Vec3d.ZERO, 0.0F, 0, false, ((ServerCommandSource)context.getSource()).getServer().getPlayerManager().getPlayerList())))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  54 */             .then(
/*  55 */               CommandManager.<T>argument("delta", (ArgumentType<T>)Vec3ArgumentType.vec3(false))
/*  56 */               .then(
/*  57 */                 CommandManager.<T>argument("speed", (ArgumentType<T>)FloatArgumentType.floatArg(0.0F))
/*  58 */                 .then((
/*  59 */                   (RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("count", (ArgumentType<T>)IntegerArgumentType.integer(0))
/*     */ 
/*     */                   
/*  62 */                   .executes(context -> execute((ServerCommandSource)context.getSource(), ParticleEffectArgumentType.getParticle(context, "name"), Vec3ArgumentType.getVec3(context, "pos"), Vec3ArgumentType.getVec3(context, "delta"), FloatArgumentType.getFloat(context, "speed"), IntegerArgumentType.getInteger(context, "count"), false, ((ServerCommandSource)context.getSource()).getServer().getPlayerManager().getPlayerList())))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/*  72 */                   .then((
/*  73 */                     (LiteralArgumentBuilder)CommandManager.literal("force")
/*     */ 
/*     */                     
/*  76 */                     .executes(context -> execute((ServerCommandSource)context.getSource(), ParticleEffectArgumentType.getParticle(context, "name"), Vec3ArgumentType.getVec3(context, "pos"), Vec3ArgumentType.getVec3(context, "delta"), FloatArgumentType.getFloat(context, "speed"), IntegerArgumentType.getInteger(context, "count"), true, ((ServerCommandSource)context.getSource()).getServer().getPlayerManager().getPlayerList())))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/*  86 */                     .then(
/*  87 */                       CommandManager.<T>argument("viewers", (ArgumentType<T>)EntityArgumentType.players())
/*     */ 
/*     */                       
/*  90 */                       .executes(context -> execute((ServerCommandSource)context.getSource(), ParticleEffectArgumentType.getParticle(context, "name"), Vec3ArgumentType.getVec3(context, "pos"), Vec3ArgumentType.getVec3(context, "delta"), FloatArgumentType.getFloat(context, "speed"), IntegerArgumentType.getInteger(context, "count"), true, EntityArgumentType.getPlayers(context, "viewers"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 102 */                   .then((
/* 103 */                     (LiteralArgumentBuilder)CommandManager.literal("normal")
/*     */ 
/*     */                     
/* 106 */                     .executes(context -> execute((ServerCommandSource)context.getSource(), ParticleEffectArgumentType.getParticle(context, "name"), Vec3ArgumentType.getVec3(context, "pos"), Vec3ArgumentType.getVec3(context, "delta"), FloatArgumentType.getFloat(context, "speed"), IntegerArgumentType.getInteger(context, "count"), false, ((ServerCommandSource)context.getSource()).getServer().getPlayerManager().getPlayerList())))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 116 */                     .then(
/* 117 */                       CommandManager.<T>argument("viewers", (ArgumentType<T>)EntityArgumentType.players())
/*     */ 
/*     */                       
/* 120 */                       .executes(context -> execute((ServerCommandSource)context.getSource(), ParticleEffectArgumentType.getParticle(context, "name"), Vec3ArgumentType.getVec3(context, "pos"), Vec3ArgumentType.getVec3(context, "delta"), FloatArgumentType.getFloat(context, "speed"), IntegerArgumentType.getInteger(context, "count"), false, EntityArgumentType.getPlayers(context, "viewers")))))))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final SimpleCommandExceptionType FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.particle.failed"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int execute(ServerCommandSource source, ParticleEffect parameters, Vec3d pos, Vec3d delta, float speed, int count, boolean force, Collection<ServerPlayerEntity> viewers) throws CommandSyntaxException {
/* 143 */     int i = 0;
/*     */     
/* 145 */     for (ServerPlayerEntity serverPlayerEntity : viewers) {
/* 146 */       if (source.getWorld().spawnParticles(serverPlayerEntity, parameters, force, false, pos.x, pos.y, pos.z, count, delta.x, delta.y, delta.z, speed)) {
/* 147 */         i++;
/*     */       }
/*     */     } 
/*     */     
/* 151 */     if (i == 0) {
/* 152 */       throw FAILED_EXCEPTION.create();
/*     */     }
/* 154 */     source.sendFeedback(() -> Text.translatable("commands.particle.success", new Object[] { Registries.PARTICLE_TYPE.getId(particleEffect.getType()).toString() }), true);
/* 155 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ParticleCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */