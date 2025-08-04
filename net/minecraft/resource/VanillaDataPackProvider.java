/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import java.nio.file.Path;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.SharedConstants;
/*    */ import net.minecraft.registry.VersionedIdentifier;
/*    */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*    */ import net.minecraft.resource.metadata.PackFeatureSetMetadata;
/*    */ import net.minecraft.resource.metadata.PackResourceMetadata;
/*    */ import net.minecraft.resource.metadata.ResourceMetadataMap;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.WorldSavePath;
/*    */ import net.minecraft.util.path.SymlinkFinder;
/*    */ import net.minecraft.world.level.storage.LevelStorage;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VanillaDataPackProvider
/*    */   extends VanillaResourcePackProvider
/*    */ {
/*    */   private static final PackResourceMetadata METADATA = new PackResourceMetadata((Text)Text.translatable("dataPack.vanilla.description"), SharedConstants.getGameVersion().packVersion(ResourceType.SERVER_DATA), Optional.empty());
/*    */   private static final PackFeatureSetMetadata FEATURE_FLAGS = new PackFeatureSetMetadata(FeatureFlags.DEFAULT_ENABLED_FEATURES);
/*    */   private static final ResourceMetadataMap METADATA_MAP = ResourceMetadataMap.of(PackResourceMetadata.SERIALIZER, METADATA, PackFeatureSetMetadata.SERIALIZER, FEATURE_FLAGS);
/*    */   private static final ResourcePackInfo INFO = new ResourcePackInfo("vanilla", (Text)Text.translatable("dataPack.vanilla.name"), ResourcePackSource.BUILTIN, Optional.of(VANILLA_ID));
/*    */   private static final ResourcePackPosition BOTTOM_POSITION = new ResourcePackPosition(false, ResourcePackProfile.InsertionPosition.BOTTOM, false);
/*    */   private static final ResourcePackPosition TOP_POSITION = new ResourcePackPosition(false, ResourcePackProfile.InsertionPosition.TOP, false);
/*    */   private static final Identifier ID = Identifier.ofVanilla("datapacks");
/*    */   
/*    */   public VanillaDataPackProvider(SymlinkFinder symlinkFinder) {
/* 35 */     super(ResourceType.SERVER_DATA, createDefaultPack(), ID, symlinkFinder);
/*    */   }
/*    */   
/*    */   private static ResourcePackInfo createInfo(String id, Text title) {
/* 39 */     return new ResourcePackInfo(id, title, ResourcePackSource.FEATURE, Optional.of(VersionedIdentifier.createVanilla(id)));
/*    */   }
/*    */   
/*    */   @VisibleForTesting
/*    */   public static DefaultResourcePack createDefaultPack() {
/* 44 */     return (new DefaultResourcePackBuilder()).withMetadataMap(METADATA_MAP).withNamespaces(new String[] { "minecraft" }).runCallback().withDefaultPaths().build(INFO);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Text getDisplayName(String id) {
/* 49 */     return (Text)Text.literal(id);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected ResourcePackProfile createDefault(ResourcePack pack) {
/* 55 */     return ResourcePackProfile.create(INFO, createPackFactory(pack), ResourceType.SERVER_DATA, BOTTOM_POSITION);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected ResourcePackProfile create(String fileName, ResourcePackProfile.PackFactory packFactory, Text displayName) {
/* 61 */     return ResourcePackProfile.create(createInfo(fileName, displayName), packFactory, ResourceType.SERVER_DATA, TOP_POSITION);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ResourcePackManager createManager(Path dataPacksPath, SymlinkFinder symlinkFinder) {
/* 66 */     return new ResourcePackManager(new ResourcePackProvider[] { new VanillaDataPackProvider(symlinkFinder), new FileResourcePackProvider(dataPacksPath, ResourceType.SERVER_DATA, ResourcePackSource.WORLD, symlinkFinder) });
/*    */   }
/*    */ 
/*    */   
/*    */   public static ResourcePackManager createClientManager() {
/* 71 */     return new ResourcePackManager(new ResourcePackProvider[] { new VanillaDataPackProvider(new SymlinkFinder(path -> true)) });
/*    */   }
/*    */   
/*    */   public static ResourcePackManager createManager(LevelStorage.Session session) {
/* 75 */     return createManager(session.getDirectory(WorldSavePath.DATAPACKS), session.getLevelStorage().getSymlinkFinder());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\VanillaDataPackProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */