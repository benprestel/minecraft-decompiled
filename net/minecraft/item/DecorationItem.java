/*    */ package net.minecraft.item;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.TooltipDisplayComponent;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.decoration.AbstractDecorationEntity;
/*    */ import net.minecraft.entity.decoration.GlowItemFrameEntity;
/*    */ import net.minecraft.entity.decoration.ItemFrameEntity;
/*    */ import net.minecraft.entity.decoration.painting.PaintingEntity;
/*    */ import net.minecraft.entity.decoration.painting.PaintingVariant;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class DecorationItem extends Item {
/*    */   private static final Text RANDOM_TEXT = (Text)Text.translatable("painting.random").formatted(Formatting.GRAY);
/*    */   
/*    */   public DecorationItem(EntityType<? extends AbstractDecorationEntity> type, Item.Settings settings) {
/* 29 */     super(settings);
/* 30 */     this.entityType = type;
/*    */   }
/*    */   private final EntityType<? extends AbstractDecorationEntity> entityType;
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/*    */     GlowItemFrameEntity glowItemFrameEntity;
/* 35 */     BlockPos blockPos = context.getBlockPos();
/* 36 */     Direction direction = context.getSide();
/* 37 */     BlockPos blockPos2 = blockPos.offset(direction);
/* 38 */     PlayerEntity playerEntity = context.getPlayer();
/* 39 */     ItemStack itemStack = context.getStack();
/* 40 */     if (playerEntity != null && !canPlaceOn(playerEntity, direction, itemStack, blockPos2)) {
/* 41 */       return (ActionResult)ActionResult.FAIL;
/*    */     }
/* 43 */     World world = context.getWorld();
/*    */     
/* 45 */     if (this.entityType == EntityType.PAINTING) {
/* 46 */       Optional<PaintingEntity> optional = PaintingEntity.placePainting(world, blockPos2, direction);
/* 47 */       if (optional.isEmpty()) {
/* 48 */         return (ActionResult)ActionResult.CONSUME;
/*    */       }
/*    */       
/* 51 */       AbstractDecorationEntity abstractDecorationEntity = (AbstractDecorationEntity)optional.get();
/* 52 */     } else if (this.entityType == EntityType.ITEM_FRAME) {
/* 53 */       ItemFrameEntity itemFrameEntity = new ItemFrameEntity(world, blockPos2, direction);
/*    */     }
/* 55 */     else if (this.entityType == EntityType.GLOW_ITEM_FRAME) {
/*    */ 
/*    */ 
/*    */       
/* 59 */       glowItemFrameEntity = new GlowItemFrameEntity(world, blockPos2, direction);
/*    */     } else {
/*    */       return (ActionResult)ActionResult.SUCCESS;
/* 62 */     }  EntityType.copier(world, itemStack, (LivingEntity)playerEntity).accept(glowItemFrameEntity);
/* 63 */     if (glowItemFrameEntity.canStayAttached()) {
/* 64 */       if (!world.isClient) {
/* 65 */         glowItemFrameEntity.onPlace();
/* 66 */         world.emitGameEvent((Entity)playerEntity, (RegistryEntry)GameEvent.ENTITY_PLACE, glowItemFrameEntity.getPos());
/* 67 */         world.spawnEntity((Entity)glowItemFrameEntity);
/*    */       } 
/*    */       
/* 70 */       itemStack.decrement(1);
/* 71 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     } 
/* 73 */     return (ActionResult)ActionResult.CONSUME;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean canPlaceOn(PlayerEntity player, Direction side, ItemStack stack, BlockPos pos) {
/* 79 */     return (!side.getAxis().isVertical() && player.canPlaceOn(pos, side, stack));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void appendTooltip(ItemStack stack, Item.TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
/* 86 */     if (this.entityType == EntityType.PAINTING && displayComponent.shouldDisplay(DataComponentTypes.PAINTING_VARIANT)) {
/* 87 */       RegistryEntry<PaintingVariant> registryEntry = (RegistryEntry<PaintingVariant>)stack.get(DataComponentTypes.PAINTING_VARIANT);
/* 88 */       if (registryEntry != null) {
/* 89 */         ((PaintingVariant)registryEntry.value()).title().ifPresent(textConsumer);
/* 90 */         ((PaintingVariant)registryEntry.value()).author().ifPresent(textConsumer);
/* 91 */         textConsumer.accept(Text.translatable("painting.dimensions", new Object[] { Integer.valueOf(((PaintingVariant)registryEntry.value()).width()), Integer.valueOf(((PaintingVariant)registryEntry.value()).height()) }));
/* 92 */       } else if (type.isCreative()) {
/* 93 */         textConsumer.accept(RANDOM_TEXT);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\DecorationItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */