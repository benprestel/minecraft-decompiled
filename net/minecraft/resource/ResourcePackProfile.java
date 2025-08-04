/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.resource.metadata.PackFeatureSetMetadata;
/*     */ import net.minecraft.resource.metadata.PackOverlaysMetadata;
/*     */ import net.minecraft.resource.metadata.PackResourceMetadata;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.dynamic.Range;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ResourcePackProfile
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final ResourcePackInfo info;
/*     */   private final PackFactory packFactory;
/*     */   private final Metadata metaData;
/*     */   private final ResourcePackPosition position;
/*     */   
/*     */   @Nullable
/*     */   public static ResourcePackProfile create(ResourcePackInfo info, PackFactory packFactory, ResourceType type, ResourcePackPosition position) {
/*  36 */     int i = SharedConstants.getGameVersion().packVersion(type);
/*  37 */     Metadata metadata = loadMetadata(info, packFactory, i);
/*  38 */     return (metadata != null) ? new ResourcePackProfile(info, packFactory, metadata, position) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ResourcePackProfile(ResourcePackInfo info, PackFactory packFactory, Metadata metaData, ResourcePackPosition position) {
/*  44 */     this.info = info;
/*  45 */     this.packFactory = packFactory;
/*  46 */     this.metaData = metaData;
/*  47 */     this.position = position;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Metadata loadMetadata(ResourcePackInfo info, PackFactory packFactory, int currentPackFormat) {
/*     */     
/*  54 */     try { ResourcePack resourcePack = packFactory.open(info); 
/*  55 */       try { PackResourceMetadata packResourceMetadata = resourcePack.<PackResourceMetadata>parseMetadata(PackResourceMetadata.SERIALIZER);
/*  56 */         if (packResourceMetadata == null)
/*  57 */         { LOGGER.warn("Missing metadata in pack {}", info.id());
/*  58 */           Metadata metadata1 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  71 */           if (resourcePack != null) resourcePack.close();  return metadata1; }  PackFeatureSetMetadata packFeatureSetMetadata = resourcePack.<PackFeatureSetMetadata>parseMetadata(PackFeatureSetMetadata.SERIALIZER); FeatureSet featureSet = (packFeatureSetMetadata != null) ? packFeatureSetMetadata.flags() : FeatureSet.empty(); Range<Integer> range = getSupportedFormats(info.id(), packResourceMetadata); ResourcePackCompatibility resourcePackCompatibility = ResourcePackCompatibility.from(range, currentPackFormat); PackOverlaysMetadata packOverlaysMetadata = resourcePack.<PackOverlaysMetadata>parseMetadata(PackOverlaysMetadata.SERIALIZER); List<String> list = (packOverlaysMetadata != null) ? packOverlaysMetadata.getAppliedOverlays(currentPackFormat) : List.<String>of(); Metadata metadata = new Metadata(packResourceMetadata.description(), resourcePackCompatibility, featureSet, list); if (resourcePack != null) resourcePack.close();  return metadata; } catch (Throwable throwable) { if (resourcePack != null) try { resourcePack.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception exception)
/*  72 */     { LOGGER.warn("Failed to read pack {} metadata", info.id(), exception);
/*  73 */       return null; }
/*     */   
/*     */   }
/*     */   
/*     */   private static Range<Integer> getSupportedFormats(String packId, PackResourceMetadata metadata) {
/*  78 */     int i = metadata.packFormat();
/*  79 */     if (metadata.supportedFormats().isEmpty()) {
/*  80 */       return new Range(Integer.valueOf(i));
/*     */     }
/*  82 */     Range<Integer> range = metadata.supportedFormats().get();
/*  83 */     if (!range.contains(Integer.valueOf(i))) {
/*  84 */       LOGGER.warn("Pack {} declared support for versions {} but declared main format is {}, defaulting to {}", new Object[] { packId, range, Integer.valueOf(i), Integer.valueOf(i) });
/*  85 */       return new Range(Integer.valueOf(i));
/*     */     } 
/*  87 */     return range;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ResourcePackInfo getInfo() {
/*  93 */     return this.info;
/*     */   }
/*     */   
/*     */   public Text getDisplayName() {
/*  97 */     return this.info.title();
/*     */   }
/*     */   
/*     */   public Text getDescription() {
/* 101 */     return this.metaData.description();
/*     */   }
/*     */   
/*     */   public Text getInformationText(boolean enabled) {
/* 105 */     return this.info.getInformationText(enabled, this.metaData.description);
/*     */   }
/*     */   
/*     */   public ResourcePackCompatibility getCompatibility() {
/* 109 */     return this.metaData.compatibility();
/*     */   }
/*     */   
/*     */   public FeatureSet getRequestedFeatures() {
/* 113 */     return this.metaData.requestedFeatures();
/*     */   }
/*     */   
/*     */   public ResourcePack createResourcePack() {
/* 117 */     return this.packFactory.openWithOverlays(this.info, this.metaData);
/*     */   }
/*     */   
/*     */   public String getId() {
/* 121 */     return this.info.id();
/*     */   }
/*     */   
/*     */   public ResourcePackPosition getPosition() {
/* 125 */     return this.position;
/*     */   }
/*     */   
/*     */   public boolean isRequired() {
/* 129 */     return this.position.required();
/*     */   }
/*     */   
/*     */   public boolean isPinned() {
/* 133 */     return this.position.fixedPosition();
/*     */   }
/*     */   
/*     */   public InsertionPosition getInitialPosition() {
/* 137 */     return this.position.defaultPosition();
/*     */   }
/*     */   
/*     */   public ResourcePackSource getSource() {
/* 141 */     return this.info.source();
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 145 */     if (this == o) {
/* 146 */       return true;
/*     */     }
/* 148 */     if (!(o instanceof ResourcePackProfile)) return false;  ResourcePackProfile resourcePackProfile = (ResourcePackProfile)o; return this.info.equals(resourcePackProfile.info);
/*     */   }
/*     */   public static interface PackFactory {
/*     */     ResourcePack open(ResourcePackInfo param1ResourcePackInfo);
/*     */     ResourcePack openWithOverlays(ResourcePackInfo param1ResourcePackInfo, ResourcePackProfile.Metadata param1Metadata); } public static final class Metadata extends Record {
/*     */     final Text description; private final ResourcePackCompatibility compatibility; private final FeatureSet requestedFeatures; private final List<String> overlays; public Metadata(Text text, ResourcePackCompatibility resourcePackCompatibility, FeatureSet featureSet, List<String> list) { this.description = text; this.compatibility = resourcePackCompatibility; this.requestedFeatures = featureSet; this.overlays = list; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/resource/ResourcePackProfile$Metadata;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/ResourcePackProfile$Metadata; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/ResourcePackProfile$Metadata;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/ResourcePackProfile$Metadata; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/resource/ResourcePackProfile$Metadata;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/resource/ResourcePackProfile$Metadata;
/* 153 */       //   0	8	1	object	Ljava/lang/Object; } public Text description() { return this.description; } public ResourcePackCompatibility compatibility() { return this.compatibility; } public FeatureSet requestedFeatures() { return this.requestedFeatures; } public List<String> overlays() { return this.overlays; } } public int hashCode() { return this.info.hashCode(); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public enum InsertionPosition
/*     */   {
/*     */     public <T> int insert(List<T> items, T item, Function<T, ResourcePackPosition> profileGetter, boolean listInverted) {
/* 161 */       InsertionPosition insertionPosition = listInverted ? inverse() : this;
/* 162 */       if (insertionPosition == BOTTOM) {
/*     */         int j;
/* 164 */         for (j = 0; j < items.size(); ) {
/* 165 */           ResourcePackPosition resourcePackPosition = profileGetter.apply(items.get(j));
/* 166 */           if (resourcePackPosition.fixedPosition() && resourcePackPosition.defaultPosition() == this) {
/*     */             j++;
/*     */           }
/*     */         } 
/*     */         
/* 171 */         items.add(j, item);
/* 172 */         return j;
/*     */       } 
/*     */       int i;
/* 175 */       for (i = items.size() - 1; i >= 0; ) {
/* 176 */         ResourcePackPosition resourcePackPosition = profileGetter.apply(items.get(i));
/* 177 */         if (resourcePackPosition.fixedPosition() && resourcePackPosition.defaultPosition() == this) {
/*     */           i--;
/*     */         }
/*     */       } 
/*     */       
/* 182 */       items.add(i + 1, item);
/* 183 */       return i + 1;
/*     */     }
/*     */     TOP, BOTTOM;
/*     */     
/*     */     public InsertionPosition inverse() {
/* 188 */       return (this == TOP) ? BOTTOM : TOP;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePackProfile.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */