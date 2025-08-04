/*     */ package net.minecraft.text;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.dialog.type.Dialog;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ 
/*     */ public interface ClickEvent {
/*     */   public static final Codec<ClickEvent> CODEC;
/*     */   
/*     */   Action getAction();
/*     */   
/*     */   static {
/*  20 */     CODEC = Action.CODEC.dispatch("action", ClickEvent::getAction, action -> action.codec);
/*     */   }
/*     */   
/*     */   public enum Action
/*     */     implements StringIdentifiable
/*     */   {
/*     */     OPEN_URL("open_url", true, (String)ClickEvent.OpenUrl.CODEC),
/*     */     OPEN_FILE("open_file", false, (String)ClickEvent.OpenFile.CODEC),
/*     */     RUN_COMMAND("run_command", true, (String)ClickEvent.RunCommand.CODEC),
/*     */     SUGGEST_COMMAND("suggest_command", true, (String)ClickEvent.SuggestCommand.CODEC),
/*     */     SHOW_DIALOG("show_dialog", true, (String)ClickEvent.ShowDialog.CODEC),
/*     */     CHANGE_PAGE("change_page", true, (String)ClickEvent.ChangePage.CODEC),
/*     */     COPY_TO_CLIPBOARD("copy_to_clipboard", true, (String)ClickEvent.CopyToClipboard.CODEC),
/*     */     CUSTOM("custom", true, (String)ClickEvent.Custom.CODEC);
/*     */     public static final Codec<Action> UNVALIDATED_CODEC = (Codec<Action>)StringIdentifiable.createCodec(Action::values);
/*     */     public static final Codec<Action> CODEC = UNVALIDATED_CODEC.validate(Action::validate);
/*     */     private final boolean userDefinable;
/*     */     private final String name;
/*     */     final MapCodec<? extends ClickEvent> codec;
/*     */     
/*     */     Action(String name, boolean userDefinable, MapCodec<? extends ClickEvent> codec) {
/*  41 */       this.name = name;
/*  42 */       this.userDefinable = userDefinable;
/*  43 */       this.codec = codec;
/*     */     }
/*     */     
/*     */     public boolean isUserDefinable() {
/*  47 */       return this.userDefinable;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/*  52 */       return this.name;
/*     */     }
/*     */     
/*     */     public MapCodec<? extends ClickEvent> getCodec() {
/*  56 */       return this.codec;
/*     */     }
/*     */     static {
/*     */     
/*  60 */     } public static DataResult<Action> validate(Action action) { if (!action.isUserDefinable()) return DataResult.error(() -> "Click event type not allowed: " + String.valueOf(action));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 164 */       return DataResult.success(action, Lifecycle.stable()); } } public static final class ChangePage extends Record implements ClickEvent { private final int page; public static final MapCodec<ChangePage> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.POSITIVE_INT.fieldOf("page").forGetter(ChangePage::page)).apply((Applicative)instance, ChangePage::new)); } public int page() { return this.page; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/ClickEvent$ChangePage;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/text/ClickEvent$ChangePage;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/ClickEvent$ChangePage;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$ChangePage; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/ClickEvent$ChangePage;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$ChangePage; } public ClickEvent.Action getAction() { return ClickEvent.Action.CHANGE_PAGE; } public ChangePage(int i) { this.page = i; } } public static final class CopyToClipboard extends Record implements ClickEvent { private final String value; public static final MapCodec<CopyToClipboard> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.fieldOf("value").forGetter(CopyToClipboard::value)).apply((Applicative)instance, CopyToClipboard::new)); } public String value() { return this.value; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/ClickEvent$CopyToClipboard;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/text/ClickEvent$CopyToClipboard;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/ClickEvent$CopyToClipboard;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$CopyToClipboard; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/ClickEvent$CopyToClipboard;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$CopyToClipboard; } public ClickEvent.Action getAction() { return ClickEvent.Action.COPY_TO_CLIPBOARD; } public CopyToClipboard(String string) { this.value = string; } } public static final class Custom extends Record implements ClickEvent { private final Identifier id; private final Optional<NbtElement> payload; public static final MapCodec<Custom> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.fieldOf("id").forGetter(Custom::id), (App)Codecs.NBT_ELEMENT.optionalFieldOf("payload").forGetter(Custom::payload)).apply((Applicative)instance, Custom::new)); } public Optional<NbtElement> payload() { return this.payload; } public Identifier id() { return this.id; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/ClickEvent$Custom;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/text/ClickEvent$Custom;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/ClickEvent$Custom;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$Custom; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/ClickEvent$Custom;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$Custom; } public ClickEvent.Action getAction() { return ClickEvent.Action.CUSTOM; } public Custom(Identifier identifier, Optional<NbtElement> optional) { this.id = identifier; this.payload = optional; } } public static final class OpenFile extends Record implements ClickEvent { private final String path; public static final MapCodec<OpenFile> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.fieldOf("path").forGetter(OpenFile::path)).apply((Applicative)instance, OpenFile::new)); } public OpenFile(File file) { this(file.toString()); } public OpenFile(Path path) { this(path.toFile()); } public File file() { return new File(this.path); } public ClickEvent.Action getAction() { return ClickEvent.Action.OPEN_FILE; } public OpenFile(String string) { this.path = string; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/ClickEvent$OpenFile;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$OpenFile; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/ClickEvent$OpenFile;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$OpenFile; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/ClickEvent$OpenFile;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/text/ClickEvent$OpenFile;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public String path() { return this.path; } } public static final class OpenUrl extends Record implements ClickEvent { private final URI uri; public static final MapCodec<OpenUrl> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.URI.fieldOf("url").forGetter(OpenUrl::uri)).apply((Applicative)instance, OpenUrl::new)); } public URI uri() { return this.uri; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/ClickEvent$OpenUrl;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/text/ClickEvent$OpenUrl;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/ClickEvent$OpenUrl;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$OpenUrl; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/ClickEvent$OpenUrl;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$OpenUrl; } public ClickEvent.Action getAction() { return ClickEvent.Action.OPEN_URL; } public OpenUrl(URI uRI) { this.uri = uRI; } } public static final class RunCommand extends Record implements ClickEvent { private final String command; public static final MapCodec<RunCommand> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.CHAT_TEXT.fieldOf("command").forGetter(RunCommand::command)).apply((Applicative)instance, RunCommand::new)); } public String command() { return this.command; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/ClickEvent$RunCommand;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/text/ClickEvent$RunCommand;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/ClickEvent$RunCommand;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$RunCommand; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/ClickEvent$RunCommand;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$RunCommand; } public ClickEvent.Action getAction() { return ClickEvent.Action.RUN_COMMAND; } public RunCommand(String string) { this.command = string; } } public static final class ShowDialog extends Record implements ClickEvent { private final RegistryEntry<Dialog> dialog; public static final MapCodec<ShowDialog> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Dialog.ENTRY_CODEC.fieldOf("dialog").forGetter(ShowDialog::dialog)).apply((Applicative)instance, ShowDialog::new)); } public RegistryEntry<Dialog> dialog() { return this.dialog; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/ClickEvent$ShowDialog;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/text/ClickEvent$ShowDialog;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/ClickEvent$ShowDialog;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$ShowDialog; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/ClickEvent$ShowDialog;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 164 */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$ShowDialog; } public ClickEvent.Action getAction() { return ClickEvent.Action.SHOW_DIALOG; } public ShowDialog(RegistryEntry<Dialog> registryEntry) { this.dialog = registryEntry; } } public static final class SuggestCommand extends Record implements ClickEvent { public ClickEvent.Action getAction() { return ClickEvent.Action.SUGGEST_COMMAND; }
/*     */ 
/*     */     
/*     */     private final String command;
/*     */     public static final MapCodec<SuggestCommand> CODEC;
/*     */     
/*     */     static {
/*     */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.CHAT_TEXT.fieldOf("command").forGetter(SuggestCommand::command)).apply((Applicative)instance, SuggestCommand::new));
/*     */     }
/*     */     
/*     */     public String command() {
/*     */       return this.command;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/ClickEvent$SuggestCommand;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/text/ClickEvent$SuggestCommand;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/ClickEvent$SuggestCommand;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$SuggestCommand;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/ClickEvent$SuggestCommand;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/text/ClickEvent$SuggestCommand;
/*     */     }
/*     */     
/*     */     public SuggestCommand(String string) {
/*     */       this.command = string;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\ClickEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */