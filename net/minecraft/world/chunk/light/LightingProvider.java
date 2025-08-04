/*     */ package net.minecraft.world.chunk.light;
/*     */ 
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.chunk.ChunkNibbleArray;
/*     */ import net.minecraft.world.chunk.ChunkProvider;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LightingProvider implements LightingView {
/*     */   public static final int field_31714 = 1;
/*     */   public static final LightingProvider DEFAULT = new LightingProvider();
/*     */   protected final HeightLimitView world;
/*     */   @Nullable
/*     */   private final ChunkLightProvider<?, ?> blockLightProvider;
/*     */   @Nullable
/*     */   private final ChunkLightProvider<?, ?> skyLightProvider;
/*     */   
/*     */   public LightingProvider(ChunkProvider chunkProvider, boolean hasBlockLight, boolean hasSkyLight) {
/*  22 */     this.world = (HeightLimitView)chunkProvider.getWorld();
/*  23 */     this.blockLightProvider = hasBlockLight ? new ChunkBlockLightProvider(chunkProvider) : null;
/*  24 */     this.skyLightProvider = hasSkyLight ? new ChunkSkyLightProvider(chunkProvider) : null;
/*     */   }
/*     */   
/*     */   private LightingProvider() {
/*  28 */     this.world = HeightLimitView.create(0, 0);
/*  29 */     this.blockLightProvider = null;
/*  30 */     this.skyLightProvider = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void checkBlock(BlockPos pos) {
/*  35 */     if (this.blockLightProvider != null) {
/*  36 */       this.blockLightProvider.checkBlock(pos);
/*     */     }
/*     */     
/*  39 */     if (this.skyLightProvider != null) {
/*  40 */       this.skyLightProvider.checkBlock(pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasUpdates() {
/*  46 */     return (this.skyLightProvider != null && this.skyLightProvider.hasUpdates()) ? true : ((this.blockLightProvider != null && this.blockLightProvider.hasUpdates()));
/*     */   }
/*     */ 
/*     */   
/*     */   public int doLightUpdates() {
/*  51 */     int i = 0;
/*  52 */     if (this.blockLightProvider != null) {
/*  53 */       i += this.blockLightProvider.doLightUpdates();
/*     */     }
/*     */     
/*  56 */     if (this.skyLightProvider != null) {
/*  57 */       i += this.skyLightProvider.doLightUpdates();
/*     */     }
/*     */     
/*  60 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSectionStatus(ChunkSectionPos pos, boolean notReady) {
/*  65 */     if (this.blockLightProvider != null) {
/*  66 */       this.blockLightProvider.setSectionStatus(pos, notReady);
/*     */     }
/*     */     
/*  69 */     if (this.skyLightProvider != null) {
/*  70 */       this.skyLightProvider.setSectionStatus(pos, notReady);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColumnEnabled(ChunkPos pos, boolean retainData) {
/*  76 */     if (this.blockLightProvider != null) {
/*  77 */       this.blockLightProvider.setColumnEnabled(pos, retainData);
/*     */     }
/*     */     
/*  80 */     if (this.skyLightProvider != null) {
/*  81 */       this.skyLightProvider.setColumnEnabled(pos, retainData);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void propagateLight(ChunkPos chunkPos) {
/*  87 */     if (this.blockLightProvider != null) {
/*  88 */       this.blockLightProvider.propagateLight(chunkPos);
/*     */     }
/*     */     
/*  91 */     if (this.skyLightProvider != null) {
/*  92 */       this.skyLightProvider.propagateLight(chunkPos);
/*     */     }
/*     */   }
/*     */   
/*     */   public ChunkLightingView get(LightType lightType) {
/*  97 */     if (lightType == LightType.BLOCK) {
/*  98 */       return (ChunkLightingView)((this.blockLightProvider == null) ? ChunkLightingView.Empty.INSTANCE : this.blockLightProvider);
/*     */     }
/* 100 */     return (ChunkLightingView)((this.skyLightProvider == null) ? ChunkLightingView.Empty.INSTANCE : this.skyLightProvider);
/*     */   }
/*     */ 
/*     */   
/*     */   public String displaySectionLevel(LightType lightType, ChunkSectionPos pos) {
/* 105 */     if (lightType == LightType.BLOCK) {
/* 106 */       if (this.blockLightProvider != null) {
/* 107 */         return this.blockLightProvider.displaySectionLevel(pos.asLong());
/*     */       }
/* 109 */     } else if (this.skyLightProvider != null) {
/* 110 */       return this.skyLightProvider.displaySectionLevel(pos.asLong());
/*     */     } 
/*     */     
/* 113 */     return "n/a";
/*     */   }
/*     */   
/*     */   public LightStorage.Status getStatus(LightType lightType, ChunkSectionPos pos) {
/* 117 */     if (lightType == LightType.BLOCK) {
/* 118 */       if (this.blockLightProvider != null) {
/* 119 */         return this.blockLightProvider.getStatus(pos.asLong());
/*     */       }
/* 121 */     } else if (this.skyLightProvider != null) {
/* 122 */       return this.skyLightProvider.getStatus(pos.asLong());
/*     */     } 
/*     */     
/* 125 */     return LightStorage.Status.EMPTY;
/*     */   }
/*     */   
/*     */   public void enqueueSectionData(LightType lightType, ChunkSectionPos pos, @Nullable ChunkNibbleArray nibbles) {
/* 129 */     if (lightType == LightType.BLOCK) {
/* 130 */       if (this.blockLightProvider != null) {
/* 131 */         this.blockLightProvider.enqueueSectionData(pos.asLong(), nibbles);
/*     */       }
/* 133 */     } else if (this.skyLightProvider != null) {
/* 134 */       this.skyLightProvider.enqueueSectionData(pos.asLong(), nibbles);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setRetainData(ChunkPos pos, boolean retainData) {
/* 139 */     if (this.blockLightProvider != null) {
/* 140 */       this.blockLightProvider.setRetainColumn(pos, retainData);
/*     */     }
/*     */     
/* 143 */     if (this.skyLightProvider != null) {
/* 144 */       this.skyLightProvider.setRetainColumn(pos, retainData);
/*     */     }
/*     */   }
/*     */   
/*     */   public int getLight(BlockPos pos, int ambientDarkness) {
/* 149 */     int i = (this.skyLightProvider == null) ? 0 : (this.skyLightProvider.getLightLevel(pos) - ambientDarkness);
/* 150 */     int j = (this.blockLightProvider == null) ? 0 : this.blockLightProvider.getLightLevel(pos);
/* 151 */     return Math.max(j, i);
/*     */   }
/*     */   
/*     */   public boolean isLightingEnabled(long sectionPos) {
/* 155 */     return (this.blockLightProvider == null || (this.blockLightProvider.lightStorage.isColumnEnabled(sectionPos) && (this.skyLightProvider == null || this.skyLightProvider.lightStorage
/*     */       
/* 157 */       .isColumnEnabled(sectionPos))));
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 161 */     return this.world.countVerticalSections() + 2;
/*     */   }
/*     */   
/*     */   public int getBottomY() {
/* 165 */     return this.world.getBottomSectionCoord() - 1;
/*     */   }
/*     */   
/*     */   public int getTopY() {
/* 169 */     return getBottomY() + getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\LightingProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */