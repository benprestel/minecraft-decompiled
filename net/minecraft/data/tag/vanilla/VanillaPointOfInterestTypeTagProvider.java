/*    */ package net.minecraft.data.tag.vanilla;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.tag.SimpleTagProvider;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.PointOfInterestTypeTags;
/*    */ import net.minecraft.world.poi.PointOfInterestType;
/*    */ import net.minecraft.world.poi.PointOfInterestTypes;
/*    */ 
/*    */ public class VanillaPointOfInterestTypeTagProvider extends SimpleTagProvider<PointOfInterestType> {
/*    */   public VanillaPointOfInterestTypeTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 14 */     super(output, RegistryKeys.POINT_OF_INTEREST_TYPE, registriesFuture);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/* 19 */     builder(PointOfInterestTypeTags.ACQUIRABLE_JOB_SITE)
/* 20 */       .add((Object[])new RegistryKey[] { 
/*    */           PointOfInterestTypes.ARMORER, PointOfInterestTypes.BUTCHER, PointOfInterestTypes.CARTOGRAPHER, PointOfInterestTypes.CLERIC, PointOfInterestTypes.FARMER, PointOfInterestTypes.FISHERMAN, PointOfInterestTypes.FLETCHER, PointOfInterestTypes.LEATHERWORKER, PointOfInterestTypes.LIBRARIAN, PointOfInterestTypes.MASON, 
/*    */           PointOfInterestTypes.SHEPHERD, PointOfInterestTypes.TOOLSMITH, PointOfInterestTypes.WEAPONSMITH });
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
/* 35 */     builder(PointOfInterestTypeTags.VILLAGE)
/* 36 */       .addTag(PointOfInterestTypeTags.ACQUIRABLE_JOB_SITE)
/* 37 */       .add((Object[])new RegistryKey[] { PointOfInterestTypes.HOME, PointOfInterestTypes.MEETING });
/* 38 */     builder(PointOfInterestTypeTags.BEE_HOME).add((Object[])new RegistryKey[] { PointOfInterestTypes.BEEHIVE, PointOfInterestTypes.BEE_NEST });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaPointOfInterestTypeTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */