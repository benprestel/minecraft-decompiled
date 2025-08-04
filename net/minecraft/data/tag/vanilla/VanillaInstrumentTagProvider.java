/*    */ package net.minecraft.data.tag.vanilla;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.tag.SimpleTagProvider;
/*    */ import net.minecraft.item.Instrument;
/*    */ import net.minecraft.item.Instruments;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.InstrumentTags;
/*    */ 
/*    */ public class VanillaInstrumentTagProvider extends SimpleTagProvider<Instrument> {
/*    */   public VanillaInstrumentTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 14 */     super(output, RegistryKeys.INSTRUMENT, registriesFuture);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/* 19 */     builder(InstrumentTags.REGULAR_GOAT_HORNS)
/* 20 */       .add(Instruments.PONDER_GOAT_HORN)
/* 21 */       .add(Instruments.SING_GOAT_HORN)
/* 22 */       .add(Instruments.SEEK_GOAT_HORN)
/* 23 */       .add(Instruments.FEEL_GOAT_HORN);
/* 24 */     builder(InstrumentTags.SCREAMING_GOAT_HORNS)
/* 25 */       .add(Instruments.ADMIRE_GOAT_HORN)
/* 26 */       .add(Instruments.CALL_GOAT_HORN)
/* 27 */       .add(Instruments.YEARN_GOAT_HORN)
/* 28 */       .add(Instruments.DREAM_GOAT_HORN);
/* 29 */     builder(InstrumentTags.GOAT_HORNS).addTag(InstrumentTags.REGULAR_GOAT_HORNS).addTag(InstrumentTags.SCREAMING_GOAT_HORNS);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaInstrumentTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */