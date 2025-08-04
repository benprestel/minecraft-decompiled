/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class CustomModelDataComponent extends Record {
/*    */   private final List<Float> floats;
/*    */   private final List<Boolean> flags;
/* 15 */   public static final CustomModelDataComponent DEFAULT = new CustomModelDataComponent(List.of(), List.of(), List.of(), List.of()); private final List<String> strings; private final List<Integer> colors; public static final Codec<CustomModelDataComponent> CODEC; public static final PacketCodec<ByteBuf, CustomModelDataComponent> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.FLOAT.collect(PacketCodecs.toList()), CustomModelDataComponent::floats, PacketCodecs.BOOLEAN.collect(PacketCodecs.toList()), CustomModelDataComponent::flags, PacketCodecs.STRING.collect(PacketCodecs.toList()), CustomModelDataComponent::strings, PacketCodecs.INTEGER.collect(PacketCodecs.toList()), CustomModelDataComponent::colors, CustomModelDataComponent::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.FLOAT.listOf().optionalFieldOf("floats", List.of()).forGetter(CustomModelDataComponent::floats), (App)Codec.BOOL.listOf().optionalFieldOf("flags", List.of()).forGetter(CustomModelDataComponent::flags), (App)Codec.STRING.listOf().optionalFieldOf("strings", List.of()).forGetter(CustomModelDataComponent::strings), (App)Codecs.RGB.listOf().optionalFieldOf("colors", List.of()).forGetter(CustomModelDataComponent::colors)).apply((Applicative)instance, CustomModelDataComponent::new)); }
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
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   private static <T> T getValue(List<T> values, int index) {
/* 37 */     return (index < 0 || index >= values.size()) ? null : values.get(index);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Float getFloat(int index) {
/* 42 */     return getValue(this.floats, index);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Boolean getFlag(int index) {
/* 47 */     return getValue(this.flags, index);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public String getString(int index) {
/* 52 */     return getValue(this.strings, index);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Integer getColor(int index) {
/* 57 */     return getValue(this.colors, index);
/*    */   }
/*    */   
/*    */   public CustomModelDataComponent(List<Float> list, List<Boolean> list2, List<String> list3, List<Integer> list4) {
/*    */     this.floats = list;
/*    */     this.flags = list2;
/*    */     this.strings = list3;
/*    */     this.colors = list4;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/CustomModelDataComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/CustomModelDataComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/CustomModelDataComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/CustomModelDataComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/CustomModelDataComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/CustomModelDataComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<Float> floats() {
/*    */     return this.floats;
/*    */   }
/*    */   
/*    */   public List<Boolean> flags() {
/*    */     return this.flags;
/*    */   }
/*    */   
/*    */   public List<String> strings() {
/*    */     return this.strings;
/*    */   }
/*    */   
/*    */   public List<Integer> colors() {
/*    */     return this.colors;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\CustomModelDataComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */