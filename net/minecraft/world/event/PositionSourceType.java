/*    */ package net.minecraft.world.event;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface PositionSourceType<T extends PositionSource> {
/*    */   public static final PositionSourceType<BlockPositionSource> BLOCK = register("block", new BlockPositionSource.Type());
/*    */   public static final PositionSourceType<EntityPositionSource> ENTITY = register("entity", new EntityPositionSource.Type());
/*    */   
/*    */   MapCodec<T> getCodec();
/*    */   
/*    */   PacketCodec<? super RegistryByteBuf, T> getPacketCodec();
/*    */   
/*    */   static <S extends PositionSourceType<T>, T extends PositionSource> S register(String id, S positionSourceType) {
/* 18 */     return (S)Registry.register(Registries.POSITION_SOURCE_TYPE, id, positionSourceType);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\PositionSourceType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */