/*     */ package net.minecraft.advancement;
/*     */ 
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ 
/*     */ public final class AdvancementRequirements
/*     */   extends Record {
/*     */   private final List<List<String>> requirements;
/*     */   public static final Codec<AdvancementRequirements> CODEC = Codec.STRING.listOf().listOf().xmap(AdvancementRequirements::new, AdvancementRequirements::requirements);
/*     */   public static final AdvancementRequirements EMPTY = new AdvancementRequirements(List.of());
/*     */   
/*     */   public AdvancementRequirements(PacketByteBuf buf) {
/*  21 */     this(buf.readList(bufx -> bufx.readList(PacketByteBuf::readString)));
/*     */   }
/*     */   
/*     */   public void writeRequirements(PacketByteBuf buf) {
/*  25 */     buf.writeCollection(this.requirements, (bufx, requirements) -> bufx.writeCollection(requirements, PacketByteBuf::writeString));
/*     */   }
/*     */   
/*     */   public static AdvancementRequirements allOf(Collection<String> requirements) {
/*  29 */     return new AdvancementRequirements(requirements.stream().map(List::of).toList());
/*     */   }
/*     */   
/*     */   public static AdvancementRequirements anyOf(Collection<String> requirements) {
/*  33 */     return new AdvancementRequirements(List.of(List.copyOf(requirements)));
/*     */   }
/*     */   
/*     */   public int getLength() {
/*  37 */     return this.requirements.size();
/*     */   }
/*     */   
/*     */   public boolean matches(Predicate<String> predicate) {
/*  41 */     if (this.requirements.isEmpty()) {
/*  42 */       return false;
/*     */     }
/*  44 */     for (List<String> list : this.requirements) {
/*  45 */       if (!anyMatch(list, predicate)) {
/*  46 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  50 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int countMatches(Predicate<String> predicate) {
/*  55 */     int i = 0;
/*     */     
/*  57 */     for (List<String> list : this.requirements) {
/*  58 */       if (anyMatch(list, predicate)) {
/*  59 */         i++;
/*     */       }
/*     */     } 
/*     */     
/*  63 */     return i;
/*     */   }
/*     */   
/*     */   private static boolean anyMatch(List<String> requirements, Predicate<String> predicate) {
/*  67 */     for (String string : requirements) {
/*  68 */       if (predicate.test(string)) {
/*  69 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  73 */     return false;
/*     */   }
/*     */   
/*     */   public DataResult<AdvancementRequirements> validate(Set<String> requirements) {
/*  77 */     ObjectOpenHashSet<String> objectOpenHashSet = new ObjectOpenHashSet();
/*     */     
/*  79 */     for (List<String> list : this.requirements) {
/*  80 */       if (list.isEmpty() && requirements.isEmpty()) {
/*  81 */         return DataResult.error(() -> "Requirement entry cannot be empty");
/*     */       }
/*     */       
/*  84 */       objectOpenHashSet.addAll(list);
/*     */     } 
/*     */     
/*  87 */     if (!requirements.equals(objectOpenHashSet)) {
/*  88 */       Sets.SetView setView1 = Sets.difference(requirements, (Set)objectOpenHashSet);
/*  89 */       Sets.SetView setView2 = Sets.difference((Set)objectOpenHashSet, requirements);
/*  90 */       return DataResult.error(() -> "Advancement completion requirements did not exactly match specified criteria. Missing: " + String.valueOf(set) + ". Unknown: " + String.valueOf(set2));
/*     */     } 
/*  92 */     return DataResult.success(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  97 */     return this.requirements.isEmpty();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 101 */     return this.requirements.toString();
/*     */   }
/*     */   public AdvancementRequirements(List<List<String>> list) { this.requirements = list; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/AdvancementRequirements;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/advancement/AdvancementRequirements; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/AdvancementRequirements;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/advancement/AdvancementRequirements;
/* 105 */     //   0	8	1	object	Ljava/lang/Object; } public Set<String> getNames() { ObjectOpenHashSet<String> objectOpenHashSet = new ObjectOpenHashSet();
/*     */     
/* 107 */     for (List<String> list : this.requirements) {
/* 108 */       objectOpenHashSet.addAll(list);
/*     */     }
/*     */     
/* 111 */     return (Set<String>)objectOpenHashSet; } public List<List<String>> requirements() { return this.requirements; } public static interface CriterionMerger { public static final CriterionMerger AND = AdvancementRequirements::allOf, OR = AdvancementRequirements::anyOf;
/*     */     
/*     */     AdvancementRequirements create(Collection<String> param1Collection); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementRequirements.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */