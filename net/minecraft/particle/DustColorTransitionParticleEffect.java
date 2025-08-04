/*    */ package net.minecraft.particle;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.ColorHelper;
/*    */ import org.joml.Vector3f;
/*    */ 
/*    */ public class DustColorTransitionParticleEffect extends AbstractDustParticleEffect {
/*    */   public static final int SCULK_BLUE = 3790560;
/* 16 */   public static final DustColorTransitionParticleEffect DEFAULT = new DustColorTransitionParticleEffect(3790560, 16711680, 1.0F); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.RGB.fieldOf("from_color").forGetter(()), (App)Codecs.RGB.fieldOf("to_color").forGetter(()), (App)SCALE_CODEC.fieldOf("scale").forGetter(AbstractDustParticleEffect::getScale)).apply((Applicative)instance, DustColorTransitionParticleEffect::new)); PACKET_CODEC = PacketCodec.tuple(PacketCodecs.INTEGER, particle -> Integer.valueOf(particle.fromColor), PacketCodecs.INTEGER, particle -> Integer.valueOf(particle.toColor), PacketCodecs.FLOAT, AbstractDustParticleEffect::getScale, DustColorTransitionParticleEffect::new); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<DustColorTransitionParticleEffect> CODEC;
/*    */ 
/*    */   
/*    */   public static final PacketCodec<RegistryByteBuf, DustColorTransitionParticleEffect> PACKET_CODEC;
/*    */ 
/*    */   
/*    */   private final int fromColor;
/*    */ 
/*    */   
/*    */   private final int toColor;
/*    */ 
/*    */ 
/*    */   
/*    */   public DustColorTransitionParticleEffect(int fromColor, int toColor, float scale) {
/* 36 */     super(scale);
/* 37 */     this.fromColor = fromColor;
/* 38 */     this.toColor = toColor;
/*    */   }
/*    */   
/*    */   public Vector3f getFromColor() {
/* 42 */     return ColorHelper.toVector(this.fromColor);
/*    */   }
/*    */   
/*    */   public Vector3f getToColor() {
/* 46 */     return ColorHelper.toVector(this.toColor);
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleType<DustColorTransitionParticleEffect> getType() {
/* 51 */     return ParticleTypes.DUST_COLOR_TRANSITION;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\DustColorTransitionParticleEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */