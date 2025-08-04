/*     */ package net.minecraft.world.level.storage;
/*     */ 
/*     */ import java.nio.file.Path;
/*     */ import net.minecraft.GameVersion;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.world.GameMode;
/*     */ import net.minecraft.world.level.LevelInfo;
/*     */ import org.apache.commons.lang3.StringUtils;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LevelSummary
/*     */   implements Comparable<LevelSummary>
/*     */ {
/*     */   public static final Text SELECT_WORLD_TEXT = (Text)Text.translatable("selectWorld.select");
/*     */   private final LevelInfo levelInfo;
/*     */   private final SaveVersionInfo versionInfo;
/*     */   private final String name;
/*     */   private final boolean requiresConversion;
/*     */   private final boolean locked;
/*     */   private final boolean experimental;
/*     */   private final Path iconPath;
/*     */   @Nullable
/*     */   private Text details;
/*     */   
/*     */   public LevelSummary(LevelInfo levelInfo, SaveVersionInfo versionInfo, String name, boolean requiresConversion, boolean locked, boolean experimental, Path iconPath) {
/*  32 */     this.levelInfo = levelInfo;
/*  33 */     this.versionInfo = versionInfo;
/*  34 */     this.name = name;
/*  35 */     this.locked = locked;
/*  36 */     this.experimental = experimental;
/*  37 */     this.iconPath = iconPath;
/*  38 */     this.requiresConversion = requiresConversion;
/*     */   }
/*     */   
/*     */   public String getName() {
/*  42 */     return this.name;
/*     */   }
/*     */   
/*     */   public String getDisplayName() {
/*  46 */     return StringUtils.isEmpty(this.levelInfo.getLevelName()) ? this.name : this.levelInfo.getLevelName();
/*     */   }
/*     */   
/*     */   public Path getIconPath() {
/*  50 */     return this.iconPath;
/*     */   }
/*     */   
/*     */   public boolean requiresConversion() {
/*  54 */     return this.requiresConversion;
/*     */   }
/*     */   
/*     */   public boolean isExperimental() {
/*  58 */     return this.experimental;
/*     */   }
/*     */   
/*     */   public long getLastPlayed() {
/*  62 */     return this.versionInfo.getLastPlayed();
/*     */   }
/*     */   
/*     */   public int compareTo(LevelSummary levelSummary) {
/*  66 */     if (getLastPlayed() < levelSummary.getLastPlayed()) {
/*  67 */       return 1;
/*     */     }
/*  69 */     return (getLastPlayed() > levelSummary.getLastPlayed()) ? -1 : this.name.compareTo(levelSummary.name);
/*     */   }
/*     */ 
/*     */   
/*     */   public LevelInfo getLevelInfo() {
/*  74 */     return this.levelInfo;
/*     */   }
/*     */   
/*     */   public GameMode getGameMode() {
/*  78 */     return this.levelInfo.getGameMode();
/*     */   }
/*     */   
/*     */   public boolean isHardcore() {
/*  82 */     return this.levelInfo.isHardcore();
/*     */   }
/*     */   
/*     */   public boolean hasCheats() {
/*  86 */     return this.levelInfo.areCommandsAllowed();
/*     */   }
/*     */   
/*     */   public MutableText getVersion() {
/*  90 */     if (StringHelper.isEmpty(this.versionInfo.getVersionName()))
/*  91 */       return Text.translatable("selectWorld.versionUnknown"); 
/*  92 */     return Text.literal(this.versionInfo.getVersionName());
/*     */   }
/*     */   
/*     */   public SaveVersionInfo getVersionInfo() {
/*  96 */     return this.versionInfo;
/*     */   }
/*     */   
/*     */   public boolean shouldPromptBackup() {
/* 100 */     return getConversionWarning().promptsBackup();
/*     */   }
/*     */   
/*     */   public boolean wouldBeDowngraded() {
/* 104 */     return (getConversionWarning() == ConversionWarning.DOWNGRADE);
/*     */   }
/*     */   
/*     */   public ConversionWarning getConversionWarning() {
/* 108 */     GameVersion gameVersion = SharedConstants.getGameVersion();
/* 109 */     int i = gameVersion.dataVersion().id();
/* 110 */     int j = this.versionInfo.getVersion().id();
/* 111 */     if (!gameVersion.stable() && j < i) {
/* 112 */       return ConversionWarning.UPGRADE_TO_SNAPSHOT;
/*     */     }
/* 114 */     return (j > i) ? ConversionWarning.DOWNGRADE : ConversionWarning.NONE;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isLocked() {
/* 119 */     return this.locked;
/*     */   }
/*     */   
/*     */   public boolean isUnavailable() {
/* 123 */     return (isLocked() || requiresConversion()) ? true : (!isVersionAvailable());
/*     */   }
/*     */   
/*     */   public boolean isVersionAvailable() {
/* 127 */     return SharedConstants.getGameVersion().dataVersion().isAvailableTo(this.versionInfo.getVersion());
/*     */   }
/*     */   
/*     */   public Text getDetails() {
/* 131 */     if (this.details == null) {
/* 132 */       this.details = createDetails();
/*     */     }
/*     */     
/* 135 */     return this.details;
/*     */   }
/*     */   
/*     */   private Text createDetails() {
/* 139 */     if (isLocked())
/* 140 */       return (Text)Text.translatable("selectWorld.locked").formatted(Formatting.RED); 
/* 141 */     if (requiresConversion())
/* 142 */       return (Text)Text.translatable("selectWorld.conversion").formatted(Formatting.RED); 
/* 143 */     if (!isVersionAvailable()) {
/* 144 */       return (Text)Text.translatable("selectWorld.incompatible.info", new Object[] { getVersion() }).formatted(Formatting.RED);
/*     */     }
/*     */ 
/*     */     
/* 148 */     MutableText mutableText = isHardcore() ? Text.empty().append((Text)Text.translatable("gameMode.hardcore").withColor(-65536)) : Text.translatable("gameMode." + getGameMode().getId());
/* 149 */     if (hasCheats()) {
/* 150 */       mutableText.append(", ").append((Text)Text.translatable("selectWorld.commands"));
/*     */     }
/*     */     
/* 153 */     if (isExperimental()) {
/* 154 */       mutableText.append(", ").append((Text)Text.translatable("selectWorld.experimental").formatted(Formatting.YELLOW));
/*     */     }
/*     */     
/* 157 */     MutableText mutableText2 = getVersion();
/* 158 */     MutableText mutableText3 = Text.literal(", ").append((Text)Text.translatable("selectWorld.version")).append(ScreenTexts.SPACE);
/* 159 */     if (shouldPromptBackup()) {
/* 160 */       mutableText3.append((Text)mutableText2.formatted(wouldBeDowngraded() ? Formatting.RED : Formatting.ITALIC));
/*     */     } else {
/* 162 */       mutableText3.append((Text)mutableText2);
/*     */     } 
/*     */     
/* 165 */     mutableText.append((Text)mutableText3);
/* 166 */     return (Text)mutableText;
/*     */   }
/*     */ 
/*     */   
/*     */   public Text getSelectWorldText() {
/* 171 */     return SELECT_WORLD_TEXT;
/*     */   }
/*     */   
/*     */   public boolean isSelectable() {
/* 175 */     return !isUnavailable();
/*     */   }
/*     */   
/*     */   public boolean isImmediatelyLoadable() {
/* 179 */     return (!requiresConversion() && !isLocked());
/*     */   }
/*     */   
/*     */   public boolean isEditable() {
/* 183 */     return !isUnavailable();
/*     */   }
/*     */   
/*     */   public boolean isRecreatable() {
/* 187 */     return !isUnavailable();
/*     */   }
/*     */   
/*     */   public boolean isDeletable() {
/* 191 */     return true;
/*     */   }
/*     */   
/*     */   public enum ConversionWarning
/*     */   {
/*     */     NONE(false, false, ""),
/*     */     DOWNGRADE(true, true, "downgrade"),
/*     */     UPGRADE_TO_SNAPSHOT(true, false, "snapshot");
/*     */     private final boolean backup;
/*     */     private final boolean dangerous;
/*     */     private final String translationKeySuffix;
/*     */     
/*     */     ConversionWarning(boolean backup, boolean dangerous, String translationKeySuffix) {
/* 204 */       this.backup = backup;
/* 205 */       this.dangerous = dangerous;
/* 206 */       this.translationKeySuffix = translationKeySuffix;
/*     */     }
/*     */     
/*     */     public boolean promptsBackup() {
/* 210 */       return this.backup;
/*     */     }
/*     */     
/*     */     public boolean isDangerous() {
/* 214 */       return this.dangerous;
/*     */     }
/*     */     
/*     */     public String getTranslationKeySuffix() {
/* 218 */       return this.translationKeySuffix;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class RecoveryWarning extends LevelSummary { private static final Text WARNING_TEXT;
/* 223 */     private static final Text BUTTON_TEXT = (Text)Text.translatable("recover_world.button"); private final long lastPlayed; static { WARNING_TEXT = (Text)Text.translatable("recover_world.warning").styled(style -> style.withColor(-65536)); }
/*     */ 
/*     */ 
/*     */     
/*     */     public RecoveryWarning(String name, Path iconPath, long lastPlayed) {
/* 228 */       super(null, null, name, false, false, false, iconPath);
/* 229 */       this.lastPlayed = lastPlayed;
/*     */     }
/*     */ 
/*     */     
/*     */     public String getDisplayName() {
/* 234 */       return getName();
/*     */     }
/*     */ 
/*     */     
/*     */     public Text getDetails() {
/* 239 */       return WARNING_TEXT;
/*     */     }
/*     */ 
/*     */     
/*     */     public long getLastPlayed() {
/* 244 */       return this.lastPlayed;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isUnavailable() {
/* 249 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public Text getSelectWorldText() {
/* 254 */       return BUTTON_TEXT;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isSelectable() {
/* 259 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isImmediatelyLoadable() {
/* 264 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isEditable() {
/* 269 */       return false;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isRecreatable()
/*     */     {
/* 328 */       return false; } } public static class SymlinkLevelSummary extends LevelSummary { public boolean isRecreatable() { return false; }
/*     */ 
/*     */     
/*     */     private static final Text MORE_INFO_TEXT = (Text)Text.translatable("symlink_warning.more_info");
/*     */     private static final Text TITLE_TEXT = (Text)Text.translatable("symlink_warning.title").withColor(-65536);
/*     */     
/*     */     public SymlinkLevelSummary(String name, Path iconPath) {
/*     */       super(null, null, name, false, false, false, iconPath);
/*     */     }
/*     */     
/*     */     public String getDisplayName() {
/*     */       return getName();
/*     */     }
/*     */     
/*     */     public Text getDetails() {
/*     */       return TITLE_TEXT;
/*     */     }
/*     */     
/*     */     public long getLastPlayed() {
/*     */       return -1L;
/*     */     }
/*     */     
/*     */     public boolean isUnavailable() {
/*     */       return false;
/*     */     }
/*     */     
/*     */     public Text getSelectWorldText() {
/*     */       return MORE_INFO_TEXT;
/*     */     }
/*     */     
/*     */     public boolean isSelectable() {
/*     */       return true;
/*     */     }
/*     */     
/*     */     public boolean isImmediatelyLoadable() {
/*     */       return false;
/*     */     }
/*     */     
/*     */     public boolean isEditable() {
/*     */       return false;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\storage\LevelSummary.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */