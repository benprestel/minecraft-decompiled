/*     */ package net.minecraft.registry.entry;
/*     */ 
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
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
/*     */ public final class Direct<T>
/*     */   extends RegistryEntryList.ListBacked<T>
/*     */ {
/*     */   static final Direct<?> EMPTY = new Direct(List.of());
/*     */   private final List<RegistryEntry<T>> entries;
/*     */   @Nullable
/*     */   private Set<RegistryEntry<T>> entrySet;
/*     */   
/*     */   Direct(List<RegistryEntry<T>> entries) {
/* 126 */     this.entries = entries;
/*     */   }
/*     */ 
/*     */   
/*     */   protected List<RegistryEntry<T>> getEntries() {
/* 131 */     return this.entries;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBound() {
/* 136 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Either<TagKey<T>, List<RegistryEntry<T>>> getStorage() {
/* 141 */     return Either.right(this.entries);
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<TagKey<T>> getTagKey() {
/* 146 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(RegistryEntry<T> entry) {
/* 151 */     if (this.entrySet == null) {
/* 152 */       this.entrySet = Set.copyOf(this.entries);
/*     */     }
/*     */     
/* 155 */     return this.entrySet.contains(entry);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 159 */     return "DirectSet[" + String.valueOf(this.entries) + "]";
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 163 */     if (this == o) return true;  if (o instanceof Direct) { Direct<?> direct = (Direct)o; if (this.entries.equals(direct.entries)); }  return false;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 167 */     return this.entries.hashCode();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\entry\RegistryEntryList$Direct.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */