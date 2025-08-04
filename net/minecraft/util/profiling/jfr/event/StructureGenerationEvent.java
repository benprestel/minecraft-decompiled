/*    */ package net.minecraft.util.profiling.jfr.event;
/*    */ 
/*    */ import jdk.jfr.Category;
/*    */ import jdk.jfr.Enabled;
/*    */ import jdk.jfr.Event;
/*    */ import jdk.jfr.EventType;
/*    */ import jdk.jfr.Label;
/*    */ import jdk.jfr.Name;
/*    */ import jdk.jfr.StackTrace;
/*    */ import net.minecraft.obfuscate.DontObfuscate;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.gen.structure.Structure;
/*    */ 
/*    */ @Name("minecraft.StructureGeneration")
/*    */ @Label("Structure Generation")
/*    */ @Category({"Minecraft", "World Generation"})
/*    */ @StackTrace(false)
/*    */ @Enabled(false)
/*    */ @DontObfuscate
/*    */ public class StructureGenerationEvent extends Event {
/*    */   public static final String EVENT_NAME = "minecraft.StructureGeneration";
/*    */   public static final EventType TYPE = EventType.getEventType((Class)StructureGenerationEvent.class);
/*    */   @Name("chunkPosX")
/*    */   @Label("Chunk X Position")
/*    */   public final int chunkPosX;
/*    */   @Name("chunkPosZ")
/*    */   @Label("Chunk Z Position")
/*    */   public final int chunkPosZ;
/*    */   @Name("structure")
/*    */   @Label("Structure")
/*    */   public final String structure;
/*    */   @Name("level")
/*    */   @Label("Level")
/*    */   public final String level;
/*    */   @Name("success")
/*    */   @Label("Success")
/*    */   public boolean success;
/*    */   
/*    */   public StructureGenerationEvent(ChunkPos chunkPos, RegistryEntry<Structure> structure, RegistryKey<World> dimension) {
/* 43 */     this.chunkPosX = chunkPos.x;
/* 44 */     this.chunkPosZ = chunkPos.z;
/* 45 */     this.structure = structure.getIdAsString();
/* 46 */     this.level = dimension.getValue().toString();
/*    */   }
/*    */   
/*    */   public static interface Names {
/*    */     public static final String CHUNK_POS_X = "chunkPosX";
/*    */     public static final String CHUNK_POS_Z = "chunkPosZ";
/*    */     public static final String STRUCTURE = "structure";
/*    */     public static final String LEVEL = "level";
/*    */     public static final String SUCCESS = "success";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\event\StructureGenerationEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */