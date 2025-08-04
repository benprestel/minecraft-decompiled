/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class PlayerHeadBlockProfileFix extends ChoiceFix {
/*    */   public PlayerHeadBlockProfileFix(Schema outputSchema) {
/* 12 */     super(outputSchema, false, "PlayerHeadBlockProfileFix", TypeReferences.BLOCK_ENTITY, "minecraft:skull");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 17 */     return inputTyped.update(DSL.remainderFinder(), this::fixProfile);
/*    */   }
/*    */   
/*    */   private <T> Dynamic<T> fixProfile(Dynamic<T> dynamic) {
/* 21 */     Optional<Dynamic<T>> optional = dynamic.get("SkullOwner").result();
/* 22 */     Optional<Dynamic<T>> optional2 = dynamic.get("ExtraType").result();
/* 23 */     Optional<Dynamic<T>> optional3 = optional.or(() -> optional);
/* 24 */     if (optional3.isEmpty()) {
/* 25 */       return dynamic;
/*    */     }
/* 27 */     dynamic = dynamic.remove("SkullOwner").remove("ExtraType");
/* 28 */     return dynamic.set("profile", ItemStackComponentizationFix.createProfileDynamic(optional3.get()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\PlayerHeadBlockProfileFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */