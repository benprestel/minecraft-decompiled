/*    */ package net.minecraft.particle;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.ColorHelper;
/*    */ import org.joml.Vector3f;
/*    */ 
/*    */ public class DustParticleEffect extends AbstractDustParticleEffect {
/*    */   public static final int RED = 16711680;
/* 16 */   public static final DustParticleEffect DEFAULT = new DustParticleEffect(16711680, 1.0F); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.RGB.fieldOf("color").forGetter(()), (App)SCALE_CODEC.fieldOf("scale").forGetter(AbstractDustParticleEffect::getScale)).apply((Applicative)instance, DustParticleEffect::new)); PACKET_CODEC = PacketCodec.tuple(PacketCodecs.INTEGER, particle -> Integer.valueOf(particle.color), PacketCodecs.FLOAT, AbstractDustParticleEffect::getScale, DustParticleEffect::new); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<DustParticleEffect> CODEC;
/*    */   
/*    */   public static final PacketCodec<RegistryByteBuf, DustParticleEffect> PACKET_CODEC;
/*    */   
/*    */   private final int color;
/*    */   
/*    */   public DustParticleEffect(int color, float scale) {
/* 27 */     super(scale);
/* 28 */     this.color = color;
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleType<DustParticleEffect> getType() {
/* 33 */     return ParticleTypes.DUST;
/*    */   }
/*    */   
/*    */   public Vector3f getColor() {
/* 37 */     return ColorHelper.toVector(this.color);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\DustParticleEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */