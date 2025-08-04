/*    */ package net.minecraft.world.gen;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public class GenerationStep {
/*    */   public enum Feature
/*    */     implements StringIdentifiable {
/*    */     RAW_GENERATION("raw_generation"),
/*    */     LAKES("lakes"),
/*    */     LOCAL_MODIFICATIONS("local_modifications"),
/*    */     UNDERGROUND_STRUCTURES("underground_structures"),
/*    */     SURFACE_STRUCTURES("surface_structures"),
/*    */     STRONGHOLDS("strongholds"),
/*    */     UNDERGROUND_ORES("underground_ores"),
/*    */     UNDERGROUND_DECORATION("underground_decoration"),
/*    */     FLUID_SPRINGS("fluid_springs"),
/*    */     VEGETAL_DECORATION("vegetal_decoration"),
/*    */     TOP_LAYER_MODIFICATION("top_layer_modification");
/*    */     public static final Codec<Feature> CODEC = (Codec<Feature>)StringIdentifiable.createCodec(Feature::values);
/*    */     private final String name;
/*    */     
/*    */     Feature(String name) {
/* 24 */       this.name = name;
/*    */     }
/*    */     
/*    */     public String getName() {
/* 28 */       return this.name;
/*    */     }
/*    */ 
/*    */     
/*    */     public String asString() {
/* 33 */       return this.name;
/*    */     }
/*    */     
/*    */     static {
/*    */     
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\GenerationStep.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */