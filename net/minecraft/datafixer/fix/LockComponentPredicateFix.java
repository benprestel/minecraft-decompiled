/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.escape.Escaper;
/*    */ import com.google.common.escape.Escapers;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class LockComponentPredicateFix extends ComponentFix {
/*    */   public static final Escaper ESCAPER = Escapers.builder().addEscape('"', "\\\"").addEscape('\\', "\\\\").build();
/*    */   
/*    */   public LockComponentPredicateFix(Schema outputSchema) {
/* 14 */     super(outputSchema, "LockComponentPredicateFix", "minecraft:lock");
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected <T> Dynamic<T> fixComponent(Dynamic<T> dynamic) {
/* 20 */     return fixLock(dynamic);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public static <T> Dynamic<T> fixLock(Dynamic<T> dynamic) {
/* 25 */     Optional<String> optional = dynamic.asString().result();
/* 26 */     if (optional.isEmpty())
/* 27 */       return null; 
/* 28 */     if (((String)optional.get()).isEmpty()) {
/* 29 */       return null;
/*    */     }
/* 31 */     Dynamic<T> dynamic2 = dynamic.createString("\"" + ESCAPER.escape(optional.get()) + "\"");
/* 32 */     Dynamic<T> dynamic3 = dynamic.emptyMap().set("minecraft:custom_name", dynamic2);
/* 33 */     return dynamic.emptyMap().set("components", dynamic3);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\LockComponentPredicateFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */