/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.world.poi.PointOfInterestType;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PointOfInterestTypeTags
/*    */ {
/*    */   public static final TagKey<PointOfInterestType> ACQUIRABLE_JOB_SITE = of("acquirable_job_site");
/*    */   public static final TagKey<PointOfInterestType> VILLAGE = of("village");
/*    */   public static final TagKey<PointOfInterestType> BEE_HOME = of("bee_home");
/*    */   
/*    */   private static TagKey<PointOfInterestType> of(String id) {
/* 16 */     return TagKey.of(RegistryKeys.POINT_OF_INTEREST_TYPE, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\PointOfInterestTypeTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */