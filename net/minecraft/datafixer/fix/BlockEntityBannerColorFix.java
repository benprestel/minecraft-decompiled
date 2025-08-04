/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Objects;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class BlockEntityBannerColorFix extends ChoiceFix {
/*    */   public BlockEntityBannerColorFix(Schema schema, boolean bl) {
/* 12 */     super(schema, bl, "BlockEntityBannerColorFix", TypeReferences.BLOCK_ENTITY, "minecraft:banner");
/*    */   }
/*    */   
/*    */   public Dynamic<?> fixBannerColor(Dynamic<?> bannerDynamic) {
/* 16 */     bannerDynamic = bannerDynamic.update("Base", baseDynamic -> baseDynamic.createInt(15 - baseDynamic.asInt(0)));
/* 17 */     return 
/*    */       
/* 19 */       bannerDynamic.update("Patterns", patternsDynamic -> {
/*    */           Objects.requireNonNull(patternsDynamic);
/*    */           return (Dynamic)DataFixUtils.orElse(patternsDynamic.asStreamOpt().map(()).map(patternsDynamic::createList).result(), patternsDynamic);
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 31 */     return inputTyped.update(DSL.remainderFinder(), this::fixBannerColor);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockEntityBannerColorFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */