/*    */ package net.minecraft.world.gen.heightprovider;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.HeightContext;
/*    */ import net.minecraft.world.gen.YOffset;
/*    */ 
/*    */ public class ConstantHeightProvider
/*    */   extends HeightProvider {
/*    */   public static final ConstantHeightProvider ZERO = new ConstantHeightProvider(YOffset.fixed(0));
/*    */   public static final MapCodec<ConstantHeightProvider> CONSTANT_CODEC = YOffset.OFFSET_CODEC.fieldOf("value").xmap(ConstantHeightProvider::new, ConstantHeightProvider::getOffset);
/*    */   private final YOffset offset;
/*    */   
/*    */   public static ConstantHeightProvider create(YOffset offset) {
/* 16 */     return new ConstantHeightProvider(offset);
/*    */   }
/*    */   
/*    */   private ConstantHeightProvider(YOffset offset) {
/* 20 */     this.offset = offset;
/*    */   }
/*    */   
/*    */   public YOffset getOffset() {
/* 24 */     return this.offset;
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random, HeightContext context) {
/* 29 */     return this.offset.getY(context);
/*    */   }
/*    */ 
/*    */   
/*    */   public HeightProviderType<?> getType() {
/* 34 */     return HeightProviderType.CONSTANT;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 38 */     return this.offset.toString();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\heightprovider\ConstantHeightProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */