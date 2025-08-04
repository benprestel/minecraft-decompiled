/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TagBuilder
/*    */ {
/*    */   private final List<TagEntry> entries = new ArrayList<>();
/*    */   
/*    */   public static TagBuilder create() {
/* 15 */     return new TagBuilder();
/*    */   }
/*    */   
/*    */   public List<TagEntry> build() {
/* 19 */     return List.copyOf(this.entries);
/*    */   }
/*    */   
/*    */   public TagBuilder add(TagEntry entry) {
/* 23 */     this.entries.add(entry);
/* 24 */     return this;
/*    */   }
/*    */   
/*    */   public TagBuilder add(Identifier id) {
/* 28 */     return add(TagEntry.create(id));
/*    */   }
/*    */   
/*    */   public TagBuilder addOptional(Identifier id) {
/* 32 */     return add(TagEntry.createOptional(id));
/*    */   }
/*    */   
/*    */   public TagBuilder addTag(Identifier id) {
/* 36 */     return add(TagEntry.createTag(id));
/*    */   }
/*    */   
/*    */   public TagBuilder addOptionalTag(Identifier id) {
/* 40 */     return add(TagEntry.createOptionalTag(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\TagBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */