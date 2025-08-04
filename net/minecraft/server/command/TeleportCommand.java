/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.tree.CommandNode;
/*     */ import com.mojang.brigadier.tree.LiteralCommandNode;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Locale;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.argument.EntityAnchorArgumentType;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.PosArgument;
/*     */ import net.minecraft.command.argument.RotationArgumentType;
/*     */ import net.minecraft.command.argument.Vec3ArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.packet.s2c.play.PositionFlag;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TeleportCommand {
/*     */   private static final SimpleCommandExceptionType INVALID_POSITION_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.teleport.invalidPosition"));
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  36 */     LiteralCommandNode<ServerCommandSource> literalCommandNode = dispatcher.register(
/*  37 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("teleport")
/*  38 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  39 */         .then(
/*  40 */           CommandManager.<T>argument("location", (ArgumentType<T>)Vec3ArgumentType.vec3())
/*     */ 
/*     */           
/*  43 */           .executes(context -> execute((ServerCommandSource)context.getSource(), Collections.singleton(((ServerCommandSource)context.getSource()).getEntityOrThrow()), ((ServerCommandSource)context.getSource()).getWorld(), Vec3ArgumentType.getPosArgument(context, "location"), null, null))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  52 */         .then(
/*  53 */           CommandManager.<T>argument("destination", (ArgumentType<T>)EntityArgumentType.entity())
/*     */ 
/*     */           
/*  56 */           .executes(context -> execute((ServerCommandSource)context.getSource(), Collections.singleton(((ServerCommandSource)context.getSource()).getEntityOrThrow()), EntityArgumentType.getEntity(context, "destination")))))
/*     */ 
/*     */ 
/*     */         
/*  60 */         .then((
/*  61 */           (RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities())
/*  62 */           .then((
/*  63 */             (RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("location", (ArgumentType<T>)Vec3ArgumentType.vec3())
/*     */ 
/*     */             
/*  66 */             .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), ((ServerCommandSource)context.getSource()).getWorld(), Vec3ArgumentType.getPosArgument(context, "location"), null, null)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  74 */             .then(
/*  75 */               CommandManager.<T>argument("rotation", (ArgumentType<T>)RotationArgumentType.rotation())
/*     */ 
/*     */               
/*  78 */               .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), ((ServerCommandSource)context.getSource()).getWorld(), Vec3ArgumentType.getPosArgument(context, "location"), RotationArgumentType.getRotation(context, "rotation"), null))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  87 */             .then((
/*  88 */               (LiteralArgumentBuilder)CommandManager.literal("facing")
/*  89 */               .then(
/*  90 */                 CommandManager.literal("entity")
/*  91 */                 .then((
/*  92 */                   (RequiredArgumentBuilder)CommandManager.<T>argument("facingEntity", (ArgumentType<T>)EntityArgumentType.entity())
/*     */ 
/*     */                   
/*  95 */                   .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), ((ServerCommandSource)context.getSource()).getWorld(), Vec3ArgumentType.getPosArgument(context, "location"), null, new LookTarget.LookAtEntity(EntityArgumentType.getEntity(context, "facingEntity"), EntityAnchorArgumentType.EntityAnchor.FEET))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 103 */                   .then(
/* 104 */                     CommandManager.<T>argument("facingAnchor", (ArgumentType<T>)EntityAnchorArgumentType.entityAnchor())
/*     */ 
/*     */                     
/* 107 */                     .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), ((ServerCommandSource)context.getSource()).getWorld(), Vec3ArgumentType.getPosArgument(context, "location"), null, new LookTarget.LookAtEntity(EntityArgumentType.getEntity(context, "facingEntity"), EntityAnchorArgumentType.getEntityAnchor(context, "facingAnchor"))))))))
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
/* 120 */               .then(
/* 121 */                 CommandManager.<T>argument("facingLocation", (ArgumentType<T>)Vec3ArgumentType.vec3())
/*     */ 
/*     */                 
/* 124 */                 .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), ((ServerCommandSource)context.getSource()).getWorld(), Vec3ArgumentType.getPosArgument(context, "location"), null, new LookTarget.LookAtPosition(Vec3ArgumentType.getVec3(context, "facingLocation"))))))))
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
/* 135 */           .then(
/* 136 */             CommandManager.<T>argument("destination", (ArgumentType<T>)EntityArgumentType.entity())
/*     */             
/* 138 */             .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), EntityArgumentType.getEntity(context, "destination"))))));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 143 */     dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("tp").requires((Predicate)CommandManager.requirePermissionLevel(2))).redirect((CommandNode)literalCommandNode));
/*     */   }
/*     */   
/*     */   private static int execute(ServerCommandSource source, Collection<? extends Entity> targets, Entity destination) throws CommandSyntaxException {
/* 147 */     for (Entity entity : targets)
/*     */     {
/* 149 */       teleport(source, entity, (ServerWorld)destination.getWorld(), destination.getX(), destination.getY(), destination.getZ(), EnumSet.noneOf(PositionFlag.class), destination.getYaw(), destination.getPitch(), null);
/*     */     }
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
/* 162 */     if (targets.size() == 1) {
/*     */       
/* 164 */       source.sendFeedback(() -> Text.translatable("commands.teleport.success.entity.single", new Object[] { ((Entity)collection.iterator().next()).getDisplayName(), entity.getDisplayName() }), true);
/*     */     }
/*     */     else {
/*     */       
/* 168 */       source.sendFeedback(() -> Text.translatable("commands.teleport.success.entity.multiple", new Object[] { Integer.valueOf(collection.size()), entity.getDisplayName() }), true);
/*     */     } 
/*     */     
/* 171 */     return targets.size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int execute(ServerCommandSource source, Collection<? extends Entity> targets, ServerWorld world, PosArgument location, @Nullable PosArgument rotation, @Nullable LookTarget facingLocation) throws CommandSyntaxException {
/* 182 */     Vec3d vec3d = location.getPos(source);
/* 183 */     Vec2f vec2f = (rotation == null) ? null : rotation.getRotation(source);
/*     */     
/* 185 */     for (Entity entity : targets) {
/* 186 */       Set<PositionFlag> set = getFlags(location, rotation, (entity.getWorld().getRegistryKey() == world.getRegistryKey()));
/* 187 */       if (vec2f == null) {
/* 188 */         teleport(source, entity, world, vec3d.x, vec3d.y, vec3d.z, set, entity.getYaw(), entity.getPitch(), facingLocation); continue;
/*     */       } 
/* 190 */       teleport(source, entity, world, vec3d.x, vec3d.y, vec3d.z, set, vec2f.y, vec2f.x, facingLocation);
/*     */     } 
/*     */ 
/*     */     
/* 194 */     if (targets.size() == 1) {
/*     */ 
/*     */       
/* 197 */       source.sendFeedback(() -> Text.translatable("commands.teleport.success.location.single", new Object[] { ((Entity)collection.iterator().next()).getDisplayName(), formatFloat(vec3d.x), formatFloat(vec3d.y), formatFloat(vec3d.z) }), true);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 207 */       source.sendFeedback(() -> Text.translatable("commands.teleport.success.location.multiple", new Object[] { Integer.valueOf(collection.size()), formatFloat(vec3d.x), formatFloat(vec3d.y), formatFloat(vec3d.z) }), true);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 212 */     return targets.size();
/*     */   }
/*     */   
/*     */   private static Set<PositionFlag> getFlags(PosArgument pos, @Nullable PosArgument rotation, boolean sameDimension) {
/* 216 */     Set<PositionFlag> set = EnumSet.noneOf(PositionFlag.class);
/* 217 */     if (pos.isXRelative()) {
/* 218 */       set.add(PositionFlag.DELTA_X);
/* 219 */       if (sameDimension) {
/* 220 */         set.add(PositionFlag.X);
/*     */       }
/*     */     } 
/*     */     
/* 224 */     if (pos.isYRelative()) {
/* 225 */       set.add(PositionFlag.DELTA_Y);
/* 226 */       if (sameDimension) {
/* 227 */         set.add(PositionFlag.Y);
/*     */       }
/*     */     } 
/*     */     
/* 231 */     if (pos.isZRelative()) {
/* 232 */       set.add(PositionFlag.DELTA_Z);
/* 233 */       if (sameDimension) {
/* 234 */         set.add(PositionFlag.Z);
/*     */       }
/*     */     } 
/*     */     
/* 238 */     if (rotation == null || rotation.isXRelative()) {
/* 239 */       set.add(PositionFlag.X_ROT);
/*     */     }
/*     */     
/* 242 */     if (rotation == null || rotation.isYRelative()) {
/* 243 */       set.add(PositionFlag.Y_ROT);
/*     */     }
/*     */     
/* 246 */     return set;
/*     */   }
/*     */   
/*     */   private static String formatFloat(double d) {
/* 250 */     return String.format(Locale.ROOT, "%f", new Object[] { Double.valueOf(d) });
/*     */   }
/*     */   
/*     */   private static void teleport(ServerCommandSource source, Entity target, ServerWorld world, double x, double y, double z, Set<PositionFlag> movementFlags, float yaw, float pitch, @Nullable LookTarget facingLocation) throws CommandSyntaxException {
/*     */     // Byte code:
/*     */     //   0: dload_3
/*     */     //   1: dload #5
/*     */     //   3: dload #7
/*     */     //   5: invokestatic ofFloored : (DDD)Lnet/minecraft/util/math/BlockPos;
/*     */     //   8: astore #13
/*     */     //   10: aload #13
/*     */     //   12: invokestatic isValid : (Lnet/minecraft/util/math/BlockPos;)Z
/*     */     //   15: ifne -> 25
/*     */     //   18: getstatic net/minecraft/server/command/TeleportCommand.INVALID_POSITION_EXCEPTION : Lcom/mojang/brigadier/exceptions/SimpleCommandExceptionType;
/*     */     //   21: invokevirtual create : ()Lcom/mojang/brigadier/exceptions/CommandSyntaxException;
/*     */     //   24: athrow
/*     */     //   25: aload #9
/*     */     //   27: getstatic net/minecraft/network/packet/s2c/play/PositionFlag.X : Lnet/minecraft/network/packet/s2c/play/PositionFlag;
/*     */     //   30: invokeinterface contains : (Ljava/lang/Object;)Z
/*     */     //   35: ifeq -> 47
/*     */     //   38: dload_3
/*     */     //   39: aload_1
/*     */     //   40: invokevirtual getX : ()D
/*     */     //   43: dsub
/*     */     //   44: goto -> 48
/*     */     //   47: dload_3
/*     */     //   48: dstore #14
/*     */     //   50: aload #9
/*     */     //   52: getstatic net/minecraft/network/packet/s2c/play/PositionFlag.Y : Lnet/minecraft/network/packet/s2c/play/PositionFlag;
/*     */     //   55: invokeinterface contains : (Ljava/lang/Object;)Z
/*     */     //   60: ifeq -> 73
/*     */     //   63: dload #5
/*     */     //   65: aload_1
/*     */     //   66: invokevirtual getY : ()D
/*     */     //   69: dsub
/*     */     //   70: goto -> 75
/*     */     //   73: dload #5
/*     */     //   75: dstore #16
/*     */     //   77: aload #9
/*     */     //   79: getstatic net/minecraft/network/packet/s2c/play/PositionFlag.Z : Lnet/minecraft/network/packet/s2c/play/PositionFlag;
/*     */     //   82: invokeinterface contains : (Ljava/lang/Object;)Z
/*     */     //   87: ifeq -> 100
/*     */     //   90: dload #7
/*     */     //   92: aload_1
/*     */     //   93: invokevirtual getZ : ()D
/*     */     //   96: dsub
/*     */     //   97: goto -> 102
/*     */     //   100: dload #7
/*     */     //   102: dstore #18
/*     */     //   104: aload #9
/*     */     //   106: getstatic net/minecraft/network/packet/s2c/play/PositionFlag.Y_ROT : Lnet/minecraft/network/packet/s2c/play/PositionFlag;
/*     */     //   109: invokeinterface contains : (Ljava/lang/Object;)Z
/*     */     //   114: ifeq -> 127
/*     */     //   117: fload #10
/*     */     //   119: aload_1
/*     */     //   120: invokevirtual getYaw : ()F
/*     */     //   123: fsub
/*     */     //   124: goto -> 129
/*     */     //   127: fload #10
/*     */     //   129: fstore #20
/*     */     //   131: aload #9
/*     */     //   133: getstatic net/minecraft/network/packet/s2c/play/PositionFlag.X_ROT : Lnet/minecraft/network/packet/s2c/play/PositionFlag;
/*     */     //   136: invokeinterface contains : (Ljava/lang/Object;)Z
/*     */     //   141: ifeq -> 154
/*     */     //   144: fload #11
/*     */     //   146: aload_1
/*     */     //   147: invokevirtual getPitch : ()F
/*     */     //   150: fsub
/*     */     //   151: goto -> 156
/*     */     //   154: fload #11
/*     */     //   156: fstore #21
/*     */     //   158: fload #20
/*     */     //   160: invokestatic wrapDegrees : (F)F
/*     */     //   163: fstore #22
/*     */     //   165: fload #21
/*     */     //   167: invokestatic wrapDegrees : (F)F
/*     */     //   170: fstore #23
/*     */     //   172: aload_1
/*     */     //   173: aload_2
/*     */     //   174: dload #14
/*     */     //   176: dload #16
/*     */     //   178: dload #18
/*     */     //   180: aload #9
/*     */     //   182: fload #22
/*     */     //   184: fload #23
/*     */     //   186: iconst_1
/*     */     //   187: invokevirtual teleport : (Lnet/minecraft/server/world/ServerWorld;DDDLjava/util/Set;FFZ)Z
/*     */     //   190: ifne -> 194
/*     */     //   193: return
/*     */     //   194: aload #12
/*     */     //   196: ifnull -> 208
/*     */     //   199: aload #12
/*     */     //   201: aload_0
/*     */     //   202: aload_1
/*     */     //   203: invokeinterface look : (Lnet/minecraft/server/command/ServerCommandSource;Lnet/minecraft/entity/Entity;)V
/*     */     //   208: aload_1
/*     */     //   209: instanceof net/minecraft/entity/LivingEntity
/*     */     //   212: ifeq -> 229
/*     */     //   215: aload_1
/*     */     //   216: checkcast net/minecraft/entity/LivingEntity
/*     */     //   219: astore #24
/*     */     //   221: aload #24
/*     */     //   223: invokevirtual isGliding : ()Z
/*     */     //   226: ifne -> 248
/*     */     //   229: aload_1
/*     */     //   230: aload_1
/*     */     //   231: invokevirtual getVelocity : ()Lnet/minecraft/util/math/Vec3d;
/*     */     //   234: dconst_1
/*     */     //   235: dconst_0
/*     */     //   236: dconst_1
/*     */     //   237: invokevirtual multiply : (DDD)Lnet/minecraft/util/math/Vec3d;
/*     */     //   240: invokevirtual setVelocity : (Lnet/minecraft/util/math/Vec3d;)V
/*     */     //   243: aload_1
/*     */     //   244: iconst_1
/*     */     //   245: invokevirtual setOnGround : (Z)V
/*     */     //   248: aload_1
/*     */     //   249: instanceof net/minecraft/entity/mob/PathAwareEntity
/*     */     //   252: ifeq -> 269
/*     */     //   255: aload_1
/*     */     //   256: checkcast net/minecraft/entity/mob/PathAwareEntity
/*     */     //   259: astore #24
/*     */     //   261: aload #24
/*     */     //   263: invokevirtual getNavigation : ()Lnet/minecraft/entity/ai/pathing/EntityNavigation;
/*     */     //   266: invokevirtual stop : ()V
/*     */     //   269: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #265	-> 0
/*     */     //   #266	-> 10
/*     */     //   #267	-> 18
/*     */     //   #269	-> 25
/*     */     //   #270	-> 50
/*     */     //   #271	-> 77
/*     */     //   #272	-> 104
/*     */     //   #273	-> 131
/*     */     //   #274	-> 158
/*     */     //   #275	-> 165
/*     */     //   #276	-> 172
/*     */     //   #291	-> 193
/*     */     //   #277	-> 194
/*     */     //   #278	-> 199
/*     */     //   #281	-> 208
/*     */     //   #282	-> 229
/*     */     //   #283	-> 243
/*     */     //   #286	-> 248
/*     */     //   #287	-> 261
/*     */     //   #291	-> 269
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	270	0	source	Lnet/minecraft/server/command/ServerCommandSource;
/*     */     //   0	270	1	target	Lnet/minecraft/entity/Entity;
/*     */     //   0	270	2	world	Lnet/minecraft/server/world/ServerWorld;
/*     */     //   0	270	3	x	D
/*     */     //   0	270	5	y	D
/*     */     //   0	270	7	z	D
/*     */     //   0	270	9	movementFlags	Ljava/util/Set;
/*     */     //   0	270	10	yaw	F
/*     */     //   0	270	11	pitch	F
/*     */     //   0	270	12	facingLocation	Lnet/minecraft/server/command/LookTarget;
/*     */     //   10	260	13	blockPos	Lnet/minecraft/util/math/BlockPos;
/*     */     //   50	220	14	d	D
/*     */     //   77	193	16	e	D
/*     */     //   104	166	18	f	D
/*     */     //   131	139	20	g	F
/*     */     //   158	112	21	h	F
/*     */     //   165	105	22	i	F
/*     */     //   172	98	23	j	F
/*     */     //   221	8	24	livingEntity	Lnet/minecraft/entity/LivingEntity;
/*     */     //   261	8	24	pathAwareEntity	Lnet/minecraft/entity/mob/PathAwareEntity;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	270	9	movementFlags	Ljava/util/Set<Lnet/minecraft/network/packet/s2c/play/PositionFlag;>;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\TeleportCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */