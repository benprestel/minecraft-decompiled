/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum NoteBlockInstrument
/*    */   implements StringIdentifiable {
/*    */   HARP("harp", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_HARP, Type.BASE_BLOCK),
/*    */   BASEDRUM("basedrum", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_BASEDRUM, Type.BASE_BLOCK),
/*    */   SNARE("snare", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_SNARE, Type.BASE_BLOCK),
/*    */   HAT("hat", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_HAT, Type.BASE_BLOCK),
/*    */   BASS("bass", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_BASS, Type.BASE_BLOCK),
/*    */   FLUTE("flute", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_FLUTE, Type.BASE_BLOCK),
/*    */   BELL("bell", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_BELL, Type.BASE_BLOCK),
/*    */   GUITAR("guitar", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_GUITAR, Type.BASE_BLOCK),
/*    */   CHIME("chime", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_CHIME, Type.BASE_BLOCK),
/*    */   XYLOPHONE("xylophone", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_XYLOPHONE, Type.BASE_BLOCK),
/*    */   IRON_XYLOPHONE("iron_xylophone", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, Type.BASE_BLOCK),
/*    */   COW_BELL("cow_bell", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_COW_BELL, Type.BASE_BLOCK),
/*    */   DIDGERIDOO("didgeridoo", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_DIDGERIDOO, Type.BASE_BLOCK),
/*    */   BIT("bit", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_BIT, Type.BASE_BLOCK),
/*    */   BANJO("banjo", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_BANJO, Type.BASE_BLOCK),
/*    */   PLING("pling", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_PLING, Type.BASE_BLOCK),
/*    */   ZOMBIE("zombie", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_IMITATE_ZOMBIE, Type.MOB_HEAD),
/*    */   SKELETON("skeleton", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_IMITATE_SKELETON, Type.MOB_HEAD),
/*    */   CREEPER("creeper", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_IMITATE_CREEPER, Type.MOB_HEAD),
/*    */   DRAGON("dragon", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_IMITATE_ENDER_DRAGON, Type.MOB_HEAD),
/*    */   WITHER_SKELETON("wither_skeleton", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_IMITATE_WITHER_SKELETON, Type.MOB_HEAD),
/*    */   PIGLIN("piglin", (RegistryEntry<SoundEvent>)SoundEvents.BLOCK_NOTE_BLOCK_IMITATE_PIGLIN, Type.MOB_HEAD),
/*    */   CUSTOM_HEAD("custom_head", (RegistryEntry<SoundEvent>)SoundEvents.UI_BUTTON_CLICK, Type.CUSTOM);
/*    */   private final String name;
/*    */   private final RegistryEntry<SoundEvent> sound;
/*    */   private final Type type;
/*    */   
/*    */   NoteBlockInstrument(String name, RegistryEntry<SoundEvent> sound, Type type) {
/* 38 */     this.name = name;
/* 39 */     this.sound = sound;
/* 40 */     this.type = type;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 45 */     return this.name;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> getSound() {
/* 49 */     return this.sound;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean canBePitched() {
/* 56 */     return (this.type == Type.BASE_BLOCK);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasCustomSound() {
/* 63 */     return (this.type == Type.CUSTOM);
/*    */   }
/*    */   
/*    */   public boolean isNotBaseBlock() {
/* 67 */     return (this.type != Type.BASE_BLOCK);
/*    */   }
/*    */   
/*    */   private enum Type {
/*    */     BASE_BLOCK, MOB_HEAD, CUSTOM;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\NoteBlockInstrument.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */