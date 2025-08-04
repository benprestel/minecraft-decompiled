/*    */ package net.minecraft.world.gen.structure;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public class JungleTempleStructure extends BasicTempleStructure {
/*    */   public static final MapCodec<JungleTempleStructure> CODEC = createCodec(JungleTempleStructure::new);
/*    */   
/*    */   public JungleTempleStructure(Structure.Config config) {
/* 10 */     super(net.minecraft.structure.JungleTempleGenerator::new, 12, 15, config);
/*    */   }
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 15 */     return StructureType.JUNGLE_TEMPLE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\JungleTempleStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */