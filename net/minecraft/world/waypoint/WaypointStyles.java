/*    */ package net.minecraft.world.waypoint;
/*    */ 
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public interface WaypointStyles {
/*    */   public static final RegistryKey<? extends Registry<WaypointStyle>> REGISTRY = RegistryKey.ofRegistry(Identifier.ofVanilla("waypoint_style_asset"));
/*    */   public static final RegistryKey<WaypointStyle> DEFAULT = of("default");
/*    */   public static final RegistryKey<WaypointStyle> BOWTIE = of("bowtie");
/*    */   
/*    */   static RegistryKey<WaypointStyle> of(String id) {
/* 13 */     return RegistryKey.of(REGISTRY, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\waypoint\WaypointStyles.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */