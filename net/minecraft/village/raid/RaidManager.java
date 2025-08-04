/*     */ package net.minecraft.village.raid;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.entity.raid.RaiderEntity;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.PointOfInterestTypeTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.PersistentStateType;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.poi.PointOfInterest;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class RaidManager extends PersistentState {
/*     */   private static final String RAIDS = "raids";
/*  34 */   public static final PersistentStateType<RaidManager> STATE_TYPE = new PersistentStateType("raids", RaidManager::new, CODEC, DataFixTypes.SAVED_DATA_RAIDS); public static final Codec<RaidManager> CODEC; public static final PersistentStateType<RaidManager> END_STATE_TYPE = new PersistentStateType("raids_end", RaidManager::new, CODEC, DataFixTypes.SAVED_DATA_RAIDS); private final Int2ObjectMap<Raid> raids; private int nextAvailableId; private int currentTime; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RaidWithId.CODEC.listOf().optionalFieldOf("raids", List.of()).forGetter(()), (App)Codec.INT.fieldOf("next_id").forGetter(()), (App)Codec.INT.fieldOf("tick").forGetter(())).apply((Applicative)instance, RaidManager::new)); }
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
/*     */   public static PersistentStateType<RaidManager> getPersistentStateType(RegistryEntry<DimensionType> dimensionType) {
/*  53 */     return dimensionType.matchesKey(DimensionTypes.THE_END) ? END_STATE_TYPE : STATE_TYPE;
/*     */   }
/*     */   
/*     */   public RaidManager() {
/*  57 */     this.raids = (Int2ObjectMap<Raid>)new Int2ObjectOpenHashMap(); this.nextAvailableId = 1; markDirty();
/*     */   }
/*     */   
/*     */   private RaidManager(List<RaidWithId> raids, int nextAvailableId, int currentTime) {
/*  61 */     this.raids = (Int2ObjectMap<Raid>)new Int2ObjectOpenHashMap(); this.nextAvailableId = 1; for (RaidWithId raidWithId : raids) {
/*  62 */       this.raids.put(raidWithId.id, raidWithId.raid);
/*     */     }
/*     */     
/*  65 */     this.nextAvailableId = nextAvailableId;
/*  66 */     this.currentTime = currentTime;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Raid getRaid(int id) {
/*  71 */     return (Raid)this.raids.get(id);
/*     */   }
/*     */   
/*     */   public OptionalInt getRaidId(Raid raid) {
/*  75 */     for (ObjectIterator<Int2ObjectMap.Entry<Raid>> objectIterator = this.raids.int2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Int2ObjectMap.Entry<Raid> entry = objectIterator.next();
/*  76 */       if (entry.getValue() == raid) {
/*  77 */         return OptionalInt.of(entry.getIntKey());
/*     */       } }
/*     */ 
/*     */     
/*  81 */     return OptionalInt.empty();
/*     */   }
/*     */   
/*     */   public void tick(ServerWorld world) {
/*  85 */     this.currentTime++;
/*  86 */     ObjectIterator<Raid> objectIterator = this.raids.values().iterator();
/*     */     
/*  88 */     while (objectIterator.hasNext()) {
/*  89 */       Raid raid = objectIterator.next();
/*  90 */       if (world.getGameRules().getBoolean(GameRules.DISABLE_RAIDS)) {
/*  91 */         raid.invalidate();
/*     */       }
/*     */       
/*  94 */       if (raid.hasStopped()) {
/*  95 */         objectIterator.remove();
/*  96 */         markDirty(); continue;
/*     */       } 
/*  98 */       raid.tick(world);
/*     */     } 
/*     */ 
/*     */     
/* 102 */     if (this.currentTime % 200 == 0) {
/* 103 */       markDirty();
/*     */     }
/*     */     
/* 106 */     DebugInfoSender.sendRaids(world, (Collection)this.raids.values());
/*     */   }
/*     */   
/*     */   public static boolean isValidRaiderFor(RaiderEntity raider) {
/* 110 */     return (raider.isAlive() && raider.canJoinRaid() && raider.getDespawnCounter() <= 2400);
/*     */   }
/*     */   @Nullable
/*     */   public Raid startRaid(ServerPlayerEntity player, BlockPos pos) {
/*     */     BlockPos blockPos2;
/* 115 */     if (player.isSpectator()) {
/* 116 */       return null;
/*     */     }
/* 118 */     ServerWorld serverWorld = player.getWorld();
/* 119 */     if (serverWorld.getGameRules().getBoolean(GameRules.DISABLE_RAIDS)) {
/* 120 */       return null;
/*     */     }
/* 122 */     DimensionType dimensionType = serverWorld.getDimension();
/* 123 */     if (!dimensionType.hasRaids()) {
/* 124 */       return null;
/*     */     }
/*     */     
/* 127 */     List<PointOfInterest> list = serverWorld.getPointOfInterestStorage().getInCircle(poiType -> poiType.isIn(PointOfInterestTypeTags.VILLAGE), pos, 64, PointOfInterestStorage.OccupationStatus.IS_OCCUPIED).toList();
/*     */     
/* 129 */     int i = 0;
/* 130 */     Vec3d vec3d = Vec3d.ZERO;
/*     */     
/* 132 */     for (PointOfInterest pointOfInterest : list) {
/* 133 */       BlockPos blockPos = pointOfInterest.getPos();
/* 134 */       vec3d = vec3d.add(blockPos.getX(), blockPos.getY(), blockPos.getZ());
/* 135 */       i++;
/*     */     } 
/*     */ 
/*     */     
/* 139 */     if (i > 0) {
/* 140 */       vec3d = vec3d.multiply(1.0D / i);
/* 141 */       blockPos2 = BlockPos.ofFloored((Position)vec3d);
/*     */     } else {
/* 143 */       blockPos2 = pos;
/*     */     } 
/*     */     
/* 146 */     Raid raid = getOrCreateRaid(serverWorld, blockPos2);
/* 147 */     if (!raid.hasStarted() && !this.raids.containsValue(raid)) {
/* 148 */       this.raids.put(nextId(), raid);
/*     */     }
/*     */     
/* 151 */     if (!raid.hasStarted() || raid.getBadOmenLevel() < raid.getMaxAcceptableBadOmenLevel()) {
/* 152 */       raid.start(player);
/*     */     }
/*     */     
/* 155 */     markDirty();
/* 156 */     return raid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Raid getOrCreateRaid(ServerWorld world, BlockPos pos) {
/* 163 */     Raid raid = world.getRaidAt(pos);
/* 164 */     return (raid != null) ? raid : new Raid(pos, world.getDifficulty());
/*     */   }
/*     */   
/*     */   public static RaidManager fromNbt(NbtCompound nbt) {
/* 168 */     return CODEC.parse((DynamicOps)NbtOps.INSTANCE, nbt).resultOrPartial().orElseGet(RaidManager::new);
/*     */   }
/*     */   
/*     */   private int nextId() {
/* 172 */     return ++this.nextAvailableId;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Raid getRaidAt(BlockPos pos, int searchDistance) {
/* 177 */     Raid raid = null;
/* 178 */     double d = searchDistance;
/*     */     
/* 180 */     for (ObjectIterator<Raid> objectIterator = this.raids.values().iterator(); objectIterator.hasNext(); ) { Raid raid2 = objectIterator.next();
/* 181 */       double e = raid2.getCenter().getSquaredDistance((Vec3i)pos);
/* 182 */       if (raid2.isActive() && e < d) {
/* 183 */         raid = raid2;
/* 184 */         d = e;
/*     */       }  }
/*     */ 
/*     */     
/* 188 */     return raid;
/*     */   }
/*     */   private static final class RaidWithId extends Record { final int id; final Raid raid;
/*     */     public static final Codec<RaidWithId> CODEC;
/*     */     
/* 193 */     static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("id").forGetter(RaidWithId::id), (App)Raid.CODEC.forGetter(RaidWithId::raid)).apply((Applicative)instance, RaidWithId::new)); } public Raid raid() {
/*     */       return this.raid;
/*     */     } public int id() {
/*     */       return this.id;
/*     */     } public static RaidWithId fromMapEntry(Int2ObjectMap.Entry<Raid> entry) {
/* 198 */       return new RaidWithId(entry.getIntKey(), (Raid)entry.getValue());
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/village/raid/RaidManager$RaidWithId;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/village/raid/RaidManager$RaidWithId;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/village/raid/RaidManager$RaidWithId;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/village/raid/RaidManager$RaidWithId;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/village/raid/RaidManager$RaidWithId;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/village/raid/RaidManager$RaidWithId;
/*     */     }
/*     */     
/*     */     private RaidWithId(int i, Raid raid) {
/*     */       this.id = i;
/*     */       this.raid = raid;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\raid\RaidManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */