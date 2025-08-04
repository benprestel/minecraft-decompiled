/*     */ package net.minecraft.advancement;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AdvancementPositioner
/*     */ {
/*     */   private final PlacedAdvancement advancement;
/*     */   @Nullable
/*     */   private final AdvancementPositioner parent;
/*     */   @Nullable
/*     */   private final AdvancementPositioner previousSibling;
/*     */   private final int childrenSize;
/*     */   private AdvancementPositioner optionalLast;
/*     */   @Nullable
/*     */   private AdvancementPositioner substituteChild;
/*     */   private int depth;
/*  27 */   private final List<AdvancementPositioner> children = Lists.newArrayList(); public AdvancementPositioner(PlacedAdvancement advancement, @Nullable AdvancementPositioner parent, @Nullable AdvancementPositioner previousSibling, int childrenSize, int depth) { if (advancement.getAdvancement().display().isEmpty()) {
/*  28 */       throw new IllegalArgumentException("Can't position an invisible advancement!");
/*     */     }
/*  30 */     this.advancement = advancement;
/*  31 */     this.parent = parent;
/*  32 */     this.previousSibling = previousSibling;
/*  33 */     this.childrenSize = childrenSize;
/*  34 */     this.optionalLast = this;
/*  35 */     this.depth = depth;
/*  36 */     this.row = -1.0F;
/*  37 */     AdvancementPositioner advancementPositioner = null;
/*     */     
/*  39 */     for (PlacedAdvancement placedAdvancement : advancement.getChildren())
/*  40 */       advancementPositioner = findChildrenRecursively(placedAdvancement, advancementPositioner);  }
/*     */   
/*     */   private float row; private float relativeRowInSiblings; private float field_1266;
/*     */   private float field_1265;
/*     */   
/*     */   @Nullable
/*     */   private AdvancementPositioner findChildrenRecursively(PlacedAdvancement advancement, @Nullable AdvancementPositioner lastChild) {
/*  47 */     if (advancement.getAdvancement().display().isPresent()) {
/*  48 */       lastChild = new AdvancementPositioner(advancement, this, lastChild, this.children.size() + 1, this.depth + 1);
/*  49 */       this.children.add(lastChild);
/*     */     } else {
/*  51 */       for (PlacedAdvancement placedAdvancement : advancement.getChildren()) {
/*  52 */         lastChild = findChildrenRecursively(placedAdvancement, lastChild);
/*     */       }
/*     */     } 
/*     */     
/*  56 */     return lastChild;
/*     */   }
/*     */   
/*     */   private void calculateRecursively() {
/*  60 */     if (this.children.isEmpty()) {
/*  61 */       if (this.previousSibling != null) {
/*  62 */         this.previousSibling.row++;
/*     */       } else {
/*  64 */         this.row = 0.0F;
/*     */       }  return;
/*     */     } 
/*  67 */     AdvancementPositioner advancementPositioner = null;
/*     */     
/*  69 */     for (AdvancementPositioner advancementPositioner2 : this.children) {
/*  70 */       advancementPositioner2.calculateRecursively();
/*  71 */       advancementPositioner = advancementPositioner2.onFinishCalculation((advancementPositioner == null) ? advancementPositioner2 : advancementPositioner);
/*     */     } 
/*     */     
/*  74 */     onFinishChildrenCalculation();
/*  75 */     float f = (((AdvancementPositioner)this.children.get(0)).row + ((AdvancementPositioner)this.children.get(this.children.size() - 1)).row) / 2.0F;
/*  76 */     if (this.previousSibling != null) {
/*  77 */       this.previousSibling.row++;
/*  78 */       this.relativeRowInSiblings = this.row - f;
/*     */     } else {
/*  80 */       this.row = f;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private float findMinRowRecursively(float deltaRow, int depth, float minRow) {
/*  86 */     this.row += deltaRow;
/*  87 */     this.depth = depth;
/*  88 */     if (this.row < minRow) {
/*  89 */       minRow = this.row;
/*     */     }
/*     */     
/*  92 */     for (AdvancementPositioner advancementPositioner : this.children) {
/*  93 */       minRow = advancementPositioner.findMinRowRecursively(deltaRow + this.relativeRowInSiblings, depth + 1, minRow);
/*     */     }
/*     */     
/*  96 */     return minRow;
/*     */   }
/*     */   
/*     */   private void increaseRowRecursively(float deltaRow) {
/* 100 */     this.row += deltaRow;
/*     */     
/* 102 */     for (AdvancementPositioner advancementPositioner : this.children) {
/* 103 */       advancementPositioner.increaseRowRecursively(deltaRow);
/*     */     }
/*     */   }
/*     */   
/*     */   private void onFinishChildrenCalculation() {
/* 108 */     float f = 0.0F;
/* 109 */     float g = 0.0F;
/*     */     
/* 111 */     for (int i = this.children.size() - 1; i >= 0; i--) {
/* 112 */       AdvancementPositioner advancementPositioner = this.children.get(i);
/* 113 */       advancementPositioner.row += f;
/* 114 */       advancementPositioner.relativeRowInSiblings += f;
/* 115 */       g += advancementPositioner.field_1266;
/* 116 */       f += advancementPositioner.field_1265 + g;
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private AdvancementPositioner getFirstChild() {
/* 122 */     if (this.substituteChild != null) {
/* 123 */       return this.substituteChild;
/*     */     }
/* 125 */     return !this.children.isEmpty() ? this.children.get(0) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private AdvancementPositioner getLastChild() {
/* 131 */     if (this.substituteChild != null) {
/* 132 */       return this.substituteChild;
/*     */     }
/* 134 */     return !this.children.isEmpty() ? this.children.get(this.children.size() - 1) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   private AdvancementPositioner onFinishCalculation(AdvancementPositioner last) {
/* 139 */     if (this.previousSibling == null) {
/* 140 */       return last;
/*     */     }
/* 142 */     AdvancementPositioner advancementPositioner = this;
/* 143 */     AdvancementPositioner advancementPositioner2 = this;
/* 144 */     AdvancementPositioner advancementPositioner3 = this.previousSibling;
/* 145 */     AdvancementPositioner advancementPositioner4 = this.parent.children.get(0);
/* 146 */     float f = this.relativeRowInSiblings;
/* 147 */     float g = this.relativeRowInSiblings;
/* 148 */     float h = advancementPositioner3.relativeRowInSiblings;
/*     */ 
/*     */     
/* 151 */     float i = advancementPositioner4.relativeRowInSiblings;
/* 152 */     for (; advancementPositioner3.getLastChild() != null && advancementPositioner.getFirstChild() != null; 
/* 153 */       g += advancementPositioner2.relativeRowInSiblings) {
/*     */       
/* 155 */       advancementPositioner3 = advancementPositioner3.getLastChild();
/* 156 */       advancementPositioner = advancementPositioner.getFirstChild();
/* 157 */       advancementPositioner4 = advancementPositioner4.getFirstChild();
/* 158 */       advancementPositioner2 = advancementPositioner2.getLastChild();
/* 159 */       advancementPositioner2.optionalLast = this;
/* 160 */       float j = advancementPositioner3.row + h - advancementPositioner.row + f + 1.0F;
/* 161 */       if (j > 0.0F) {
/* 162 */         advancementPositioner3.getLast(this, last).pushDown(this, j);
/* 163 */         f += j;
/* 164 */         g += j;
/*     */       } 
/*     */       
/* 167 */       h += advancementPositioner3.relativeRowInSiblings;
/* 168 */       f += advancementPositioner.relativeRowInSiblings;
/* 169 */       i += advancementPositioner4.relativeRowInSiblings;
/*     */     } 
/*     */     
/* 172 */     if (advancementPositioner3.getLastChild() != null && advancementPositioner2.getLastChild() == null) {
/* 173 */       advancementPositioner2.substituteChild = advancementPositioner3.getLastChild();
/* 174 */       advancementPositioner2.relativeRowInSiblings += h - g;
/*     */     } else {
/* 176 */       if (advancementPositioner.getFirstChild() != null && advancementPositioner4.getFirstChild() == null) {
/* 177 */         advancementPositioner4.substituteChild = advancementPositioner.getFirstChild();
/* 178 */         advancementPositioner4.relativeRowInSiblings += f - i;
/*     */       } 
/*     */       
/* 181 */       last = this;
/*     */     } 
/*     */     
/* 184 */     return last;
/*     */   }
/*     */ 
/*     */   
/*     */   private void pushDown(AdvancementPositioner positioner, float extraRowDistance) {
/* 189 */     float f = (positioner.childrenSize - this.childrenSize);
/* 190 */     if (f != 0.0F) {
/* 191 */       positioner.field_1266 -= extraRowDistance / f;
/* 192 */       this.field_1266 += extraRowDistance / f;
/*     */     } 
/*     */     
/* 195 */     positioner.field_1265 += extraRowDistance;
/* 196 */     positioner.row += extraRowDistance;
/* 197 */     positioner.relativeRowInSiblings += extraRowDistance;
/*     */   }
/*     */   
/*     */   private AdvancementPositioner getLast(AdvancementPositioner advancementPositioner, AdvancementPositioner advancementPositioner2) {
/* 201 */     return (this.optionalLast != null && advancementPositioner.parent.children.contains(this.optionalLast)) ? this.optionalLast : advancementPositioner2;
/*     */   }
/*     */   
/*     */   private void apply() {
/* 205 */     this.advancement.getAdvancement().display().ifPresent(display -> display.setPos(this.depth, this.row));
/* 206 */     if (!this.children.isEmpty()) {
/* 207 */       for (AdvancementPositioner advancementPositioner : this.children) {
/* 208 */         advancementPositioner.apply();
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   public static void arrangeForTree(PlacedAdvancement root) {
/* 214 */     if (root.getAdvancement().display().isEmpty()) {
/* 215 */       throw new IllegalArgumentException("Can't position children of an invisible root!");
/*     */     }
/* 217 */     AdvancementPositioner advancementPositioner = new AdvancementPositioner(root, null, null, 1, 0);
/* 218 */     advancementPositioner.calculateRecursively();
/* 219 */     float f = advancementPositioner.findMinRowRecursively(0.0F, 0, advancementPositioner.row);
/* 220 */     if (f < 0.0F) {
/* 221 */       advancementPositioner.increaseRowRecursively(-f);
/*     */     }
/*     */     
/* 224 */     advancementPositioner.apply();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementPositioner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */