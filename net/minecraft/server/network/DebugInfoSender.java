/*     */ package net.minecraft.server.network;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.BlockPosLookTarget;
/*     */ import net.minecraft.entity.ai.brain.EntityLookTarget;
/*     */ import net.minecraft.entity.ai.brain.Memory;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.ai.goal.GoalSelector;
/*     */ import net.minecraft.entity.ai.goal.PrioritizedGoal;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.network.packet.CustomPayload;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.custom.DebugGameEventCustomPayload;
/*     */ import net.minecraft.network.packet.s2c.custom.DebugGameTestAddMarkerCustomPayload;
/*     */ import net.minecraft.network.packet.s2c.custom.DebugGameTestClearCustomPayload;
/*     */ import net.minecraft.network.packet.s2c.custom.DebugGoalSelectorCustomPayload;
/*     */ import net.minecraft.network.packet.s2c.custom.DebugRedstoneUpdateOrderCustomPayload;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.structure.StructureStart;
/*     */ import net.minecraft.util.NameGenerator;
/*     */ import net.minecraft.util.Nameable;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.GlobalPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.village.VillagerGossipType;
/*     */ import net.minecraft.village.raid.Raid;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.event.listener.GameEventListener;
/*     */ import net.minecraft.world.poi.PointOfInterest;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class DebugInfoSender {
/*     */   public static void addGameTestMarker(ServerWorld world, BlockPos pos, String message, int color, int duration) {
/*  54 */     sendToAll(world, (CustomPayload)new DebugGameTestAddMarkerCustomPayload(pos, color, message, duration));
/*     */   }
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static void clearGameTestMarkers(ServerWorld world) {
/*  58 */     sendToAll(world, (CustomPayload)new DebugGameTestClearCustomPayload());
/*     */   }
/*     */ 
/*     */   
/*     */   public static void sendChunkWatchingChange(ServerWorld world, ChunkPos pos) {}
/*     */   
/*     */   public static void sendPoiAddition(ServerWorld world, BlockPos pos) {
/*  65 */     sendPoi(world, pos);
/*     */   }
/*     */   
/*     */   public static void sendPoiRemoval(ServerWorld world, BlockPos pos) {
/*  69 */     sendPoi(world, pos);
/*     */   }
/*     */   
/*     */   public static void sendPointOfInterest(ServerWorld world, BlockPos pos) {
/*  73 */     sendPoi(world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void sendPoi(ServerWorld world, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public static void sendPathfindingData(World world, MobEntity mob, @Nullable Path path, float nodeReachProximity) {}
/*     */ 
/*     */   
/*     */   public static void sendNeighborUpdate(World world, BlockPos pos) {}
/*     */   
/*     */   public static void sendRedstoneUpdateOrder(World world, DebugRedstoneUpdateOrderCustomPayload payload) {
/*  86 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  87 */       sendToAll(serverWorld, (CustomPayload)payload); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public static void sendStructureStart(StructureWorldAccess world, StructureStart structureStart) {}
/*     */ 
/*     */   
/*     */   public static void sendGoalSelector(World world, MobEntity mob, GoalSelector goalSelector) {}
/*     */ 
/*     */   
/*     */   public static void sendRaids(ServerWorld server, Collection<Raid> raids) {}
/*     */ 
/*     */   
/*     */   public static void sendBrainDebugData(LivingEntity living) {}
/*     */ 
/*     */   
/*     */   public static void sendBeeDebugData(BeeEntity bee) {}
/*     */ 
/*     */   
/*     */   public static void sendBreezeDebugData(BreezeEntity breeze) {}
/*     */ 
/*     */   
/*     */   public static void sendGameEvent(World world, RegistryEntry<GameEvent> event, Vec3d pos) {}
/*     */ 
/*     */   
/*     */   public static void sendGameEventListener(World world, GameEventListener eventListener) {}
/*     */ 
/*     */   
/*     */   public static void sendBeehiveDebugData(World world, BlockPos pos, BlockState state, BeehiveBlockEntity blockEntity) {}
/*     */   
/*     */   private static List<String> listMemories(LivingEntity entity, long currentTime) {
/* 119 */     Map<MemoryModuleType<?>, Optional<? extends Memory<?>>> map = entity.getBrain().getMemories();
/* 120 */     List<String> list = Lists.newArrayList();
/*     */     
/* 122 */     for (Map.Entry<MemoryModuleType<?>, Optional<? extends Memory<?>>> entry : map.entrySet()) {
/* 123 */       String string; MemoryModuleType<?> memoryModuleType = entry.getKey();
/* 124 */       Optional<? extends Memory<?>> optional = entry.getValue();
/*     */       
/* 126 */       if (optional.isPresent()) {
/* 127 */         Memory<?> memory = optional.get();
/* 128 */         Object object = memory.getValue();
/* 129 */         if (memoryModuleType == MemoryModuleType.HEARD_BELL_TIME) {
/* 130 */           long l = currentTime - ((Long)object).longValue();
/* 131 */           string = "" + l + " ticks ago";
/* 132 */         } else if (memory.isTimed()) {
/* 133 */           string = format((ServerWorld)entity.getWorld(), object) + " (ttl: " + format((ServerWorld)entity.getWorld(), object) + ")";
/*     */         } else {
/* 135 */           string = format((ServerWorld)entity.getWorld(), object);
/*     */         } 
/*     */       } else {
/* 138 */         string = "-";
/*     */       } 
/*     */       
/* 141 */       list.add(Registries.MEMORY_MODULE_TYPE.getId(memoryModuleType).getPath() + ": " + Registries.MEMORY_MODULE_TYPE.getId(memoryModuleType).getPath());
/*     */     } 
/*     */     
/* 144 */     list.sort(String::compareTo);
/* 145 */     return list;
/*     */   }
/*     */   
/*     */   private static String format(ServerWorld world, @Nullable Object object) {
/* 149 */     if (object == null)
/* 150 */       return "-"; 
/* 151 */     if (object instanceof UUID)
/* 152 */       return format(world, world.getEntity((UUID)object)); 
/* 153 */     if (object instanceof LivingEntity) {
/* 154 */       Entity entity = (Entity)object;
/* 155 */       return NameGenerator.name(entity);
/* 156 */     }  if (object instanceof Nameable)
/* 157 */       return ((Nameable)object).getName().getString(); 
/* 158 */     if (object instanceof WalkTarget)
/* 159 */       return format(world, ((WalkTarget)object).getLookTarget()); 
/* 160 */     if (object instanceof EntityLookTarget)
/* 161 */       return format(world, ((EntityLookTarget)object).getEntity()); 
/* 162 */     if (object instanceof GlobalPos)
/* 163 */       return format(world, ((GlobalPos)object).pos()); 
/* 164 */     if (object instanceof BlockPosLookTarget)
/* 165 */       return format(world, ((BlockPosLookTarget)object).getBlockPos()); 
/* 166 */     if (object instanceof DamageSource) {
/* 167 */       Entity entity = ((DamageSource)object).getAttacker();
/* 168 */       return (entity == null) ? object.toString() : format(world, entity);
/* 169 */     }  if (object instanceof Collection) {
/*     */ 
/*     */       
/* 172 */       List<String> list = Lists.newArrayList();
/*     */       
/* 174 */       for (Object object2 : object) {
/* 175 */         list.add(format(world, object2));
/*     */       }
/*     */       
/* 178 */       return list.toString();
/*     */     } 
/*     */     return object.toString();
/*     */   }
/*     */   private static void sendToAll(ServerWorld world, CustomPayload payload) {
/* 183 */     CustomPayloadS2CPacket customPayloadS2CPacket = new CustomPayloadS2CPacket(payload);
/*     */     
/* 185 */     for (ServerPlayerEntity serverPlayerEntity : world.getPlayers())
/* 186 */       serverPlayerEntity.networkHandler.sendPacket((Packet<?>)customPayloadS2CPacket); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\DebugInfoSender.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */