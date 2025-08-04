/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.decoration.ItemFrameEntity;
/*     */ import net.minecraft.entity.mob.ShulkerEntity;
/*     */ import net.minecraft.inventory.LootableInventory;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Piece
/*     */   extends SimpleStructurePiece
/*     */ {
/*     */   public Piece(StructureTemplateManager manager, String template, BlockPos pos, BlockRotation rotation, boolean includeAir) {
/* 274 */     super(StructurePieceType.END_CITY, 0, manager, getId(template), template, createPlacementData(includeAir, rotation), pos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Piece(StructureTemplateManager manager, NbtCompound nbt) {
/* 282 */     super(StructurePieceType.END_CITY, nbt, manager, id -> createPlacementData(nbtCompound.getBoolean("OW", false), nbtCompound.get("Rot", BlockRotation.ENUM_NAME_CODEC).orElseThrow()));
/*     */   }
/*     */ 
/*     */   
/*     */   private static StructurePlacementData createPlacementData(boolean includeAir, BlockRotation rotation) {
/* 287 */     BlockIgnoreStructureProcessor blockIgnoreStructureProcessor = includeAir ? BlockIgnoreStructureProcessor.IGNORE_STRUCTURE_BLOCKS : BlockIgnoreStructureProcessor.IGNORE_AIR_AND_STRUCTURE_BLOCKS;
/*     */ 
/*     */     
/* 290 */     return (new StructurePlacementData()).setIgnoreEntities(true).addProcessor((StructureProcessor)blockIgnoreStructureProcessor).setRotation(rotation);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Identifier getId() {
/* 295 */     return getId(this.templateIdString);
/*     */   }
/*     */   
/*     */   private static Identifier getId(String template) {
/* 299 */     return Identifier.ofVanilla("end_city/" + template);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 304 */     super.writeNbt(context, nbt);
/* 305 */     nbt.put("Rot", BlockRotation.ENUM_NAME_CODEC, this.placementData.getRotation());
/* 306 */     nbt.putBoolean("OW", (this.placementData.getProcessors().get(0) == BlockIgnoreStructureProcessor.IGNORE_STRUCTURE_BLOCKS));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) {
/* 311 */     if (metadata.startsWith("Chest")) {
/* 312 */       BlockPos blockPos = pos.down();
/* 313 */       if (boundingBox.contains((Vec3i)blockPos)) {
/* 314 */         LootableInventory.setLootTable((BlockView)world, random, blockPos, LootTables.END_CITY_TREASURE_CHEST);
/*     */       }
/* 316 */     } else if (boundingBox.contains((Vec3i)pos) && World.isValid(pos)) {
/* 317 */       if (metadata.startsWith("Sentry")) {
/* 318 */         ShulkerEntity shulkerEntity = (ShulkerEntity)EntityType.SHULKER.create((World)world.toServerWorld(), SpawnReason.STRUCTURE);
/* 319 */         if (shulkerEntity != null) {
/* 320 */           shulkerEntity.setPosition(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D);
/* 321 */           world.spawnEntity((Entity)shulkerEntity);
/*     */         } 
/* 323 */       } else if (metadata.startsWith("Elytra")) {
/* 324 */         ItemFrameEntity itemFrameEntity = new ItemFrameEntity((World)world.toServerWorld(), pos, this.placementData.getRotation().rotate(Direction.SOUTH));
/* 325 */         itemFrameEntity.setHeldItemStack(new ItemStack((ItemConvertible)Items.ELYTRA), false);
/* 326 */         world.spawnEntity((Entity)itemFrameEntity);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\EndCityGenerator$Piece.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */