/*     */ package net.minecraft.data.family;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BlockFamily {
/*     */   private final Block baseBlock;
/*     */   final Map<Variant, Block> variants;
/*     */   boolean generateModels;
/*     */   boolean generateRecipes;
/*     */   @Nullable
/*     */   String group;
/*     */   @Nullable
/*     */   String unlockCriterionName;
/*     */   
/*     */   BlockFamily(Block baseBlock) {
/*  21 */     this.variants = Maps.newHashMap(); this.generateModels = true; this.generateRecipes = true; this.baseBlock = baseBlock;
/*     */   }
/*     */   
/*     */   public Block getBaseBlock() {
/*  25 */     return this.baseBlock;
/*     */   }
/*     */   
/*     */   public Map<Variant, Block> getVariants() {
/*  29 */     return this.variants;
/*     */   }
/*     */   
/*     */   public Block getVariant(Variant variant) {
/*  33 */     return this.variants.get(variant);
/*     */   }
/*     */   
/*     */   public boolean shouldGenerateModels() {
/*  37 */     return this.generateModels;
/*     */   }
/*     */   
/*     */   public boolean shouldGenerateRecipes() {
/*  41 */     return this.generateRecipes;
/*     */   }
/*     */   
/*     */   public Optional<String> getGroup() {
/*  45 */     return StringHelper.isBlank(this.group) ? Optional.empty() : Optional.of(this.group);
/*     */   }
/*     */   
/*     */   public Optional<String> getUnlockCriterionName() {
/*  49 */     return StringHelper.isBlank(this.unlockCriterionName) ? Optional.empty() : Optional.of(this.unlockCriterionName);
/*     */   }
/*     */   
/*     */   public static class Builder {
/*     */     private final BlockFamily family;
/*     */     
/*     */     public Builder(Block baseBlock) {
/*  56 */       this.family = new BlockFamily(baseBlock);
/*     */     }
/*     */     
/*     */     public BlockFamily build() {
/*  60 */       return this.family;
/*     */     }
/*     */     
/*     */     public Builder button(Block block) {
/*  64 */       this.family.variants.put(BlockFamily.Variant.BUTTON, block);
/*  65 */       return this;
/*     */     }
/*     */     
/*     */     public Builder chiseled(Block block) {
/*  69 */       this.family.variants.put(BlockFamily.Variant.CHISELED, block);
/*  70 */       return this;
/*     */     }
/*     */     
/*     */     public Builder mosaic(Block block) {
/*  74 */       this.family.variants.put(BlockFamily.Variant.MOSAIC, block);
/*  75 */       return this;
/*     */     }
/*     */     
/*     */     public Builder cracked(Block block) {
/*  79 */       this.family.variants.put(BlockFamily.Variant.CRACKED, block);
/*  80 */       return this;
/*     */     }
/*     */     
/*     */     public Builder cut(Block block) {
/*  84 */       this.family.variants.put(BlockFamily.Variant.CUT, block);
/*  85 */       return this;
/*     */     }
/*     */     
/*     */     public Builder door(Block block) {
/*  89 */       this.family.variants.put(BlockFamily.Variant.DOOR, block);
/*  90 */       return this;
/*     */     }
/*     */     
/*     */     public Builder customFence(Block block) {
/*  94 */       this.family.variants.put(BlockFamily.Variant.CUSTOM_FENCE, block);
/*  95 */       return this;
/*     */     }
/*     */     
/*     */     public Builder fence(Block block) {
/*  99 */       this.family.variants.put(BlockFamily.Variant.FENCE, block);
/* 100 */       return this;
/*     */     }
/*     */     
/*     */     public Builder customFenceGate(Block block) {
/* 104 */       this.family.variants.put(BlockFamily.Variant.CUSTOM_FENCE_GATE, block);
/* 105 */       return this;
/*     */     }
/*     */     
/*     */     public Builder fenceGate(Block block) {
/* 109 */       this.family.variants.put(BlockFamily.Variant.FENCE_GATE, block);
/* 110 */       return this;
/*     */     }
/*     */     
/*     */     public Builder sign(Block block, Block wallBlock) {
/* 114 */       this.family.variants.put(BlockFamily.Variant.SIGN, block);
/* 115 */       this.family.variants.put(BlockFamily.Variant.WALL_SIGN, wallBlock);
/* 116 */       return this;
/*     */     }
/*     */     
/*     */     public Builder slab(Block block) {
/* 120 */       this.family.variants.put(BlockFamily.Variant.SLAB, block);
/* 121 */       return this;
/*     */     }
/*     */     
/*     */     public Builder stairs(Block block) {
/* 125 */       this.family.variants.put(BlockFamily.Variant.STAIRS, block);
/* 126 */       return this;
/*     */     }
/*     */     
/*     */     public Builder pressurePlate(Block block) {
/* 130 */       this.family.variants.put(BlockFamily.Variant.PRESSURE_PLATE, block);
/* 131 */       return this;
/*     */     }
/*     */     
/*     */     public Builder polished(Block block) {
/* 135 */       this.family.variants.put(BlockFamily.Variant.POLISHED, block);
/* 136 */       return this;
/*     */     }
/*     */     
/*     */     public Builder trapdoor(Block block) {
/* 140 */       this.family.variants.put(BlockFamily.Variant.TRAPDOOR, block);
/* 141 */       return this;
/*     */     }
/*     */     
/*     */     public Builder wall(Block block) {
/* 145 */       this.family.variants.put(BlockFamily.Variant.WALL, block);
/* 146 */       return this;
/*     */     }
/*     */     
/*     */     public Builder noGenerateModels() {
/* 150 */       this.family.generateModels = false;
/* 151 */       return this;
/*     */     }
/*     */     
/*     */     public Builder noGenerateRecipes() {
/* 155 */       this.family.generateRecipes = false;
/* 156 */       return this;
/*     */     }
/*     */     
/*     */     public Builder group(String group) {
/* 160 */       this.family.group = group;
/* 161 */       return this;
/*     */     }
/*     */     
/*     */     public Builder unlockCriterionName(String unlockCriterionName) {
/* 165 */       this.family.unlockCriterionName = unlockCriterionName;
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
/*     */       
/* 197 */       return this; } } public enum Variant { public String getName() { return this.name; }
/*     */ 
/*     */     
/*     */     BUTTON("button"),
/*     */     CHISELED("chiseled"),
/*     */     CRACKED("cracked"),
/*     */     CUT("cut"),
/*     */     DOOR("door"),
/*     */     CUSTOM_FENCE("fence"),
/*     */     FENCE("fence"),
/*     */     CUSTOM_FENCE_GATE("fence_gate"),
/*     */     FENCE_GATE("fence_gate"),
/*     */     MOSAIC("mosaic"),
/*     */     SIGN("sign"),
/*     */     SLAB("slab"),
/*     */     STAIRS("stairs"),
/*     */     PRESSURE_PLATE("pressure_plate"),
/*     */     POLISHED("polished"),
/*     */     TRAPDOOR("trapdoor"),
/*     */     WALL("wall"),
/*     */     WALL_SIGN("wall_sign");
/*     */     private final String name;
/*     */     
/*     */     Variant(String name) {
/*     */       this.name = name;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\family\BlockFamily.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */