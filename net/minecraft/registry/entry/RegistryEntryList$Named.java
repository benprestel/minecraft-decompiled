/*     */ package net.minecraft.registry.entry;
/*     */ 
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class Named<T>
/*     */   extends RegistryEntryList.ListBacked<T>
/*     */ {
/*     */   private final RegistryEntryOwner<T> owner;
/*     */   private final TagKey<T> tag;
/*     */   @Nullable
/*     */   private List<RegistryEntry<T>> entries;
/*     */   
/*     */   Named(RegistryEntryOwner<T> owner, TagKey<T> tag) {
/* 221 */     this.owner = owner;
/* 222 */     this.tag = tag;
/*     */   }
/*     */   
/*     */   void setEntries(List<RegistryEntry<T>> entries) {
/* 226 */     this.entries = List.copyOf(entries);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TagKey<T> getTag() {
/* 233 */     return this.tag;
/*     */   }
/*     */ 
/*     */   
/*     */   protected List<RegistryEntry<T>> getEntries() {
/* 238 */     if (this.entries == null) {
/* 239 */       throw new IllegalStateException("Trying to access unbound tag '" + String.valueOf(this.tag) + "' from registry " + String.valueOf(this.owner));
/*     */     }
/* 241 */     return this.entries;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isBound() {
/* 247 */     return (this.entries != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public Either<TagKey<T>, List<RegistryEntry<T>>> getStorage() {
/* 252 */     return Either.left(this.tag);
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<TagKey<T>> getTagKey() {
/* 257 */     return Optional.of(this.tag);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(RegistryEntry<T> entry) {
/* 262 */     return entry.isIn(this.tag);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 266 */     return "NamedSet(" + String.valueOf(this.tag) + ")[" + String.valueOf(this.entries) + "]";
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean ownerEquals(RegistryEntryOwner<T> owner) {
/* 271 */     return this.owner.ownerEquals(owner);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\entry\RegistryEntryList$Named.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */