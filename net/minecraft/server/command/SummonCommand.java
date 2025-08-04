/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.NbtCompoundArgumentType;
/*     */ import net.minecraft.command.argument.RegistryEntryReferenceArgumentType;
/*     */ import net.minecraft.command.argument.Vec3ArgumentType;
/*     */ import net.minecraft.command.suggestion.SuggestionProviders;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class SummonCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  32 */     dispatcher.register(
/*  33 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("summon")
/*  34 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  35 */         .then((
/*  36 */           (RequiredArgumentBuilder)CommandManager.<T>argument("entity", (ArgumentType<T>)RegistryEntryReferenceArgumentType.registryEntry(registryAccess, RegistryKeys.ENTITY_TYPE))
/*  37 */           .suggests(SuggestionProviders.cast(SuggestionProviders.SUMMONABLE_ENTITIES))
/*     */ 
/*     */           
/*  40 */           .executes(context -> execute((ServerCommandSource)context.getSource(), RegistryEntryReferenceArgumentType.getSummonableEntityType(context, "entity"), ((ServerCommandSource)context.getSource()).getPosition(), new NbtCompound(), true)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  47 */           .then((
/*  48 */             (RequiredArgumentBuilder)CommandManager.<T>argument("pos", (ArgumentType<T>)Vec3ArgumentType.vec3())
/*     */ 
/*     */             
/*  51 */             .executes(context -> execute((ServerCommandSource)context.getSource(), RegistryEntryReferenceArgumentType.getSummonableEntityType(context, "entity"), Vec3ArgumentType.getVec3(context, "pos"), new NbtCompound(), true)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  58 */             .then(
/*  59 */               CommandManager.<T>argument("nbt", (ArgumentType<T>)NbtCompoundArgumentType.nbtCompound())
/*     */ 
/*     */               
/*  62 */               .executes(context -> execute((ServerCommandSource)context.getSource(), RegistryEntryReferenceArgumentType.getSummonableEntityType(context, "entity"), Vec3ArgumentType.getVec3(context, "pos"), NbtCompoundArgumentType.getNbtCompound(context, "nbt"), false))))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static final SimpleCommandExceptionType FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.summon.failed"));
/*     */ 
/*     */   
/*     */   private static final SimpleCommandExceptionType FAILED_UUID_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.summon.failed.uuid"));
/*     */   
/*     */   private static final SimpleCommandExceptionType INVALID_POSITION_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.summon.invalidPosition"));
/*     */ 
/*     */   
/*     */   public static Entity summon(ServerCommandSource source, RegistryEntry.Reference<EntityType<?>> entityType, Vec3d pos, NbtCompound nbt, boolean initialize) throws CommandSyntaxException {
/*  76 */     BlockPos blockPos = BlockPos.ofFloored((Position)pos);
/*  77 */     if (!World.isValid(blockPos)) {
/*  78 */       throw INVALID_POSITION_EXCEPTION.create();
/*     */     }
/*  80 */     NbtCompound nbtCompound = nbt.copy();
/*  81 */     nbtCompound.putString("id", entityType.registryKey().getValue().toString());
/*  82 */     ServerWorld serverWorld = source.getWorld();
/*  83 */     Entity entity = EntityType.loadEntityWithPassengers(nbtCompound, (World)serverWorld, SpawnReason.COMMAND, entity -> {
/*     */           entity.refreshPositionAndAngles(vec3d.x, vec3d.y, vec3d.z, entity.getYaw(), entity.getPitch());
/*     */           return entity;
/*     */         });
/*  87 */     if (entity == null) {
/*  88 */       throw FAILED_EXCEPTION.create();
/*     */     }
/*  90 */     if (initialize && entity instanceof MobEntity) {
/*  91 */       ((MobEntity)entity).initialize((ServerWorldAccess)source.getWorld(), source.getWorld().getLocalDifficulty(entity.getBlockPos()), SpawnReason.COMMAND, null);
/*     */     }
/*     */     
/*  94 */     if (!serverWorld.spawnNewEntityAndPassengers(entity)) {
/*  95 */       throw FAILED_UUID_EXCEPTION.create();
/*     */     }
/*  97 */     return entity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int execute(ServerCommandSource source, RegistryEntry.Reference<EntityType<?>> entityType, Vec3d pos, NbtCompound nbt, boolean initialize) throws CommandSyntaxException {
/* 104 */     Entity entity = summon(source, entityType, pos, nbt, initialize);
/* 105 */     source.sendFeedback(() -> Text.translatable("commands.summon.success", new Object[] { entity.getDisplayName() }), true);
/* 106 */     return 1;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\SummonCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */