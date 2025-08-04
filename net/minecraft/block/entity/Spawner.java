/*    */ package net.minecraft.block.entity;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.component.type.NbtComponent;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.screen.ScreenTexts;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface Spawner {
/*    */   static void appendSpawnDataToTooltip(NbtComponent nbtComponent, Consumer<Text> textConsumer, String spawnDataKey) {
/* 16 */     Text text = getSpawnedEntityText(nbtComponent, spawnDataKey);
/* 17 */     if (text != null) {
/* 18 */       textConsumer.accept(text);
/*    */     } else {
/* 20 */       textConsumer.accept(ScreenTexts.EMPTY);
/* 21 */       textConsumer.accept(Text.translatable("block.minecraft.spawner.desc1").formatted(Formatting.GRAY));
/* 22 */       textConsumer.accept(ScreenTexts.space().append((Text)Text.translatable("block.minecraft.spawner.desc2").formatted(Formatting.BLUE)));
/*    */     } 
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   static Text getSpawnedEntityText(NbtComponent nbtComponent, String spawnDataKey) {
/* 28 */     return nbtComponent.getNbt().getCompound(spawnDataKey)
/*    */       
/* 30 */       .flatMap(spawnDataNbt -> spawnDataNbt.getCompound("entity"))
/* 31 */       .flatMap(entityNbt -> entityNbt.get("id", EntityType.CODEC))
/* 32 */       .map(entityType -> Text.translatable(entityType.getTranslationKey()).formatted(Formatting.GRAY))
/* 33 */       .orElse(null);
/*    */   }
/*    */   
/*    */   void setEntityType(EntityType<?> paramEntityType, Random paramRandom);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\Spawner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */