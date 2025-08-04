/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.file.DirectoryStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.InvalidPathException;
/*     */ import java.nio.file.NoSuchFileException;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.BasicFileAttributes;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.nbt.NbtIo;
/*     */ import net.minecraft.nbt.NbtSizeTracker;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.resource.ResourceFinder;
/*     */ import net.minecraft.resource.ResourceManager;
/*     */ import net.minecraft.test.TestInstanceUtil;
/*     */ import net.minecraft.util.FixedBufferInputStream;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.InvalidIdentifierException;
/*     */ import net.minecraft.util.WorldSavePath;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import net.minecraft.world.level.storage.LevelStorage;
/*     */ import org.apache.commons.io.IOUtils;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class StructureTemplateManager
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final String STRUCTURE_DIRECTORY = "structure";
/*     */   private static final String STRUCTURES_DIRECTORY = "structures";
/*     */   private static final String NBT_FILE_EXTENSION = ".nbt";
/*     */   private static final String SNBT_FILE_EXTENSION = ".snbt";
/*     */   private final Map<Identifier, Optional<StructureTemplate>> templates;
/*     */   private final DataFixer dataFixer;
/*     */   private ResourceManager resourceManager;
/*     */   private final Path generatedPath;
/*     */   private final List<Provider> providers;
/*     */   private final RegistryEntryLookup<Block> blockLookup;
/*     */   private static final ResourceFinder STRUCTURE_NBT_RESOURCE_FINDER = new ResourceFinder("structure", ".nbt");
/*     */   
/*     */   public StructureTemplateManager(ResourceManager resourceManager, LevelStorage.Session session, DataFixer dataFixer, RegistryEntryLookup<Block> blockLookup) {
/*  67 */     this.templates = Maps.newConcurrentMap(); this.resourceManager = resourceManager;
/*  68 */     this.dataFixer = dataFixer;
/*  69 */     this.generatedPath = session.getDirectory(WorldSavePath.GENERATED).normalize();
/*  70 */     this.blockLookup = blockLookup;
/*  71 */     ImmutableList.Builder<Provider> builder = ImmutableList.builder();
/*  72 */     builder.add(new Provider(this::loadTemplateFromFile, this::streamTemplatesFromFile));
/*  73 */     if (SharedConstants.isDevelopment) {
/*  74 */       builder.add(new Provider(this::loadTemplateFromGameTestFile, this::streamTemplatesFromGameTestFile));
/*     */     }
/*     */     
/*  77 */     builder.add(new Provider(this::loadTemplateFromResource, this::streamTemplatesFromResource));
/*  78 */     this.providers = (List<Provider>)builder.build();
/*     */   }
/*     */   
/*     */   public StructureTemplate getTemplateOrBlank(Identifier id) {
/*  82 */     Optional<StructureTemplate> optional = getTemplate(id);
/*  83 */     if (optional.isPresent()) {
/*  84 */       return optional.get();
/*     */     }
/*  86 */     StructureTemplate structureTemplate = new StructureTemplate();
/*  87 */     this.templates.put(id, Optional.of(structureTemplate));
/*  88 */     return structureTemplate;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<StructureTemplate> getTemplate(Identifier id) {
/*  93 */     return this.templates.computeIfAbsent(id, this::loadTemplate);
/*     */   }
/*     */   
/*     */   public Stream<Identifier> streamTemplates() {
/*  97 */     return this.providers.stream().flatMap(provider -> (Stream)provider.lister().get()).distinct();
/*     */   }
/*     */   
/*     */   private Optional<StructureTemplate> loadTemplate(Identifier id) {
/* 101 */     for (Provider provider : this.providers) {
/*     */       try {
/* 103 */         Optional<StructureTemplate> optional = provider.loader().apply(id);
/* 104 */         if (optional.isPresent()) {
/* 105 */           return optional;
/*     */         }
/* 107 */       } catch (Exception exception) {}
/*     */     } 
/*     */ 
/*     */     
/* 111 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   public void setResourceManager(ResourceManager resourceManager) {
/* 115 */     this.resourceManager = resourceManager;
/* 116 */     this.templates.clear();
/*     */   }
/*     */   
/*     */   private Optional<StructureTemplate> loadTemplateFromResource(Identifier id) {
/* 120 */     Identifier identifier = STRUCTURE_NBT_RESOURCE_FINDER.toResourcePath(id);
/* 121 */     return loadTemplate(() -> this.resourceManager.open(identifier), throwable -> LOGGER.error("Couldn't load structure {}", identifier, throwable));
/*     */   }
/*     */   
/*     */   private Stream<Identifier> streamTemplatesFromResource() {
/* 125 */     Objects.requireNonNull(STRUCTURE_NBT_RESOURCE_FINDER); return STRUCTURE_NBT_RESOURCE_FINDER.findResources(this.resourceManager).keySet().stream().map(STRUCTURE_NBT_RESOURCE_FINDER::toResourceId);
/*     */   }
/*     */   
/*     */   private Optional<StructureTemplate> loadTemplateFromGameTestFile(Identifier id) {
/* 129 */     return loadTemplateFromSnbt(id, TestInstanceUtil.testStructuresDirectoryName);
/*     */   }
/*     */   
/*     */   private Stream<Identifier> streamTemplatesFromGameTestFile() {
/* 133 */     if (!Files.isDirectory(TestInstanceUtil.testStructuresDirectoryName, new java.nio.file.LinkOption[0])) {
/* 134 */       return Stream.empty();
/*     */     }
/* 136 */     List<Identifier> list = new ArrayList<>();
/* 137 */     Objects.requireNonNull(list); streamTemplates(TestInstanceUtil.testStructuresDirectoryName, "minecraft", ".snbt", list::add);
/* 138 */     return list.stream();
/*     */   }
/*     */ 
/*     */   
/*     */   private Optional<StructureTemplate> loadTemplateFromFile(Identifier id) {
/* 143 */     if (!Files.isDirectory(this.generatedPath, new java.nio.file.LinkOption[0])) {
/* 144 */       return Optional.empty();
/*     */     }
/* 146 */     Path path = getTemplatePath(id, ".nbt");
/* 147 */     return loadTemplate(() -> new FileInputStream(path.toFile()), throwable -> LOGGER.error("Couldn't load structure from {}", path, throwable));
/*     */   }
/*     */ 
/*     */   
/*     */   private Stream<Identifier> streamTemplatesFromFile() {
/* 152 */     if (!Files.isDirectory(this.generatedPath, new java.nio.file.LinkOption[0])) {
/* 153 */       return Stream.empty();
/*     */     }
/*     */     try {
/* 156 */       List<Identifier> list = new ArrayList<>();
/* 157 */       DirectoryStream<Path> directoryStream = Files.newDirectoryStream(this.generatedPath, path -> Files.isDirectory(path, new java.nio.file.LinkOption[0]));
/*     */ 
/*     */       
/* 160 */       try { for (Path path : directoryStream) {
/* 161 */           String string = path.getFileName().toString();
/* 162 */           Path path2 = path.resolve("structures");
/* 163 */           Objects.requireNonNull(list); streamTemplates(path2, string, ".nbt", list::add);
/*     */         } 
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
/* 177 */         if (directoryStream != null) directoryStream.close();  } catch (Throwable throwable) { if (directoryStream != null)
/*     */           try { directoryStream.close(); }
/*     */           catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */             throw throwable; }
/* 181 */        return list.stream();
/* 182 */     } catch (IOException iOException) {
/* 183 */       return Stream.empty();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void streamTemplates(Path directory, String namespace, String fileExtension, Consumer<Identifier> idConsumer) {
/* 189 */     int i = fileExtension.length();
/* 190 */     Function<String, String> function = filename -> filename.substring(0, filename.length() - i);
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
/* 205 */     try { Stream<Path> stream = Files.find(directory, 2147483647, (path, attributes) -> (attributes.isRegularFile() && path.toString().endsWith(string)), new java.nio.file.FileVisitOption[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { stream.forEach(path -> {
/*     */               try {
/*     */                 consumer.accept(Identifier.of(string, function.apply(toRelativePath(path2, path))));
/*     */               } catch (InvalidIdentifierException invalidIdentifierException) {
/*     */                 LOGGER.error("Invalid location while listing folder {} contents", path2, invalidIdentifierException);
/*     */               } 
/*     */             });
/*     */ 
/*     */ 
/*     */         
/* 220 */         if (stream != null) stream.close();  } catch (Throwable throwable) { if (stream != null) try { stream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException iOException)
/* 221 */     { LOGGER.error("Failed to list folder {} contents", directory, iOException); }
/*     */   
/*     */   }
/*     */   
/*     */   private String toRelativePath(Path root, Path path) {
/* 226 */     return root.relativize(path).toString().replace(File.separator, "/");
/*     */   }
/*     */   
/*     */   private Optional<StructureTemplate> loadTemplateFromSnbt(Identifier id, Path path) {
/* 230 */     if (!Files.isDirectory(path, new java.nio.file.LinkOption[0])) {
/* 231 */       return Optional.empty();
/*     */     }
/* 233 */     Path path2 = PathUtil.getResourcePath(path, id.getPath(), ".snbt");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 242 */     try { BufferedReader bufferedReader = Files.newBufferedReader(path2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { String string = IOUtils.toString(bufferedReader);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 258 */         Optional<StructureTemplate> optional = Optional.of(createTemplate(NbtHelper.fromNbtProviderString(string)));
/* 259 */         if (bufferedReader != null) bufferedReader.close();  return optional; } catch (Throwable throwable) { if (bufferedReader != null) try { bufferedReader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (NoSuchFileException noSuchFileException)
/* 260 */     { return Optional.empty(); }
/* 261 */     catch (IOException|com.mojang.brigadier.exceptions.CommandSyntaxException exception)
/* 262 */     { LOGGER.error("Couldn't load structure from {}", path2, exception);
/* 263 */       return Optional.empty(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   private Optional<StructureTemplate> loadTemplate(TemplateFileOpener opener, Consumer<Throwable> exceptionConsumer) {
/*     */     
/* 270 */     try { InputStream inputStream = opener.open();
/*     */ 
/*     */ 
/*     */       
/* 274 */       try { FixedBufferInputStream fixedBufferInputStream = new FixedBufferInputStream(inputStream);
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
/* 305 */         try { Optional<StructureTemplate> optional = Optional.of(readTemplate((InputStream)fixedBufferInputStream));
/* 306 */           fixedBufferInputStream.close(); if (inputStream != null) inputStream.close();  return optional; } catch (Throwable throwable) { try { fixedBufferInputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Throwable throwable) { if (inputStream != null) try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (FileNotFoundException fileNotFoundException)
/* 307 */     { return Optional.empty(); }
/* 308 */     catch (Throwable throwable)
/* 309 */     { exceptionConsumer.accept(throwable);
/* 310 */       return Optional.empty(); }
/*     */   
/*     */   }
/*     */   
/*     */   private StructureTemplate readTemplate(InputStream templateIInputStream) throws IOException {
/* 315 */     NbtCompound nbtCompound = NbtIo.readCompressed(templateIInputStream, NbtSizeTracker.ofUnlimitedBytes());
/* 316 */     return createTemplate(nbtCompound);
/*     */   }
/*     */   
/*     */   public StructureTemplate createTemplate(NbtCompound nbt) {
/* 320 */     StructureTemplate structureTemplate = new StructureTemplate();
/* 321 */     int i = NbtHelper.getDataVersion(nbt, 500);
/* 322 */     structureTemplate.readNbt(this.blockLookup, DataFixTypes.STRUCTURE.update(this.dataFixer, nbt, i));
/* 323 */     return structureTemplate;
/*     */   }
/*     */   
/*     */   public boolean saveTemplate(Identifier id) {
/* 327 */     Optional<StructureTemplate> optional = this.templates.get(id);
/* 328 */     if (optional.isEmpty()) {
/* 329 */       return false;
/*     */     }
/* 331 */     StructureTemplate structureTemplate = optional.get();
/* 332 */     Path path = getTemplatePath(id, ".nbt");
/* 333 */     Path path2 = path.getParent();
/* 334 */     if (path2 == null) {
/* 335 */       return false;
/*     */     }
/*     */     try {
/* 338 */       Files.createDirectories(Files.exists(path2, new java.nio.file.LinkOption[0]) ? path2.toRealPath(new java.nio.file.LinkOption[0]) : path2, (FileAttribute<?>[])new FileAttribute[0]);
/* 339 */     } catch (IOException iOException) {
/* 340 */       LOGGER.error("Failed to create parent directory: {}", path2);
/* 341 */       return false;
/*     */     } 
/*     */     
/* 344 */     NbtCompound nbtCompound = structureTemplate.writeNbt(new NbtCompound());
/*     */ 
/*     */     
/* 347 */     try { OutputStream outputStream = new FileOutputStream(path.toFile());
/*     */ 
/*     */       
/* 350 */       try { NbtIo.writeCompressed(nbtCompound, outputStream);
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
/* 363 */         outputStream.close(); } catch (Throwable throwable) { try { outputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Throwable throwable)
/* 364 */     { return false; }
/*     */     
/*     */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Path getTemplatePath(Identifier id, String extension) {
/* 371 */     if (id.getPath().contains("//")) {
/* 372 */       throw new InvalidIdentifierException("Invalid resource path: " + String.valueOf(id));
/*     */     }
/*     */     try {
/* 375 */       Path path = this.generatedPath.resolve(id.getNamespace());
/* 376 */       Path path2 = path.resolve("structures");
/* 377 */       Path path3 = PathUtil.getResourcePath(path2, id.getPath(), extension);
/* 378 */       if (!path3.startsWith(this.generatedPath) || !PathUtil.isNormal(path3) || !PathUtil.isAllowedName(path3))
/*     */       {
/*     */         
/* 381 */         throw new InvalidIdentifierException("Invalid resource path: " + String.valueOf(path3)); } 
/*     */       return path3;
/* 383 */     } catch (InvalidPathException invalidPathException) {
/* 384 */       throw new InvalidIdentifierException("Invalid resource path: " + String.valueOf(id), invalidPathException);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void unloadTemplate(Identifier id) {
/* 390 */     this.templates.remove(id);
/*     */   }
/*     */   
/*     */   private static final class Provider extends Record {
/*     */     private final Function<Identifier, Optional<StructureTemplate>> loader;
/*     */     private final Supplier<Stream<Identifier>> lister;
/*     */     
/*     */     Provider(Function<Identifier, Optional<StructureTemplate>> function, Supplier<Stream<Identifier>> supplier) {
/*     */       this.loader = function;
/*     */       this.lister = supplier;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/structure/StructureTemplateManager$Provider;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/structure/StructureTemplateManager$Provider;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/StructureTemplateManager$Provider;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/structure/StructureTemplateManager$Provider;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/structure/StructureTemplateManager$Provider;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/structure/StructureTemplateManager$Provider;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Function<Identifier, Optional<StructureTemplate>> loader() {
/*     */       return this.loader;
/*     */     }
/*     */     
/*     */     public Supplier<Stream<Identifier>> lister() {
/*     */       return this.lister;
/*     */     }
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface TemplateFileOpener {
/*     */     InputStream open() throws IOException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructureTemplateManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */