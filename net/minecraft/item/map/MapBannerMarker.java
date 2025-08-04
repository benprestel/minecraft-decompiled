/*    */ package net.minecraft.item.map;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.entity.BannerBlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public final class MapBannerMarker extends Record {
/*    */   private final BlockPos pos;
/*    */   private final DyeColor color;
/*    */   private final Optional<Text> name;
/*    */   public static final Codec<MapBannerMarker> CODEC;
/*    */   
/*    */   static {
/* 22 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockPos.CODEC.fieldOf("pos").forGetter(MapBannerMarker::pos), (App)DyeColor.CODEC.lenientOptionalFieldOf("color", DyeColor.WHITE).forGetter(MapBannerMarker::color), (App)TextCodecs.CODEC.lenientOptionalFieldOf("name").forGetter(MapBannerMarker::name)).apply((Applicative)instance, MapBannerMarker::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static MapBannerMarker fromWorldBlock(BlockView blockView, BlockPos blockPos) {
/* 32 */     BlockEntity blockEntity = blockView.getBlockEntity(blockPos); if (blockEntity instanceof BannerBlockEntity) { BannerBlockEntity bannerBlockEntity = (BannerBlockEntity)blockEntity;
/* 33 */       DyeColor dyeColor = bannerBlockEntity.getColorForState();
/* 34 */       Optional<Text> optional = Optional.ofNullable(bannerBlockEntity.getCustomName());
/* 35 */       return new MapBannerMarker(blockPos, dyeColor, optional); }
/*    */     
/* 37 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public RegistryEntry<MapDecorationType> getDecorationType() {
/* 42 */     switch (null.field_70[this.color.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: case 15: case 16: break; }  return 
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
/*    */ 
/*    */ 
/*    */       
/* 58 */       MapDecorationTypes.BANNER_BLACK;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getKey() {
/* 63 */     return "banner-" + this.pos.getX() + "," + this.pos.getY() + "," + this.pos.getZ();
/*    */   }
/*    */   
/*    */   public MapBannerMarker(BlockPos pos, DyeColor dyeColor, Optional<Text> optional) {
/*    */     this.pos = pos;
/*    */     this.color = dyeColor;
/*    */     this.name = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/map/MapBannerMarker;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/map/MapBannerMarker;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/map/MapBannerMarker;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/map/MapBannerMarker;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/map/MapBannerMarker;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/map/MapBannerMarker;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */   
/*    */   public DyeColor color() {
/*    */     return this.color;
/*    */   }
/*    */   
/*    */   public Optional<Text> name() {
/*    */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\map\MapBannerMarker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */