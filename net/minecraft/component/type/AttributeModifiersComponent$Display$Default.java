/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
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
/*     */ public final class Default
/*     */   extends Record
/*     */   implements AttributeModifiersComponent.Display
/*     */ {
/*     */   static final Default INSTANCE = new Default();
/*     */   static final MapCodec<Default> CODEC = MapCodec.unit(INSTANCE);
/*     */   static final PacketCodec<RegistryByteBuf, Default> PACKET_CODEC = PacketCodec.unit(INSTANCE);
/*     */   
/*     */   public AttributeModifiersComponent.Display.Type getType() {
/* 162 */     return AttributeModifiersComponent.Display.Type.DEFAULT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addTooltip(Consumer<Text> textConsumer, @Nullable PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) {
/* 169 */     double e, d = modifier.value();
/* 170 */     boolean bl = false;
/* 171 */     if (player != null) {
/* 172 */       if (modifier.idMatches(Item.BASE_ATTACK_DAMAGE_MODIFIER_ID)) {
/* 173 */         d += player.getAttributeBaseValue(EntityAttributes.ATTACK_DAMAGE);
/* 174 */         bl = true;
/* 175 */       } else if (modifier.idMatches(Item.BASE_ATTACK_SPEED_MODIFIER_ID)) {
/* 176 */         d += player.getAttributeBaseValue(EntityAttributes.ATTACK_SPEED);
/* 177 */         bl = true;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 182 */     if (modifier.operation() == EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE || modifier.operation() == EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL) {
/*     */       
/* 184 */       e = d * 100.0D;
/* 185 */     } else if (attribute.matches(EntityAttributes.KNOCKBACK_RESISTANCE)) {
/* 186 */       e = d * 10.0D;
/*     */     } else {
/* 188 */       e = d;
/*     */     } 
/*     */     
/* 191 */     if (bl) {
/* 192 */       textConsumer.accept(
/*     */           
/* 194 */           ScreenTexts.space().append(
/* 195 */             (Text)Text.translatable("attribute.modifier.equals." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT
/*     */                 
/* 197 */                 .format(e), 
/* 198 */                 Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey())
/*     */ 
/*     */               
/* 201 */               })).formatted(Formatting.DARK_GREEN));
/*     */     }
/* 203 */     else if (d > 0.0D) {
/* 204 */       textConsumer.accept(Text.translatable("attribute.modifier.plus." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT
/*     */ 
/*     */               
/* 207 */               .format(e), 
/* 208 */               Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey())
/*     */             
/* 210 */             }).formatted(((EntityAttribute)attribute.value()).getFormatting(true)));
/*     */     }
/* 212 */     else if (d < 0.0D) {
/* 213 */       textConsumer.accept(Text.translatable("attribute.modifier.take." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT
/*     */ 
/*     */               
/* 216 */               .format(-e), 
/* 217 */               Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey())
/*     */             
/* 219 */             }).formatted(((EntityAttribute)attribute.value()).getFormatting(false)));
/*     */     } 
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\AttributeModifiersComponent$Display$Default.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */