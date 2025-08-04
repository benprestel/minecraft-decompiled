/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Set;
/*     */ import java.util.function.IntFunction;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.AbstractBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.collection.PackedIntegerArray;
/*     */ import net.minecraft.util.collection.PaletteStorage;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Heightmap
/*     */ {
/*  30 */   private static final Logger LOGGER = LogUtils.getLogger(); static final Predicate<BlockState> NOT_AIR; static final Predicate<BlockState> SUFFOCATES = AbstractBlock.AbstractBlockState::blocksMovement; private final PaletteStorage storage; static { NOT_AIR = (state -> !state.isAir()); }
/*     */ 
/*     */   
/*     */   private final Predicate<BlockState> blockPredicate;
/*     */   private final Chunk chunk;
/*     */   
/*     */   public Heightmap(Chunk chunk, Type type) {
/*  37 */     this.blockPredicate = type.getBlockPredicate();
/*  38 */     this.chunk = chunk;
/*  39 */     int i = MathHelper.ceilLog2(chunk.getHeight() + 1);
/*  40 */     this.storage = (PaletteStorage)new PackedIntegerArray(i, 256);
/*     */   }
/*     */   
/*     */   public static void populateHeightmaps(Chunk chunk, Set<Type> types) {
/*  44 */     if (types.isEmpty())
/*  45 */       return;  int i = types.size();
/*  46 */     ObjectArrayList objectArrayList = new ObjectArrayList(i);
/*  47 */     ObjectListIterator<Heightmap> objectListIterator = objectArrayList.iterator();
/*  48 */     int j = chunk.getHighestNonEmptySectionYOffset() + 16;
/*  49 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/*  51 */     for (int k = 0; k < 16; k++) {
/*  52 */       for (int l = 0; l < 16; l++) {
/*  53 */         for (Type type : types) {
/*  54 */           objectArrayList.add(chunk.getHeightmap(type));
/*     */         }
/*     */         
/*  57 */         for (int m = j - 1; m >= chunk.getBottomY(); m--) {
/*  58 */           mutable.set(k, m, l);
/*  59 */           BlockState blockState = chunk.getBlockState((BlockPos)mutable);
/*  60 */           if (!blockState.isOf(Blocks.AIR)) {
/*  61 */             while (objectListIterator.hasNext()) {
/*  62 */               Heightmap heightmap = (Heightmap)objectListIterator.next();
/*  63 */               if (heightmap.blockPredicate.test(blockState)) {
/*  64 */                 heightmap.set(k, l, m + 1);
/*  65 */                 objectListIterator.remove();
/*     */               } 
/*     */             } 
/*     */             
/*  69 */             if (objectArrayList.isEmpty()) {
/*     */               break;
/*     */             }
/*     */             
/*  73 */             objectListIterator.back(i);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean trackUpdate(int x, int y, int z, BlockState state) {
/*  82 */     int i = get(x, z);
/*  83 */     if (y <= i - 2) {
/*  84 */       return false;
/*     */     }
/*  86 */     if (this.blockPredicate.test(state)) {
/*  87 */       if (y >= i) {
/*  88 */         set(x, z, y + 1);
/*  89 */         return true;
/*     */       } 
/*  91 */     } else if (i - 1 == y) {
/*  92 */       BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */       
/*  94 */       for (int j = y - 1; j >= this.chunk.getBottomY(); j--) {
/*  95 */         mutable.set(x, j, z);
/*  96 */         if (this.blockPredicate.test(this.chunk.getBlockState((BlockPos)mutable))) {
/*  97 */           set(x, z, j + 1);
/*  98 */           return true;
/*     */         } 
/*     */       } 
/*     */       
/* 102 */       set(x, z, this.chunk.getBottomY());
/* 103 */       return true;
/*     */     } 
/*     */     
/* 106 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int get(int x, int z) {
/* 111 */     return get(toIndex(x, z));
/*     */   }
/*     */   
/*     */   public int getOneLower(int x, int z) {
/* 115 */     return get(toIndex(x, z)) - 1;
/*     */   }
/*     */   
/*     */   private int get(int index) {
/* 119 */     return this.storage.get(index) + this.chunk.getBottomY();
/*     */   }
/*     */   
/*     */   private void set(int x, int z, int height) {
/* 123 */     this.storage.set(toIndex(x, z), height - this.chunk.getBottomY());
/*     */   }
/*     */   
/*     */   public void setTo(Chunk chunk, Type type, long[] values) {
/* 127 */     long[] ls = this.storage.getData();
/* 128 */     if (ls.length == values.length) {
/* 129 */       System.arraycopy(values, 0, ls, 0, values.length); return;
/*     */     } 
/* 131 */     LOGGER.warn("Ignoring heightmap data for chunk " + String.valueOf(chunk.getPos()) + ", size does not match; expected: " + ls.length + ", got: " + values.length);
/* 132 */     populateHeightmaps(chunk, EnumSet.of(type));
/*     */   }
/*     */ 
/*     */   
/*     */   public long[] asLongArray() {
/* 137 */     return this.storage.getData();
/*     */   }
/*     */ 
/*     */   
/*     */   public enum Type
/*     */     implements StringIdentifiable
/*     */   {
/*     */     public static final Codec<Type> CODEC;
/*     */     
/*     */     private static final IntFunction<Type> INDEX_MAPPER;
/*     */     
/*     */     public static final PacketCodec<ByteBuf, Type> PACKET_CODEC;
/*     */     
/*     */     private final int index;
/*     */     
/*     */     private final String id;
/*     */     
/*     */     private final Heightmap.Purpose purpose;
/* 155 */     WORLD_SURFACE_WG(0, "WORLD_SURFACE_WG", Heightmap.Purpose.WORLDGEN, (String)Heightmap.NOT_AIR), WORLD_SURFACE(1, "WORLD_SURFACE", Heightmap.Purpose.CLIENT, (String)Heightmap.NOT_AIR), OCEAN_FLOOR_WG(2, "OCEAN_FLOOR_WG", Heightmap.Purpose.WORLDGEN, (String)Heightmap.SUFFOCATES), OCEAN_FLOOR(3, "OCEAN_FLOOR", Heightmap.Purpose.LIVE_WORLD, (String)Heightmap.SUFFOCATES), MOTION_BLOCKING(3, "OCEAN_FLOOR", Heightmap.Purpose.LIVE_WORLD, (String)Heightmap.SUFFOCATES), MOTION_BLOCKING_NO_LEAVES(3, "OCEAN_FLOOR", Heightmap.Purpose.LIVE_WORLD, (String)Heightmap.SUFFOCATES); private final Predicate<BlockState> blockPredicate; static { MOTION_BLOCKING = new Type("MOTION_BLOCKING", 4, 4, "MOTION_BLOCKING", Heightmap.Purpose.CLIENT, state -> (state.blocksMovement() || !state.getFluidState().isEmpty()));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 160 */       MOTION_BLOCKING_NO_LEAVES = new Type("MOTION_BLOCKING_NO_LEAVES", 5, 5, "MOTION_BLOCKING_NO_LEAVES", Heightmap.Purpose.CLIENT, state -> ((state.blocksMovement() || !state.getFluidState().isEmpty()) && !(state.getBlock() instanceof net.minecraft.block.LeavesBlock))); } static { CODEC = (Codec<Type>)StringIdentifiable.createCodec(Type::values);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 165 */       INDEX_MAPPER = ValueLists.createIndexToValueFunction(type -> type.index, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*     */       
/* 167 */       PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, type -> type.index); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     Type(int index, String id, Heightmap.Purpose purpose, Predicate<BlockState> blockPredicate) {
/* 174 */       this.index = index;
/* 175 */       this.id = id;
/* 176 */       this.purpose = purpose;
/* 177 */       this.blockPredicate = blockPredicate;
/*     */     }
/*     */     
/*     */     public String getId() {
/* 181 */       return this.id;
/*     */     }
/*     */     
/*     */     public boolean shouldSendToClient() {
/* 185 */       return (this.purpose == Heightmap.Purpose.CLIENT);
/*     */     }
/*     */     
/*     */     public boolean isStoredServerSide() {
/* 189 */       return (this.purpose != Heightmap.Purpose.WORLDGEN);
/*     */     }
/*     */     
/*     */     public Predicate<BlockState> getBlockPredicate() {
/* 193 */       return this.blockPredicate;
/*     */     }
/*     */     
/*     */     public String asString()
/*     */     {
/* 198 */       return this.id; } } private static int toIndex(int x, int z) { return x + z * 16; }
/*     */ 
/*     */   
/*     */   public enum Purpose {
/*     */     WORLDGEN, LIVE_WORLD, CLIENT;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\Heightmap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */