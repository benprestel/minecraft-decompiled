/*    */ package net.minecraft.data.tag;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.TagBuilder;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ 
/*    */ public abstract class SimpleTagProvider<T>
/*    */   extends TagProvider<T>
/*    */ {
/*    */   protected SimpleTagProvider(DataOutput dataOutput, RegistryKey<? extends Registry<T>> registryKey, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
/* 15 */     super(dataOutput, registryKey, completableFuture);
/*    */   }
/*    */   
/*    */   protected ProvidedTagBuilder<RegistryKey<T>, T> builder(TagKey<T> tag) {
/* 19 */     TagBuilder tagBuilder = getTagBuilder(tag);
/* 20 */     return ProvidedTagBuilder.of(tagBuilder);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\SimpleTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */