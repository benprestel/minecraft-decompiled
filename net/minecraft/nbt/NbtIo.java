/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.DataInput;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.DataOutput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.io.UTFDataFormatException;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.OpenOption;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.StandardOpenOption;
/*     */ import java.util.zip.GZIPInputStream;
/*     */ import java.util.zip.GZIPOutputStream;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.util.DelegatingDataOutput;
/*     */ import net.minecraft.util.FixedBufferInputStream;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NbtIo
/*     */ {
/*     */   private static final OpenOption[] OPEN_OPTIONS = new OpenOption[] { StandardOpenOption.SYNC, StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING };
/*     */   
/*     */   public static NbtCompound readCompressed(Path path, NbtSizeTracker tagSizeTracker) throws IOException {
/*  52 */     InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);
/*     */ 
/*     */ 
/*     */     
/*  56 */     try { FixedBufferInputStream fixedBufferInputStream = new FixedBufferInputStream(inputStream);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  87 */       try { NbtCompound nbtCompound = readCompressed((InputStream)fixedBufferInputStream, tagSizeTracker); fixedBufferInputStream.close(); if (inputStream != null) inputStream.close();  return nbtCompound; } catch (Throwable throwable) { try { fixedBufferInputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */          throw throwable; }
/*     */        }
/*     */     catch (Throwable throwable) { if (inputStream != null)
/*     */         try { inputStream.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/*  94 */      } private static DataInputStream decompress(InputStream stream) throws IOException { return new DataInputStream((InputStream)new FixedBufferInputStream(new GZIPInputStream(stream))); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static DataOutputStream compress(OutputStream stream) throws IOException {
/* 101 */     return new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(stream)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtCompound readCompressed(InputStream stream, NbtSizeTracker tagSizeTracker) throws IOException {
/* 119 */     DataInputStream dataInputStream = decompress(stream);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 135 */       NbtCompound nbtCompound = readCompound(dataInputStream, tagSizeTracker); if (dataInputStream != null) dataInputStream.close();  return nbtCompound;
/*     */     } catch (Throwable throwable) {
/*     */       if (dataInputStream != null) {
/*     */         try {
/*     */           dataInputStream.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         } 
/*     */       }
/*     */       throw throwable;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void scanCompressed(Path path, NbtScanner scanner, NbtSizeTracker tracker) throws IOException {
/* 150 */     InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);
/*     */     
/*     */     try {
/* 153 */       FixedBufferInputStream fixedBufferInputStream = new FixedBufferInputStream(inputStream);
/*     */ 
/*     */       
/* 156 */       try { scanCompressed((InputStream)fixedBufferInputStream, scanner, tracker);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 180 */         fixedBufferInputStream.close(); } catch (Throwable throwable) { try { fixedBufferInputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  if (inputStream != null) inputStream.close();
/*     */     
/*     */     } catch (Throwable throwable) {
/*     */       if (inputStream != null) {
/*     */         try {
/*     */           inputStream.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         } 
/*     */       }
/*     */       throw throwable;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void scanCompressed(InputStream stream, NbtScanner scanner, NbtSizeTracker tracker) throws IOException {
/* 201 */     DataInputStream dataInputStream = decompress(stream);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*     */       scan(dataInputStream, scanner, tracker);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 213 */       if (dataInputStream != null) dataInputStream.close();
/*     */     
/*     */     } catch (Throwable throwable) {
/*     */       if (dataInputStream != null) {
/*     */         try {
/*     */           dataInputStream.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         } 
/*     */       }
/*     */       throw throwable;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeCompressed(NbtCompound nbt, Path path) throws IOException {
/* 243 */     OutputStream outputStream = Files.newOutputStream(path, OPEN_OPTIONS);
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*     */       OutputStream outputStream2 = new BufferedOutputStream(outputStream);
/*     */ 
/*     */ 
/*     */       
/*     */       try { writeCompressed(nbt, outputStream2);
/*     */ 
/*     */         
/* 255 */         outputStream2.close(); } catch (Throwable throwable) { try { outputStream2.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  if (outputStream != null) outputStream.close();
/*     */     
/*     */     } catch (Throwable throwable) {
/*     */       if (outputStream != null) {
/*     */         try {
/*     */           outputStream.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         } 
/*     */       }
/*     */       throw throwable;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void writeCompressed(NbtCompound nbt, OutputStream stream) throws IOException {
/* 271 */     DataOutputStream dataOutputStream = compress(stream);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*     */       writeCompound(nbt, dataOutputStream);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 283 */       if (dataOutputStream != null) dataOutputStream.close(); 
/*     */     } catch (Throwable throwable) {
/*     */       if (dataOutputStream != null)
/*     */         try {
/*     */           dataOutputStream.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         }  
/*     */       throw throwable;
/*     */     } 
/*     */   }
/*     */   public static void write(NbtCompound nbt, Path path) throws IOException {
/* 295 */     OutputStream outputStream = Files.newOutputStream(path, OPEN_OPTIONS);
/*     */     
/*     */     try {
/* 298 */       OutputStream outputStream2 = new BufferedOutputStream(outputStream);
/*     */ 
/*     */       
/* 301 */       try { DataOutputStream dataOutputStream = new DataOutputStream(outputStream2);
/*     */ 
/*     */         
/* 304 */         try { writeCompound(nbt, dataOutputStream);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 339 */           dataOutputStream.close(); } catch (Throwable throwable) { try { dataOutputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  outputStream2.close(); } catch (Throwable throwable) { try { outputStream2.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  if (outputStream != null) outputStream.close();
/*     */     
/*     */     } catch (Throwable throwable) {
/*     */       if (outputStream != null)
/*     */         try {
/*     */           outputStream.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         }  
/*     */       throw throwable;
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static NbtCompound read(Path path) throws IOException {
/* 354 */     if (!Files.exists(path, new java.nio.file.LinkOption[0])) {
/* 355 */       return null;
/*     */     }
/* 357 */     InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);
/*     */ 
/*     */     
/*     */     try {
/* 361 */       DataInputStream dataInputStream = new DataInputStream(inputStream);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 392 */       try { NbtCompound nbtCompound = readCompound(dataInputStream, NbtSizeTracker.ofUnlimitedBytes()); dataInputStream.close(); if (inputStream != null) inputStream.close();  return nbtCompound; }
/*     */       catch (Throwable throwable) { try { dataInputStream.close(); }
/*     */         catch (Throwable throwable1)
/*     */         { throwable.addSuppressed(throwable1); }
/*     */          throw throwable; }
/*     */     
/*     */     } catch (Throwable throwable) {
/*     */       if (inputStream != null)
/*     */         try {
/*     */           inputStream.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         }   throw throwable;
/* 405 */     }  } public static NbtCompound readCompound(DataInput input) throws IOException { return readCompound(input, NbtSizeTracker.ofUnlimitedBytes()); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtCompound readCompound(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 417 */     NbtElement nbtElement = readElement(input, tracker);
/* 418 */     if (nbtElement instanceof NbtCompound) {
/* 419 */       return (NbtCompound)nbtElement;
/*     */     }
/* 421 */     throw new IOException("Root tag must be a named compound tag");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeCompound(NbtCompound nbt, DataOutput output) throws IOException {
/* 432 */     write(nbt, output);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void scan(DataInput input, NbtScanner scanner, NbtSizeTracker tracker) throws IOException {
/* 446 */     NbtType<?> nbtType = NbtTypes.byId(input.readByte());
/* 447 */     if (nbtType == NbtEnd.TYPE) {
/* 448 */       if (scanner.start(NbtEnd.TYPE) == NbtScanner.Result.CONTINUE)
/* 449 */         scanner.visitEnd(); 
/*     */       return;
/*     */     } 
/* 452 */     switch (null.field_36247[scanner.start(nbtType).ordinal()]) {
/*     */ 
/*     */ 
/*     */       
/*     */       case 2:
/* 457 */         NbtString.skip(input);
/* 458 */         nbtType.skip(input, tracker);
/*     */         break;
/*     */       case 3:
/* 461 */         NbtString.skip(input);
/* 462 */         nbtType.doAccept(input, scanner, tracker);
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtElement read(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 477 */     byte b = input.readByte();
/* 478 */     return (b == 0) ? NbtEnd.INSTANCE : readElement(input, tracker, b);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeForPacket(NbtElement nbt, DataOutput output) throws IOException {
/* 491 */     output.writeByte(nbt.getType());
/* 492 */     if (nbt.getType() == 0)
/* 493 */       return;  nbt.write(output);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeUnsafe(NbtElement nbt, DataOutput output) throws IOException {
/* 511 */     output.writeByte(nbt.getType());
/* 512 */     if (nbt.getType() == 0)
/* 513 */       return;  output.writeUTF("");
/* 514 */     nbt.write(output);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void write(NbtElement nbt, DataOutput output) throws IOException {
/* 532 */     writeUnsafe(nbt, (DataOutput)new InvalidUtfSkippingDataOutput(output));
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public static NbtElement readElement(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 537 */     byte b = input.readByte();
/* 538 */     if (b == 0) {
/* 539 */       return NbtEnd.INSTANCE;
/*     */     }
/* 541 */     NbtString.skip(input);
/* 542 */     return readElement(input, tracker, b);
/*     */   }
/*     */ 
/*     */   
/*     */   private static NbtElement readElement(DataInput input, NbtSizeTracker tracker, byte typeId) {
/*     */     try {
/* 548 */       return (NbtElement)NbtTypes.byId(typeId).read(input, tracker);
/* 549 */     } catch (IOException iOException) {
/* 550 */       CrashReport crashReport = CrashReport.create(iOException, "Loading NBT data");
/* 551 */       CrashReportSection crashReportSection = crashReport.addElement("NBT Tag");
/* 552 */       crashReportSection.add("Tag type", Byte.valueOf(typeId));
/* 553 */       throw new NbtCrashException(crashReport);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static class InvalidUtfSkippingDataOutput extends DelegatingDataOutput {
/*     */     public InvalidUtfSkippingDataOutput(DataOutput dataOutput) {
/* 559 */       super(dataOutput);
/*     */     }
/*     */ 
/*     */     
/*     */     public void writeUTF(String string) throws IOException {
/*     */       try {
/* 565 */         super.writeUTF(string);
/* 566 */       } catch (UTFDataFormatException uTFDataFormatException) {
/* 567 */         Util.logErrorOrPause("Failed to write NBT String", uTFDataFormatException);
/* 568 */         super.writeUTF("");
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtIo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */