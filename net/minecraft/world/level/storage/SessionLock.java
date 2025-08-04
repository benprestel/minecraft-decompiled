/*     */ package net.minecraft.world.level.storage;
/*     */ import com.google.common.base.Charsets;
/*     */ import java.io.IOException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.channels.FileChannel;
/*     */ import java.nio.channels.FileLock;
/*     */ import java.nio.file.AccessDeniedException;
/*     */ import java.nio.file.NoSuchFileException;
/*     */ import java.nio.file.OpenOption;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.StandardOpenOption;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ 
/*     */ public class SessionLock implements AutoCloseable {
/*     */   public static final String SESSION_LOCK = "session.lock";
/*     */   private final FileChannel channel;
/*     */   private final FileLock lock;
/*     */   private static final ByteBuffer SNOWMAN;
/*     */   
/*     */   public static SessionLock create(Path path) throws IOException {
/*  21 */     Path path2 = path.resolve("session.lock");
/*  22 */     PathUtil.createDirectories(path);
/*  23 */     FileChannel fileChannel = FileChannel.open(path2, new OpenOption[] { StandardOpenOption.CREATE, StandardOpenOption.WRITE });
/*     */ 
/*     */     
/*  26 */     try { fileChannel.write(SNOWMAN.duplicate());
/*  27 */       fileChannel.force(true);
/*  28 */       FileLock fileLock = fileChannel.tryLock();
/*  29 */       if (fileLock == null) {
/*  30 */         throw AlreadyLockedException.create(path2);
/*     */       }
/*  32 */       return new SessionLock(fileChannel, fileLock); } catch (IOException iOException)
/*     */     
/*     */     { 
/*     */       try {
/*  36 */         fileChannel.close();
/*  37 */       } catch (IOException iOException2) {
/*  38 */         iOException.addSuppressed(iOException2);
/*     */       } 
/*     */       
/*  41 */       throw iOException; }
/*     */   
/*     */   }
/*     */   
/*     */   private SessionLock(FileChannel channel, FileLock lock) {
/*  46 */     this.channel = channel;
/*  47 */     this.lock = lock;
/*     */   }
/*     */   
/*     */   public void close() throws IOException {
/*     */     try {
/*  52 */       if (this.lock.isValid()) {
/*  53 */         this.lock.release();
/*     */       }
/*     */     } finally {
/*  56 */       if (this.channel.isOpen()) {
/*  57 */         this.channel.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isValid() {
/*  63 */     return this.lock.isValid();
/*     */   }
/*     */   
/*     */   public static boolean isLocked(Path path) throws IOException {
/*  67 */     Path path2 = path.resolve("session.lock");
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
/*  78 */     try { FileChannel fileChannel = FileChannel.open(path2, new OpenOption[] { StandardOpenOption.WRITE });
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
/*     */       try { FileLock fileLock = fileChannel.tryLock();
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
/* 109 */         try { boolean bool = (fileLock == null) ? true : false;
/* 110 */           if (fileLock != null) fileLock.close();  if (fileChannel != null) fileChannel.close();  return bool; } catch (Throwable throwable) { if (fileLock != null) try { fileLock.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Throwable throwable) { if (fileChannel != null) try { fileChannel.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (AccessDeniedException accessDeniedException)
/* 111 */     { return true; }
/* 112 */     catch (NoSuchFileException noSuchFileException)
/* 113 */     { return false; }
/*     */   
/*     */   }
/*     */   
/*     */   static {
/* 118 */     byte[] bs = "☃".getBytes(Charsets.UTF_8);
/* 119 */     SNOWMAN = ByteBuffer.allocateDirect(bs.length);
/* 120 */     SNOWMAN.put(bs);
/* 121 */     SNOWMAN.flip();
/*     */   }
/*     */   
/*     */   public static class AlreadyLockedException extends IOException {
/*     */     private AlreadyLockedException(Path path, String message) {
/* 126 */       super(String.valueOf(path.toAbsolutePath()) + ": " + String.valueOf(path.toAbsolutePath()));
/*     */     }
/*     */     
/*     */     public static AlreadyLockedException create(Path path) {
/* 130 */       return new AlreadyLockedException(path, "already locked (possibly by other Minecraft instance?)");
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\storage\SessionLock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */