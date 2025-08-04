/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import net.minecraft.item.Instrument;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public interface InstrumentTags {
/*    */   public static final TagKey<Instrument> REGULAR_GOAT_HORNS = of("regular_goat_horns");
/*    */   public static final TagKey<Instrument> SCREAMING_GOAT_HORNS = of("screaming_goat_horns");
/*    */   public static final TagKey<Instrument> GOAT_HORNS = of("goat_horns");
/*    */   
/*    */   private static TagKey<Instrument> of(String id) {
/* 13 */     return TagKey.of(RegistryKeys.INSTRUMENT, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\InstrumentTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */