/*    */ package net.minecraft.dialog.input;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public final class SingleOptionInputControl extends Record implements InputControl {
/*    */   private final int width;
/*    */   private final List<Entry> entries;
/*    */   private final Text label;
/*    */   private final boolean labelVisible;
/*    */   public static final MapCodec<SingleOptionInputControl> CODEC;
/*    */   
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Dialog.WIDTH_CODEC.optionalFieldOf("width", Integer.valueOf(200)).forGetter(SingleOptionInputControl::width), (App)Codecs.nonEmptyList(Entry.CODEC.listOf()).fieldOf("options").forGetter(SingleOptionInputControl::entries), (App)TextCodecs.CODEC.fieldOf("label").forGetter(SingleOptionInputControl::label), (App)Codec.BOOL.optionalFieldOf("label_visible", Boolean.valueOf(true)).forGetter(SingleOptionInputControl::labelVisible)).apply((Applicative)instance, SingleOptionInputControl::new)).validate(inputControl -> {
/*    */           long l = inputControl.entries.stream().filter(Entry::initial).count();
/*    */           return (l > 1L) ? DataResult.error(()) : DataResult.success(inputControl);
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<SingleOptionInputControl> getCodec() {
/* 31 */     return CODEC;
/*    */   }
/*    */   public SingleOptionInputControl(int i, List<Entry> list, Text text, boolean bl) { this.width = i; this.entries = list; this.label = text; this.labelVisible = bl; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/input/SingleOptionInputControl;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/input/SingleOptionInputControl; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/input/SingleOptionInputControl;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/input/SingleOptionInputControl; } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/input/SingleOptionInputControl;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/input/SingleOptionInputControl;
/* 35 */     //   0	8	1	object	Ljava/lang/Object; } public Optional<Entry> getInitialEntry() { return this.entries.stream().filter(Entry::initial).findFirst(); }
/*    */   public int width() { return this.width; }
/*    */   public List<Entry> entries() { return this.entries; } public Text label() { return this.label; } public boolean labelVisible() { return this.labelVisible; } public static final class Entry extends Record
/*    */   {
/*    */     private final String id; private final Optional<Text> display; private final boolean initial; public static final Codec<Entry> BASE_CODEC; public static final Codec<Entry> CODEC; static {
/* 40 */       BASE_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("id").forGetter(Entry::id), (App)TextCodecs.CODEC.optionalFieldOf("display").forGetter(Entry::display), (App)Codec.BOOL.optionalFieldOf("initial", Boolean.valueOf(false)).forGetter(Entry::initial)).apply((Applicative)instance, Entry::new)); CODEC = Codec.withAlternative(BASE_CODEC, (Codec)Codec.STRING, id -> new Entry(id, Optional.empty(), false)); } public boolean initial() { return this.initial; } public Optional<Text> display() {
/*    */       return this.display;
/*    */     } public String id() {
/*    */       return this.id;
/*    */     } public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     } public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;
/*    */     } public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;
/*    */     }
/*    */     public Text getDisplay() {
/* 52 */       return this.display.orElseGet(() -> Text.literal(this.id));
/*    */     }
/*    */     
/*    */     public Entry(String string, Optional<Text> optional, boolean bl) {
/*    */       this.id = string;
/*    */       this.display = optional;
/*    */       this.initial = bl;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\input\SingleOptionInputControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */