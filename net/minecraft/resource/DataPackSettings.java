/*    */ package net.minecraft.resource;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ 
/*    */ public class DataPackSettings {
/* 11 */   public static final DataPackSettings SAFE_MODE = new DataPackSettings((List<String>)ImmutableList.of("vanilla"), (List<String>)ImmutableList.of()); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.listOf().fieldOf("Enabled").forGetter(()), (App)Codec.STRING.listOf().fieldOf("Disabled").forGetter(())).apply((Applicative)instance, DataPackSettings::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<DataPackSettings> CODEC;
/*    */   
/*    */   private final List<String> enabled;
/*    */   private final List<String> disabled;
/*    */   
/*    */   public DataPackSettings(List<String> enabled, List<String> disabled) {
/* 21 */     this.enabled = (List<String>)ImmutableList.copyOf(enabled);
/* 22 */     this.disabled = (List<String>)ImmutableList.copyOf(disabled);
/*    */   }
/*    */   
/*    */   public List<String> getEnabled() {
/* 26 */     return this.enabled;
/*    */   }
/*    */   
/*    */   public List<String> getDisabled() {
/* 30 */     return this.disabled;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\DataPackSettings.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */