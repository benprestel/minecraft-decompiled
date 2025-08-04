/*     */ package net.minecraft.data.tag;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionStage;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.data.DataOutput;
/*     */ import net.minecraft.data.DataProvider;
/*     */ import net.minecraft.data.DataWriter;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.tag.TagBuilder;
/*     */ import net.minecraft.registry.tag.TagEntry;
/*     */ import net.minecraft.registry.tag.TagFile;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ 
/*     */ public abstract class TagProvider<T>
/*     */   implements DataProvider {
/*     */   protected final DataOutput.PathResolver pathResolver;
/*     */   private final CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
/*     */   private final CompletableFuture<Void> registryLoadFuture;
/*     */   
/*     */   protected TagProvider(DataOutput output, RegistryKey<? extends Registry<T>> registryRef, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/*  36 */     this(output, registryRef, registriesFuture, CompletableFuture.completedFuture(TagLookup.empty()));
/*     */   }
/*     */ 
/*     */   
/*     */   private final CompletableFuture<TagLookup<T>> parentTagLookupFuture;
/*     */   protected final RegistryKey<? extends Registry<T>> registryRef;
/*     */   private final Map<Identifier, TagBuilder> tagBuilders;
/*     */   
/*     */   protected TagProvider(DataOutput output, RegistryKey<? extends Registry<T>> registryRef, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture, CompletableFuture<TagLookup<T>> parentTagLookupFuture) {
/*  45 */     this.registryLoadFuture = new CompletableFuture<>(); this.tagBuilders = Maps.newLinkedHashMap(); this.pathResolver = output.getTagResolver(registryRef);
/*  46 */     this.registryRef = registryRef;
/*  47 */     this.parentTagLookupFuture = parentTagLookupFuture;
/*  48 */     this.registriesFuture = registriesFuture;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/*  53 */     return "Tags for " + String.valueOf(this.registryRef.getValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CompletableFuture<?> run(DataWriter writer) {
/*  63 */     return getRegistriesFuture()
/*  64 */       .thenApply(registriesFuture -> {
/*     */           this.registryLoadFuture.complete(null);
/*     */           
/*     */           return registriesFuture;
/*  68 */         }).thenCombineAsync(this.parentTagLookupFuture, (registries, parent) -> new RegistryInfo(registries, parent), (Executor)Util.getMainWorkerExecutor())
/*  69 */       .thenCompose(info -> {
/*     */           RegistryWrapper.Impl<T> impl = info.contents.getOrThrow(this.registryRef);
/*     */           Predicate<Identifier> predicate = ();
/*     */           Predicate<Identifier> predicate2 = ();
/*     */           return CompletableFuture.allOf((CompletableFuture<?>[])this.tagBuilders.entrySet().stream().map(()).toArray(()));
/*     */         });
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
/*     */   protected TagBuilder getTagBuilder(TagKey<T> tag) {
/* 106 */     return this.tagBuilders.computeIfAbsent(tag.id(), id -> TagBuilder.create());
/*     */   }
/*     */   
/*     */   public CompletableFuture<TagLookup<T>> getTagLookupFuture() {
/* 110 */     return this.registryLoadFuture.thenApply(void_ -> ());
/*     */   }
/*     */   protected abstract void configure(RegistryWrapper.WrapperLookup paramWrapperLookup);
/*     */   protected CompletableFuture<RegistryWrapper.WrapperLookup> getRegistriesFuture() {
/* 114 */     return this.registriesFuture.thenApply(registries -> {
/*     */           this.tagBuilders.clear();
/*     */           configure(registries);
/*     */           return registries;
/*     */         });
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface TagLookup<T> extends Function<TagKey<T>, Optional<TagBuilder>> {
/*     */     static <T> TagLookup<T> empty() {
/* 124 */       return tag -> Optional.empty();
/*     */     }
/*     */     
/*     */     default boolean contains(TagKey<T> tag) {
/* 128 */       return apply(tag).isPresent();
/*     */     }
/*     */   }
/*     */   
/*     */   static final class RegistryInfo<T> extends Record {
/*     */     final RegistryWrapper.WrapperLookup contents;
/*     */     final TagProvider.TagLookup<T> parent;
/*     */     
/*     */     RegistryInfo(RegistryWrapper.WrapperLookup wrapperLookup, TagProvider.TagLookup<T> tagLookup) {
/*     */       this.contents = wrapperLookup;
/*     */       this.parent = tagLookup;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/data/tag/TagProvider$RegistryInfo;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/tag/TagProvider$RegistryInfo;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/data/tag/TagProvider$RegistryInfo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo<TT;>;
/*     */     }
/*     */     
/*     */     public RegistryWrapper.WrapperLookup contents() {
/*     */       return this.contents;
/*     */     }
/*     */     
/*     */     public TagProvider.TagLookup<T> parent() {
/*     */       return this.parent;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\TagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */