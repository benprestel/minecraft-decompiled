package net.minecraft.entity.vehicle;

import com.mojang.datafixers.util.Function5;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.math.Vec3d;

public final class Step extends Record {
  final Vec3d position;
  
  final Vec3d movement;
  
  final float yRot;
  
  final float xRot;
  
  final float weight;
  
  public static final PacketCodec<ByteBuf, Step> PACKET_CODEC = PacketCodec.tuple(Vec3d.PACKET_CODEC, Step::position, Vec3d.PACKET_CODEC, Step::movement, PacketCodecs.DEGREES, Step::yRot, PacketCodecs.DEGREES, Step::xRot, PacketCodecs.FLOAT, Step::weight, Step::new);
  
  public static Step ZERO = new Step(Vec3d.ZERO, Vec3d.ZERO, 0.0F, 0.0F, 0.0F);
  
  public Step(Vec3d vec3d, Vec3d vec3d2, float f, float g, float h) {
    this.position = vec3d;
    this.movement = vec3d2;
    this.yRot = f;
    this.xRot = g;
    this.weight = h;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Vec3d position() {
    return this.position;
  }
  
  public Vec3d movement() {
    return this.movement;
  }
  
  public float yRot() {
    return this.yRot;
  }
  
  public float xRot() {
    return this.xRot;
  }
  
  public float weight() {
    return this.weight;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\ExperimentalMinecartController$Step.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */