/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.IntFunction;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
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
/*     */ public enum Type
/*     */   implements StringIdentifiable
/*     */ {
/*     */   public static final Codec<Type> CODEC;
/*     */   private static final IntFunction<Type> INDEX_MAPPER;
/*     */   public static final PacketCodec<ByteBuf, Type> PACKET_CODEC;
/*     */   private final int index;
/*     */   private final String id;
/*     */   private final Heightmap.Purpose purpose;
/*     */   private final Predicate<BlockState> blockPredicate;
/* 155 */   WORLD_SURFACE_WG(0, "WORLD_SURFACE_WG", Heightmap.Purpose.WORLDGEN, Heightmap.NOT_AIR), WORLD_SURFACE(1, "WORLD_SURFACE", Heightmap.Purpose.CLIENT, Heightmap.NOT_AIR), OCEAN_FLOOR_WG(2, "OCEAN_FLOOR_WG", Heightmap.Purpose.WORLDGEN, Heightmap.SUFFOCATES), OCEAN_FLOOR(3, "OCEAN_FLOOR", Heightmap.Purpose.LIVE_WORLD, Heightmap.SUFFOCATES), MOTION_BLOCKING(3, "OCEAN_FLOOR", Heightmap.Purpose.LIVE_WORLD, Heightmap.SUFFOCATES), MOTION_BLOCKING_NO_LEAVES(3, "OCEAN_FLOOR", Heightmap.Purpose.LIVE_WORLD, Heightmap.SUFFOCATES); static { MOTION_BLOCKING = new Type("MOTION_BLOCKING", 4, 4, "MOTION_BLOCKING", Heightmap.Purpose.CLIENT, state -> (state.blocksMovement() || !state.getFluidState().isEmpty()));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 160 */     MOTION_BLOCKING_NO_LEAVES = new Type("MOTION_BLOCKING_NO_LEAVES", 5, 5, "MOTION_BLOCKING_NO_LEAVES", Heightmap.Purpose.CLIENT, state -> ((state.blocksMovement() || !state.getFluidState().isEmpty()) && !(state.getBlock() instanceof net.minecraft.block.LeavesBlock))); } static { CODEC = (Codec<Type>)StringIdentifiable.createCodec(Type::values);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 165 */     INDEX_MAPPER = ValueLists.createIndexToValueFunction(type -> type.index, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*     */     
/* 167 */     PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, type -> type.index); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Type(int index, String id, Heightmap.Purpose purpose, Predicate<BlockState> blockPredicate) {
/* 174 */     this.index = index;
/* 175 */     this.id = id;
/* 176 */     this.purpose = purpose;
/* 177 */     this.blockPredicate = blockPredicate;
/*     */   }
/*     */   
/*     */   public String getId() {
/* 181 */     return this.id;
/*     */   }
/*     */   
/*     */   public boolean shouldSendToClient() {
/* 185 */     return (this.purpose == Heightmap.Purpose.CLIENT);
/*     */   }
/*     */   
/*     */   public boolean isStoredServerSide() {
/* 189 */     return (this.purpose != Heightmap.Purpose.WORLDGEN);
/*     */   }
/*     */   
/*     */   public Predicate<BlockState> getBlockPredicate() {
/* 193 */     return this.blockPredicate;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 198 */     return this.id;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\Heightmap$Type.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */