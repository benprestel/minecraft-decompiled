/*    */ package net.minecraft.entity.player;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import java.util.Iterator;
/*    */ import java.util.Map;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.UseCooldownComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class ItemCooldownManager {
/*    */   private final Map<Identifier, Entry> entries = Maps.newHashMap();
/*    */   private int tick;
/*    */   
/*    */   public boolean isCoolingDown(ItemStack stack) {
/* 18 */     return (getCooldownProgress(stack, 0.0F) > 0.0F);
/*    */   }
/*    */   
/*    */   public float getCooldownProgress(ItemStack stack, float tickProgress) {
/* 22 */     Identifier identifier = getGroup(stack);
/* 23 */     Entry entry = this.entries.get(identifier);
/* 24 */     if (entry != null) {
/* 25 */       float f = (entry.endTick - entry.startTick);
/* 26 */       float g = entry.endTick - this.tick + tickProgress;
/* 27 */       return MathHelper.clamp(g / f, 0.0F, 1.0F);
/*    */     } 
/* 29 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public void update() {
/* 34 */     this.tick++;
/* 35 */     if (!this.entries.isEmpty()) {
/* 36 */       for (Iterator<Map.Entry<Identifier, Entry>> iterator = this.entries.entrySet().iterator(); iterator.hasNext(); ) {
/*    */ 
/*    */         
/* 39 */         Map.Entry<Identifier, Entry> entry = iterator.next();
/* 40 */         if (((Entry)entry.getValue()).endTick <= this.tick) {
/* 41 */           iterator.remove();
/* 42 */           onCooldownUpdate(entry.getKey());
/*    */         } 
/*    */       } 
/*    */     }
/*    */   }
/*    */   
/*    */   public Identifier getGroup(ItemStack stack) {
/* 49 */     UseCooldownComponent useCooldownComponent = (UseCooldownComponent)stack.get(DataComponentTypes.USE_COOLDOWN);
/* 50 */     Identifier identifier = Registries.ITEM.getId(stack.getItem());
/* 51 */     return (useCooldownComponent == null) ? identifier : useCooldownComponent.cooldownGroup().orElse(identifier);
/*    */   }
/*    */   
/*    */   public void set(ItemStack stack, int duration) {
/* 55 */     set(getGroup(stack), duration);
/*    */   }
/*    */   
/*    */   public void set(Identifier groupId, int duration) {
/* 59 */     this.entries.put(groupId, new Entry(this.tick, this.tick + duration));
/* 60 */     onCooldownUpdate(groupId, duration);
/*    */   }
/*    */   
/*    */   public void remove(Identifier groupId) {
/* 64 */     this.entries.remove(groupId);
/* 65 */     onCooldownUpdate(groupId);
/*    */   }
/*    */   protected void onCooldownUpdate(Identifier groupId, int duration) {}
/*    */   protected void onCooldownUpdate(Identifier groupId) {}
/*    */   private static final class Entry extends Record { final int startTick;
/*    */     final int endTick;
/*    */     
/* 72 */     Entry(int startTick, int endTick) { this.startTick = startTick; this.endTick = endTick; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/player/ItemCooldownManager$Entry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #72	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 72 */       //   0	7	0	this	Lnet/minecraft/entity/player/ItemCooldownManager$Entry; } public int startTick() { return this.startTick; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/player/ItemCooldownManager$Entry;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #72	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/player/ItemCooldownManager$Entry; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/player/ItemCooldownManager$Entry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #72	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/entity/player/ItemCooldownManager$Entry;
/* 72 */       //   0	8	1	object	Ljava/lang/Object; } public int endTick() { return this.endTick; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\player\ItemCooldownManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */