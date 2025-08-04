/*    */ package net.minecraft.data.tag;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.fabricmc.fabric.api.datagen.v1.provider.FabricProvidedTagBuilder;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.tag.TagBuilder;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ 
/*    */ public interface ProvidedTagBuilder<E, T> extends FabricProvidedTagBuilder {
/*    */   ProvidedTagBuilder<E, T> add(E paramE);
/*    */   
/*    */   ProvidedTagBuilder<E, T> add(E... values) {
/* 16 */     return add(Arrays.stream(values));
/*    */   }
/*    */   
/*    */   default ProvidedTagBuilder<E, T> add(Collection<E> values) {
/* 20 */     values.forEach(this::add);
/* 21 */     return this;
/*    */   }
/*    */   
/*    */   default ProvidedTagBuilder<E, T> add(Stream<E> values) {
/* 25 */     values.forEach(this::add);
/* 26 */     return this;
/*    */   }
/*    */   
/*    */   ProvidedTagBuilder<E, T> addOptional(E paramE);
/*    */   
/*    */   ProvidedTagBuilder<E, T> addTag(TagKey<T> paramTagKey);
/*    */   
/*    */   ProvidedTagBuilder<E, T> addOptionalTag(TagKey<T> paramTagKey);
/*    */   
/*    */   static <T> ProvidedTagBuilder<RegistryKey<T>, T> of(TagBuilder builder) {
/* 36 */     return new ProvidedTagBuilder<RegistryKey<T>, T>(builder) {
/*    */         public ProvidedTagBuilder<RegistryKey<T>, T> add(RegistryKey<T> registryKey) {
/* 38 */           this.field_60483.add(registryKey.getValue());
/* 39 */           return this;
/*    */         }
/*    */         
/*    */         public ProvidedTagBuilder<RegistryKey<T>, T> addOptional(RegistryKey<T> registryKey) {
/* 43 */           this.field_60483.addOptional(registryKey.getValue());
/* 44 */           return this;
/*    */         }
/*    */ 
/*    */         
/*    */         public ProvidedTagBuilder<RegistryKey<T>, T> addTag(TagKey<T> tag) {
/* 49 */           this.field_60483.addTag(tag.id());
/* 50 */           return this;
/*    */         }
/*    */ 
/*    */         
/*    */         public ProvidedTagBuilder<RegistryKey<T>, T> addOptionalTag(TagKey<T> tag) {
/* 55 */           this.field_60483.addOptionalTag(tag.id());
/* 56 */           return this;
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   default <U> ProvidedTagBuilder<U, T> mapped(Function<U, E> mapper) {
/* 62 */     ProvidedTagBuilder<E, T> providedTagBuilder = this;
/* 63 */     return new ProvidedTagBuilder<U, T>(this, providedTagBuilder, mapper)
/*    */       {
/*    */         public ProvidedTagBuilder<U, T> add(U value) {
/* 66 */           this.field_60484.add(this.field_60485.apply(value));
/* 67 */           return this;
/*    */         }
/*    */ 
/*    */         
/*    */         public ProvidedTagBuilder<U, T> addOptional(U value) {
/* 72 */           this.field_60484.add(this.field_60485.apply(value));
/* 73 */           return this;
/*    */         }
/*    */ 
/*    */         
/*    */         public ProvidedTagBuilder<U, T> addTag(TagKey<T> tag) {
/* 78 */           this.field_60484.addTag(tag);
/* 79 */           return this;
/*    */         }
/*    */ 
/*    */         
/*    */         public ProvidedTagBuilder<U, T> addOptionalTag(TagKey<T> tag) {
/* 84 */           this.field_60484.addOptionalTag(tag);
/* 85 */           return this;
/*    */         }
/*    */       };
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\ProvidedTagBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */