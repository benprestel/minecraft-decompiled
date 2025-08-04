/*     */ package net.minecraft.world.gen.structure;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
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
/*     */ public enum Type
/*     */   implements StringIdentifiable
/*     */ {
/*     */   NORMAL("normal", Blocks.OAK_LOG, Blocks.OAK_PLANKS, Blocks.OAK_FENCE),
/*     */   MESA("mesa", Blocks.DARK_OAK_LOG, Blocks.DARK_OAK_PLANKS, Blocks.DARK_OAK_FENCE);
/*     */   public static final Codec<Type> CODEC;
/*     */   private static final IntFunction<Type> BY_ID;
/*     */   private final String name;
/*     */   private final BlockState log;
/*     */   private final BlockState planks;
/*     */   private final BlockState fence;
/*     */   
/*     */   Type(String name, Block log, Block planks, Block fence) {
/*  88 */     this.name = name;
/*  89 */     this.log = log.getDefaultState();
/*  90 */     this.planks = planks.getDefaultState();
/*  91 */     this.fence = fence.getDefaultState();
/*     */   }
/*     */   
/*     */   public String getName() {
/*  95 */     return this.name;
/*     */   }
/*     */   
/*     */   public static Type byId(int id) {
/*  99 */     return BY_ID.apply(id);
/*     */   }
/*     */   
/*     */   public BlockState getLog() {
/* 103 */     return this.log;
/*     */   }
/*     */   
/*     */   public BlockState getPlanks() {
/* 107 */     return this.planks;
/*     */   }
/*     */   
/*     */   public BlockState getFence() {
/* 111 */     return this.fence;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 116 */     return this.name;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = (Codec<Type>)StringIdentifiable.createCodec(Type::values);
/*     */     BY_ID = ValueLists.createIndexToValueFunction(Enum::ordinal, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\MineshaftStructure$Type.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */