/*    */ package net.minecraft.predicate.item;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.type.WrittenBookContentComponent;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.predicate.collection.CollectionPredicate;
/*    */ import net.minecraft.predicate.component.ComponentSubPredicate;
/*    */ import net.minecraft.text.RawFilteredPair;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public final class WrittenBookContentPredicate extends Record implements ComponentSubPredicate<WrittenBookContentComponent> {
/*    */   private final Optional<CollectionPredicate<RawFilteredPair<Text>, RawTextPredicate>> pages;
/*    */   private final Optional<String> author;
/*    */   private final Optional<String> title;
/*    */   private final NumberRange.IntRange generation;
/*    */   private final Optional<Boolean> resolved;
/*    */   public static final Codec<WrittenBookContentPredicate> CODEC;
/*    */   
/*    */   static {
/* 25 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)CollectionPredicate.createCodec(RawTextPredicate.CODEC).optionalFieldOf("pages").forGetter(WrittenBookContentPredicate::pages), (App)Codec.STRING.optionalFieldOf("author").forGetter(WrittenBookContentPredicate::author), (App)Codec.STRING.optionalFieldOf("title").forGetter(WrittenBookContentPredicate::title), (App)NumberRange.IntRange.CODEC.optionalFieldOf("generation", NumberRange.IntRange.ANY).forGetter(WrittenBookContentPredicate::generation), (App)Codec.BOOL.optionalFieldOf("resolved").forGetter(WrittenBookContentPredicate::resolved)).apply((Applicative)instance, WrittenBookContentPredicate::new));
/*    */   } public WrittenBookContentPredicate(Optional<CollectionPredicate<RawFilteredPair<Text>, RawTextPredicate>> optional, Optional<String> optional2, Optional<String> optional3, NumberRange.IntRange intRange, Optional<Boolean> optional4) {
/*    */     this.pages = optional;
/*    */     this.author = optional2;
/*    */     this.title = optional3;
/*    */     this.generation = intRange;
/*    */     this.resolved = optional4;
/*    */   } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/WrittenBookContentPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/WrittenBookContentPredicate;
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/WrittenBookContentPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/WrittenBookContentPredicate;
/*    */   }
/* 37 */   public ComponentType<WrittenBookContentComponent> getComponentType() { return DataComponentTypes.WRITTEN_BOOK_CONTENT; }
/*    */   public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/WrittenBookContentPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/WrittenBookContentPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object; }
/*    */   public Optional<CollectionPredicate<RawFilteredPair<Text>, RawTextPredicate>> pages() { return this.pages; }
/*    */   public Optional<String> author() { return this.author; }
/* 41 */   public Optional<String> title() { return this.title; } public boolean test(WrittenBookContentComponent writtenBookContentComponent) { if (this.author.isPresent() && !((String)this.author.get()).equals(writtenBookContentComponent.author()))
/* 42 */       return false; 
/* 43 */     if (this.title.isPresent() && !((String)this.title.get()).equals(writtenBookContentComponent.title().raw()))
/* 44 */       return false; 
/* 45 */     if (!this.generation.test(writtenBookContentComponent.generation())) {
/* 46 */       return false;
/*    */     }
/* 48 */     if (this.resolved.isPresent() && ((Boolean)this.resolved.get()).booleanValue() != writtenBookContentComponent.resolved()) {
/* 49 */       return false;
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 59 */     return !(this.pages.isPresent() && !((CollectionPredicate)this.pages.get()).test(writtenBookContentComponent.pages())); } public NumberRange.IntRange generation() { return this.generation; } public Optional<Boolean> resolved() { return this.resolved; } public static final class RawTextPredicate extends Record implements Predicate<RawFilteredPair<Text>> { public boolean test(RawFilteredPair<Text> rawFilteredPair) { return ((Text)rawFilteredPair.raw()).equals(this.contents); }
/*    */ 
/*    */     
/*    */     private final Text contents;
/*    */     public static final Codec<RawTextPredicate> CODEC = TextCodecs.CODEC.xmap(RawTextPredicate::new, RawTextPredicate::contents);
/*    */     
/*    */     public RawTextPredicate(Text text) {
/*    */       this.contents = text;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/WrittenBookContentPredicate$RawTextPredicate;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/item/WrittenBookContentPredicate$RawTextPredicate;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/WrittenBookContentPredicate$RawTextPredicate;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/item/WrittenBookContentPredicate$RawTextPredicate;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/WrittenBookContentPredicate$RawTextPredicate;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/item/WrittenBookContentPredicate$RawTextPredicate;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Text contents() {
/*    */       return this.contents;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\WrittenBookContentPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */