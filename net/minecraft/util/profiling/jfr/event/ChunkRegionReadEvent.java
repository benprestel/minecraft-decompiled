/*    */ package net.minecraft.util.profiling.jfr.event;
/*    */ 
/*    */ import jdk.jfr.EventType;
/*    */ import jdk.jfr.Label;
/*    */ import jdk.jfr.Name;
/*    */ import net.minecraft.obfuscate.DontObfuscate;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.storage.ChunkCompressionFormat;
/*    */ import net.minecraft.world.storage.StorageKey;
/*    */ 
/*    */ @Name("minecraft.ChunkRegionRead")
/*    */ @Label("Region File Read")
/*    */ @DontObfuscate
/*    */ public class ChunkRegionReadEvent extends ChunkRegionEvent {
/*    */   public static final String EVENT_NAME = "minecraft.ChunkRegionRead";
/*    */   public static final EventType TYPE = EventType.getEventType((Class)ChunkRegionReadEvent.class);
/*    */   
/*    */   public ChunkRegionReadEvent(StorageKey storageKey, ChunkPos chunkPos, ChunkCompressionFormat chunkCompressionFormat, int i) {
/* 19 */     super(storageKey, chunkPos, chunkCompressionFormat, i);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\event\ChunkRegionReadEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */