/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.BoolArgumentType;
/*     */ import com.mojang.brigadier.arguments.FloatArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic4CommandExceptionType;
/*     */ import java.util.Collection;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.Vec2ArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.scoreboard.AbstractTeam;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ 
/*     */ public class SpreadPlayersCommand {
/*     */   private static final int MAX_ATTEMPTS = 10000;
/*     */   private static final Dynamic4CommandExceptionType FAILED_TEAMS_EXCEPTION;
/*     */   
/*     */   static {
/*  35 */     FAILED_TEAMS_EXCEPTION = new Dynamic4CommandExceptionType((pilesCount, x, z, maxSpreadDistance) -> Text.stringifiedTranslatable("commands.spreadplayers.failed.teams", new Object[] { pilesCount, x, z, maxSpreadDistance }));
/*     */ 
/*     */     
/*  38 */     FAILED_ENTITIES_EXCEPTION = new Dynamic4CommandExceptionType((pilesCount, x, z, maxSpreadDistance) -> Text.stringifiedTranslatable("commands.spreadplayers.failed.entities", new Object[] { pilesCount, x, z, maxSpreadDistance }));
/*     */ 
/*     */     
/*  41 */     INVALID_HEIGHT_EXCEPTION = new Dynamic2CommandExceptionType((maxY, worldBottomY) -> Text.stringifiedTranslatable("commands.spreadplayers.failed.invalid.height", new Object[] { maxY, worldBottomY }));
/*     */   }
/*     */   private static final Dynamic4CommandExceptionType FAILED_ENTITIES_EXCEPTION; private static final Dynamic2CommandExceptionType INVALID_HEIGHT_EXCEPTION;
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  45 */     dispatcher.register(
/*  46 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("spreadplayers")
/*  47 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  48 */         .then(
/*  49 */           CommandManager.<T>argument("center", (ArgumentType<T>)Vec2ArgumentType.vec2())
/*  50 */           .then(
/*  51 */             CommandManager.<T>argument("spreadDistance", (ArgumentType<T>)FloatArgumentType.floatArg(0.0F))
/*  52 */             .then((
/*  53 */               (RequiredArgumentBuilder)CommandManager.<T>argument("maxRange", (ArgumentType<T>)FloatArgumentType.floatArg(1.0F))
/*  54 */               .then(
/*  55 */                 CommandManager.<T>argument("respectTeams", (ArgumentType<T>)BoolArgumentType.bool())
/*  56 */                 .then(
/*  57 */                   CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities())
/*     */ 
/*     */                   
/*  60 */                   .executes(context -> execute((ServerCommandSource)context.getSource(), Vec2ArgumentType.getVec2(context, "center"), FloatArgumentType.getFloat(context, "spreadDistance"), FloatArgumentType.getFloat(context, "maxRange"), ((ServerCommandSource)context.getSource()).getWorld().getTopYInclusive() + 1, BoolArgumentType.getBool(context, "respectTeams"), EntityArgumentType.getEntities(context, "targets"))))))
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
/*  71 */               .then(
/*  72 */                 CommandManager.literal("under")
/*  73 */                 .then(
/*  74 */                   CommandManager.<T>argument("maxHeight", (ArgumentType<T>)IntegerArgumentType.integer())
/*  75 */                   .then(
/*  76 */                     CommandManager.<T>argument("respectTeams", (ArgumentType<T>)BoolArgumentType.bool())
/*  77 */                     .then(
/*  78 */                       CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities())
/*     */ 
/*     */                       
/*  81 */                       .executes(context -> execute((ServerCommandSource)context.getSource(), Vec2ArgumentType.getVec2(context, "center"), FloatArgumentType.getFloat(context, "spreadDistance"), FloatArgumentType.getFloat(context, "maxRange"), IntegerArgumentType.getInteger(context, "maxHeight"), BoolArgumentType.getBool(context, "respectTeams"), EntityArgumentType.getEntities(context, "targets")))))))))));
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int execute(ServerCommandSource source, Vec2f center, float spreadDistance, float maxRange, int maxY, boolean respectTeams, Collection<? extends Entity> targets) throws CommandSyntaxException {
/* 103 */     ServerWorld serverWorld = source.getWorld();
/* 104 */     int i = serverWorld.getBottomY();
/* 105 */     if (maxY < i) {
/* 106 */       throw INVALID_HEIGHT_EXCEPTION.create(Integer.valueOf(maxY), Integer.valueOf(i));
/*     */     }
/* 108 */     Random random = Random.create();
/* 109 */     double d = (center.x - maxRange);
/* 110 */     double e = (center.y - maxRange);
/* 111 */     double f = (center.x + maxRange);
/* 112 */     double g = (center.y + maxRange);
/* 113 */     Pile[] piles = makePiles(random, respectTeams ? getPileCountRespectingTeams(targets) : targets.size(), d, e, f, g);
/* 114 */     spread(center, spreadDistance, serverWorld, random, d, e, f, g, maxY, piles, respectTeams);
/* 115 */     double h = teleport(targets, serverWorld, piles, maxY, respectTeams);
/*     */ 
/*     */     
/* 118 */     source.sendFeedback(() -> Text.translatable("commands.spreadplayers.success." + (bl ? "teams" : "entities"), new Object[] { Integer.valueOf(piles.length), Float.valueOf(vec2f.x), Float.valueOf(vec2f.y), String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(d) }) }), true);
/*     */ 
/*     */ 
/*     */     
/* 122 */     return piles.length;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int getPileCountRespectingTeams(Collection<? extends Entity> entities) {
/* 127 */     Set<AbstractTeam> set = Sets.newHashSet();
/*     */     
/* 129 */     for (Entity entity : entities) {
/* 130 */       if (entity instanceof net.minecraft.entity.player.PlayerEntity) {
/* 131 */         set.add(entity.getScoreboardTeam()); continue;
/*     */       } 
/* 133 */       set.add(null);
/*     */     } 
/*     */ 
/*     */     
/* 137 */     return set.size();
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
/*     */   private static void spread(Vec2f center, double spreadDistance, ServerWorld world, Random random, double minX, double minZ, double maxX, double maxZ, int maxY, Pile[] piles, boolean respectTeams) throws CommandSyntaxException {
/* 153 */     boolean bl = true;
/* 154 */     double d = 3.4028234663852886E38D;
/*     */     
/*     */     int i;
/* 157 */     for (i = 0; i < 10000 && bl; i++) {
/* 158 */       bl = false;
/* 159 */       d = 3.4028234663852886E38D;
/*     */       
/* 161 */       for (int j = 0; j < piles.length; j++) {
/* 162 */         Pile pile = piles[j];
/* 163 */         int k = 0;
/* 164 */         Pile pile2 = new Pile();
/*     */         
/* 166 */         for (int l = 0; l < piles.length; l++) {
/* 167 */           if (j != l) {
/* 168 */             Pile pile3 = piles[l];
/* 169 */             double e = pile.getDistance(pile3);
/* 170 */             d = Math.min(e, d);
/* 171 */             if (e < spreadDistance) {
/* 172 */               k++;
/* 173 */               pile2.x += pile3.x - pile.x;
/* 174 */               pile2.z += pile3.z - pile.z;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 179 */         if (k > 0) {
/* 180 */           pile2.x /= k;
/* 181 */           pile2.z /= k;
/* 182 */           double f = pile2.absolute();
/* 183 */           if (f > 0.0D) {
/* 184 */             pile2.normalize();
/* 185 */             pile.subtract(pile2);
/*     */           } else {
/* 187 */             pile.setPileLocation(random, minX, minZ, maxX, maxZ);
/*     */           } 
/*     */           
/* 190 */           bl = true;
/*     */         } 
/*     */         
/* 193 */         if (pile.clamp(minX, minZ, maxX, maxZ)) {
/* 194 */           bl = true;
/*     */         }
/*     */       } 
/*     */       
/* 198 */       if (!bl) {
/* 199 */         for (Pile pile2 : piles) {
/* 200 */           if (!pile2.isSafe((BlockView)world, maxY)) {
/* 201 */             pile2.setPileLocation(random, minX, minZ, maxX, maxZ);
/* 202 */             bl = true;
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 208 */     if (d == 3.4028234663852886E38D) {
/* 209 */       d = 0.0D;
/*     */     }
/*     */     
/* 212 */     if (i >= 10000) {
/* 213 */       if (respectTeams) {
/* 214 */         throw FAILED_TEAMS_EXCEPTION.create(Integer.valueOf(piles.length), Float.valueOf(center.x), Float.valueOf(center.y), String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(d) }));
/*     */       }
/* 216 */       throw FAILED_ENTITIES_EXCEPTION.create(Integer.valueOf(piles.length), Float.valueOf(center.x), Float.valueOf(center.y), String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(d) }));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static double teleport(Collection<? extends Entity> entities, ServerWorld world, Pile[] piles, int maxY, boolean respectTeams) {
/* 222 */     double d = 0.0D;
/* 223 */     int i = 0;
/* 224 */     Map<AbstractTeam, Pile> map = Maps.newHashMap();
/*     */     
/* 226 */     for (Entity entity : entities) {
/*     */       Pile pile;
/* 228 */       if (respectTeams) {
/* 229 */         Team team = (entity instanceof net.minecraft.entity.player.PlayerEntity) ? entity.getScoreboardTeam() : null;
/* 230 */         if (!map.containsKey(team)) {
/* 231 */           map.put(team, piles[i++]);
/*     */         }
/*     */         
/* 234 */         pile = map.get(team);
/*     */       } else {
/* 236 */         pile = piles[i++];
/*     */       } 
/*     */       
/* 239 */       entity.teleport(world, MathHelper.floor(pile.x) + 0.5D, pile.getY((BlockView)world, maxY), MathHelper.floor(pile.z) + 0.5D, Set.of(), entity.getYaw(), entity.getPitch(), true);
/*     */ 
/*     */       
/* 242 */       double e = Double.MAX_VALUE;
/*     */       
/* 244 */       for (Pile pile2 : piles) {
/* 245 */         if (pile != pile2) {
/* 246 */           double f = pile.getDistance(pile2);
/* 247 */           e = Math.min(f, e);
/*     */         } 
/*     */       } 
/*     */       
/* 251 */       d += e;
/*     */     } 
/*     */     
/* 254 */     if (entities.size() < 2) return 0.0D;  d /= entities.size(); return d;
/*     */   }
/*     */   
/*     */   private static Pile[] makePiles(Random random, int count, double minX, double minZ, double maxX, double maxZ) {
/* 258 */     Pile[] piles = new Pile[count];
/*     */     
/* 260 */     for (int i = 0; i < piles.length; i++) {
/* 261 */       Pile pile = new Pile();
/* 262 */       pile.setPileLocation(random, minX, minZ, maxX, maxZ);
/* 263 */       piles[i] = pile;
/*     */     } 
/*     */     
/* 266 */     return piles;
/*     */   }
/*     */   
/*     */   private static class Pile {
/*     */     double x;
/*     */     double z;
/*     */     
/*     */     double getDistance(Pile other) {
/* 274 */       double d = this.x - other.x;
/* 275 */       double e = this.z - other.z;
/* 276 */       return Math.sqrt(d * d + e * e);
/*     */     }
/*     */     
/*     */     void normalize() {
/* 280 */       double d = absolute();
/* 281 */       this.x /= d;
/* 282 */       this.z /= d;
/*     */     }
/*     */     
/*     */     double absolute() {
/* 286 */       return Math.sqrt(this.x * this.x + this.z * this.z);
/*     */     }
/*     */     
/*     */     public void subtract(Pile other) {
/* 290 */       this.x -= other.x;
/* 291 */       this.z -= other.z;
/*     */     }
/*     */     
/*     */     public boolean clamp(double minX, double minZ, double maxX, double maxZ) {
/* 295 */       boolean bl = false;
/* 296 */       if (this.x < minX) {
/* 297 */         this.x = minX;
/* 298 */         bl = true;
/* 299 */       } else if (this.x > maxX) {
/* 300 */         this.x = maxX;
/* 301 */         bl = true;
/*     */       } 
/*     */       
/* 304 */       if (this.z < minZ) {
/* 305 */         this.z = minZ;
/* 306 */         bl = true;
/* 307 */       } else if (this.z > maxZ) {
/* 308 */         this.z = maxZ;
/* 309 */         bl = true;
/*     */       } 
/*     */       
/* 312 */       return bl;
/*     */     }
/*     */     
/*     */     public int getY(BlockView blockView, int maxY) {
/* 316 */       BlockPos.Mutable mutable = new BlockPos.Mutable(this.x, (maxY + 1), this.z);
/* 317 */       boolean bl = blockView.getBlockState((BlockPos)mutable).isAir();
/* 318 */       mutable.move(Direction.DOWN);
/* 319 */       boolean bl2 = blockView.getBlockState((BlockPos)mutable).isAir();
/*     */       
/* 321 */       while (mutable.getY() > blockView.getBottomY()) {
/* 322 */         mutable.move(Direction.DOWN);
/* 323 */         boolean bl3 = blockView.getBlockState((BlockPos)mutable).isAir();
/* 324 */         if (!bl3 && bl2 && bl) {
/* 325 */           return mutable.getY() + 1;
/*     */         }
/*     */         
/* 328 */         bl = bl2;
/* 329 */         bl2 = bl3;
/*     */       } 
/*     */       
/* 332 */       return maxY + 1;
/*     */     }
/*     */     
/*     */     public boolean isSafe(BlockView world, int maxY) {
/* 336 */       BlockPos blockPos = BlockPos.ofFloored(this.x, (getY(world, maxY) - 1), this.z);
/* 337 */       BlockState blockState = world.getBlockState(blockPos);
/* 338 */       return (blockPos.getY() < maxY && !blockState.isLiquid() && !blockState.isIn(BlockTags.FIRE));
/*     */     }
/*     */     
/*     */     public void setPileLocation(Random random, double minX, double minZ, double maxX, double maxZ) {
/* 342 */       this.x = MathHelper.nextDouble(random, minX, maxX);
/* 343 */       this.z = MathHelper.nextDouble(random, minZ, maxZ);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\SpreadPlayersCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */