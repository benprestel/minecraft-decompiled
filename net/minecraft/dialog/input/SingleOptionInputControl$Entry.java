/*    */ package net.minecraft.dialog.input;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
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
/*    */ public final class Entry
/*    */   extends Record
/*    */ {
/*    */   private final String id;
/*    */   private final Optional<Text> display;
/*    */   private final boolean initial;
/*    */   public static final Codec<Entry> BASE_CODEC;
/*    */   public static final Codec<Entry> CODEC;
/*    */   
/*    */   static {
/* 40 */     BASE_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("id").forGetter(Entry::id), (App)TextCodecs.CODEC.optionalFieldOf("display").forGetter(Entry::display), (App)Codec.BOOL.optionalFieldOf("initial", Boolean.valueOf(false)).forGetter(Entry::initial)).apply((Applicative)instance, Entry::new)); CODEC = Codec.withAlternative(BASE_CODEC, (Codec)Codec.STRING, id -> new Entry(id, Optional.empty(), false));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean initial() {
/*    */     return this.initial;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Text getDisplay() {
/* 52 */     return this.display.orElseGet(() -> Text.literal(this.id));
/*    */   }
/*    */   
/*    */   public Optional<Text> display() {
/*    */     return this.display;
/*    */   }
/*    */   
/*    */   public String id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/input/SingleOptionInputControl$Entry;
/*    */   }
/*    */   
/*    */   public Entry(String string, Optional<Text> optional, boolean bl) {
/*    */     this.id = string;
/*    */     this.display = optional;
/*    */     this.initial = bl;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\input\SingleOptionInputControl$Entry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */