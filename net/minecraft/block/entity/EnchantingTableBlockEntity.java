/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Nameable;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EnchantingTableBlockEntity extends BlockEntity implements Nameable {
/*     */   public int ticks;
/*     */   public float nextPageAngle;
/*     */   public float pageAngle;
/*     */   public float flipRandom;
/*     */   public float flipTurn;
/*     */   public float nextPageTurningSpeed;
/*     */   public float pageTurningSpeed;
/*     */   public float bookRotation;
/*     */   public float lastBookRotation;
/*     */   public float targetBookRotation;
/*     */   private static final Random RANDOM = Random.create();
/*     */   @Nullable
/*     */   private Text customName;
/*     */   
/*     */   public EnchantingTableBlockEntity(BlockPos pos, BlockState state) {
/*  35 */     super(BlockEntityType.ENCHANTING_TABLE, pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  40 */     super.writeData(view);
/*  41 */     view.putNullable("CustomName", TextCodecs.CODEC, this.customName);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  46 */     super.readData(view);
/*  47 */     this.customName = tryParseCustomName(view, "CustomName");
/*     */   }
/*     */   
/*     */   public static void tick(World world, BlockPos pos, BlockState state, EnchantingTableBlockEntity blockEntity) {
/*  51 */     blockEntity.pageTurningSpeed = blockEntity.nextPageTurningSpeed;
/*  52 */     blockEntity.lastBookRotation = blockEntity.bookRotation;
/*  53 */     PlayerEntity playerEntity = world.getClosestPlayer(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, 3.0D, false);
/*  54 */     if (playerEntity != null) {
/*  55 */       double d = playerEntity.getX() - pos.getX() + 0.5D;
/*  56 */       double e = playerEntity.getZ() - pos.getZ() + 0.5D;
/*  57 */       blockEntity.targetBookRotation = (float)MathHelper.atan2(e, d);
/*  58 */       blockEntity.nextPageTurningSpeed += 0.1F;
/*  59 */       if (blockEntity.nextPageTurningSpeed < 0.5F || RANDOM.nextInt(40) == 0) {
/*  60 */         float f = blockEntity.flipRandom;
/*     */         
/*     */         do {
/*  63 */           blockEntity.flipRandom += (RANDOM.nextInt(4) - RANDOM.nextInt(4));
/*  64 */         } while (f == blockEntity.flipRandom);
/*     */       } 
/*     */     } else {
/*  67 */       blockEntity.targetBookRotation += 0.02F;
/*  68 */       blockEntity.nextPageTurningSpeed -= 0.1F;
/*     */     } 
/*     */     
/*  71 */     while (blockEntity.bookRotation >= 3.1415927F) {
/*  72 */       blockEntity.bookRotation -= 6.2831855F;
/*     */     }
/*     */     
/*  75 */     while (blockEntity.bookRotation < -3.1415927F) {
/*  76 */       blockEntity.bookRotation += 6.2831855F;
/*     */     }
/*     */     
/*  79 */     while (blockEntity.targetBookRotation >= 3.1415927F) {
/*  80 */       blockEntity.targetBookRotation -= 6.2831855F;
/*     */     }
/*     */     
/*  83 */     while (blockEntity.targetBookRotation < -3.1415927F) {
/*  84 */       blockEntity.targetBookRotation += 6.2831855F;
/*     */     }
/*     */     
/*  87 */     float g = blockEntity.targetBookRotation - blockEntity.bookRotation;
/*     */     
/*  89 */     while (g >= 3.1415927F) {
/*  90 */       g -= 6.2831855F;
/*     */     }
/*     */     
/*  93 */     while (g < -3.1415927F) {
/*  94 */       g += 6.2831855F;
/*     */     }
/*     */     
/*  97 */     blockEntity.bookRotation += g * 0.4F;
/*  98 */     blockEntity.nextPageTurningSpeed = MathHelper.clamp(blockEntity.nextPageTurningSpeed, 0.0F, 1.0F);
/*  99 */     blockEntity.ticks++;
/* 100 */     blockEntity.pageAngle = blockEntity.nextPageAngle;
/* 101 */     float h = (blockEntity.flipRandom - blockEntity.nextPageAngle) * 0.4F;
/* 102 */     float i = 0.2F;
/* 103 */     h = MathHelper.clamp(h, -0.2F, 0.2F);
/* 104 */     blockEntity.flipTurn += (h - blockEntity.flipTurn) * 0.9F;
/* 105 */     blockEntity.nextPageAngle += blockEntity.flipTurn;
/*     */   }
/*     */ 
/*     */   
/*     */   public Text getName() {
/* 110 */     return (Text)((this.customName != null) ? this.customName : Text.translatable("container.enchant"));
/*     */   }
/*     */   
/*     */   public void setCustomName(@Nullable Text customName) {
/* 114 */     this.customName = customName;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Text getCustomName() {
/* 120 */     return this.customName;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {
/* 125 */     super.readComponents(components);
/* 126 */     this.customName = (Text)components.get(DataComponentTypes.CUSTOM_NAME);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {
/* 131 */     super.addComponents(builder);
/* 132 */     builder.add(DataComponentTypes.CUSTOM_NAME, this.customName);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeFromCopiedStackData(WriteView view) {
/* 137 */     view.remove("CustomName");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\EnchantingTableBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */