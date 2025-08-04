/*    */ package net.minecraft.scoreboard.number;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NumberFormatTypes
/*    */ {
/*    */   public static final MapCodec<NumberFormat> REGISTRY_CODEC = Registries.NUMBER_FORMAT_TYPE.getCodec().dispatchMap(NumberFormat::getType, NumberFormatType::getCodec);
/*    */   public static final Codec<NumberFormat> CODEC = REGISTRY_CODEC.codec();
/*    */   public static final PacketCodec<RegistryByteBuf, NumberFormat> PACKET_CODEC = PacketCodecs.registryValue(RegistryKeys.NUMBER_FORMAT_TYPE).dispatch(NumberFormat::getType, NumberFormatType::getPacketCodec);
/*    */   public static final PacketCodec<RegistryByteBuf, Optional<NumberFormat>> OPTIONAL_PACKET_CODEC = PACKET_CODEC.collect(PacketCodecs::optional);
/*    */   
/*    */   public static NumberFormatType<?> registerAndGetDefault(Registry<NumberFormatType<?>> registry) {
/* 23 */     Registry.register(registry, "blank", BlankNumberFormat.TYPE);
/* 24 */     Registry.register(registry, "styled", StyledNumberFormat.TYPE);
/* 25 */     return (NumberFormatType)Registry.register(registry, "fixed", FixedNumberFormat.TYPE);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\number\NumberFormatTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */