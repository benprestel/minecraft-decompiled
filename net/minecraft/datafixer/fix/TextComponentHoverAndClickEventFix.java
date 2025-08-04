/*     */ package net.minecraft.datafixer.fix;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.datafixers.util.Unit;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.net.URI;
/*     */ import java.net.URISyntaxException;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.datafixer.FixUtil;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TextComponentHoverAndClickEventFix extends DataFix {
/*     */   public TextComponentHoverAndClickEventFix(Schema outputSchema) {
/*  24 */     super(outputSchema, true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/*  29 */     Type<? extends Pair<String, ?>> type = getInputSchema().getType(TypeReferences.TEXT_COMPONENT).findFieldType("hoverEvent");
/*     */ 
/*     */     
/*  32 */     return method_66120(getInputSchema().getTypeRaw(TypeReferences.TEXT_COMPONENT), getOutputSchema().getType(TypeReferences.TEXT_COMPONENT), type);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private <C1, C2, H extends Pair<String, ?>> TypeRewriteRule method_66120(Type<C1> type, Type<C2> type2, Type<H> type3) {
/*  38 */     Type<Pair<String, Either<Either<String, List<C1>>, Pair<Either<List<C1>, Unit>, Pair<Either<C1, Unit>, Pair<Either<H, Unit>, Dynamic<?>>>>>>> type4 = DSL.named(TypeReferences.TEXT_COMPONENT.typeName(), DSL.or(
/*  39 */           DSL.or(DSL.string(), (Type)DSL.list(type)), 
/*  40 */           DSL.and(
/*  41 */             DSL.optional((Type)DSL.field("extra", (Type)DSL.list(type))), 
/*  42 */             DSL.optional((Type)DSL.field("separator", type)), 
/*  43 */             DSL.optional((Type)DSL.field("hoverEvent", type3)), 
/*  44 */             DSL.remainderType())));
/*     */ 
/*     */ 
/*     */     
/*  48 */     if (!type4.equals(getInputSchema().getType(TypeReferences.TEXT_COMPONENT)))
/*     */     {
/*  50 */       throw new IllegalStateException("Text component type did not match, expected " + String.valueOf(type4) + " but got " + String.valueOf(getInputSchema().getType(TypeReferences.TEXT_COMPONENT)));
/*     */     }
/*     */     
/*  53 */     Type<?> type5 = FixUtil.withTypeChanged(type4, type4, type2);
/*  54 */     return fixTypeEverywhere("TextComponentHoverAndClickEventFix", type4, type2, dynamicOps -> ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Dynamic<?> method_66125(Dynamic<?> dynamic) {
/*  67 */     return dynamic.renameAndFixField("hoverEvent", "hover_event", TextComponentHoverAndClickEventFix::method_66128)
/*  68 */       .renameAndFixField("clickEvent", "click_event", TextComponentHoverAndClickEventFix::method_66130);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> method_66126(Dynamic<?> dynamic, Dynamic<?> dynamic2, String... strings) {
/*  72 */     for (String string : strings) {
/*  73 */       dynamic = Dynamic.copyField(dynamic2, string, dynamic, string);
/*     */     }
/*     */     
/*  76 */     return dynamic;
/*     */   } private static Dynamic<?> method_66128(Dynamic<?> dynamic) {
/*     */     Dynamic<?> dynamic2;
/*     */     Optional<String> optional;
/*  80 */     String string = dynamic.get("action").asString("");
/*     */     
/*  82 */     switch (string) { case "show_text":
/*     */       
/*     */       case "show_item":
/*  85 */         dynamic2 = dynamic.get("contents").orElseEmptyMap();
/*  86 */         optional = dynamic2.asString().result();
/*  87 */         return optional.isPresent() ? dynamic.renameField("contents", "id") : method_66126(dynamic.remove("contents"), dynamic2, new String[] { "id", "count", "components" });
/*     */       
/*     */       case "show_entity":
/*  90 */         dynamic2 = dynamic.get("contents").orElseEmptyMap(); }
/*     */ 
/*     */     
/*  93 */     return dynamic;
/*     */   }
/*     */   @Nullable
/*     */   private static <T> Dynamic<T> method_66130(Dynamic<T> dynamic) {
/*     */     Integer integer;
/*     */     int i;
/*  99 */     String string = dynamic.get("action").asString("");
/* 100 */     String string2 = dynamic.get("value").asString("");
/*     */     
/* 102 */     switch (string) { case "open_url": return 
/* 103 */           !method_66127(string2) ? null : dynamic.renameField("value", "url");
/*     */       case "open_file": 
/* 105 */       case "run_command": case "suggest_command": return !method_66129(string2) ? null : dynamic.renameField("value", "command");
/*     */       case "change_page":
/* 107 */         integer = dynamic.get("value").result().map(TextComponentHoverAndClickEventFix::method_66131).orElse(null);
/*     */ 
/*     */ 
/*     */         
/* 111 */         i = Math.max(integer.intValue(), 1);
/* 112 */         return (integer == null) ? null : dynamic.remove("value").set("page", dynamic.createInt(i)); }
/*     */ 
/*     */     
/* 115 */     return dynamic;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static Integer method_66131(Dynamic<?> dynamic) {
/* 121 */     Optional<Number> optional = dynamic.asNumber().result();
/* 122 */     if (optional.isPresent()) {
/* 123 */       return Integer.valueOf(((Number)optional.get()).intValue());
/*     */     }
/*     */     try {
/* 126 */       return Integer.valueOf(Integer.parseInt(dynamic.asString("")));
/* 127 */     } catch (Exception exception) {
/* 128 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean method_66127(String string) {
/*     */     try {
/* 135 */       URI uRI = new URI(string);
/* 136 */       String string2 = uRI.getScheme();
/* 137 */       if (string2 == null) {
/* 138 */         return false;
/*     */       }
/* 140 */       String string3 = string2.toLowerCase(Locale.ROOT);
/* 141 */       return ("http".equals(string3) || "https".equals(string3));
/*     */     }
/* 143 */     catch (URISyntaxException uRISyntaxException) {
/* 144 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean method_66129(String string) {
/* 149 */     for (int i = 0; i < string.length(); i++) {
/* 150 */       char c = string.charAt(i);
/* 151 */       if (c == '§' || c < ' ' || c == '') {
/* 152 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 156 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\TextComponentHoverAndClickEventFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */