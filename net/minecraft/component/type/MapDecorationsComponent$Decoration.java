/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.item.map.MapDecorationType;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Decoration
/*    */   extends Record
/*    */ {
/*    */   private final RegistryEntry<MapDecorationType> type;
/*    */   private final double x;
/*    */   private final double z;
/*    */   
/*    */   static {
/* 21 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)MapDecorationType.CODEC.fieldOf("type").forGetter(Decoration::type), (App)Codec.DOUBLE.fieldOf("x").forGetter(Decoration::x), (App)Codec.DOUBLE.fieldOf("z").forGetter(Decoration::z), (App)Codec.FLOAT.fieldOf("rotation").forGetter(Decoration::rotation)).apply((Applicative)instance, Decoration::new));
/*    */   }
/*    */   
/*    */   private final float rotation;
/*    */   public static final Codec<Decoration> CODEC;
/*    */   
/*    */   public Decoration(RegistryEntry<MapDecorationType> registryEntry, double d, double e, float f) {
/*    */     this.type = registryEntry;
/*    */     this.x = d;
/*    */     this.z = e;
/*    */     this.rotation = f;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/MapDecorationsComponent$Decoration;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/MapDecorationsComponent$Decoration;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/MapDecorationsComponent$Decoration;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/MapDecorationsComponent$Decoration;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/MapDecorationsComponent$Decoration;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/MapDecorationsComponent$Decoration;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<MapDecorationType> type() {
/*    */     return this.type;
/*    */   }
/*    */   
/*    */   public double x() {
/*    */     return this.x;
/*    */   }
/*    */   
/*    */   public double z() {
/*    */     return this.z;
/*    */   }
/*    */   
/*    */   public float rotation() {
/*    */     return this.rotation;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\MapDecorationsComponent$Decoration.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */