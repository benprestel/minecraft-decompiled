/*    */ package net.minecraft.structure.pool;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface StructurePoolElementType<P extends StructurePoolElement> {
/*    */   public static final StructurePoolElementType<SinglePoolElement> SINGLE_POOL_ELEMENT = register("single_pool_element", SinglePoolElement.CODEC);
/*    */   public static final StructurePoolElementType<ListPoolElement> LIST_POOL_ELEMENT = register("list_pool_element", ListPoolElement.CODEC);
/*    */   public static final StructurePoolElementType<FeaturePoolElement> FEATURE_POOL_ELEMENT = register("feature_pool_element", FeaturePoolElement.CODEC);
/*    */   public static final StructurePoolElementType<EmptyPoolElement> EMPTY_POOL_ELEMENT = register("empty_pool_element", EmptyPoolElement.CODEC);
/*    */   public static final StructurePoolElementType<LegacySinglePoolElement> LEGACY_SINGLE_POOL_ELEMENT = register("legacy_single_pool_element", LegacySinglePoolElement.CODEC);
/*    */   
/*    */   MapCodec<P> codec();
/*    */   
/*    */   static <P extends StructurePoolElement> StructurePoolElementType<P> register(String id, MapCodec<P> codec) {
/* 17 */     return (StructurePoolElementType<P>)Registry.register(Registries.STRUCTURE_POOL_ELEMENT, id, () -> mapCodec);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\StructurePoolElementType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */