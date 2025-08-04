/*     */ package net.minecraft.command;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.TypeFilter;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EntitySelector {
/*     */   public static final int MAX_VALUE = 2147483647;
/*     */   public static final BiConsumer<Vec3d, List<? extends Entity>> ARBITRARY = (pos, entities) -> {
/*     */     
/*     */     };
/*     */   
/*     */   private static final TypeFilter<Entity, ?> PASSTHROUGH_FILTER = new TypeFilter<Entity, Entity>() {
/*     */       public Entity downcast(Entity entity) {
/*  31 */         return entity;
/*     */       }
/*     */ 
/*     */       
/*     */       public Class<? extends Entity> getBaseClass() {
/*  36 */         return Entity.class;
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   private final int limit;
/*     */   
/*     */   private final boolean includesNonPlayers;
/*     */   
/*     */   private final boolean localWorldOnly;
/*     */   
/*     */   private final List<Predicate<Entity>> predicates;
/*     */   
/*     */   private final NumberRange.DoubleRange distance;
/*     */   
/*     */   private final Function<Vec3d, Vec3d> positionOffset;
/*     */   
/*     */   @Nullable
/*     */   private final Box box;
/*     */   
/*     */   private final BiConsumer<Vec3d, List<? extends Entity>> sorter;
/*     */   
/*     */   private final boolean senderOnly;
/*     */   
/*     */   @Nullable
/*     */   private final String playerName;
/*     */   
/*     */   @Nullable
/*     */   private final UUID uuid;
/*     */   
/*     */   private final TypeFilter<Entity, ?> entityFilter;
/*     */   
/*     */   private final boolean usesAt;
/*     */   
/*     */   public EntitySelector(int count, boolean includesNonPlayers, boolean localWorldOnly, List<Predicate<Entity>> predicates, NumberRange.DoubleRange distance, Function<Vec3d, Vec3d> positionOffset, @Nullable Box box, BiConsumer<Vec3d, List<? extends Entity>> sorter, boolean senderOnly, @Nullable String playerName, @Nullable UUID uuid, @Nullable EntityType<?> type, boolean usesAt) {
/*  71 */     this.limit = count;
/*  72 */     this.includesNonPlayers = includesNonPlayers;
/*  73 */     this.localWorldOnly = localWorldOnly;
/*  74 */     this.predicates = predicates;
/*  75 */     this.distance = distance;
/*  76 */     this.positionOffset = positionOffset;
/*  77 */     this.box = box;
/*  78 */     this.sorter = sorter;
/*  79 */     this.senderOnly = senderOnly;
/*  80 */     this.playerName = playerName;
/*  81 */     this.uuid = uuid;
/*  82 */     this.entityFilter = (type == null) ? PASSTHROUGH_FILTER : (TypeFilter)type;
/*  83 */     this.usesAt = usesAt;
/*     */   }
/*     */   
/*     */   public int getLimit() {
/*  87 */     return this.limit;
/*     */   }
/*     */   
/*     */   public boolean includesNonPlayers() {
/*  91 */     return this.includesNonPlayers;
/*     */   }
/*     */   
/*     */   public boolean isSenderOnly() {
/*  95 */     return this.senderOnly;
/*     */   }
/*     */   
/*     */   public boolean isLocalWorldOnly() {
/*  99 */     return this.localWorldOnly;
/*     */   }
/*     */   
/*     */   public boolean usesAt() {
/* 103 */     return this.usesAt;
/*     */   }
/*     */   
/*     */   private void checkSourcePermission(ServerCommandSource source) throws CommandSyntaxException {
/* 107 */     if (this.usesAt && !source.hasElevatedPermissions()) {
/* 108 */       throw EntityArgumentType.NOT_ALLOWED_EXCEPTION.create();
/*     */     }
/*     */   }
/*     */   
/*     */   public Entity getEntity(ServerCommandSource source) throws CommandSyntaxException {
/* 113 */     checkSourcePermission(source);
/* 114 */     List<? extends Entity> list = getEntities(source);
/* 115 */     if (list.isEmpty())
/* 116 */       throw EntityArgumentType.ENTITY_NOT_FOUND_EXCEPTION.create(); 
/* 117 */     if (list.size() > 1) {
/* 118 */       throw EntityArgumentType.TOO_MANY_ENTITIES_EXCEPTION.create();
/*     */     }
/* 120 */     return list.get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<? extends Entity> getEntities(ServerCommandSource source) throws CommandSyntaxException {
/* 125 */     checkSourcePermission(source);
/* 126 */     if (!this.includesNonPlayers)
/* 127 */       return (List)getPlayers(source); 
/* 128 */     if (this.playerName != null) {
/* 129 */       ServerPlayerEntity serverPlayerEntity = source.getServer().getPlayerManager().getPlayer(this.playerName);
/* 130 */       return (List)((serverPlayerEntity == null) ? List.of() : List.of(serverPlayerEntity));
/* 131 */     }  if (this.uuid != null) {
/* 132 */       for (ServerWorld serverWorld : source.getServer().getWorlds()) {
/* 133 */         Entity entity = serverWorld.getEntity(this.uuid);
/* 134 */         if (entity != null) {
/* 135 */           if (!entity.getType().isEnabled(source.getEnabledFeatures()))
/* 136 */             break;  return List.of(entity);
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 142 */       return List.of();
/*     */     } 
/* 144 */     Vec3d vec3d = this.positionOffset.apply(source.getPosition());
/* 145 */     Box box = getOffsetBox(vec3d);
/* 146 */     if (this.senderOnly) {
/* 147 */       Predicate<Entity> predicate1 = getPositionPredicate(vec3d, box, null);
/* 148 */       return (source.getEntity() != null && predicate1.test(source.getEntity())) ? List.of(source.getEntity()) : List.of();
/*     */     } 
/* 150 */     Predicate<Entity> predicate = getPositionPredicate(vec3d, box, source.getEnabledFeatures());
/* 151 */     ObjectArrayList objectArrayList = new ObjectArrayList();
/* 152 */     if (isLocalWorldOnly()) {
/* 153 */       appendEntitiesFromWorld((List<Entity>)objectArrayList, source.getWorld(), box, predicate);
/*     */     } else {
/* 155 */       for (ServerWorld serverWorld2 : source.getServer().getWorlds()) {
/* 156 */         appendEntitiesFromWorld((List<Entity>)objectArrayList, serverWorld2, box, predicate);
/*     */       }
/*     */     } 
/*     */     
/* 160 */     return getEntities(vec3d, (List<? extends Entity>)objectArrayList);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void appendEntitiesFromWorld(List<Entity> entities, ServerWorld world, @Nullable Box box, Predicate<Entity> predicate) {
/* 166 */     int i = getAppendLimit();
/* 167 */     if (entities.size() >= i)
/* 168 */       return;  if (box != null) {
/* 169 */       world.collectEntitiesByType(this.entityFilter, box, predicate, entities, i);
/*     */     } else {
/* 171 */       world.collectEntitiesByType(this.entityFilter, predicate, entities, i);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private int getAppendLimit() {
/* 177 */     return (this.sorter == ARBITRARY) ? this.limit : Integer.MAX_VALUE;
/*     */   }
/*     */   
/*     */   public ServerPlayerEntity getPlayer(ServerCommandSource source) throws CommandSyntaxException {
/* 181 */     checkSourcePermission(source);
/* 182 */     List<ServerPlayerEntity> list = getPlayers(source);
/* 183 */     if (list.size() != 1) {
/* 184 */       throw EntityArgumentType.PLAYER_NOT_FOUND_EXCEPTION.create();
/*     */     }
/* 186 */     return list.get(0);
/*     */   }
/*     */   
/*     */   public List<ServerPlayerEntity> getPlayers(ServerCommandSource source) throws CommandSyntaxException {
/*     */     ObjectArrayList<ServerPlayerEntity> objectArrayList;
/* 191 */     checkSourcePermission(source);
/* 192 */     if (this.playerName != null) {
/* 193 */       ServerPlayerEntity serverPlayerEntity = source.getServer().getPlayerManager().getPlayer(this.playerName);
/* 194 */       return (serverPlayerEntity == null) ? List.of() : List.of(serverPlayerEntity);
/* 195 */     }  if (this.uuid != null) {
/* 196 */       ServerPlayerEntity serverPlayerEntity = source.getServer().getPlayerManager().getPlayer(this.uuid);
/* 197 */       return (serverPlayerEntity == null) ? List.of() : List.of(serverPlayerEntity);
/*     */     } 
/* 199 */     Vec3d vec3d = this.positionOffset.apply(source.getPosition());
/* 200 */     Box box = getOffsetBox(vec3d);
/* 201 */     Predicate<Entity> predicate = getPositionPredicate(vec3d, box, null);
/* 202 */     if (this.senderOnly) {
/* 203 */       Entity entity = source.getEntity(); if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity2 = (ServerPlayerEntity)entity; if (predicate.test(serverPlayerEntity2))
/* 204 */           return List.of(serverPlayerEntity2);  }
/* 205 */        return List.of();
/*     */     } 
/* 207 */     int i = getAppendLimit();
/*     */     
/* 209 */     if (isLocalWorldOnly()) {
/* 210 */       List<ServerPlayerEntity> list = source.getWorld().getPlayers(predicate, i);
/*     */     } else {
/* 212 */       objectArrayList = new ObjectArrayList();
/*     */       
/* 214 */       for (ServerPlayerEntity serverPlayerEntity3 : source.getServer().getPlayerManager().getPlayerList()) {
/* 215 */         if (predicate.test(serverPlayerEntity3)) {
/* 216 */           objectArrayList.add(serverPlayerEntity3);
/* 217 */           if (objectArrayList.size() >= i) {
/* 218 */             return (List<ServerPlayerEntity>)objectArrayList;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 224 */     return getEntities(vec3d, (List<ServerPlayerEntity>)objectArrayList);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Box getOffsetBox(Vec3d offset) {
/* 231 */     return (this.box != null) ? this.box.offset(offset) : null;
/*     */   }
/*     */   private Predicate<Entity> getPositionPredicate(Vec3d pos, @Nullable Box box, @Nullable FeatureSet enabledFeatures) {
/*     */     ObjectArrayList<Predicate<Entity>> objectArrayList;
/* 235 */     boolean bl = (enabledFeatures != null);
/* 236 */     boolean bl2 = (box != null);
/* 237 */     boolean bl3 = !this.distance.isDummy();
/* 238 */     int i = (bl ? 1 : 0) + (bl2 ? 1 : 0) + (bl3 ? 1 : 0);
/*     */     
/* 240 */     if (i == 0) {
/* 241 */       List<Predicate<Entity>> list = this.predicates;
/*     */     } else {
/* 243 */       ObjectArrayList<Predicate<Entity>> objectArrayList1 = new ObjectArrayList(this.predicates.size() + i);
/* 244 */       objectArrayList1.addAll(this.predicates);
/* 245 */       if (bl) {
/* 246 */         objectArrayList1.add(entity -> entity.getType().isEnabled(featureSet));
/*     */       }
/*     */       
/* 249 */       if (bl2) {
/* 250 */         objectArrayList1.add(entity -> box.intersects(entity.getBoundingBox()));
/*     */       }
/*     */       
/* 253 */       if (bl3) {
/* 254 */         objectArrayList1.add(entity -> this.distance.testSqrt(entity.squaredDistanceTo(vec3d)));
/*     */       }
/*     */       
/* 257 */       objectArrayList = objectArrayList1;
/*     */     } 
/*     */     
/* 260 */     return Util.allOf((List)objectArrayList);
/*     */   }
/*     */   
/*     */   private <T extends Entity> List<T> getEntities(Vec3d pos, List<T> entities) {
/* 264 */     if (entities.size() > 1) {
/* 265 */       this.sorter.accept(pos, entities);
/*     */     }
/*     */     
/* 268 */     return entities.subList(0, Math.min(this.limit, entities.size()));
/*     */   }
/*     */   
/*     */   public static Text getNames(List<? extends Entity> entities) {
/* 272 */     return Texts.join(entities, Entity::getDisplayName);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\EntitySelector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */