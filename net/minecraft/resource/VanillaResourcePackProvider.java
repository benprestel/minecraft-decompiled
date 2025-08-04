/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.registry.VersionedIdentifier;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.path.SymlinkFinder;
/*     */ import org.apache.commons.lang3.StringUtils;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class VanillaResourcePackProvider implements ResourcePackProvider {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final String VANILLA_KEY = "vanilla";
/*     */   public static final String TESTS_KEY = "tests";
/*     */   public static final VersionedIdentifier VANILLA_ID = VersionedIdentifier.createVanilla("core");
/*     */   private final ResourceType type;
/*     */   private final DefaultResourcePack resourcePack;
/*     */   private final Identifier id;
/*     */   private final SymlinkFinder symlinkFinder;
/*     */   
/*     */   public VanillaResourcePackProvider(ResourceType type, DefaultResourcePack resourcePack, Identifier id, SymlinkFinder symlinkFinder) {
/*  32 */     this.type = type;
/*  33 */     this.resourcePack = resourcePack;
/*  34 */     this.id = id;
/*  35 */     this.symlinkFinder = symlinkFinder;
/*     */   }
/*     */ 
/*     */   
/*     */   public void register(Consumer<ResourcePackProfile> profileAdder) {
/*  40 */     ResourcePackProfile resourcePackProfile = createDefault(this.resourcePack);
/*  41 */     if (resourcePackProfile != null) {
/*  42 */       profileAdder.accept(resourcePackProfile);
/*     */     }
/*     */     
/*  45 */     forEachProfile(profileAdder);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DefaultResourcePack getResourcePack() {
/*  54 */     return this.resourcePack;
/*     */   }
/*     */   
/*     */   private void forEachProfile(Consumer<ResourcePackProfile> consumer) {
/*  58 */     Map<String, Function<String, ResourcePackProfile>> map = new HashMap<>();
/*  59 */     Objects.requireNonNull(map); forEachProfile(map::put);
/*  60 */     map.forEach((id, packFactory) -> {
/*     */           ResourcePackProfile resourcePackProfile = packFactory.apply(id);
/*     */           if (resourcePackProfile != null) {
/*     */             consumer.accept(resourcePackProfile);
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   protected void forEachProfile(BiConsumer<String, Function<String, ResourcePackProfile>> consumer) {
/*  69 */     this.resourcePack.forEachNamespacedPath(this.type, this.id, namespacedPath -> forEachProfile(namespacedPath, biConsumer));
/*     */   }
/*     */   
/*     */   protected void forEachProfile(@Nullable Path namespacedPath, BiConsumer<String, Function<String, ResourcePackProfile>> consumer) {
/*  73 */     if (namespacedPath != null && Files.isDirectory(namespacedPath, new java.nio.file.LinkOption[0])) {
/*     */       
/*     */       try {
/*  76 */         FileResourcePackProvider.forEachProfile(namespacedPath, this.symlinkFinder, (profilePath, factory) -> biConsumer.accept(getFileName(profilePath), ()));
/*     */ 
/*     */       
/*     */       }
/*  80 */       catch (IOException iOException) {
/*  81 */         LOGGER.warn("Failed to discover packs in {}", namespacedPath, iOException);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static String getFileName(Path path) {
/*  87 */     return StringUtils.removeEnd(path.getFileName().toString(), ".zip");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static ResourcePackProfile.PackFactory createPackFactory(ResourcePack pack) {
/*  94 */     return new ResourcePackProfile.PackFactory(pack)
/*     */       {
/*     */         public ResourcePack open(ResourcePackInfo info) {
/*  97 */           return this.field_45053;
/*     */         }
/*     */ 
/*     */         
/*     */         public ResourcePack openWithOverlays(ResourcePackInfo info, ResourcePackProfile.Metadata metadata) {
/* 102 */           return this.field_45053;
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected abstract ResourcePackProfile createDefault(ResourcePack paramResourcePack);
/*     */   
/*     */   protected abstract Text getDisplayName(String paramString);
/*     */   
/*     */   @Nullable
/*     */   protected abstract ResourcePackProfile create(String paramString, ResourcePackProfile.PackFactory paramPackFactory, Text paramText);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\VanillaResourcePackProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */