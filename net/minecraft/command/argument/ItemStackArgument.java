/*    */ package net.minecraft.command.argument;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.component.Component;
/*    */ import net.minecraft.component.ComponentChanges;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.nbt.NbtOps;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class ItemStackArgument {
/*    */   static {
/* 25 */     OVERSTACKED_EXCEPTION = new Dynamic2CommandExceptionType((item, maxCount) -> Text.stringifiedTranslatable("arguments.item.overstacked", new Object[] { item, maxCount }));
/*    */   }
/*    */   private static final Dynamic2CommandExceptionType OVERSTACKED_EXCEPTION; private final RegistryEntry<Item> item;
/*    */   private final ComponentChanges components;
/*    */   
/*    */   public ItemStackArgument(RegistryEntry<Item> item, ComponentChanges components) {
/* 31 */     this.item = item;
/* 32 */     this.components = components;
/*    */   }
/*    */   
/*    */   public Item getItem() {
/* 36 */     return (Item)this.item.value();
/*    */   }
/*    */   
/*    */   public ItemStack createStack(int amount, boolean checkOverstack) throws CommandSyntaxException {
/* 40 */     ItemStack itemStack = new ItemStack(this.item, amount);
/* 41 */     itemStack.applyUnvalidatedChanges(this.components);
/* 42 */     if (checkOverstack && amount > itemStack.getMaxCount()) {
/* 43 */       throw OVERSTACKED_EXCEPTION.create(getIdString(), Integer.valueOf(itemStack.getMaxCount()));
/*    */     }
/* 45 */     return itemStack;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString(RegistryWrapper.WrapperLookup registries) {
/* 50 */     StringBuilder stringBuilder = new StringBuilder(getIdString());
/* 51 */     String string = componentsAsString(registries);
/* 52 */     if (!string.isEmpty()) {
/* 53 */       stringBuilder.append('[');
/* 54 */       stringBuilder.append(string);
/* 55 */       stringBuilder.append(']');
/*    */     } 
/*    */     
/* 58 */     return stringBuilder.toString();
/*    */   }
/*    */   
/*    */   private String componentsAsString(RegistryWrapper.WrapperLookup registries) {
/* 62 */     RegistryOps registryOps = registries.getOps((DynamicOps)NbtOps.INSTANCE);
/* 63 */     return this.components.entrySet().stream().flatMap(entry -> {
/*    */           ComponentType<?> componentType = (ComponentType)entry.getKey();
/*    */           
/*    */           Identifier identifier = Registries.DATA_COMPONENT_TYPE.getId(componentType);
/*    */           
/*    */           if (identifier == null) {
/*    */             return Stream.empty();
/*    */           }
/*    */           Optional<?> optional = (Optional)entry.getValue();
/*    */           if (optional.isPresent()) {
/*    */             Component<?> component = Component.of(componentType, optional.get());
/*    */             return component.encode(dynamicOps).result().stream().map(());
/*    */           } 
/*    */           return Stream.of("!" + identifier.toString());
/* 77 */         }).collect(Collectors.joining(String.valueOf(',')));
/*    */   }
/*    */   
/*    */   private String getIdString() {
/* 81 */     return this.item.getKey().map(RegistryKey::getValue).orElseGet(() -> "unknown[" + String.valueOf(this.item) + "]").toString();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemStackArgument.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */