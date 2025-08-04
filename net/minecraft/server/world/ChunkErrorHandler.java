/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import net.minecraft.util.crash.CrashException;
/*    */ import net.minecraft.util.crash.CrashReport;
/*    */ import net.minecraft.util.crash.CrashReportSection;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.storage.StorageKey;
/*    */ 
/*    */ public interface ChunkErrorHandler {
/*    */   void onChunkLoadFailure(Throwable paramThrowable, StorageKey paramStorageKey, ChunkPos paramChunkPos);
/*    */   
/*    */   void onChunkSaveFailure(Throwable paramThrowable, StorageKey paramStorageKey, ChunkPos paramChunkPos);
/*    */   
/*    */   static CrashException createMisplacementException(ChunkPos actualPos, ChunkPos expectedPos) {
/* 16 */     CrashReport crashReport = CrashReport.create(new IllegalStateException("Retrieved chunk position " + String.valueOf(actualPos) + " does not match requested " + String.valueOf(expectedPos)), "Chunk found in invalid location");
/*    */     
/* 18 */     CrashReportSection crashReportSection = crashReport.addElement("Misplaced Chunk");
/* 19 */     Objects.requireNonNull(actualPos); crashReportSection.add("Stored Position", actualPos::toString);
/* 20 */     return new CrashException(crashReport);
/*    */   }
/*    */   
/*    */   default void onChunkMisplacement(ChunkPos actualPos, ChunkPos expectedPos, StorageKey key) {
/* 24 */     onChunkLoadFailure((Throwable)createMisplacementException(actualPos, expectedPos), key, expectedPos);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkErrorHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */