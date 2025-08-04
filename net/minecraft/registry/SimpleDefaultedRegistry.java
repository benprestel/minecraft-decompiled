/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import com.mojang.serialization.Lifecycle;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryInfo;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SimpleDefaultedRegistry<T>
/*    */   extends SimpleRegistry<T>
/*    */   implements DefaultedRegistry<T>
/*    */ {
/*    */   private final Identifier defaultId;
/*    */   private RegistryEntry.Reference<T> defaultEntry;
/*    */   
/*    */   public SimpleDefaultedRegistry(String defaultId, RegistryKey<? extends Registry<T>> key, Lifecycle lifecycle, boolean intrusive) {
/* 20 */     super(key, lifecycle, intrusive);
/* 21 */     this.defaultId = Identifier.of(defaultId);
/*    */   }
/*    */ 
/*    */   
/*    */   public RegistryEntry.Reference<T> add(RegistryKey<T> key, T value, RegistryEntryInfo info) {
/* 26 */     RegistryEntry.Reference<T> reference = super.add(key, value, info);
/* 27 */     if (this.defaultId.equals(key.getValue())) {
/* 28 */       this.defaultEntry = reference;
/*    */     }
/*    */     
/* 31 */     return reference;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRawId(@Nullable T value) {
/* 36 */     int i = super.getRawId(value);
/* 37 */     return (i == -1) ? super.getRawId((T)this.defaultEntry.value()) : i;
/*    */   }
/*    */ 
/*    */   
/*    */   @NotNull
/*    */   public Identifier getId(T value) {
/* 43 */     Identifier identifier = super.getId(value);
/* 44 */     return (identifier == null) ? this.defaultId : identifier;
/*    */   }
/*    */ 
/*    */   
/*    */   @NotNull
/*    */   public T get(@Nullable Identifier id) {
/* 50 */     T object = super.get(id);
/* 51 */     return (object == null) ? (T)this.defaultEntry.value() : object;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<T> getOptionalValue(@Nullable Identifier id) {
/* 56 */     return Optional.ofNullable(super.get(id));
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<RegistryEntry.Reference<T>> getDefaultEntry() {
/* 61 */     return Optional.ofNullable(this.defaultEntry);
/*    */   }
/*    */ 
/*    */   
/*    */   @NotNull
/*    */   public T get(int index) {
/* 67 */     T object = super.get(index);
/* 68 */     return (object == null) ? (T)this.defaultEntry.value() : object;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<RegistryEntry.Reference<T>> getRandom(Random random) {
/* 73 */     return super.getRandom(random).or(() -> Optional.of(this.defaultEntry));
/*    */   }
/*    */ 
/*    */   
/*    */   public Identifier getDefaultId() {
/* 78 */     return this.defaultId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\SimpleDefaultedRegistry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */