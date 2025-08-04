/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.IOException;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements NbtType<NbtEnd>
/*     */ {
/*     */   null(int i) {}
/*     */   
/*     */   private IOException createException() {
/*  45 */     return new IOException("Invalid tag id: " + this.field_21047);
/*     */   }
/*     */   
/*     */   public NbtEnd read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  49 */     throw createException();
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  54 */     throw createException();
/*     */   }
/*     */ 
/*     */   
/*     */   public void skip(DataInput input, int count, NbtSizeTracker tracker) throws IOException {
/*  59 */     throw createException();
/*     */   }
/*     */ 
/*     */   
/*     */   public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  64 */     throw createException();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getCrashReportName() {
/*  69 */     return "INVALID[" + this.field_21047 + "]";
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCommandFeedbackName() {
/* 108 */     return "UNKNOWN_" + this.field_21047;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtType$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */