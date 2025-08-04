/*     */ package net.minecraft.util.logging;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Files;
/*     */ import java.time.LocalDate;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.ListIterator;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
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
/*     */ public class LogFileIterable
/*     */   implements Iterable<LogFileCompressor.LogFile>
/*     */ {
/*     */   private final List<LogFileCompressor.LogFile> logs;
/*     */   
/*     */   LogFileIterable(List<LogFileCompressor.LogFile> logs) {
/* 201 */     this.logs = new ArrayList<>(logs);
/*     */   }
/*     */   
/*     */   public LogFileIterable removeExpired(LocalDate currentDate, int retentionDays) {
/* 205 */     this.logs.removeIf(log -> {
/*     */           LogFileCompressor.LogId logId = log.id();
/*     */           LocalDate localDate2 = logId.date().plusDays(i);
/*     */           if (!localDate.isBefore(localDate2)) {
/*     */             try {
/*     */               Files.delete(log.path());
/*     */               return true;
/* 212 */             } catch (IOException iOException) {
/*     */               LogFileCompressor.LOGGER.warn("Failed to delete expired event log file: {}", log.path(), iOException);
/*     */             } 
/*     */           }
/*     */           
/*     */           return false;
/*     */         });
/* 219 */     return this;
/*     */   }
/*     */   
/*     */   public LogFileIterable compressAll() {
/* 223 */     ListIterator<LogFileCompressor.LogFile> listIterator = this.logs.listIterator();
/*     */     
/* 225 */     while (listIterator.hasNext()) {
/* 226 */       LogFileCompressor.LogFile logFile = listIterator.next();
/*     */       
/*     */       try {
/* 229 */         listIterator.set(logFile.compress());
/* 230 */       } catch (IOException iOException) {
/* 231 */         LogFileCompressor.LOGGER.warn("Failed to compress event log file: {}", logFile.path(), iOException);
/*     */       } 
/*     */     } 
/*     */     
/* 235 */     return this;
/*     */   }
/*     */   
/*     */   public Iterator<LogFileCompressor.LogFile> iterator() {
/* 239 */     return this.logs.iterator();
/*     */   }
/*     */   
/*     */   public Stream<LogFileCompressor.LogFile> stream() {
/* 243 */     return this.logs.stream();
/*     */   }
/*     */   
/*     */   public Set<LogFileCompressor.LogId> toIdSet() {
/* 247 */     return (Set<LogFileCompressor.LogId>)this.logs.stream().map(LogFileCompressor.LogFile::id).collect(Collectors.toSet());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\logging\LogFileCompressor$LogFileIterable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */