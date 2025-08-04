/*    */ package net.minecraft.world.level.storage;
/*    */ 
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.OptionalDynamic;
/*    */ import net.minecraft.SaveVersion;
/*    */ import net.minecraft.SharedConstants;
/*    */ 
/*    */ public class SaveVersionInfo {
/*    */   private final int levelFormatVersion;
/*    */   private final long lastPlayed;
/*    */   private final String versionName;
/*    */   private final SaveVersion version;
/*    */   private final boolean stable;
/*    */   
/*    */   private SaveVersionInfo(int levelFormatVersion, long lastPlayed, String versionName, int versionId, String series, boolean stable) {
/* 16 */     this.levelFormatVersion = levelFormatVersion;
/* 17 */     this.lastPlayed = lastPlayed;
/* 18 */     this.versionName = versionName;
/* 19 */     this.version = new SaveVersion(versionId, series);
/* 20 */     this.stable = stable;
/*    */   }
/*    */   
/*    */   public static SaveVersionInfo fromDynamic(Dynamic<?> dynamic) {
/* 24 */     int i = dynamic.get("version").asInt(0);
/* 25 */     long l = dynamic.get("LastPlayed").asLong(0L);
/* 26 */     OptionalDynamic<?> optionalDynamic = dynamic.get("Version");
/* 27 */     if (optionalDynamic.result().isPresent())
/*    */     {
/* 29 */       return new SaveVersionInfo(i, l, optionalDynamic
/*    */           
/* 31 */           .get("Name").asString(SharedConstants.getGameVersion().name()), optionalDynamic
/* 32 */           .get("Id").asInt(SharedConstants.getGameVersion().dataVersion().id()), optionalDynamic
/* 33 */           .get("Series").asString("main"), optionalDynamic
/* 34 */           .get("Snapshot").asBoolean(!SharedConstants.getGameVersion().stable()));
/*    */     }
/* 36 */     return new SaveVersionInfo(i, l, "", 0, "main", false);
/*    */   }
/*    */   
/*    */   public int getLevelFormatVersion() {
/* 40 */     return this.levelFormatVersion;
/*    */   }
/*    */   
/*    */   public long getLastPlayed() {
/* 44 */     return this.lastPlayed;
/*    */   }
/*    */   
/*    */   public String getVersionName() {
/* 48 */     return this.versionName;
/*    */   }
/*    */   
/*    */   public SaveVersion getVersion() {
/* 52 */     return this.version;
/*    */   }
/*    */   
/*    */   public boolean isStable() {
/* 56 */     return this.stable;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\storage\SaveVersionInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */