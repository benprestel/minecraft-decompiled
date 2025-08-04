/*    */ package net.minecraft.data.validate;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import net.minecraft.data.SnbtProvider;
/*    */ import net.minecraft.datafixer.DataFixTypes;
/*    */ import net.minecraft.datafixer.Schemas;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtHelper;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.resource.ResourceType;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class StructureValidatorProvider implements SnbtProvider.Tweaker {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private static final String PATH_PREFIX = ResourceType.SERVER_DATA.getDirectory() + "/minecraft/structure/";
/*    */   
/*    */   public NbtCompound write(String name, NbtCompound nbt) {
/* 20 */     return name.startsWith(PATH_PREFIX) ? update(name, nbt) : nbt;
/*    */   }
/*    */   
/*    */   public static NbtCompound update(String name, NbtCompound nbt) {
/* 24 */     StructureTemplate structureTemplate = new StructureTemplate();
/* 25 */     int i = NbtHelper.getDataVersion(nbt, 500);
/* 26 */     int j = 4420;
/* 27 */     if (i < 4420) {
/* 28 */       LOGGER.warn("SNBT Too old, do not forget to update: {} < {}: {}", new Object[] { Integer.valueOf(i), Integer.valueOf(4420), name });
/*    */     }
/*    */     
/* 31 */     NbtCompound nbtCompound = DataFixTypes.STRUCTURE.update(Schemas.getFixer(), nbt, i);
/* 32 */     structureTemplate.readNbt((RegistryEntryLookup)Registries.BLOCK, nbtCompound);
/* 33 */     return structureTemplate.writeNbt(new NbtCompound());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\validate\StructureValidatorProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */