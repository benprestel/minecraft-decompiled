/*    */ package net.minecraft.world.gen.root;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public class RootPlacerType<P extends RootPlacer> {
/*    */   public static final RootPlacerType<MangroveRootPlacer> MANGROVE_ROOT_PLACER = register("mangrove_root_placer", MangroveRootPlacer.CODEC);
/*    */   private final MapCodec<P> codec;
/*    */   
/*    */   private static <P extends RootPlacer> RootPlacerType<P> register(String id, MapCodec<P> codec) {
/* 12 */     return (RootPlacerType<P>)Registry.register(Registries.ROOT_PLACER_TYPE, id, new RootPlacerType<>(codec));
/*    */   }
/*    */   
/*    */   public RootPlacerType(MapCodec<P> codec) {
/* 16 */     this.codec = codec;
/*    */   }
/*    */   
/*    */   public MapCodec<P> getCodec() {
/* 20 */     return this.codec;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\root\RootPlacerType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */