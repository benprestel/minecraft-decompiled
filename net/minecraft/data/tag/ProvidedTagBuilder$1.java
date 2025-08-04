/*    */ package net.minecraft.data.tag;
/*    */ 
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.tag.TagBuilder;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements ProvidedTagBuilder<RegistryKey<T>, T>
/*    */ {
/*    */   null(TagBuilder tagBuilder) {}
/*    */   
/*    */   public ProvidedTagBuilder<RegistryKey<T>, T> add(RegistryKey<T> registryKey) {
/* 38 */     this.field_60483.add(registryKey.getValue());
/* 39 */     return this;
/*    */   }
/*    */   
/*    */   public ProvidedTagBuilder<RegistryKey<T>, T> addOptional(RegistryKey<T> registryKey) {
/* 43 */     this.field_60483.addOptional(registryKey.getValue());
/* 44 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public ProvidedTagBuilder<RegistryKey<T>, T> addTag(TagKey<T> tag) {
/* 49 */     this.field_60483.addTag(tag.id());
/* 50 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public ProvidedTagBuilder<RegistryKey<T>, T> addOptionalTag(TagKey<T> tag) {
/* 55 */     this.field_60483.addOptionalTag(tag.id());
/* 56 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\ProvidedTagBuilder$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */