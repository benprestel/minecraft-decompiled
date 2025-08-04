/*    */ package net.minecraft.data.tag;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.TagBuilder;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class ValueLookupTagProvider<T>
/*    */   extends TagProvider<T>
/*    */ {
/*    */   private final Function<T, RegistryKey<T>> valueToKey;
/*    */   
/*    */   public ValueLookupTagProvider(DataOutput output, RegistryKey<? extends Registry<T>> registryRef, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture, Function<T, RegistryKey<T>> valueToKey) {
/* 21 */     super(output, registryRef, registriesFuture);
/* 22 */     this.valueToKey = valueToKey;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ValueLookupTagProvider(DataOutput output, RegistryKey<? extends Registry<T>> registryRef, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture, CompletableFuture<TagProvider.TagLookup<T>> parentTagLookupFuture, Function<T, RegistryKey<T>> valueToKey) {
/* 32 */     super(output, registryRef, registriesFuture, parentTagLookupFuture);
/* 33 */     this.valueToKey = valueToKey;
/*    */   }
/*    */   
/*    */   protected ProvidedTagBuilder<T, T> builder(TagKey<T> tag) {
/* 37 */     TagBuilder tagBuilder = getTagBuilder(tag);
/* 38 */     return ProvidedTagBuilder.<T>of(tagBuilder).mapped(this.valueToKey);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\ValueLookupTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */