/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.FloatArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.RegistryEntryReferenceArgumentType;
/*     */ import net.minecraft.command.argument.Vec3ArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class DamageCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  20 */     dispatcher.register(
/*  21 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("damage")
/*  22 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  23 */         .then(
/*  24 */           CommandManager.<T>argument("target", (ArgumentType<T>)EntityArgumentType.entity())
/*  25 */           .then((
/*  26 */             (RequiredArgumentBuilder)CommandManager.<T>argument("amount", (ArgumentType<T>)FloatArgumentType.floatArg(0.0F))
/*     */ 
/*     */             
/*  29 */             .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), FloatArgumentType.getFloat(context, "amount"), ((ServerCommandSource)context.getSource()).getWorld().getDamageSources().generic())))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  35 */             .then((
/*  36 */               (RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("damageType", (ArgumentType<T>)RegistryEntryReferenceArgumentType.registryEntry(registryAccess, RegistryKeys.DAMAGE_TYPE))
/*     */ 
/*     */               
/*  39 */               .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), FloatArgumentType.getFloat(context, "amount"), new DamageSource((RegistryEntry)RegistryEntryReferenceArgumentType.getRegistryEntry(context, "damageType", RegistryKeys.DAMAGE_TYPE)))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  45 */               .then(
/*  46 */                 CommandManager.literal("at")
/*  47 */                 .then(
/*  48 */                   CommandManager.<T>argument("location", (ArgumentType<T>)Vec3ArgumentType.vec3())
/*     */ 
/*     */                   
/*  51 */                   .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), FloatArgumentType.getFloat(context, "amount"), new DamageSource((RegistryEntry)RegistryEntryReferenceArgumentType.getRegistryEntry(context, "damageType", RegistryKeys.DAMAGE_TYPE), Vec3ArgumentType.getVec3(context, "location")))))))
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
/*  62 */               .then(
/*  63 */                 CommandManager.literal("by")
/*  64 */                 .then((
/*  65 */                   (RequiredArgumentBuilder)CommandManager.<T>argument("entity", (ArgumentType<T>)EntityArgumentType.entity())
/*     */ 
/*     */                   
/*  68 */                   .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), FloatArgumentType.getFloat(context, "amount"), new DamageSource((RegistryEntry)RegistryEntryReferenceArgumentType.getRegistryEntry(context, "damageType", RegistryKeys.DAMAGE_TYPE), EntityArgumentType.getEntity(context, "entity")))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/*  77 */                   .then(
/*  78 */                     CommandManager.literal("from")
/*  79 */                     .then(
/*  80 */                       CommandManager.<T>argument("cause", (ArgumentType<T>)EntityArgumentType.entity())
/*     */ 
/*     */                       
/*  83 */                       .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), FloatArgumentType.getFloat(context, "amount"), new DamageSource((RegistryEntry)RegistryEntryReferenceArgumentType.getRegistryEntry(context, "damageType", RegistryKeys.DAMAGE_TYPE), EntityArgumentType.getEntity(context, "entity"), EntityArgumentType.getEntity(context, "cause"))))))))))));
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
/*     */   private static final SimpleCommandExceptionType INVULNERABLE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.damage.invulnerable"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int execute(ServerCommandSource source, Entity target, float amount, DamageSource damageSource) throws CommandSyntaxException {
/* 104 */     if (target.damage(source.getWorld(), damageSource, amount)) {
/* 105 */       source.sendFeedback(() -> Text.translatable("commands.damage.success", new Object[] { Float.valueOf(f), entity.getDisplayName() }), true);
/* 106 */       return 1;
/*     */     } 
/* 108 */     throw INVULNERABLE_EXCEPTION.create();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DamageCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */