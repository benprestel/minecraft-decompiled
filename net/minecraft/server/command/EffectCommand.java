/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.BoolArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.Collection;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.RegistryEntryReferenceArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.text.Text;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EffectCommand {
/*     */   private static final SimpleCommandExceptionType GIVE_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.effect.give.failed"));
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  32 */     dispatcher.register(
/*  33 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("effect")
/*  34 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  35 */         .then((
/*  36 */           (LiteralArgumentBuilder)CommandManager.literal("clear")
/*  37 */           .executes(context -> executeClear((ServerCommandSource)context.getSource(), (Collection<? extends Entity>)ImmutableList.of(((ServerCommandSource)context.getSource()).getEntityOrThrow()))))
/*  38 */           .then((
/*  39 */             (RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities())
/*  40 */             .executes(context -> executeClear((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"))))
/*  41 */             .then(
/*  42 */               CommandManager.<T>argument("effect", (ArgumentType<T>)RegistryEntryReferenceArgumentType.registryEntry(registryAccess, RegistryKeys.STATUS_EFFECT))
/*     */ 
/*     */               
/*  45 */               .executes(context -> executeClear((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), (RegistryEntry<StatusEffect>)RegistryEntryReferenceArgumentType.getStatusEffect(context, "effect")))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  51 */         .then(
/*  52 */           CommandManager.literal("give")
/*  53 */           .then(
/*  54 */             CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities())
/*  55 */             .then((
/*  56 */               (RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("effect", (ArgumentType<T>)RegistryEntryReferenceArgumentType.registryEntry(registryAccess, RegistryKeys.STATUS_EFFECT))
/*     */ 
/*     */               
/*  59 */               .executes(context -> executeGive((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), (RegistryEntry<StatusEffect>)RegistryEntryReferenceArgumentType.getStatusEffect(context, "effect"), null, 0, true)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  67 */               .then((
/*  68 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("seconds", (ArgumentType<T>)IntegerArgumentType.integer(1, 1000000))
/*     */ 
/*     */                 
/*  71 */                 .executes(context -> executeGive((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), (RegistryEntry<StatusEffect>)RegistryEntryReferenceArgumentType.getStatusEffect(context, "effect"), Integer.valueOf(IntegerArgumentType.getInteger(context, "seconds")), 0, true)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*  79 */                 .then((
/*  80 */                   (RequiredArgumentBuilder)CommandManager.<T>argument("amplifier", (ArgumentType<T>)IntegerArgumentType.integer(0, 255))
/*     */ 
/*     */                   
/*  83 */                   .executes(context -> executeGive((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), (RegistryEntry<StatusEffect>)RegistryEntryReferenceArgumentType.getStatusEffect(context, "effect"), Integer.valueOf(IntegerArgumentType.getInteger(context, "seconds")), IntegerArgumentType.getInteger(context, "amplifier"), true)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/*  91 */                   .then(
/*  92 */                     CommandManager.<T>argument("hideParticles", (ArgumentType<T>)BoolArgumentType.bool())
/*     */ 
/*     */                     
/*  95 */                     .executes(context -> executeGive((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), (RegistryEntry<StatusEffect>)RegistryEntryReferenceArgumentType.getStatusEffect(context, "effect"), Integer.valueOf(IntegerArgumentType.getInteger(context, "seconds")), IntegerArgumentType.getInteger(context, "amplifier"), !BoolArgumentType.getBool(context, "hideParticles")))))))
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
/* 106 */               .then((
/* 107 */                 (LiteralArgumentBuilder)CommandManager.literal("infinite")
/*     */ 
/*     */                 
/* 110 */                 .executes(context -> executeGive((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), (RegistryEntry<StatusEffect>)RegistryEntryReferenceArgumentType.getStatusEffect(context, "effect"), Integer.valueOf(-1), 0, true)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 118 */                 .then((
/* 119 */                   (RequiredArgumentBuilder)CommandManager.<T>argument("amplifier", (ArgumentType<T>)IntegerArgumentType.integer(0, 255))
/*     */ 
/*     */                   
/* 122 */                   .executes(context -> executeGive((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), (RegistryEntry<StatusEffect>)RegistryEntryReferenceArgumentType.getStatusEffect(context, "effect"), Integer.valueOf(-1), IntegerArgumentType.getInteger(context, "amplifier"), true)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 130 */                   .then(
/* 131 */                     CommandManager.<T>argument("hideParticles", (ArgumentType<T>)BoolArgumentType.bool())
/*     */ 
/*     */                     
/* 134 */                     .executes(context -> executeGive((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), (RegistryEntry<StatusEffect>)RegistryEntryReferenceArgumentType.getStatusEffect(context, "effect"), Integer.valueOf(-1), IntegerArgumentType.getInteger(context, "amplifier"), !BoolArgumentType.getBool(context, "hideParticles"))))))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final SimpleCommandExceptionType CLEAR_EVERYTHING_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.effect.clear.everything.failed"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final SimpleCommandExceptionType CLEAR_SPECIFIC_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.effect.clear.specific.failed"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeGive(ServerCommandSource source, Collection<? extends Entity> targets, RegistryEntry<StatusEffect> statusEffect, @Nullable Integer seconds, int amplifier, boolean showParticles) throws CommandSyntaxException {
/*     */     int j;
/* 159 */     StatusEffect statusEffect2 = (StatusEffect)statusEffect.value();
/* 160 */     int i = 0;
/*     */     
/* 162 */     if (seconds != null) {
/* 163 */       if (statusEffect2.isInstant()) {
/* 164 */         j = seconds.intValue();
/* 165 */       } else if (seconds.intValue() == -1) {
/* 166 */         j = -1;
/*     */       } else {
/* 168 */         j = seconds.intValue() * 20;
/*     */       } 
/* 170 */     } else if (statusEffect2.isInstant()) {
/* 171 */       j = 1;
/*     */     } else {
/* 173 */       j = 600;
/*     */     } 
/*     */     
/* 176 */     for (Entity entity : targets) {
/* 177 */       if (entity instanceof LivingEntity) {
/* 178 */         StatusEffectInstance statusEffectInstance = new StatusEffectInstance(statusEffect, j, amplifier, false, showParticles);
/* 179 */         if (((LivingEntity)entity).addStatusEffect(statusEffectInstance, source.getEntity())) {
/* 180 */           i++;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 185 */     if (i == 0) {
/* 186 */       throw GIVE_FAILED_EXCEPTION.create();
/*     */     }
/* 188 */     if (targets.size() == 1) {
/*     */       
/* 190 */       source.sendFeedback(() -> Text.translatable("commands.effect.give.success.single", new Object[] { statusEffect.getName(), ((Entity)collection.iterator().next()).getDisplayName(), Integer.valueOf(i / 20) }), true);
/*     */     }
/*     */     else {
/*     */       
/* 194 */       source.sendFeedback(() -> Text.translatable("commands.effect.give.success.multiple", new Object[] { statusEffect.getName(), Integer.valueOf(collection.size()), Integer.valueOf(i / 20) }), true);
/*     */     } 
/*     */     
/* 197 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeClear(ServerCommandSource source, Collection<? extends Entity> targets) throws CommandSyntaxException {
/* 202 */     int i = 0;
/*     */     
/* 204 */     for (Entity entity : targets) {
/* 205 */       if (entity instanceof LivingEntity && ((LivingEntity)entity).clearStatusEffects()) {
/* 206 */         i++;
/*     */       }
/*     */     } 
/*     */     
/* 210 */     if (i == 0) {
/* 211 */       throw CLEAR_EVERYTHING_FAILED_EXCEPTION.create();
/*     */     }
/* 213 */     if (targets.size() == 1) {
/* 214 */       source.sendFeedback(() -> Text.translatable("commands.effect.clear.everything.success.single", new Object[] { ((Entity)collection.iterator().next()).getDisplayName() }), true);
/*     */     } else {
/* 216 */       source.sendFeedback(() -> Text.translatable("commands.effect.clear.everything.success.multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 219 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeClear(ServerCommandSource source, Collection<? extends Entity> targets, RegistryEntry<StatusEffect> statusEffect) throws CommandSyntaxException {
/* 224 */     StatusEffect statusEffect2 = (StatusEffect)statusEffect.value();
/* 225 */     int i = 0;
/*     */     
/* 227 */     for (Entity entity : targets) {
/* 228 */       if (entity instanceof LivingEntity && ((LivingEntity)entity).removeStatusEffect(statusEffect)) {
/* 229 */         i++;
/*     */       }
/*     */     } 
/*     */     
/* 233 */     if (i == 0) {
/* 234 */       throw CLEAR_SPECIFIC_FAILED_EXCEPTION.create();
/*     */     }
/* 236 */     if (targets.size() == 1) {
/*     */       
/* 238 */       source.sendFeedback(() -> Text.translatable("commands.effect.clear.specific.success.single", new Object[] { statusEffect.getName(), ((Entity)collection.iterator().next()).getDisplayName() }), true);
/*     */     }
/*     */     else {
/*     */       
/* 242 */       source.sendFeedback(() -> Text.translatable("commands.effect.clear.specific.success.multiple", new Object[] { statusEffect.getName(), Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 245 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\EffectCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */