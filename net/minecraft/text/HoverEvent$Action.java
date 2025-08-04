/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum Action
/*     */   implements StringIdentifiable
/*     */ {
/*     */   SHOW_TEXT("show_text", true, (MapCodec)HoverEvent.ShowText.CODEC),
/*     */   SHOW_ITEM("show_item", true, (MapCodec)HoverEvent.ShowItem.CODEC),
/*     */   SHOW_ENTITY("show_entity", true, (MapCodec)HoverEvent.ShowEntity.CODEC);
/*     */   public static final Codec<Action> UNVALIDATED_CODEC;
/*     */   public static final Codec<Action> CODEC;
/*     */   private final String name;
/*     */   private final boolean parsable;
/*     */   final MapCodec<? extends HoverEvent> codec;
/*     */   
/*     */   Action(String name, boolean parsable, MapCodec<? extends HoverEvent> codec) {
/*  36 */     this.name = name;
/*  37 */     this.parsable = parsable;
/*  38 */     this.codec = codec;
/*     */   }
/*     */   
/*     */   public boolean isParsable() {
/*  42 */     return this.parsable;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/*  47 */     return this.name;
/*     */   }
/*     */   
/*     */   public String toString() {
/*  51 */     return "<action " + this.name + ">";
/*     */   }
/*     */   
/*     */   private static DataResult<Action> validate(Action action) {
/*  55 */     if (!action.isParsable()) return DataResult.error(() -> "Action not allowed: " + String.valueOf(action));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 153 */     return DataResult.success(action, Lifecycle.stable());
/*     */   }
/*     */   
/*     */   static {
/*     */     UNVALIDATED_CODEC = StringIdentifiable.createBasicCodec(Action::values);
/*     */     CODEC = UNVALIDATED_CODEC.validate(Action::validate);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\HoverEvent$Action.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */