/*    */ package net.minecraft.util;
/*    */ 
/*    */ public class WorldSavePath {
/*    */   public static final WorldSavePath ADVANCEMENTS = new WorldSavePath("advancements");
/*    */   public static final WorldSavePath STATS = new WorldSavePath("stats");
/*    */   public static final WorldSavePath PLAYERDATA = new WorldSavePath("playerdata");
/*    */   public static final WorldSavePath PLAYERS = new WorldSavePath("players");
/*    */   public static final WorldSavePath LEVEL_DAT = new WorldSavePath("level.dat");
/*    */   public static final WorldSavePath LEVEL_DAT_OLD = new WorldSavePath("level.dat_old");
/*    */   public static final WorldSavePath ICON_PNG = new WorldSavePath("icon.png");
/*    */   public static final WorldSavePath SESSION_LOCK = new WorldSavePath("session.lock");
/*    */   public static final WorldSavePath GENERATED = new WorldSavePath("generated");
/*    */   public static final WorldSavePath DATAPACKS = new WorldSavePath("datapacks");
/*    */   public static final WorldSavePath RESOURCES_ZIP = new WorldSavePath("resources.zip");
/*    */   public static final WorldSavePath ROOT = new WorldSavePath(".");
/*    */   private final String relativePath;
/*    */   
/*    */   private WorldSavePath(String relativePath) {
/* 19 */     this.relativePath = relativePath;
/*    */   }
/*    */   
/*    */   public String getRelativePath() {
/* 23 */     return this.relativePath;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 27 */     return "/" + this.relativePath;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\WorldSavePath.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */