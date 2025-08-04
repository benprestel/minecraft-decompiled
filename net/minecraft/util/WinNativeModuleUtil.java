/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.sun.jna.Memory;
/*     */ import com.sun.jna.Native;
/*     */ import com.sun.jna.Platform;
/*     */ import com.sun.jna.Pointer;
/*     */ import com.sun.jna.platform.win32.Kernel32;
/*     */ import com.sun.jna.platform.win32.Kernel32Util;
/*     */ import com.sun.jna.platform.win32.Tlhelp32;
/*     */ import com.sun.jna.platform.win32.Version;
/*     */ import com.sun.jna.platform.win32.Win32Exception;
/*     */ import com.sun.jna.ptr.IntByReference;
/*     */ import com.sun.jna.ptr.PointerByReference;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ public class WinNativeModuleUtil
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int CODE_PAGE_MASK = 65535;
/*     */   private static final int EN_US_CODE_PAGE = 1033;
/*     */   private static final int LANGUAGE_ID_MASK = -65536;
/*     */   private static final int LANGUAGE_ID = 78643200;
/*     */   
/*     */   public static List<NativeModule> collectNativeModules() {
/*  36 */     if (!Platform.isWindows()) {
/*  37 */       return (List<NativeModule>)ImmutableList.of();
/*     */     }
/*  39 */     int i = Kernel32.INSTANCE.GetCurrentProcessId();
/*  40 */     ImmutableList.Builder<NativeModule> builder = ImmutableList.builder();
/*     */     
/*  42 */     List<Tlhelp32.MODULEENTRY32W> list = Kernel32Util.getModules(i); for (Tlhelp32.MODULEENTRY32W mODULEENTRY32W : list) {
/*  43 */       String string = mODULEENTRY32W.szModule();
/*  44 */       Optional<NativeModuleInfo> optional = createNativeModuleInfo(mODULEENTRY32W.szExePath());
/*  45 */       builder.add(new NativeModule(string, optional));
/*     */     } 
/*     */     
/*  48 */     return (List<NativeModule>)builder.build();
/*     */   }
/*     */ 
/*     */   
/*     */   private static Optional<NativeModuleInfo> createNativeModuleInfo(String path) {
/*     */     try {
/*  54 */       IntByReference intByReference = new IntByReference();
/*  55 */       int i = Version.INSTANCE.GetFileVersionInfoSize(path, intByReference);
/*  56 */       if (i == 0) {
/*  57 */         int j = Native.getLastError();
/*  58 */         if (j == 1813 || j == 1812)
/*     */         {
/*     */           
/*  61 */           return Optional.empty(); } 
/*     */         throw new Win32Exception(j);
/*     */       } 
/*  64 */       Memory memory = new Memory(i);
/*  65 */       if (!Version.INSTANCE.GetFileVersionInfo(path, 0, i, (Pointer)memory)) {
/*  66 */         throw new Win32Exception(Native.getLastError());
/*     */       }
/*  68 */       IntByReference intByReference2 = new IntByReference();
/*  69 */       Pointer pointer2 = query((Pointer)memory, "\\VarFileInfo\\Translation", intByReference2);
/*  70 */       int[] is = pointer2.getIntArray(0L, intByReference2.getValue() / 4);
/*  71 */       OptionalInt optionalInt = getEnglishTranslationIndex(is);
/*  72 */       if (optionalInt.isEmpty()) {
/*  73 */         return Optional.empty();
/*     */       }
/*  75 */       int k = optionalInt.getAsInt();
/*  76 */       int l = k & 0xFFFF;
/*  77 */       int m = (k & 0xFFFF0000) >> 16;
/*  78 */       String string = queryString((Pointer)memory, getStringFileInfoPath("FileDescription", l, m), intByReference2);
/*  79 */       String string2 = queryString((Pointer)memory, getStringFileInfoPath("CompanyName", l, m), intByReference2);
/*  80 */       String string3 = queryString((Pointer)memory, getStringFileInfoPath("FileVersion", l, m), intByReference2);
/*  81 */       return Optional.of(new NativeModuleInfo(string, string3, string2));
/*     */ 
/*     */     
/*     */     }
/*  85 */     catch (Exception exception) {
/*  86 */       LOGGER.info("Failed to find module info for {}", path, exception);
/*  87 */       return Optional.empty();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static String getStringFileInfoPath(String key, int languageId, int codePage) {
/*  92 */     return String.format(Locale.ROOT, "\\StringFileInfo\\%04x%04x\\%s", new Object[] { Integer.valueOf(languageId), Integer.valueOf(codePage), key });
/*     */   }
/*     */   
/*     */   private static OptionalInt getEnglishTranslationIndex(int[] indices) {
/*  96 */     OptionalInt optionalInt = OptionalInt.empty();
/*     */     
/*  98 */     for (int i : indices) {
/*  99 */       if ((i & 0xFFFF0000) == 78643200 && (i & 0xFFFF) == 1033) {
/* 100 */         return OptionalInt.of(i);
/*     */       }
/*     */       
/* 103 */       optionalInt = OptionalInt.of(i);
/*     */     } 
/*     */     
/* 106 */     return optionalInt;
/*     */   }
/*     */   
/*     */   private static Pointer query(Pointer pointer, String path, IntByReference lengthPointer) {
/* 110 */     PointerByReference pointerByReference = new PointerByReference();
/* 111 */     if (!Version.INSTANCE.VerQueryValue(pointer, path, pointerByReference, lengthPointer)) {
/* 112 */       throw new UnsupportedOperationException("Can't get version value " + path);
/*     */     }
/* 114 */     return pointerByReference.getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   private static String queryString(Pointer pointer, String path, IntByReference lengthPointer) {
/*     */     try {
/* 120 */       Pointer pointer2 = query(pointer, path, lengthPointer);
/* 121 */       byte[] bs = pointer2.getByteArray(0L, (lengthPointer.getValue() - 1) * 2);
/* 122 */       return new String(bs, StandardCharsets.UTF_16LE);
/* 123 */     } catch (Exception exception) {
/* 124 */       return "";
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addDetailTo(CrashReportSection section) {
/* 129 */     section.add("Modules", () -> (String)collectNativeModules().stream().sorted(Comparator.comparing(())).map(()).collect(Collectors.joining()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class NativeModule
/*     */   {
/*     */     public final String path;
/*     */ 
/*     */     
/*     */     public final Optional<WinNativeModuleUtil.NativeModuleInfo> info;
/*     */ 
/*     */ 
/*     */     
/*     */     public NativeModule(String path, Optional<WinNativeModuleUtil.NativeModuleInfo> info) {
/* 144 */       this.path = path;
/* 145 */       this.info = info;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString()
/*     */     {
/* 165 */       return this.info.<String>map(info -> this.path + ":" + this.path).orElse(this.path); } } public static class NativeModuleInfo { public String toString() { return this.fileDescription + ":" + this.fileDescription + ":" + this.fileVersion; }
/*     */ 
/*     */     
/*     */     public final String fileDescription;
/*     */     public final String fileVersion;
/*     */     public final String companyName;
/*     */     
/*     */     public NativeModuleInfo(String fileDescription, String fileVersion, String companyName) {
/*     */       this.fileDescription = fileDescription;
/*     */       this.fileVersion = fileVersion;
/*     */       this.companyName = companyName;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\WinNativeModuleUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */