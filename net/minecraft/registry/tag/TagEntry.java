/*     */ package net.minecraft.registry.tag;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TagEntry {
/*     */   static {
/*  15 */     ENTRY_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.TAG_ENTRY_ID.fieldOf("id").forGetter(TagEntry::getIdForCodec), (App)Codec.BOOL.optionalFieldOf("required", Boolean.valueOf(true)).forGetter(())).apply((Applicative)instance, TagEntry::new)); CODEC = Codec.either(Codecs.TAG_ENTRY_ID, ENTRY_CODEC).xmap(either -> (TagEntry)either.map((), ()), entry -> entry.required ? Either.left(entry.getIdForCodec()) : Either.right(entry));
/*     */   }
/*     */ 
/*     */   
/*     */   private static final Codec<TagEntry> ENTRY_CODEC;
/*     */   
/*     */   public static final Codec<TagEntry> CODEC;
/*     */   private final Identifier id;
/*     */   private final boolean tag;
/*     */   private final boolean required;
/*     */   
/*     */   private TagEntry(Identifier id, boolean tag, boolean required) {
/*  27 */     this.id = id;
/*  28 */     this.tag = tag;
/*  29 */     this.required = required;
/*     */   }
/*     */   
/*     */   private TagEntry(Codecs.TagEntryId id, boolean required) {
/*  33 */     this.id = id.id();
/*  34 */     this.tag = id.tag();
/*  35 */     this.required = required;
/*     */   }
/*     */   
/*     */   private Codecs.TagEntryId getIdForCodec() {
/*  39 */     return new Codecs.TagEntryId(this.id, this.tag);
/*     */   }
/*     */   
/*     */   public static TagEntry create(Identifier id) {
/*  43 */     return new TagEntry(id, false, true);
/*     */   }
/*     */   
/*     */   public static TagEntry createOptional(Identifier id) {
/*  47 */     return new TagEntry(id, false, false);
/*     */   }
/*     */   
/*     */   public static TagEntry createTag(Identifier id) {
/*  51 */     return new TagEntry(id, true, true);
/*     */   }
/*     */   
/*     */   public static TagEntry createOptionalTag(Identifier id) {
/*  55 */     return new TagEntry(id, true, false);
/*     */   }
/*     */   
/*     */   public <T> boolean resolve(ValueGetter<T> valueGetter, Consumer<T> idConsumer) {
/*  59 */     if (this.tag) {
/*  60 */       Collection<T> collection = valueGetter.tag(this.id);
/*  61 */       if (collection == null) {
/*  62 */         return !this.required;
/*     */       }
/*     */       
/*  65 */       collection.forEach(idConsumer);
/*     */     } else {
/*  67 */       T object = valueGetter.direct(this.id, this.required);
/*  68 */       if (object == null) {
/*  69 */         return !this.required;
/*     */       }
/*     */       
/*  72 */       idConsumer.accept(object);
/*     */     } 
/*     */     
/*  75 */     return true;
/*     */   }
/*     */   
/*     */   public void forEachRequiredTagId(Consumer<Identifier> idConsumer) {
/*  79 */     if (this.tag && this.required) {
/*  80 */       idConsumer.accept(this.id);
/*     */     }
/*     */   }
/*     */   
/*     */   public void forEachOptionalTagId(Consumer<Identifier> idConsumer) {
/*  85 */     if (this.tag && !this.required) {
/*  86 */       idConsumer.accept(this.id);
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean canAdd(Predicate<Identifier> directEntryPredicate, Predicate<Identifier> tagEntryPredicate) {
/*  91 */     return (!this.required || (this.tag ? tagEntryPredicate : directEntryPredicate).test(this.id));
/*     */   }
/*     */   
/*     */   public String toString() {
/*  95 */     StringBuilder stringBuilder = new StringBuilder();
/*  96 */     if (this.tag) {
/*  97 */       stringBuilder.append('#');
/*     */     }
/*     */     
/* 100 */     stringBuilder.append(this.id);
/* 101 */     if (!this.required) {
/* 102 */       stringBuilder.append('?');
/*     */     }
/*     */     
/* 105 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public static interface ValueGetter<T> {
/*     */     @Nullable
/*     */     T direct(Identifier param1Identifier, boolean param1Boolean);
/*     */     
/*     */     @Nullable
/*     */     Collection<T> tag(Identifier param1Identifier);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\TagEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */