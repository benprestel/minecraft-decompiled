/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.util.Unit;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface StringVisitable
/*     */ {
/*     */   public static final Optional<Unit> TERMINATE_VISIT = Optional.of(Unit.INSTANCE);
/*     */   
/*     */   public static final StringVisitable EMPTY = new StringVisitable()
/*     */     {
/*     */       public <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
/*  23 */         return Optional.empty();
/*     */       }
/*     */ 
/*     */       
/*     */       public <T> Optional<T> visit(StringVisitable.StyledVisitor<T> styledVisitor, Style style) {
/*  28 */         return Optional.empty();
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   <T> Optional<T> visit(Visitor<T> paramVisitor);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   <T> Optional<T> visit(StyledVisitor<T> paramStyledVisitor, Style paramStyle);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static StringVisitable plain(String string) {
/*  60 */     return new StringVisitable(string)
/*     */       {
/*     */         public <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
/*  63 */           return visitor.accept(this.field_25311);
/*     */         }
/*     */ 
/*     */         
/*     */         public <T> Optional<T> visit(StringVisitable.StyledVisitor<T> styledVisitor, Style style) {
/*  68 */           return styledVisitor.accept(style, this.field_25311);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static StringVisitable styled(String string, Style style) {
/*  80 */     return new StringVisitable(string, style)
/*     */       {
/*     */         public <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
/*  83 */           return visitor.accept(this.field_25312);
/*     */         }
/*     */ 
/*     */         
/*     */         public <T> Optional<T> visit(StringVisitable.StyledVisitor<T> styledVisitor, Style style) {
/*  88 */           return styledVisitor.accept(this.field_25313.withParent(style), this.field_25312);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static StringVisitable concat(StringVisitable... visitables) {
/*  99 */     return concat((List<? extends StringVisitable>)ImmutableList.copyOf((Object[])visitables));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static StringVisitable concat(List<? extends StringVisitable> visitables) {
/* 108 */     return new StringVisitable(visitables)
/*     */       {
/*     */         public <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
/* 111 */           for (StringVisitable stringVisitable : this.field_25314) {
/* 112 */             Optional<T> optional = stringVisitable.visit(visitor);
/* 113 */             if (optional.isPresent()) {
/* 114 */               return optional;
/*     */             }
/*     */           } 
/*     */           
/* 118 */           return Optional.empty();
/*     */         }
/*     */ 
/*     */         
/*     */         public <T> Optional<T> visit(StringVisitable.StyledVisitor<T> styledVisitor, Style style) {
/* 123 */           for (StringVisitable stringVisitable : this.field_25314) {
/* 124 */             Optional<T> optional = stringVisitable.visit(styledVisitor, style);
/* 125 */             if (optional.isPresent()) {
/* 126 */               return optional;
/*     */             }
/*     */           } 
/*     */           
/* 130 */           return Optional.empty();
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   default String getString() {
/* 136 */     StringBuilder stringBuilder = new StringBuilder();
/* 137 */     visit(string -> {
/*     */           stringBuilder.append(string);
/*     */           return Optional.empty();
/*     */         });
/* 141 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public static interface Visitor<T> {
/*     */     Optional<T> accept(String param1String);
/*     */   }
/*     */   
/*     */   public static interface StyledVisitor<T> {
/*     */     Optional<T> accept(Style param1Style, String param1String);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\StringVisitable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */