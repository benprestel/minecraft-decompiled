/*    */ package net.minecraft.data.tag;
/*    */ 
/*    */ import java.util.function.Function;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements ProvidedTagBuilder<U, T>
/*    */ {
/*    */   null(ProvidedTagBuilder providedTagBuilder, ProvidedTagBuilder providedTagBuilder2, Function function) {}
/*    */   
/*    */   public ProvidedTagBuilder<U, T> add(U value) {
/* 66 */     this.field_60484.add(this.field_60485.apply(value));
/* 67 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public ProvidedTagBuilder<U, T> addOptional(U value) {
/* 72 */     this.field_60484.add(this.field_60485.apply(value));
/* 73 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public ProvidedTagBuilder<U, T> addTag(TagKey<T> tag) {
/* 78 */     this.field_60484.addTag(tag);
/* 79 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public ProvidedTagBuilder<U, T> addOptionalTag(TagKey<T> tag) {
/* 84 */     this.field_60484.addOptionalTag(tag);
/* 85 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\ProvidedTagBuilder$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */