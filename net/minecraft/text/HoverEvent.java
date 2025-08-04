/*     */ package net.minecraft.text;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.item.ItemStack;
/*     */ 
/*     */ public interface HoverEvent {
/*     */   public static final Codec<HoverEvent> CODEC;
/*     */   
/*     */   Action getAction();
/*     */   
/*     */   static {
/*  20 */     CODEC = Action.CODEC.dispatch("action", HoverEvent::getAction, action -> action.codec);
/*     */   }
/*     */   
/*     */   public enum Action
/*     */     implements StringIdentifiable
/*     */   {
/*     */     SHOW_TEXT("show_text", true, (String)HoverEvent.ShowText.CODEC),
/*     */     SHOW_ITEM("show_item", true, (String)HoverEvent.ShowItem.CODEC),
/*     */     SHOW_ENTITY("show_entity", true, (String)HoverEvent.ShowEntity.CODEC);
/*     */     public static final Codec<Action> UNVALIDATED_CODEC = StringIdentifiable.createBasicCodec(Action::values);
/*     */     public static final Codec<Action> CODEC = UNVALIDATED_CODEC.validate(Action::validate);
/*     */     private final String name;
/*     */     private final boolean parsable;
/*     */     final MapCodec<? extends HoverEvent> codec;
/*     */     
/*     */     Action(String name, boolean parsable, MapCodec<? extends HoverEvent> codec) {
/*  36 */       this.name = name;
/*  37 */       this.parsable = parsable;
/*  38 */       this.codec = codec;
/*     */     }
/*     */     
/*     */     public boolean isParsable() {
/*  42 */       return this.parsable;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/*  47 */       return this.name;
/*     */     }
/*     */     
/*     */     public String toString() {
/*  51 */       return "<action " + this.name + ">";
/*     */     }
/*     */     static {
/*     */     
/*  55 */     } private static DataResult<Action> validate(Action action) { if (!action.isParsable()) return DataResult.error(() -> "Action not allowed: " + String.valueOf(action));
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
/* 153 */       return DataResult.success(action, Lifecycle.stable()); } } public static class EntityContent { public static final MapCodec<EntityContent> CODEC; public final EntityType<?> entityType; public final UUID uuid; public final Optional<Text> name; @Nullable private List<Text> tooltip; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.ENTITY_TYPE.getCodec().fieldOf("id").forGetter(()), (App)Uuids.STRICT_CODEC.fieldOf("uuid").forGetter(()), (App)TextCodecs.CODEC.optionalFieldOf("name").forGetter(())).apply((Applicative)instance, EntityContent::new)); } public EntityContent(EntityType<?> entityType, UUID uuid, @Nullable Text name) { this(entityType, uuid, Optional.ofNullable(name)); } public EntityContent(EntityType<?> entityType, UUID uuid, Optional<Text> name) { this.entityType = entityType; this.uuid = uuid; this.name = name; } public List<Text> asTooltip() { if (this.tooltip == null) { this.tooltip = new ArrayList<>(); Objects.requireNonNull(this.tooltip); this.name.ifPresent(this.tooltip::add); this.tooltip.add(Text.translatable("gui.entity_tooltip.type", new Object[] { this.entityType.getName() })); this.tooltip.add(Text.literal(this.uuid.toString())); }  return this.tooltip; } public boolean equals(Object o) { if (this == o) return true;  if (o == null || getClass() != o.getClass()) return false;  EntityContent entityContent = (EntityContent)o; return (this.entityType.equals(entityContent.entityType) && this.uuid.equals(entityContent.uuid) && this.name.equals(entityContent.name)); } public int hashCode() { i = this.entityType.hashCode(); i = 31 * i + this.uuid.hashCode(); return 31 * i + this.name.hashCode(); } } public static final class ShowEntity extends Record implements HoverEvent { private final HoverEvent.EntityContent entity; public static final MapCodec<ShowEntity> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)HoverEvent.EntityContent.CODEC.forGetter(ShowEntity::entity)).apply((Applicative)instance, ShowEntity::new)); } public HoverEvent.EntityContent entity() { return this.entity; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/HoverEvent$ShowEntity;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/text/HoverEvent$ShowEntity;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/HoverEvent$ShowEntity;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/HoverEvent$ShowEntity; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/HoverEvent$ShowEntity;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/HoverEvent$ShowEntity; } public HoverEvent.Action getAction() { return HoverEvent.Action.SHOW_ENTITY; } public ShowEntity(HoverEvent.EntityContent entityContent) { this.entity = entityContent; } } public static final class ShowItem extends Record implements HoverEvent { private final ItemStack item; public static final MapCodec<ShowItem> CODEC = ItemStack.MAP_CODEC.xmap(ShowItem::new, ShowItem::item); public ShowItem(ItemStack stack) { stack = stack.copy(); this.item = stack; } public HoverEvent.Action getAction() { return HoverEvent.Action.SHOW_ITEM; } public boolean equals(Object o) { if (o instanceof ShowItem) { ShowItem showItem = (ShowItem)o; if (ItemStack.areEqual(this.item, showItem.item)); }  return false; } public int hashCode() { return ItemStack.hashCode(this.item); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/HoverEvent$ShowItem;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 153 */       //   0	7	0	this	Lnet/minecraft/text/HoverEvent$ShowItem; } public ItemStack item() { return this.item; } } public static final class ShowText extends Record implements HoverEvent { public HoverEvent.Action getAction() { return HoverEvent.Action.SHOW_TEXT; }
/*     */ 
/*     */     
/*     */     private final Text value;
/*     */     public static final MapCodec<ShowText> CODEC;
/*     */     
/*     */     static {
/*     */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("value").forGetter(ShowText::value)).apply((Applicative)instance, ShowText::new));
/*     */     }
/*     */     
/*     */     public Text value() {
/*     */       return this.value;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/HoverEvent$ShowText;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/text/HoverEvent$ShowText;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/HoverEvent$ShowText;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/HoverEvent$ShowText;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/HoverEvent$ShowText;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/HoverEvent$ShowText;
/*     */     }
/*     */     
/*     */     public ShowText(Text text) {
/*     */       this.value = text;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\HoverEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */