/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.EnumMap;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EntityEquipment
/*    */ {
/*    */   public static final Codec<EntityEquipment> CODEC;
/*    */   private final EnumMap<EquipmentSlot, ItemStack> map;
/*    */   
/*    */   private EntityEquipment(EnumMap<EquipmentSlot, ItemStack> map) {
/* 23 */     this.map = map;
/*    */   }
/*    */   
/*    */   public EntityEquipment() {
/* 27 */     this(new EnumMap<>(EquipmentSlot.class));
/*    */   }
/*    */   
/*    */   public ItemStack put(EquipmentSlot slot, ItemStack stack) {
/* 31 */     stack.getItem().postProcessComponents(stack);
/* 32 */     return Objects.<ItemStack>requireNonNullElse(this.map.put(slot, stack), ItemStack.EMPTY);
/*    */   }
/*    */   
/*    */   public ItemStack get(EquipmentSlot slot) {
/* 36 */     return this.map.getOrDefault(slot, ItemStack.EMPTY);
/*    */   }
/*    */   
/*    */   public boolean isEmpty() {
/* 40 */     for (ItemStack itemStack : this.map.values()) {
/* 41 */       if (!itemStack.isEmpty()) {
/* 42 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 46 */     return true;
/*    */   }
/*    */   
/*    */   public void tick(Entity entity) {
/* 50 */     for (Map.Entry<EquipmentSlot, ItemStack> entry : this.map.entrySet()) {
/* 51 */       ItemStack itemStack = entry.getValue();
/* 52 */       if (!itemStack.isEmpty()) {
/* 53 */         itemStack.inventoryTick(entity.getWorld(), entity, entry.getKey());
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   public void copyFrom(EntityEquipment equipment) {
/* 59 */     this.map.clear();
/* 60 */     this.map.putAll(equipment.map);
/*    */   }
/*    */   
/*    */   public void dropAll(LivingEntity entity) {
/* 64 */     for (ItemStack itemStack : this.map.values()) {
/* 65 */       entity.dropItem(itemStack, true, false);
/*    */     }
/*    */     
/* 68 */     clear();
/*    */   }
/*    */   
/*    */   public void clear() {
/* 72 */     this.map.replaceAll((slot, stack) -> ItemStack.EMPTY);
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = Codec.unboundedMap((Codec)EquipmentSlot.CODEC, ItemStack.CODEC).xmap(map -> {
/*    */           EnumMap<EquipmentSlot, ItemStack> enumMap = new EnumMap<>(EquipmentSlot.class);
/*    */           enumMap.putAll(map);
/*    */           return (Function)new EntityEquipment(enumMap);
/*    */         }equipment -> {
/*    */           Map<EquipmentSlot, ItemStack> map = new EnumMap<>(equipment.map);
/*    */           map.values().removeIf(ItemStack::isEmpty);
/*    */           return (Function)map;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EntityEquipment.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */