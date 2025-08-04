/*    */ package net.minecraft.util.profiling.jfr.event;
/*    */ 
/*    */ import jdk.jfr.Category;
/*    */ import jdk.jfr.Enabled;
/*    */ import jdk.jfr.Event;
/*    */ import jdk.jfr.Label;
/*    */ import jdk.jfr.Name;
/*    */ import jdk.jfr.StackTrace;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.storage.ChunkCompressionFormat;
/*    */ import net.minecraft.world.storage.StorageKey;
/*    */ 
/*    */ @Category({"Minecraft", "Storage"})
/*    */ @StackTrace(false)
/*    */ @Enabled(false)
/*    */ public abstract class ChunkRegionEvent extends Event {
/*    */   @Name("regionPosX")
/*    */   @Label("Region X Position")
/*    */   public final int regionPosX;
/*    */   @Name("regionPosZ")
/*    */   @Label("Region Z Position")
/*    */   public final int regionPosZ;
/*    */   @Name("localPosX")
/*    */   @Label("Local X Position")
/*    */   public final int localChunkPosX;
/*    */   @Name("localPosZ")
/*    */   @Label("Local Z Position")
/*    */   public final int localChunkPosZ;
/*    */   @Name("chunkPosX")
/*    */   @Label("Chunk X Position")
/*    */   public final int chunkPosX;
/*    */   @Name("chunkPosZ")
/*    */   @Label("Chunk Z Position")
/*    */   public final int chunkPosZ;
/*    */   @Name("level")
/*    */   @Label("Level Id")
/*    */   public final String worldId;
/*    */   @Name("dimension")
/*    */   @Label("Dimension")
/*    */   public final String dimension;
/*    */   @Name("type")
/*    */   @Label("Type")
/*    */   public final String type;
/*    */   @Name("compression")
/*    */   @Label("Compression")
/*    */   public final String compression;
/*    */   @Name("bytes")
/*    */   @Label("Bytes")
/*    */   public final int bytes;
/*    */   
/*    */   public ChunkRegionEvent(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes) {
/* 52 */     this.regionPosX = chunkPos.getRegionX();
/* 53 */     this.regionPosZ = chunkPos.getRegionZ();
/* 54 */     this.localChunkPosX = chunkPos.getRegionRelativeX();
/* 55 */     this.localChunkPosZ = chunkPos.getRegionRelativeZ();
/* 56 */     this.chunkPosX = chunkPos.x;
/* 57 */     this.chunkPosZ = chunkPos.z;
/* 58 */     this.worldId = key.level();
/* 59 */     this.dimension = key.dimension().getValue().toString();
/* 60 */     this.type = key.type();
/* 61 */     this.compression = "standard:" + format.getId();
/* 62 */     this.bytes = bytes;
/*    */   }
/*    */   
/*    */   public static class Names {
/*    */     public static final String REGION_POS_X = "regionPosX";
/*    */     public static final String REGION_POS_Z = "regionPosZ";
/*    */     public static final String LOCAL_POS_X = "localPosX";
/*    */     public static final String LOCAL_POS_Z = "localPosZ";
/*    */     public static final String CHUNK_POS_X = "chunkPosX";
/*    */     public static final String CHUNK_POS_Z = "chunkPosZ";
/*    */     public static final String LEVEL = "level";
/*    */     public static final String DIMENSION = "dimension";
/*    */     public static final String TYPE = "type";
/*    */     public static final String COMPRESSION = "compression";
/*    */     public static final String BYTES = "bytes";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\event\ChunkRegionEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */