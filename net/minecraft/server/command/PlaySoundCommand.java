/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.FloatArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.IdentifierArgumentType;
/*     */ import net.minecraft.command.argument.Vec3ArgumentType;
/*     */ import net.minecraft.command.suggestion.SuggestionProviders;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PlaySoundCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  36 */     RequiredArgumentBuilder<ServerCommandSource, Identifier> requiredArgumentBuilder = (RequiredArgumentBuilder<ServerCommandSource, Identifier>)CommandManager.<T>argument("sound", (ArgumentType<T>)IdentifierArgumentType.identifier()).suggests(SuggestionProviders.cast(SuggestionProviders.AVAILABLE_SOUNDS)).executes(context -> execute((ServerCommandSource)context.getSource(), toList(((ServerCommandSource)context.getSource()).getPlayer()), IdentifierArgumentType.getIdentifier(context, "sound"), SoundCategory.MASTER, ((ServerCommandSource)context.getSource()).getPosition(), 1.0F, 1.0F, 0.0F));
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
/*  47 */     for (SoundCategory soundCategory : SoundCategory.values()) {
/*  48 */       requiredArgumentBuilder.then((ArgumentBuilder)makeArgumentsForCategory(soundCategory));
/*     */     }
/*     */     
/*  51 */     dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("playsound").requires((Predicate)CommandManager.requirePermissionLevel(2))).then((ArgumentBuilder)requiredArgumentBuilder));
/*     */   }
/*     */   private static final SimpleCommandExceptionType FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.playsound.failed"));
/*     */   private static LiteralArgumentBuilder<ServerCommandSource> makeArgumentsForCategory(SoundCategory category) {
/*  55 */     return (LiteralArgumentBuilder<ServerCommandSource>)((LiteralArgumentBuilder)CommandManager.literal(category.getName())
/*     */ 
/*     */       
/*  58 */       .executes(context -> execute((ServerCommandSource)context.getSource(), toList(((ServerCommandSource)context.getSource()).getPlayer()), IdentifierArgumentType.getIdentifier(context, "sound"), soundCategory, ((ServerCommandSource)context.getSource()).getPosition(), 1.0F, 1.0F, 0.0F)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  68 */       .then((
/*  69 */         (RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/*     */ 
/*     */         
/*  72 */         .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), IdentifierArgumentType.getIdentifier(context, "sound"), soundCategory, ((ServerCommandSource)context.getSource()).getPosition(), 1.0F, 1.0F, 0.0F)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  82 */         .then((
/*  83 */           (RequiredArgumentBuilder)CommandManager.<T>argument("pos", (ArgumentType<T>)Vec3ArgumentType.vec3())
/*     */ 
/*     */           
/*  86 */           .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), IdentifierArgumentType.getIdentifier(context, "sound"), soundCategory, Vec3ArgumentType.getVec3(context, "pos"), 1.0F, 1.0F, 0.0F)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  96 */           .then((
/*  97 */             (RequiredArgumentBuilder)CommandManager.<T>argument("volume", (ArgumentType<T>)FloatArgumentType.floatArg(0.0F))
/*     */ 
/*     */             
/* 100 */             .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), IdentifierArgumentType.getIdentifier(context, "sound"), soundCategory, Vec3ArgumentType.getVec3(context, "pos"), ((Float)context.getArgument("volume", Float.class)).floatValue(), 1.0F, 0.0F)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 110 */             .then((
/* 111 */               (RequiredArgumentBuilder)CommandManager.<T>argument("pitch", (ArgumentType<T>)FloatArgumentType.floatArg(0.0F, 2.0F))
/*     */ 
/*     */               
/* 114 */               .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), IdentifierArgumentType.getIdentifier(context, "sound"), soundCategory, Vec3ArgumentType.getVec3(context, "pos"), ((Float)context.getArgument("volume", Float.class)).floatValue(), ((Float)context.getArgument("pitch", Float.class)).floatValue(), 0.0F)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 124 */               .then(
/* 125 */                 CommandManager.<T>argument("minVolume", (ArgumentType<T>)FloatArgumentType.floatArg(0.0F, 1.0F))
/*     */ 
/*     */                 
/* 128 */                 .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), IdentifierArgumentType.getIdentifier(context, "sound"), soundCategory, Vec3ArgumentType.getVec3(context, "pos"), ((Float)context.getArgument("volume", Float.class)).floatValue(), ((Float)context.getArgument("pitch", Float.class)).floatValue(), ((Float)context.getArgument("minVolume", Float.class)).floatValue())))))));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Collection<ServerPlayerEntity> toList(@Nullable ServerPlayerEntity player) {
/* 146 */     return (player != null) ? List.<ServerPlayerEntity>of(player) : List.<ServerPlayerEntity>of();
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
/*     */   private static int execute(ServerCommandSource source, Collection<ServerPlayerEntity> targets, Identifier sound, SoundCategory category, Vec3d pos, float volume, float pitch, float minVolume) throws CommandSyntaxException {
/* 159 */     RegistryEntry<SoundEvent> registryEntry = RegistryEntry.of(SoundEvent.of(sound));
/* 160 */     double d = MathHelper.square(((SoundEvent)registryEntry.value()).getDistanceToTravel(volume));
/* 161 */     ServerWorld serverWorld = source.getWorld();
/* 162 */     long l = serverWorld.getRandom().nextLong();
/* 163 */     List<ServerPlayerEntity> list = new ArrayList<>();
/*     */     
/* 165 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 166 */       if (serverPlayerEntity.getWorld() != serverWorld)
/* 167 */         continue;  double e = pos.x - serverPlayerEntity.getX();
/* 168 */       double f = pos.y - serverPlayerEntity.getY();
/* 169 */       double g = pos.z - serverPlayerEntity.getZ();
/* 170 */       double h = e * e + f * f + g * g;
/* 171 */       Vec3d vec3d = pos;
/* 172 */       float i = volume;
/* 173 */       if (h > d) {
/* 174 */         if (minVolume <= 0.0F) {
/*     */           continue;
/*     */         }
/*     */         
/* 178 */         double j = Math.sqrt(h);
/* 179 */         vec3d = new Vec3d(serverPlayerEntity.getX() + e / j * 2.0D, serverPlayerEntity.getY() + f / j * 2.0D, serverPlayerEntity.getZ() + g / j * 2.0D);
/* 180 */         i = minVolume;
/*     */       } 
/*     */       
/* 183 */       serverPlayerEntity.networkHandler.sendPacket((Packet)new PlaySoundS2CPacket(registryEntry, category, vec3d.getX(), vec3d.getY(), vec3d.getZ(), i, pitch, l));
/* 184 */       list.add(serverPlayerEntity);
/*     */     } 
/*     */ 
/*     */     
/* 188 */     int k = list.size();
/* 189 */     if (k == 0) {
/* 190 */       throw FAILED_EXCEPTION.create();
/*     */     }
/* 192 */     if (k == 1) {
/*     */       
/* 194 */       source.sendFeedback(() -> Text.translatable("commands.playsound.success.single", new Object[] { Text.of(identifier), ((ServerPlayerEntity)list.getFirst()).getDisplayName() }), true);
/*     */     } else {
/*     */       
/* 197 */       source.sendFeedback(() -> Text.translatable("commands.playsound.success.multiple", new Object[] { Text.of(identifier), Integer.valueOf(i) }), true);
/*     */     } 
/*     */     
/* 200 */     return k;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\PlaySoundCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */