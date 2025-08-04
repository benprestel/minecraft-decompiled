/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.ints.IntSet;
/*     */ import java.util.Objects;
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
/*     */ public final class ListFixer
/*     */   extends LeavesFix.ListFixer
/*     */ {
/*     */   @Nullable
/*     */   private IntSet targets;
/*     */   
/*     */   public ListFixer(Typed<?> typed, Schema schema) {
/* 100 */     super(typed, schema);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean computeIsFixed() {
/* 105 */     this.targets = (IntSet)new IntOpenHashSet();
/*     */     
/* 107 */     for (int i = 0; i < this.properties.size(); i++) {
/* 108 */       Dynamic<?> dynamic = this.properties.get(i);
/* 109 */       String string = dynamic.get("Name").asString("");
/* 110 */       if (Objects.equals(string, "minecraft:trapped_chest")) {
/* 111 */         this.targets.add(i);
/*     */       }
/*     */     } 
/*     */     
/* 115 */     return this.targets.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean isTarget(int index) {
/* 119 */     return this.targets.contains(index);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\AddTrappedChestFix$ListFixer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */