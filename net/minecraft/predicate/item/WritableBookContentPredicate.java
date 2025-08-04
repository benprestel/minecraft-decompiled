/*    */ package net.minecraft.predicate.item;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.type.WritableBookContentComponent;
/*    */ import net.minecraft.predicate.collection.CollectionPredicate;
/*    */ import net.minecraft.text.RawFilteredPair;
/*    */ 
/*    */ public final class WritableBookContentPredicate extends Record implements ComponentSubPredicate<WritableBookContentComponent> {
/*    */   private final Optional<CollectionPredicate<RawFilteredPair<String>, RawStringPredicate>> pages;
/*    */   public static final Codec<WritableBookContentPredicate> CODEC;
/*    */   
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)CollectionPredicate.createCodec(RawStringPredicate.CODEC).optionalFieldOf("pages").forGetter(WritableBookContentPredicate::pages)).apply((Applicative)instance, WritableBookContentPredicate::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ComponentType<WritableBookContentComponent> getComponentType() {
/* 27 */     return DataComponentTypes.WRITABLE_BOOK_CONTENT;
/*    */   }
/*    */   public WritableBookContentPredicate(Optional<CollectionPredicate<RawFilteredPair<String>, RawStringPredicate>> optional) {
/*    */     this.pages = optional;
/*    */   } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/WritableBookContentPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/WritableBookContentPredicate;
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/WritableBookContentPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/WritableBookContentPredicate;
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/WritableBookContentPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/WritableBookContentPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/* 39 */   public boolean test(WritableBookContentComponent writableBookContentComponent) { return !(this.pages.isPresent() && !((CollectionPredicate)this.pages.get()).test(writableBookContentComponent.pages())); } public Optional<CollectionPredicate<RawFilteredPair<String>, RawStringPredicate>> pages() { return this.pages; } public static final class RawStringPredicate extends Record implements Predicate<RawFilteredPair<String>> { public boolean test(RawFilteredPair<String> rawFilteredPair) { return ((String)rawFilteredPair.raw()).equals(this.contents); }
/*    */ 
/*    */     
/*    */     private final String contents;
/*    */     public static final Codec<RawStringPredicate> CODEC = Codec.STRING.xmap(RawStringPredicate::new, RawStringPredicate::contents);
/*    */     
/*    */     public RawStringPredicate(String string) {
/*    */       this.contents = string;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/WritableBookContentPredicate$RawStringPredicate;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/item/WritableBookContentPredicate$RawStringPredicate;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/WritableBookContentPredicate$RawStringPredicate;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/item/WritableBookContentPredicate$RawStringPredicate;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/WritableBookContentPredicate$RawStringPredicate;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/item/WritableBookContentPredicate$RawStringPredicate;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public String contents() {
/*    */       return this.contents;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\WritableBookContentPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */