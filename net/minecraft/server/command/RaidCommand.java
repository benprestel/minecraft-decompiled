/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import java.util.Set;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.TextArgumentType;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.raid.RaiderEntity;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.village.raid.Raid;
/*     */ import net.minecraft.village.raid.RaidManager;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class RaidCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  28 */     dispatcher.register(
/*  29 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("raid")
/*  30 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/*  31 */         .then(CommandManager.literal("start")
/*     */           
/*  33 */           .then(
/*  34 */             CommandManager.<T>argument("omenlvl", (ArgumentType<T>)IntegerArgumentType.integer(0))
/*  35 */             .executes(context -> executeStart((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "omenlvl"))))))
/*     */ 
/*     */         
/*  38 */         .then(CommandManager.literal("stop").executes(context -> executeStop((ServerCommandSource)context.getSource()))))
/*  39 */         .then(CommandManager.literal("check").executes(context -> executeCheck((ServerCommandSource)context.getSource()))))
/*  40 */         .then(CommandManager.literal("sound")
/*     */           
/*  42 */           .then(
/*  43 */             CommandManager.<T>argument("type", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*  44 */             .executes(context -> executeSound((ServerCommandSource)context.getSource(), TextArgumentType.parseTextArgument(context, "type"))))))
/*     */ 
/*     */         
/*  47 */         .then(CommandManager.literal("spawnleader").executes(context -> executeSpawnLeader((ServerCommandSource)context.getSource()))))
/*     */ 
/*     */         
/*  50 */         .then(CommandManager.literal("setomen").then(
/*  51 */             CommandManager.<T>argument("level", (ArgumentType<T>)IntegerArgumentType.integer(0))
/*  52 */             .executes(context -> executeSetOmen((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "level"))))))
/*     */ 
/*     */         
/*  55 */         .then(CommandManager.literal("glow").executes(context -> executeGlow((ServerCommandSource)context.getSource()))));
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeGlow(ServerCommandSource source) throws CommandSyntaxException {
/*  60 */     Raid raid = getRaid(source.getPlayerOrThrow());
/*  61 */     if (raid != null) {
/*  62 */       Set<RaiderEntity> set = raid.getAllRaiders(); for (RaiderEntity raiderEntity : set) {
/*  63 */         raiderEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 1000, 1));
/*     */       }
/*     */     } 
/*     */     
/*  67 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeSetOmen(ServerCommandSource source, int level) throws CommandSyntaxException {
/*  71 */     Raid raid = getRaid(source.getPlayerOrThrow());
/*  72 */     if (raid != null) {
/*  73 */       int i = raid.getMaxAcceptableBadOmenLevel();
/*  74 */       if (level > i) {
/*  75 */         source.sendError((Text)Text.literal("Sorry, the max raid omen level you can set is " + i));
/*     */       } else {
/*  77 */         int j = raid.getBadOmenLevel();
/*  78 */         raid.setBadOmenLevel(level);
/*  79 */         source.sendFeedback(() -> Text.literal("Changed village's raid omen level from " + i + " to " + j), false);
/*     */       } 
/*     */     } else {
/*  82 */       source.sendError((Text)Text.literal("No raid found here"));
/*     */     } 
/*     */     
/*  85 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeSpawnLeader(ServerCommandSource source) {
/*  89 */     source.sendFeedback(() -> Text.literal("Spawned a raid captain"), false);
/*  90 */     RaiderEntity raiderEntity = (RaiderEntity)EntityType.PILLAGER.create((World)source.getWorld(), SpawnReason.COMMAND);
/*  91 */     if (raiderEntity == null) {
/*  92 */       source.sendError((Text)Text.literal("Pillager failed to spawn"));
/*  93 */       return 0;
/*     */     } 
/*  95 */     raiderEntity.setPatrolLeader(true);
/*  96 */     raiderEntity.equipStack(EquipmentSlot.HEAD, Raid.createOminousBanner((RegistryEntryLookup)source.getRegistryManager().getOrThrow(RegistryKeys.BANNER_PATTERN)));
/*  97 */     raiderEntity.setPosition((source.getPosition()).x, (source.getPosition()).y, (source.getPosition()).z);
/*  98 */     raiderEntity.initialize((ServerWorldAccess)source.getWorld(), source.getWorld().getLocalDifficulty(BlockPos.ofFloored((Position)source.getPosition())), SpawnReason.COMMAND, null);
/*  99 */     source.getWorld().spawnEntityAndPassengers((Entity)raiderEntity);
/* 100 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeSound(ServerCommandSource source, @Nullable Text type) {
/* 105 */     if (type != null && type.getString().equals("local")) {
/* 106 */       ServerWorld serverWorld = source.getWorld();
/* 107 */       Vec3d vec3d = source.getPosition().add(5.0D, 0.0D, 0.0D);
/* 108 */       serverWorld.playSound(null, vec3d.x, vec3d.y, vec3d.z, (RegistryEntry)SoundEvents.EVENT_RAID_HORN, SoundCategory.NEUTRAL, 2.0F, 1.0F, serverWorld.random.nextLong());
/*     */     } 
/*     */     
/* 111 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeStart(ServerCommandSource source, int level) throws CommandSyntaxException {
/* 115 */     ServerPlayerEntity serverPlayerEntity = source.getPlayerOrThrow();
/* 116 */     BlockPos blockPos = serverPlayerEntity.getBlockPos();
/* 117 */     if (serverPlayerEntity.getWorld().hasRaidAt(blockPos)) {
/* 118 */       source.sendError((Text)Text.literal("Raid already started close by"));
/* 119 */       return -1;
/*     */     } 
/* 121 */     RaidManager raidManager = serverPlayerEntity.getWorld().getRaidManager();
/* 122 */     Raid raid = raidManager.startRaid(serverPlayerEntity, serverPlayerEntity.getBlockPos());
/* 123 */     if (raid != null) {
/* 124 */       raid.setBadOmenLevel(level);
/* 125 */       raidManager.markDirty();
/* 126 */       source.sendFeedback(() -> Text.literal("Created a raid in your local village"), false);
/*     */     } else {
/* 128 */       source.sendError((Text)Text.literal("Failed to create a raid in your local village"));
/*     */     } 
/*     */     
/* 131 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeStop(ServerCommandSource source) throws CommandSyntaxException {
/* 136 */     ServerPlayerEntity serverPlayerEntity = source.getPlayerOrThrow();
/* 137 */     BlockPos blockPos = serverPlayerEntity.getBlockPos();
/* 138 */     Raid raid = serverPlayerEntity.getWorld().getRaidAt(blockPos);
/* 139 */     if (raid != null) {
/* 140 */       raid.invalidate();
/* 141 */       source.sendFeedback(() -> Text.literal("Stopped raid"), false);
/* 142 */       return 1;
/*     */     } 
/* 144 */     source.sendError((Text)Text.literal("No raid here"));
/* 145 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeCheck(ServerCommandSource source) throws CommandSyntaxException {
/* 150 */     Raid raid = getRaid(source.getPlayerOrThrow());
/* 151 */     if (raid != null) {
/* 152 */       StringBuilder stringBuilder = new StringBuilder();
/* 153 */       stringBuilder.append("Found a started raid! ");
/* 154 */       source.sendFeedback(() -> Text.literal(stringBuilder.toString()), false);
/* 155 */       StringBuilder stringBuilder2 = new StringBuilder();
/* 156 */       stringBuilder2.append("Num groups spawned: ");
/* 157 */       stringBuilder2.append(raid.getGroupsSpawned());
/* 158 */       stringBuilder2.append(" Raid omen level: ");
/* 159 */       stringBuilder2.append(raid.getBadOmenLevel());
/* 160 */       stringBuilder2.append(" Num mobs: ");
/* 161 */       stringBuilder2.append(raid.getRaiderCount());
/* 162 */       stringBuilder2.append(" Raid health: ");
/* 163 */       stringBuilder2.append(raid.getCurrentRaiderHealth());
/* 164 */       stringBuilder2.append(" / ");
/* 165 */       stringBuilder2.append(raid.getTotalHealth());
/* 166 */       source.sendFeedback(() -> Text.literal(stringBuilder.toString()), false);
/* 167 */       return 1;
/*     */     } 
/* 169 */     source.sendError((Text)Text.literal("Found no started raids"));
/* 170 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static Raid getRaid(ServerPlayerEntity player) {
/* 176 */     return player.getWorld().getRaidAt(player.getBlockPos());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\RaidCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */