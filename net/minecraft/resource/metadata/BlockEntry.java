/*    */ package net.minecraft.resource.metadata;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.regex.Pattern;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public class BlockEntry {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.REGULAR_EXPRESSION.optionalFieldOf("namespace").forGetter(()), (App)Codecs.REGULAR_EXPRESSION.optionalFieldOf("path").forGetter(())).apply((Applicative)instance, BlockEntry::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<BlockEntry> CODEC;
/*    */   
/*    */   private final Optional<Pattern> namespace;
/*    */   private final Predicate<String> namespacePredicate;
/*    */   private final Optional<Pattern> path;
/*    */   private final Predicate<String> pathPredicate;
/*    */   private final Predicate<Identifier> identifierPredicate;
/*    */   
/*    */   private BlockEntry(Optional<Pattern> namespace, Optional<Pattern> path) {
/* 26 */     this.namespace = namespace;
/* 27 */     this.namespacePredicate = namespace.<Predicate<String>>map(Pattern::asPredicate).orElse(namespace_ -> true);
/* 28 */     this.path = path;
/* 29 */     this.pathPredicate = path.<Predicate<String>>map(Pattern::asPredicate).orElse(path_ -> true);
/* 30 */     this.identifierPredicate = (id -> (this.namespacePredicate.test(id.getNamespace()) && this.pathPredicate.test(id.getPath())));
/*    */   }
/*    */   
/*    */   public Predicate<String> getNamespacePredicate() {
/* 34 */     return this.namespacePredicate;
/*    */   }
/*    */   
/*    */   public Predicate<String> getPathPredicate() {
/* 38 */     return this.pathPredicate;
/*    */   }
/*    */   
/*    */   public Predicate<Identifier> getIdentifierPredicate() {
/* 42 */     return this.identifierPredicate;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\metadata\BlockEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */