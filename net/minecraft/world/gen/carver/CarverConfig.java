/*    */ package net.minecraft.world.gen.carver;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function6;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*    */ import net.minecraft.world.gen.YOffset;
/*    */ import net.minecraft.world.gen.heightprovider.HeightProvider;
/*    */ 
/*    */ public class CarverConfig extends ProbabilityConfig {
/*    */   static {
/* 17 */     CONFIG_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter(()), (App)HeightProvider.CODEC.fieldOf("y").forGetter(()), (App)FloatProvider.VALUE_CODEC.fieldOf("yScale").forGetter(()), (App)YOffset.OFFSET_CODEC.fieldOf("lava_level").forGetter(()), (App)CarverDebugConfig.CODEC.optionalFieldOf("debug_settings", CarverDebugConfig.DEFAULT).forGetter(()), (App)RegistryCodecs.entryList(RegistryKeys.BLOCK).fieldOf("replaceable").forGetter(())).apply((Applicative)instance, CarverConfig::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<CarverConfig> CONFIG_CODEC;
/*    */   
/*    */   public final HeightProvider y;
/*    */   
/*    */   public final FloatProvider yScale;
/*    */   
/*    */   public final YOffset lavaLevel;
/*    */   
/*    */   public final CarverDebugConfig debugConfig;
/*    */   
/*    */   public final RegistryEntryList<Block> replaceable;
/*    */ 
/*    */   
/*    */   public CarverConfig(float probability, HeightProvider y, FloatProvider yScale, YOffset lavaLevel, CarverDebugConfig debugConfig, RegistryEntryList<Block> replaceable) {
/* 36 */     super(probability);
/* 37 */     this.y = y;
/* 38 */     this.yScale = yScale;
/* 39 */     this.lavaLevel = lavaLevel;
/* 40 */     this.debugConfig = debugConfig;
/* 41 */     this.replaceable = replaceable;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\CarverConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */