/*    */ package net.minecraft.resource.metadata;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public class ResourceFilter {
/*  9 */   public static final ResourceMetadataSerializer<ResourceFilter> SERIALIZER = new ResourceMetadataSerializer<>("filter", CODEC); private static final Codec<ResourceFilter> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.list(BlockEntry.CODEC).fieldOf("block").forGetter(())).apply((Applicative)instance, ResourceFilter::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final List<BlockEntry> blocks;
/*    */ 
/*    */   
/*    */   public ResourceFilter(List<BlockEntry> blocks) {
/* 18 */     this.blocks = List.copyOf(blocks);
/*    */   }
/*    */   
/*    */   public boolean isNamespaceBlocked(String namespace) {
/* 22 */     return this.blocks.stream().anyMatch(block -> block.getNamespacePredicate().test(string));
/*    */   }
/*    */   
/*    */   public boolean isPathBlocked(String namespace) {
/* 26 */     return this.blocks.stream().anyMatch(block -> block.getPathPredicate().test(string));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\metadata\ResourceFilter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */