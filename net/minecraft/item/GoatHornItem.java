/*    */ package net.minecraft.item;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.InstrumentComponent;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.consume.UseAction;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class GoatHornItem extends Item {
/*    */   public GoatHornItem(Item.Settings settings) {
/* 22 */     super(settings);
/*    */   }
/*    */   
/*    */   public static ItemStack getStackForInstrument(Item item, RegistryEntry<Instrument> instrument) {
/* 26 */     ItemStack itemStack = new ItemStack(item);
/* 27 */     itemStack.set(DataComponentTypes.INSTRUMENT, new InstrumentComponent(instrument));
/* 28 */     return itemStack;
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 33 */     ItemStack itemStack = user.getStackInHand(hand);
/* 34 */     Optional<? extends RegistryEntry<Instrument>> optional = getInstrument(itemStack, (RegistryWrapper.WrapperLookup)user.getRegistryManager());
/* 35 */     if (optional.isPresent()) {
/* 36 */       Instrument instrument = (Instrument)((RegistryEntry)optional.get()).value();
/* 37 */       user.setCurrentHand(hand);
/* 38 */       playSound(world, user, instrument);
/* 39 */       user.getItemCooldownManager().set(itemStack, MathHelper.floor(instrument.useDuration() * 20.0F));
/* 40 */       user.incrementStat(Stats.USED.getOrCreateStat(this));
/* 41 */       return (ActionResult)ActionResult.CONSUME;
/*    */     } 
/* 43 */     return (ActionResult)ActionResult.FAIL;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getMaxUseTime(ItemStack stack, LivingEntity user) {
/* 49 */     Optional<RegistryEntry<Instrument>> optional = getInstrument(stack, (RegistryWrapper.WrapperLookup)user.getRegistryManager());
/* 50 */     return ((Integer)optional.<Integer>map(instrument -> Integer.valueOf(MathHelper.floor(((Instrument)instrument.value()).useDuration() * 20.0F))).orElse(Integer.valueOf(0))).intValue();
/*    */   }
/*    */   
/*    */   private Optional<RegistryEntry<Instrument>> getInstrument(ItemStack stack, RegistryWrapper.WrapperLookup registries) {
/* 54 */     InstrumentComponent instrumentComponent = (InstrumentComponent)stack.get(DataComponentTypes.INSTRUMENT);
/* 55 */     return (instrumentComponent != null) ? instrumentComponent.getInstrument(registries) : Optional.<RegistryEntry<Instrument>>empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public UseAction getUseAction(ItemStack stack) {
/* 60 */     return UseAction.TOOT_HORN;
/*    */   }
/*    */   
/*    */   private static void playSound(World world, PlayerEntity player, Instrument instrument) {
/* 64 */     SoundEvent soundEvent = (SoundEvent)instrument.soundEvent().value();
/* 65 */     float f = instrument.range() / 16.0F;
/* 66 */     world.playSoundFromEntity((Entity)player, (Entity)player, soundEvent, SoundCategory.RECORDS, f, 1.0F);
/* 67 */     world.emitGameEvent((RegistryEntry)GameEvent.INSTRUMENT_PLAY, player.getPos(), GameEvent.Emitter.of((Entity)player));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\GoatHornItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */