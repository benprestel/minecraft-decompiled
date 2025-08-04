/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface Display
/*     */ {
/*     */   public static final Codec<Display> CODEC;
/* 134 */   public static final PacketCodec<RegistryByteBuf, Display> PACKET_CODEC = Type.PACKET_CODEC.cast().dispatch(Display::getType, Type::getPacketCodec); static { CODEC = Type.CODEC.dispatch("type", Display::getType, type -> type.codec); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Display getDefault() {
/* 140 */     return Default.INSTANCE;
/*     */   }
/*     */   
/*     */   static Display getHidden() {
/* 144 */     return Hidden.INSTANCE;
/*     */   }
/*     */   
/*     */   static Display createOverride(Text text) {
/* 148 */     return new Override(text);
/*     */   }
/*     */   
/*     */   Type getType();
/*     */   
/*     */   void addTooltip(Consumer<Text> paramConsumer, @Nullable PlayerEntity paramPlayerEntity, RegistryEntry<EntityAttribute> paramRegistryEntry, EntityAttributeModifier paramEntityAttributeModifier);
/*     */   
/*     */   public static final class Default
/*     */     extends Record implements Display {
/*     */     static final Default INSTANCE = new Default();
/*     */     static final MapCodec<Default> CODEC = MapCodec.unit(INSTANCE);
/*     */     static final PacketCodec<RegistryByteBuf, Default> PACKET_CODEC = PacketCodec.unit(INSTANCE);
/*     */     
/*     */     public AttributeModifiersComponent.Display.Type getType() {
/* 162 */       return AttributeModifiersComponent.Display.Type.DEFAULT;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;
/*     */     }
/*     */     public void addTooltip(Consumer<Text> textConsumer, @Nullable PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) {
/* 169 */       double e, d = modifier.value();
/* 170 */       boolean bl = false;
/* 171 */       if (player != null) {
/* 172 */         if (modifier.idMatches(Item.BASE_ATTACK_DAMAGE_MODIFIER_ID)) {
/* 173 */           d += player.getAttributeBaseValue(EntityAttributes.ATTACK_DAMAGE);
/* 174 */           bl = true;
/* 175 */         } else if (modifier.idMatches(Item.BASE_ATTACK_SPEED_MODIFIER_ID)) {
/* 176 */           d += player.getAttributeBaseValue(EntityAttributes.ATTACK_SPEED);
/* 177 */           bl = true;
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 182 */       if (modifier.operation() == EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE || modifier.operation() == EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL) {
/*     */         
/* 184 */         e = d * 100.0D;
/* 185 */       } else if (attribute.matches(EntityAttributes.KNOCKBACK_RESISTANCE)) {
/* 186 */         e = d * 10.0D;
/*     */       } else {
/* 188 */         e = d;
/*     */       } 
/*     */       
/* 191 */       if (bl) {
/* 192 */         textConsumer.accept(
/*     */             
/* 194 */             ScreenTexts.space().append(
/* 195 */               (Text)Text.translatable("attribute.modifier.equals." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT
/*     */                   
/* 197 */                   .format(e), 
/* 198 */                   Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey())
/*     */ 
/*     */                 
/* 201 */                 })).formatted(Formatting.DARK_GREEN));
/*     */       }
/* 203 */       else if (d > 0.0D) {
/* 204 */         textConsumer.accept(Text.translatable("attribute.modifier.plus." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT
/*     */ 
/*     */                 
/* 207 */                 .format(e), 
/* 208 */                 Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey())
/*     */               
/* 210 */               }).formatted(((EntityAttribute)attribute.value()).getFormatting(true)));
/*     */       }
/* 212 */       else if (d < 0.0D) {
/* 213 */         textConsumer.accept(Text.translatable("attribute.modifier.take." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT
/*     */ 
/*     */                 
/* 216 */                 .format(-e), 
/* 217 */                 Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey())
/*     */               
/* 219 */               }).formatted(((EntityAttribute)attribute.value()).getFormatting(false)));
/*     */       } 
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } }
/*     */   
/*     */   public static final class Hidden extends Record implements Display { static final Hidden INSTANCE = new Hidden();
/*     */     static final MapCodec<Hidden> CODEC = MapCodec.unit(INSTANCE);
/*     */     static final PacketCodec<RegistryByteBuf, Hidden> PACKET_CODEC = PacketCodec.unit(INSTANCE);
/*     */     
/*     */     public AttributeModifiersComponent.Display.Type getType() {
/* 232 */       return AttributeModifiersComponent.Display.Type.HIDDEN;
/*     */     }
/*     */     public void addTooltip(Consumer<Text> textConsumer, @Nullable PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) {}
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } }
/* 244 */   public static final class Override extends Record implements Display { private final Text value; static final MapCodec<Override> CODEC; static final PacketCodec<RegistryByteBuf, Override> PACKET_CODEC = PacketCodec.tuple(TextCodecs.REGISTRY_PACKET_CODEC, Override::value, Override::new); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("value").forGetter(Override::value)).apply((Applicative)instance, Override::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public AttributeModifiersComponent.Display.Type getType() {
/* 253 */       return AttributeModifiersComponent.Display.Type.OVERRIDE;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void addTooltip(Consumer<Text> textConsumer, @Nullable PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) {
/* 260 */       textConsumer.accept(this.value);
/*     */     }
/*     */     public Override(Text text) {
/*     */       this.value = text;
/*     */     }
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Text value() {
/*     */       return this.value;
/*     */     } }
/*     */   
/*     */   public enum Type implements StringIdentifiable { DEFAULT("default", 0, (String)AttributeModifiersComponent.Display.Default.CODEC, AttributeModifiersComponent.Display.Default.PACKET_CODEC),
/*     */     HIDDEN("hidden", 1, (String)AttributeModifiersComponent.Display.Hidden.CODEC, AttributeModifiersComponent.Display.Hidden.PACKET_CODEC),
/*     */     OVERRIDE("override", 2, (String)AttributeModifiersComponent.Display.Override.CODEC, AttributeModifiersComponent.Display.Override.PACKET_CODEC);
/*     */     static final Codec<Type> CODEC = (Codec<Type>)StringIdentifiable.createCodec(Type::values);
/*     */     private static final IntFunction<Type> INDEX_MAPPER = ValueLists.createIndexToValueFunction(Type::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*     */     static final PacketCodec<ByteBuf, Type> PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, Type::getIndex);
/*     */     
/*     */     Type(String id, int index, MapCodec<? extends AttributeModifiersComponent.Display> codec, PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> packetCodec) {
/* 287 */       this.id = id;
/* 288 */       this.index = index;
/* 289 */       this.codec = codec;
/* 290 */       this.packetCodec = packetCodec;
/*     */     }
/*     */     private final String id; private final int index; final MapCodec<? extends AttributeModifiersComponent.Display> codec; private final PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> packetCodec;
/*     */     
/*     */     public String asString() {
/* 295 */       return this.id;
/*     */     }
/*     */     
/*     */     private int getIndex() {
/* 299 */       return this.index;
/*     */     }
/*     */     
/*     */     private PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> getPacketCodec() {
/* 303 */       return this.packetCodec;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\AttributeModifiersComponent$Display.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */