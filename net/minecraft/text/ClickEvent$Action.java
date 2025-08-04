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
/*     */   OPEN_URL("open_url", true, (MapCodec)ClickEvent.OpenUrl.CODEC),
/*     */   OPEN_FILE("open_file", false, (MapCodec)ClickEvent.OpenFile.CODEC),
/*     */   RUN_COMMAND("run_command", true, (MapCodec)ClickEvent.RunCommand.CODEC),
/*     */   SUGGEST_COMMAND("suggest_command", true, (MapCodec)ClickEvent.SuggestCommand.CODEC),
/*     */   SHOW_DIALOG("show_dialog", true, (MapCodec)ClickEvent.ShowDialog.CODEC),
/*     */   CHANGE_PAGE("change_page", true, (MapCodec)ClickEvent.ChangePage.CODEC),
/*     */   COPY_TO_CLIPBOARD("copy_to_clipboard", true, (MapCodec)ClickEvent.CopyToClipboard.CODEC),
/*     */   CUSTOM("custom", true, (MapCodec)ClickEvent.Custom.CODEC);
/*     */   public static final Codec<Action> UNVALIDATED_CODEC;
/*     */   public static final Codec<Action> CODEC;
/*     */   private final boolean userDefinable;
/*     */   private final String name;
/*     */   final MapCodec<? extends ClickEvent> codec;
/*     */   
/*     */   Action(String name, boolean userDefinable, MapCodec<? extends ClickEvent> codec) {
/*  41 */     this.name = name;
/*  42 */     this.userDefinable = userDefinable;
/*  43 */     this.codec = codec;
/*     */   }
/*     */   
/*     */   public boolean isUserDefinable() {
/*  47 */     return this.userDefinable;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/*  52 */     return this.name;
/*     */   }
/*     */   
/*     */   public MapCodec<? extends ClickEvent> getCodec() {
/*  56 */     return this.codec;
/*     */   }
/*     */   
/*     */   public static DataResult<Action> validate(Action action) {
/*  60 */     if (!action.isUserDefinable()) return DataResult.error(() -> "Click event type not allowed: " + String.valueOf(action));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 164 */     return DataResult.success(action, Lifecycle.stable());
/*     */   }
/*     */   
/*     */   static {
/*     */     UNVALIDATED_CODEC = (Codec<Action>)StringIdentifiable.createCodec(Action::values);
/*     */     CODEC = UNVALIDATED_CODEC.validate(Action::validate);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\ClickEvent$Action.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */