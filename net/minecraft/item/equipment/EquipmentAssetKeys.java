/*    */ package net.minecraft.item.equipment;
/*    */ 
/*    */ import java.util.Map;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Util;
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
/*    */ public interface EquipmentAssetKeys
/*    */ {
/* 22 */   public static final RegistryKey<? extends Registry<EquipmentAsset>> REGISTRY_KEY = RegistryKey.ofRegistry(Identifier.ofVanilla("equipment_asset")); public static final RegistryKey<EquipmentAsset> LEATHER = register("leather"); public static final RegistryKey<EquipmentAsset> CHAINMAIL = register("chainmail"); public static final RegistryKey<EquipmentAsset> IRON = register("iron"); public static final RegistryKey<EquipmentAsset> GOLD = register("gold"); public static final RegistryKey<EquipmentAsset> DIAMOND = register("diamond"); public static final RegistryKey<EquipmentAsset> TURTLE_SCUTE = register("turtle_scute"); public static final RegistryKey<EquipmentAsset> NETHERITE = register("netherite"); public static final RegistryKey<EquipmentAsset> ARMADILLO_SCUTE = register("armadillo_scute"); public static final RegistryKey<EquipmentAsset> ELYTRA = register("elytra"); public static final RegistryKey<EquipmentAsset> SADDLE = register("saddle"); public static final Map<DyeColor, RegistryKey<EquipmentAsset>> CARPET_FROM_COLOR; public static final RegistryKey<EquipmentAsset> TRADER_LLAMA = register("trader_llama"); static { CARPET_FROM_COLOR = Util.mapEnum(DyeColor.class, color -> register(color.asString() + "_carpet")); }
/*    */    public static final Map<DyeColor, RegistryKey<EquipmentAsset>> HARNESS_FROM_COLOR; static {
/* 24 */     HARNESS_FROM_COLOR = Util.mapEnum(DyeColor.class, color -> register(color.asString() + "_harness"));
/*    */   }
/*    */   static RegistryKey<EquipmentAsset> register(String name) {
/* 27 */     return RegistryKey.of(REGISTRY_KEY, Identifier.ofVanilla(name));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\equipment\EquipmentAssetKeys.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */