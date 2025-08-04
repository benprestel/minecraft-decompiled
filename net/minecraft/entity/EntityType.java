/*      */ package net.minecraft.entity;
/*      */ 
/*      */ import com.google.common.collect.ImmutableSet;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import com.mojang.serialization.Codec;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.Supplier;
/*      */ import java.util.stream.Stream;
/*      */ import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.component.DataComponentTypes;
/*      */ import net.minecraft.component.type.NbtComponent;
/*      */ import net.minecraft.datafixer.TypeReferences;
/*      */ import net.minecraft.entity.ai.pathing.PathNodeMaker;
/*      */ import net.minecraft.entity.boss.WitherEntity;
/*      */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*      */ import net.minecraft.entity.decoration.ArmorStandEntity;
/*      */ import net.minecraft.entity.decoration.DisplayEntity;
/*      */ import net.minecraft.entity.decoration.EndCrystalEntity;
/*      */ import net.minecraft.entity.decoration.GlowItemFrameEntity;
/*      */ import net.minecraft.entity.decoration.InteractionEntity;
/*      */ import net.minecraft.entity.decoration.ItemFrameEntity;
/*      */ import net.minecraft.entity.decoration.LeashKnotEntity;
/*      */ import net.minecraft.entity.decoration.painting.PaintingEntity;
/*      */ import net.minecraft.entity.mob.BlazeEntity;
/*      */ import net.minecraft.entity.mob.BoggedEntity;
/*      */ import net.minecraft.entity.mob.BreezeEntity;
/*      */ import net.minecraft.entity.mob.CaveSpiderEntity;
/*      */ import net.minecraft.entity.mob.CreakingEntity;
/*      */ import net.minecraft.entity.mob.CreeperEntity;
/*      */ import net.minecraft.entity.mob.DrownedEntity;
/*      */ import net.minecraft.entity.mob.ElderGuardianEntity;
/*      */ import net.minecraft.entity.mob.EndermanEntity;
/*      */ import net.minecraft.entity.mob.EndermiteEntity;
/*      */ import net.minecraft.entity.mob.EvokerEntity;
/*      */ import net.minecraft.entity.mob.EvokerFangsEntity;
/*      */ import net.minecraft.entity.mob.GhastEntity;
/*      */ import net.minecraft.entity.mob.GiantEntity;
/*      */ import net.minecraft.entity.mob.GuardianEntity;
/*      */ import net.minecraft.entity.mob.HoglinEntity;
/*      */ import net.minecraft.entity.mob.HuskEntity;
/*      */ import net.minecraft.entity.mob.IllusionerEntity;
/*      */ import net.minecraft.entity.mob.MagmaCubeEntity;
/*      */ import net.minecraft.entity.mob.MobEntity;
/*      */ import net.minecraft.entity.mob.PhantomEntity;
/*      */ import net.minecraft.entity.mob.PiglinBruteEntity;
/*      */ import net.minecraft.entity.mob.PiglinEntity;
/*      */ import net.minecraft.entity.mob.PillagerEntity;
/*      */ import net.minecraft.entity.mob.RavagerEntity;
/*      */ import net.minecraft.entity.mob.ShulkerEntity;
/*      */ import net.minecraft.entity.mob.SilverfishEntity;
/*      */ import net.minecraft.entity.mob.SkeletonEntity;
/*      */ import net.minecraft.entity.mob.SkeletonHorseEntity;
/*      */ import net.minecraft.entity.mob.SlimeEntity;
/*      */ import net.minecraft.entity.mob.SpiderEntity;
/*      */ import net.minecraft.entity.mob.StrayEntity;
/*      */ import net.minecraft.entity.mob.VexEntity;
/*      */ import net.minecraft.entity.mob.VindicatorEntity;
/*      */ import net.minecraft.entity.mob.WardenEntity;
/*      */ import net.minecraft.entity.mob.WitchEntity;
/*      */ import net.minecraft.entity.mob.WitherSkeletonEntity;
/*      */ import net.minecraft.entity.mob.ZoglinEntity;
/*      */ import net.minecraft.entity.mob.ZombieEntity;
/*      */ import net.minecraft.entity.mob.ZombieHorseEntity;
/*      */ import net.minecraft.entity.mob.ZombieVillagerEntity;
/*      */ import net.minecraft.entity.mob.ZombifiedPiglinEntity;
/*      */ import net.minecraft.entity.passive.AllayEntity;
/*      */ import net.minecraft.entity.passive.ArmadilloEntity;
/*      */ import net.minecraft.entity.passive.AxolotlEntity;
/*      */ import net.minecraft.entity.passive.BatEntity;
/*      */ import net.minecraft.entity.passive.BeeEntity;
/*      */ import net.minecraft.entity.passive.CamelEntity;
/*      */ import net.minecraft.entity.passive.CatEntity;
/*      */ import net.minecraft.entity.passive.ChickenEntity;
/*      */ import net.minecraft.entity.passive.CodEntity;
/*      */ import net.minecraft.entity.passive.CowEntity;
/*      */ import net.minecraft.entity.passive.DolphinEntity;
/*      */ import net.minecraft.entity.passive.DonkeyEntity;
/*      */ import net.minecraft.entity.passive.FoxEntity;
/*      */ import net.minecraft.entity.passive.FrogEntity;
/*      */ import net.minecraft.entity.passive.GlowSquidEntity;
/*      */ import net.minecraft.entity.passive.GoatEntity;
/*      */ import net.minecraft.entity.passive.HappyGhastEntity;
/*      */ import net.minecraft.entity.passive.HorseEntity;
/*      */ import net.minecraft.entity.passive.IronGolemEntity;
/*      */ import net.minecraft.entity.passive.LlamaEntity;
/*      */ import net.minecraft.entity.passive.MooshroomEntity;
/*      */ import net.minecraft.entity.passive.MuleEntity;
/*      */ import net.minecraft.entity.passive.OcelotEntity;
/*      */ import net.minecraft.entity.passive.PandaEntity;
/*      */ import net.minecraft.entity.passive.ParrotEntity;
/*      */ import net.minecraft.entity.passive.PigEntity;
/*      */ import net.minecraft.entity.passive.PolarBearEntity;
/*      */ import net.minecraft.entity.passive.PufferfishEntity;
/*      */ import net.minecraft.entity.passive.RabbitEntity;
/*      */ import net.minecraft.entity.passive.SalmonEntity;
/*      */ import net.minecraft.entity.passive.SheepEntity;
/*      */ import net.minecraft.entity.passive.SnifferEntity;
/*      */ import net.minecraft.entity.passive.SnowGolemEntity;
/*      */ import net.minecraft.entity.passive.SquidEntity;
/*      */ import net.minecraft.entity.passive.StriderEntity;
/*      */ import net.minecraft.entity.passive.TadpoleEntity;
/*      */ import net.minecraft.entity.passive.TraderLlamaEntity;
/*      */ import net.minecraft.entity.passive.TropicalFishEntity;
/*      */ import net.minecraft.entity.passive.TurtleEntity;
/*      */ import net.minecraft.entity.passive.VillagerEntity;
/*      */ import net.minecraft.entity.passive.WanderingTraderEntity;
/*      */ import net.minecraft.entity.passive.WolfEntity;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.entity.projectile.ArrowEntity;
/*      */ import net.minecraft.entity.projectile.BreezeWindChargeEntity;
/*      */ import net.minecraft.entity.projectile.DragonFireballEntity;
/*      */ import net.minecraft.entity.projectile.FireballEntity;
/*      */ import net.minecraft.entity.projectile.FireworkRocketEntity;
/*      */ import net.minecraft.entity.projectile.FishingBobberEntity;
/*      */ import net.minecraft.entity.projectile.LlamaSpitEntity;
/*      */ import net.minecraft.entity.projectile.ShulkerBulletEntity;
/*      */ import net.minecraft.entity.projectile.SmallFireballEntity;
/*      */ import net.minecraft.entity.projectile.SpectralArrowEntity;
/*      */ import net.minecraft.entity.projectile.TridentEntity;
/*      */ import net.minecraft.entity.projectile.WindChargeEntity;
/*      */ import net.minecraft.entity.projectile.WitherSkullEntity;
/*      */ import net.minecraft.entity.projectile.thrown.EggEntity;
/*      */ import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
/*      */ import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
/*      */ import net.minecraft.entity.projectile.thrown.LingeringPotionEntity;
/*      */ import net.minecraft.entity.projectile.thrown.SnowballEntity;
/*      */ import net.minecraft.entity.projectile.thrown.SplashPotionEntity;
/*      */ import net.minecraft.entity.vehicle.BoatEntity;
/*      */ import net.minecraft.entity.vehicle.ChestBoatEntity;
/*      */ import net.minecraft.entity.vehicle.ChestMinecartEntity;
/*      */ import net.minecraft.entity.vehicle.ChestRaftEntity;
/*      */ import net.minecraft.entity.vehicle.CommandBlockMinecartEntity;
/*      */ import net.minecraft.entity.vehicle.FurnaceMinecartEntity;
/*      */ import net.minecraft.entity.vehicle.HopperMinecartEntity;
/*      */ import net.minecraft.entity.vehicle.MinecartEntity;
/*      */ import net.minecraft.entity.vehicle.RaftEntity;
/*      */ import net.minecraft.entity.vehicle.SpawnerMinecartEntity;
/*      */ import net.minecraft.entity.vehicle.TntMinecartEntity;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.loot.LootTable;
/*      */ import net.minecraft.nbt.NbtCompound;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.registry.Registry;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeyedValue;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.entry.RegistryEntryList;
/*      */ import net.minecraft.registry.tag.TagKey;
/*      */ import net.minecraft.resource.featuretoggle.FeatureFlag;
/*      */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*      */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*      */ import net.minecraft.resource.featuretoggle.ToggleableFeature;
/*      */ import net.minecraft.server.MinecraftServer;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.storage.NbtReadView;
/*      */ import net.minecraft.storage.ReadView;
/*      */ import net.minecraft.text.Text;
/*      */ import net.minecraft.util.ErrorReporter;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.TypeFilter;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.shape.VoxelShape;
/*      */ import net.minecraft.util.shape.VoxelShapes;
/*      */ import net.minecraft.world.ServerWorldAccess;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldView;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ public class EntityType<T extends Entity>
/*      */   implements ToggleableFeature, TypeFilter<Entity, T>
/*      */ {
/*  190 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final Codec<EntityType<?>> CODEC = Registries.ENTITY_TYPE.getCodec(); public static final EntityType<BoatEntity> ACACIA_BOAT = register("acacia_boat", Builder.<BoatEntity>create(getBoatFactory(() -> Items.ACACIA_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  198 */   public static final EntityType<ChestBoatEntity> ACACIA_CHEST_BOAT = register("acacia_chest_boat", Builder.<ChestBoatEntity>create(getChestBoatFactory(() -> Items.ACACIA_CHEST_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10)); public static final EntityType<AllayEntity> ALLAY = register("allay", Builder.<AllayEntity>create(AllayEntity::new, SpawnGroup.CREATURE).dimensions(0.35F, 0.6F).eyeHeight(0.36F).vehicleAttachment(0.04F).maxTrackingRange(8).trackingTickInterval(2)); public static final EntityType<AreaEffectCloudEntity> AREA_EFFECT_CLOUD = register("area_effect_cloud", Builder.<AreaEffectCloudEntity>create(AreaEffectCloudEntity::new, SpawnGroup.MISC).dropsNothing().makeFireImmune().dimensions(6.0F, 0.5F).maxTrackingRange(10).trackingTickInterval(2147483647)); public static final EntityType<ArmadilloEntity> ARMADILLO = register("armadillo", Builder.<ArmadilloEntity>create(ArmadilloEntity::new, SpawnGroup.CREATURE).dimensions(0.7F, 0.65F).eyeHeight(0.26F).maxTrackingRange(10)); public static final EntityType<ArmorStandEntity> ARMOR_STAND = register("armor_stand", Builder.<ArmorStandEntity>create(ArmorStandEntity::new, SpawnGroup.MISC).dimensions(0.5F, 1.975F).eyeHeight(1.7775F).maxTrackingRange(10)); public static final EntityType<ArrowEntity> ARROW = register("arrow", Builder.<ArrowEntity>create(ArrowEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.5F, 0.5F).eyeHeight(0.13F).maxTrackingRange(4).trackingTickInterval(20)); public static final EntityType<AxolotlEntity> AXOLOTL = register("axolotl", Builder.<AxolotlEntity>create(AxolotlEntity::new, SpawnGroup.AXOLOTLS).dimensions(0.75F, 0.42F).eyeHeight(0.2751F).maxTrackingRange(10));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  243 */   public static final EntityType<ChestRaftEntity> BAMBOO_CHEST_RAFT = register("bamboo_chest_raft", Builder.<ChestRaftEntity>create(getChestRaftFactory(() -> Items.BAMBOO_CHEST_RAFT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  251 */   public static final EntityType<RaftEntity> BAMBOO_RAFT = register("bamboo_raft", Builder.<RaftEntity>create(getRaftFactory(() -> Items.BAMBOO_RAFT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10)); public static final EntityType<BatEntity> BAT = register("bat", Builder.<BatEntity>create(BatEntity::new, SpawnGroup.AMBIENT).dimensions(0.5F, 0.9F).eyeHeight(0.45F).maxTrackingRange(5)); public static final EntityType<BeeEntity> BEE = register("bee", Builder.<BeeEntity>create(BeeEntity::new, SpawnGroup.CREATURE).dimensions(0.7F, 0.6F).eyeHeight(0.3F).maxTrackingRange(8));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  265 */   public static final EntityType<BoatEntity> BIRCH_BOAT = register("birch_boat", Builder.<BoatEntity>create(getBoatFactory(() -> Items.BIRCH_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  273 */   public static final EntityType<ChestBoatEntity> BIRCH_CHEST_BOAT = register("birch_chest_boat", Builder.<ChestBoatEntity>create(getChestBoatFactory(() -> Items.BIRCH_CHEST_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10)); public static final EntityType<BlazeEntity> BLAZE = register("blaze", Builder.<BlazeEntity>create(BlazeEntity::new, SpawnGroup.MONSTER).makeFireImmune().dimensions(0.6F, 1.8F).maxTrackingRange(8)); public static final EntityType<DisplayEntity.BlockDisplayEntity> BLOCK_DISPLAY = register("block_display", Builder.<DisplayEntity.BlockDisplayEntity>create(net.minecraft.entity.decoration.DisplayEntity.BlockDisplayEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.0F, 0.0F).maxTrackingRange(10).trackingTickInterval(1)); public static final EntityType<BoggedEntity> BOGGED = register("bogged", Builder.<BoggedEntity>create(BoggedEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.99F).eyeHeight(1.74F).vehicleAttachment(-0.7F).maxTrackingRange(8)); public static final EntityType<BreezeEntity> BREEZE = register("breeze", Builder.<BreezeEntity>create(BreezeEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.77F).eyeHeight(1.3452F).maxTrackingRange(10)); public static final EntityType<BreezeWindChargeEntity> BREEZE_WIND_CHARGE = register("breeze_wind_charge", Builder.<BreezeWindChargeEntity>create(BreezeWindChargeEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.3125F, 0.3125F).eyeHeight(0.0F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<CamelEntity> CAMEL = register("camel", Builder.<CamelEntity>create(CamelEntity::new, SpawnGroup.CREATURE).dimensions(1.7F, 2.375F).eyeHeight(2.275F).maxTrackingRange(10)); public static final EntityType<CatEntity> CAT = register("cat", Builder.<CatEntity>create(CatEntity::new, SpawnGroup.CREATURE).dimensions(0.6F, 0.7F).eyeHeight(0.35F).passengerAttachments(new float[] { 0.5125F }).maxTrackingRange(8)); public static final EntityType<CaveSpiderEntity> CAVE_SPIDER = register("cave_spider", Builder.<CaveSpiderEntity>create(CaveSpiderEntity::new, SpawnGroup.MONSTER).dimensions(0.7F, 0.5F).eyeHeight(0.45F).maxTrackingRange(8));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  318 */   public static final EntityType<BoatEntity> CHERRY_BOAT = register("cherry_boat", Builder.<BoatEntity>create(getBoatFactory(() -> Items.CHERRY_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  326 */   public static final EntityType<ChestBoatEntity> CHERRY_CHEST_BOAT = register("cherry_chest_boat", Builder.<ChestBoatEntity>create(getChestBoatFactory(() -> Items.CHERRY_CHEST_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10)); public static final EntityType<ChestMinecartEntity> CHEST_MINECART = register("chest_minecart", Builder.<ChestMinecartEntity>create(ChestMinecartEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.98F, 0.7F).passengerAttachments(new float[] { 0.1875F }).maxTrackingRange(8)); public static final EntityType<ChickenEntity> CHICKEN = register("chicken", Builder.<ChickenEntity>create(ChickenEntity::new, SpawnGroup.CREATURE).dimensions(0.4F, 0.7F).eyeHeight(0.644F).passengerAttachments(new Vec3d[] { new Vec3d(0.0D, 0.7D, -0.1D) }).maxTrackingRange(10)); public static final EntityType<CodEntity> COD = register("cod", Builder.<CodEntity>create(CodEntity::new, SpawnGroup.WATER_AMBIENT).dimensions(0.5F, 0.3F).eyeHeight(0.195F).maxTrackingRange(4)); public static final EntityType<CommandBlockMinecartEntity> COMMAND_BLOCK_MINECART = register("command_block_minecart", Builder.<CommandBlockMinecartEntity>create(CommandBlockMinecartEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.98F, 0.7F).passengerAttachments(new float[] { 0.1875F }).maxTrackingRange(8)); public static final EntityType<CowEntity> COW = register("cow", Builder.<CowEntity>create(CowEntity::new, SpawnGroup.CREATURE).dimensions(0.9F, 1.4F).eyeHeight(1.3F).passengerAttachments(new float[] { 1.36875F }).maxTrackingRange(10)); public static final EntityType<CreakingEntity> CREAKING = register("creaking", Builder.<CreakingEntity>create(CreakingEntity::new, SpawnGroup.MONSTER).dimensions(0.9F, 2.7F).eyeHeight(2.3F).maxTrackingRange(8)); public static final EntityType<CreeperEntity> CREEPER = register("creeper", Builder.<CreeperEntity>create(CreeperEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.7F).maxTrackingRange(8));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  367 */   public static final EntityType<BoatEntity> DARK_OAK_BOAT = register("dark_oak_boat", Builder.<BoatEntity>create(getBoatFactory(() -> Items.DARK_OAK_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  375 */   public static final EntityType<ChestBoatEntity> DARK_OAK_CHEST_BOAT = register("dark_oak_chest_boat", Builder.<ChestBoatEntity>create(getChestBoatFactory(() -> Items.DARK_OAK_CHEST_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10)); public static final EntityType<DolphinEntity> DOLPHIN = register("dolphin", Builder.<DolphinEntity>create(DolphinEntity::new, SpawnGroup.WATER_CREATURE).dimensions(0.9F, 0.6F).eyeHeight(0.3F)); public static final EntityType<DonkeyEntity> DONKEY = register("donkey", Builder.<DonkeyEntity>create(DonkeyEntity::new, SpawnGroup.CREATURE).dimensions(1.3964844F, 1.5F).eyeHeight(1.425F).passengerAttachments(new float[] { 1.1125F }).maxTrackingRange(10)); public static final EntityType<DragonFireballEntity> DRAGON_FIREBALL = register("dragon_fireball", Builder.<DragonFireballEntity>create(DragonFireballEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(1.0F, 1.0F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<DrownedEntity> DROWNED = register("drowned", Builder.<DrownedEntity>create(DrownedEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).eyeHeight(1.74F).passengerAttachments(new float[] { 2.0125F }).vehicleAttachment(-0.7F).maxTrackingRange(8)); public static final EntityType<EggEntity> EGG = register("egg", Builder.<EggEntity>create(EggEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<ElderGuardianEntity> ELDER_GUARDIAN = register("elder_guardian", Builder.<ElderGuardianEntity>create(ElderGuardianEntity::new, SpawnGroup.MONSTER).dimensions(1.9975F, 1.9975F).eyeHeight(0.99875F).passengerAttachments(new float[] { 2.350625F }).maxTrackingRange(10)); public static final EntityType<EndermanEntity> ENDERMAN = register("enderman", Builder.<EndermanEntity>create(EndermanEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 2.9F).eyeHeight(2.55F).passengerAttachments(new float[] { 2.80625F }).maxTrackingRange(8)); public static final EntityType<EndermiteEntity> ENDERMITE = register("endermite", Builder.<EndermiteEntity>create(EndermiteEntity::new, SpawnGroup.MONSTER).dimensions(0.4F, 0.3F).eyeHeight(0.13F).passengerAttachments(new float[] { 0.2375F }).maxTrackingRange(8)); public static final EntityType<EnderDragonEntity> ENDER_DRAGON = register("ender_dragon", Builder.<EnderDragonEntity>create(EnderDragonEntity::new, SpawnGroup.MONSTER).makeFireImmune().dimensions(16.0F, 8.0F).passengerAttachments(new float[] { 3.0F }).maxTrackingRange(10)); public static final EntityType<EnderPearlEntity> ENDER_PEARL = register("ender_pearl", Builder.<EnderPearlEntity>create(EnderPearlEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<EndCrystalEntity> END_CRYSTAL = register("end_crystal", Builder.<EndCrystalEntity>create(EndCrystalEntity::new, SpawnGroup.MISC).dropsNothing().makeFireImmune().dimensions(2.0F, 2.0F).maxTrackingRange(16).trackingTickInterval(2147483647)); public static final EntityType<EvokerEntity> EVOKER = register("evoker", Builder.<EvokerEntity>create(EvokerEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).passengerAttachments(new float[] { 2.0F }).vehicleAttachment(-0.6F).maxTrackingRange(8)); public static final EntityType<EvokerFangsEntity> EVOKER_FANGS = register("evoker_fangs", Builder.<EvokerFangsEntity>create(EvokerFangsEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.5F, 0.8F).maxTrackingRange(6).trackingTickInterval(2)); public static final EntityType<ExperienceBottleEntity> EXPERIENCE_BOTTLE = register("experience_bottle", Builder.<ExperienceBottleEntity>create(ExperienceBottleEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<ExperienceOrbEntity> EXPERIENCE_ORB = register("experience_orb", Builder.<ExperienceOrbEntity>create(ExperienceOrbEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.5F, 0.5F).maxTrackingRange(6).trackingTickInterval(20)); public static final EntityType<EyeOfEnderEntity> EYE_OF_ENDER = register("eye_of_ender", Builder.<EyeOfEnderEntity>create(EyeOfEnderEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(4)); public static final EntityType<FallingBlockEntity> FALLING_BLOCK = register("falling_block", Builder.<FallingBlockEntity>create(FallingBlockEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.98F, 0.98F).maxTrackingRange(10).trackingTickInterval(20)); public static final EntityType<FireballEntity> FIREBALL = register("fireball", Builder.<FireballEntity>create(FireballEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(1.0F, 1.0F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<FireworkRocketEntity> FIREWORK_ROCKET = register("firework_rocket", Builder.<FireworkRocketEntity>create(FireworkRocketEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<FoxEntity> FOX = register("fox", Builder.<FoxEntity>create(FoxEntity::new, SpawnGroup.CREATURE).dimensions(0.6F, 0.7F).eyeHeight(0.4F).passengerAttachments(new Vec3d[] { new Vec3d(0.0D, 0.6375D, -0.25D) }).maxTrackingRange(8).allowSpawningInside(new Block[] { Blocks.SWEET_BERRY_BUSH })); public static final EntityType<FrogEntity> FROG = register("frog", Builder.<FrogEntity>create(FrogEntity::new, SpawnGroup.CREATURE).dimensions(0.5F, 0.5F).passengerAttachments(new Vec3d[] { new Vec3d(0.0D, 0.375D, -0.25D) }).maxTrackingRange(10)); public static final EntityType<FurnaceMinecartEntity> FURNACE_MINECART = register("furnace_minecart", Builder.<FurnaceMinecartEntity>create(FurnaceMinecartEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.98F, 0.7F).passengerAttachments(new float[] { 0.1875F }).maxTrackingRange(8)); public static final EntityType<GhastEntity> GHAST = register("ghast", Builder.<GhastEntity>create(GhastEntity::new, SpawnGroup.MONSTER).makeFireImmune().dimensions(4.0F, 4.0F).eyeHeight(2.6F).passengerAttachments(new float[] { 4.0625F }).vehicleAttachment(0.5F).maxTrackingRange(10)); public static final EntityType<HappyGhastEntity> HAPPY_GHAST = register("happy_ghast", Builder.<HappyGhastEntity>create(HappyGhastEntity::new, SpawnGroup.CREATURE).dimensions(4.0F, 4.0F).eyeHeight(2.6F).passengerAttachments(new Vec3d[] { new Vec3d(0.0D, 4.0D, 1.7D), new Vec3d(-1.7D, 4.0D, 0.0D), new Vec3d(0.0D, 4.0D, -1.7D), new Vec3d(1.7D, 4.0D, 0.0D) }).vehicleAttachment(0.5F).maxTrackingRange(10)); public static final EntityType<GiantEntity> GIANT = register("giant", Builder.<GiantEntity>create(GiantEntity::new, SpawnGroup.MONSTER).dimensions(3.6F, 12.0F).eyeHeight(10.44F).vehicleAttachment(-3.75F).maxTrackingRange(10)); public static final EntityType<GlowItemFrameEntity> GLOW_ITEM_FRAME = register("glow_item_frame", Builder.<GlowItemFrameEntity>create(GlowItemFrameEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.5F, 0.5F).eyeHeight(0.0F).maxTrackingRange(10).trackingTickInterval(2147483647)); public static final EntityType<GlowSquidEntity> GLOW_SQUID = register("glow_squid", Builder.<GlowSquidEntity>create(GlowSquidEntity::new, SpawnGroup.UNDERGROUND_WATER_CREATURE).dimensions(0.8F, 0.8F).eyeHeight(0.4F).maxTrackingRange(10)); public static final EntityType<GoatEntity> GOAT = register("goat", Builder.<GoatEntity>create(GoatEntity::new, SpawnGroup.CREATURE).dimensions(0.9F, 1.3F).passengerAttachments(new float[] { 1.1125F }).maxTrackingRange(10)); public static final EntityType<GuardianEntity> GUARDIAN = register("guardian", Builder.<GuardianEntity>create(GuardianEntity::new, SpawnGroup.MONSTER).dimensions(0.85F, 0.85F).eyeHeight(0.425F).passengerAttachments(new float[] { 0.975F }).maxTrackingRange(8)); public static final EntityType<HoglinEntity> HOGLIN = register("hoglin", Builder.<HoglinEntity>create(HoglinEntity::new, SpawnGroup.MONSTER).dimensions(1.3964844F, 1.4F).passengerAttachments(new float[] { 1.49375F }).maxTrackingRange(8)); public static final EntityType<HopperMinecartEntity> HOPPER_MINECART = register("hopper_minecart", Builder.<HopperMinecartEntity>create(HopperMinecartEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.98F, 0.7F).passengerAttachments(new float[] { 0.1875F }).maxTrackingRange(8)); public static final EntityType<HorseEntity> HORSE = register("horse", Builder.<HorseEntity>create(HorseEntity::new, SpawnGroup.CREATURE).dimensions(1.3964844F, 1.6F).eyeHeight(1.52F).passengerAttachments(new float[] { 1.44375F }).maxTrackingRange(10)); public static final EntityType<HuskEntity> HUSK = register("husk", Builder.<HuskEntity>create(HuskEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).eyeHeight(1.74F).passengerAttachments(new float[] { 2.075F }).vehicleAttachment(-0.7F).maxTrackingRange(8)); public static final EntityType<IllusionerEntity> ILLUSIONER = register("illusioner", Builder.<IllusionerEntity>create(IllusionerEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).passengerAttachments(new float[] { 2.0F }).vehicleAttachment(-0.6F).maxTrackingRange(8)); public static final EntityType<InteractionEntity> INTERACTION = register("interaction", Builder.<InteractionEntity>create(InteractionEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.0F, 0.0F).maxTrackingRange(10)); public static final EntityType<IronGolemEntity> IRON_GOLEM = register("iron_golem", Builder.<IronGolemEntity>create(IronGolemEntity::new, SpawnGroup.MISC).dimensions(1.4F, 2.7F).maxTrackingRange(10)); public static final EntityType<ItemEntity> ITEM = register("item", Builder.<ItemEntity>create(ItemEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.25F, 0.25F).eyeHeight(0.2125F).maxTrackingRange(6).trackingTickInterval(20)); public static final EntityType<DisplayEntity.ItemDisplayEntity> ITEM_DISPLAY = register("item_display", Builder.<DisplayEntity.ItemDisplayEntity>create(net.minecraft.entity.decoration.DisplayEntity.ItemDisplayEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.0F, 0.0F).maxTrackingRange(10).trackingTickInterval(1)); public static final EntityType<ItemFrameEntity> ITEM_FRAME = register("item_frame", Builder.<ItemFrameEntity>create(ItemFrameEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.5F, 0.5F).eyeHeight(0.0F).maxTrackingRange(10).trackingTickInterval(2147483647));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  659 */   public static final EntityType<BoatEntity> JUNGLE_BOAT = register("jungle_boat", Builder.<BoatEntity>create(getBoatFactory(() -> Items.JUNGLE_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  667 */   public static final EntityType<ChestBoatEntity> JUNGLE_CHEST_BOAT = register("jungle_chest_boat", Builder.<ChestBoatEntity>create(getChestBoatFactory(() -> Items.JUNGLE_CHEST_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10)); public static final EntityType<LeashKnotEntity> LEASH_KNOT = register("leash_knot", Builder.<LeashKnotEntity>create(LeashKnotEntity::new, SpawnGroup.MISC).dropsNothing().disableSaving().dimensions(0.375F, 0.5F).eyeHeight(0.0625F).maxTrackingRange(10).trackingTickInterval(2147483647)); public static final EntityType<LightningEntity> LIGHTNING_BOLT = register("lightning_bolt", Builder.<LightningEntity>create(LightningEntity::new, SpawnGroup.MISC).dropsNothing().disableSaving().dimensions(0.0F, 0.0F).maxTrackingRange(16).trackingTickInterval(2147483647)); public static final EntityType<LlamaEntity> LLAMA = register("llama", Builder.<LlamaEntity>create(LlamaEntity::new, SpawnGroup.CREATURE).dimensions(0.9F, 1.87F).eyeHeight(1.7765F).passengerAttachments(new Vec3d[] { new Vec3d(0.0D, 1.37D, -0.3D) }).maxTrackingRange(10)); public static final EntityType<LlamaSpitEntity> LLAMA_SPIT = register("llama_spit", Builder.<LlamaSpitEntity>create(LlamaSpitEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<MagmaCubeEntity> MAGMA_CUBE = register("magma_cube", Builder.<MagmaCubeEntity>create(MagmaCubeEntity::new, SpawnGroup.MONSTER).makeFireImmune().dimensions(0.52F, 0.52F).eyeHeight(0.325F).spawnBoxScale(4.0F).maxTrackingRange(8));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  719 */   public static final EntityType<BoatEntity> MANGROVE_BOAT = register("mangrove_boat", Builder.<BoatEntity>create(getBoatFactory(() -> Items.MANGROVE_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  727 */   public static final EntityType<ChestBoatEntity> MANGROVE_CHEST_BOAT = register("mangrove_chest_boat", Builder.<ChestBoatEntity>create(getChestBoatFactory(() -> Items.MANGROVE_CHEST_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10)); public static final EntityType<MarkerEntity> MARKER = register("marker", Builder.<MarkerEntity>create(MarkerEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.0F, 0.0F).maxTrackingRange(0)); public static final EntityType<MinecartEntity> MINECART = register("minecart", Builder.<MinecartEntity>create(MinecartEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.98F, 0.7F).passengerAttachments(new float[] { 0.1875F }).maxTrackingRange(8)); public static final EntityType<MooshroomEntity> MOOSHROOM = register("mooshroom", Builder.<MooshroomEntity>create(MooshroomEntity::new, SpawnGroup.CREATURE).dimensions(0.9F, 1.4F).eyeHeight(1.3F).passengerAttachments(new float[] { 1.36875F }).maxTrackingRange(10)); public static final EntityType<MuleEntity> MULE = register("mule", Builder.<MuleEntity>create(MuleEntity::new, SpawnGroup.CREATURE).dimensions(1.3964844F, 1.6F).eyeHeight(1.52F).passengerAttachments(new float[] { 1.2125F }).maxTrackingRange(8));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  758 */   public static final EntityType<BoatEntity> OAK_BOAT = register("oak_boat", Builder.<BoatEntity>create(getBoatFactory(() -> Items.OAK_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  766 */   public static final EntityType<ChestBoatEntity> OAK_CHEST_BOAT = register("oak_chest_boat", Builder.<ChestBoatEntity>create(getChestBoatFactory(() -> Items.OAK_CHEST_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10)); public static final EntityType<OcelotEntity> OCELOT = register("ocelot", Builder.<OcelotEntity>create(OcelotEntity::new, SpawnGroup.CREATURE).dimensions(0.6F, 0.7F).passengerAttachments(new float[] { 0.6375F }).maxTrackingRange(10)); public static final EntityType<OminousItemSpawnerEntity> OMINOUS_ITEM_SPAWNER = register("ominous_item_spawner", Builder.<OminousItemSpawnerEntity>create(OminousItemSpawnerEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.25F, 0.25F).maxTrackingRange(8)); public static final EntityType<PaintingEntity> PAINTING = register("painting", Builder.<PaintingEntity>create(PaintingEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.5F, 0.5F).maxTrackingRange(10).trackingTickInterval(2147483647));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  788 */   public static final EntityType<BoatEntity> PALE_OAK_BOAT = register("pale_oak_boat", Builder.<BoatEntity>create(getBoatFactory(() -> Items.PALE_OAK_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  796 */   public static final EntityType<ChestBoatEntity> PALE_OAK_CHEST_BOAT = register("pale_oak_chest_boat", Builder.<ChestBoatEntity>create(getChestBoatFactory(() -> Items.PALE_OAK_CHEST_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10)); public static final EntityType<PandaEntity> PANDA = register("panda", Builder.<PandaEntity>create(PandaEntity::new, SpawnGroup.CREATURE).dimensions(1.3F, 1.25F).maxTrackingRange(10)); public static final EntityType<ParrotEntity> PARROT = register("parrot", Builder.<ParrotEntity>create(ParrotEntity::new, SpawnGroup.CREATURE).dimensions(0.5F, 0.9F).eyeHeight(0.54F).passengerAttachments(new float[] { 0.4625F }).maxTrackingRange(8)); public static final EntityType<PhantomEntity> PHANTOM = register("phantom", Builder.<PhantomEntity>create(PhantomEntity::new, SpawnGroup.MONSTER).dimensions(0.9F, 0.5F).eyeHeight(0.175F).passengerAttachments(new float[] { 0.3375F }).vehicleAttachment(-0.125F).maxTrackingRange(8)); public static final EntityType<PigEntity> PIG = register("pig", Builder.<PigEntity>create(PigEntity::new, SpawnGroup.CREATURE).dimensions(0.9F, 0.9F).passengerAttachments(new float[] { 0.86875F }).maxTrackingRange(10)); public static final EntityType<PiglinEntity> PIGLIN = register("piglin", Builder.<PiglinEntity>create(PiglinEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).eyeHeight(1.79F).passengerAttachments(new float[] { 2.0125F }).vehicleAttachment(-0.7F).maxTrackingRange(8)); public static final EntityType<PiglinBruteEntity> PIGLIN_BRUTE = register("piglin_brute", Builder.<PiglinBruteEntity>create(PiglinBruteEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).eyeHeight(1.79F).passengerAttachments(new float[] { 2.0125F }).vehicleAttachment(-0.7F).maxTrackingRange(8)); public static final EntityType<PillagerEntity> PILLAGER = register("pillager", Builder.<PillagerEntity>create(PillagerEntity::new, SpawnGroup.MONSTER).spawnableFarFromPlayer().dimensions(0.6F, 1.95F).passengerAttachments(new float[] { 2.0F }).vehicleAttachment(-0.6F).maxTrackingRange(8)); public static final EntityType<PolarBearEntity> POLAR_BEAR = register("polar_bear", Builder.<PolarBearEntity>create(PolarBearEntity::new, SpawnGroup.CREATURE).allowSpawningInside(new Block[] { Blocks.POWDER_SNOW }).dimensions(1.4F, 1.4F).maxTrackingRange(10)); public static final EntityType<SplashPotionEntity> SPLASH_POTION = register("splash_potion", Builder.<SplashPotionEntity>create(SplashPotionEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<LingeringPotionEntity> LINGERING_POTION = register("lingering_potion", Builder.<LingeringPotionEntity>create(LingeringPotionEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<PufferfishEntity> PUFFERFISH = register("pufferfish", Builder.<PufferfishEntity>create(PufferfishEntity::new, SpawnGroup.WATER_AMBIENT).dimensions(0.7F, 0.7F).eyeHeight(0.455F).maxTrackingRange(4)); public static final EntityType<RabbitEntity> RABBIT = register("rabbit", Builder.<RabbitEntity>create(RabbitEntity::new, SpawnGroup.CREATURE).dimensions(0.4F, 0.5F).maxTrackingRange(8)); public static final EntityType<RavagerEntity> RAVAGER = register("ravager", Builder.<RavagerEntity>create(RavagerEntity::new, SpawnGroup.MONSTER).dimensions(1.95F, 2.2F).passengerAttachments(new Vec3d[] { new Vec3d(0.0D, 2.2625D, -0.0625D) }).maxTrackingRange(10)); public static final EntityType<SalmonEntity> SALMON = register("salmon", Builder.<SalmonEntity>create(SalmonEntity::new, SpawnGroup.WATER_AMBIENT).dimensions(0.7F, 0.4F).eyeHeight(0.26F).maxTrackingRange(4)); public static final EntityType<SheepEntity> SHEEP = register("sheep", Builder.<SheepEntity>create(SheepEntity::new, SpawnGroup.CREATURE).dimensions(0.9F, 1.3F).eyeHeight(1.235F).passengerAttachments(new float[] { 1.2375F }).maxTrackingRange(10)); public static final EntityType<ShulkerEntity> SHULKER = register("shulker", Builder.<ShulkerEntity>create(ShulkerEntity::new, SpawnGroup.MONSTER).makeFireImmune().spawnableFarFromPlayer().dimensions(1.0F, 1.0F).eyeHeight(0.5F).maxTrackingRange(10)); public static final EntityType<ShulkerBulletEntity> SHULKER_BULLET = register("shulker_bullet", Builder.<ShulkerBulletEntity>create(ShulkerBulletEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.3125F, 0.3125F).maxTrackingRange(8)); public static final EntityType<SilverfishEntity> SILVERFISH = register("silverfish", Builder.<SilverfishEntity>create(SilverfishEntity::new, SpawnGroup.MONSTER).dimensions(0.4F, 0.3F).eyeHeight(0.13F).passengerAttachments(new float[] { 0.2375F }).maxTrackingRange(8)); public static final EntityType<SkeletonEntity> SKELETON = register("skeleton", Builder.<SkeletonEntity>create(SkeletonEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.99F).eyeHeight(1.74F).vehicleAttachment(-0.7F).maxTrackingRange(8)); public static final EntityType<SkeletonHorseEntity> SKELETON_HORSE = register("skeleton_horse", Builder.<SkeletonHorseEntity>create(SkeletonHorseEntity::new, SpawnGroup.CREATURE).dimensions(1.3964844F, 1.6F).eyeHeight(1.52F).passengerAttachments(new float[] { 1.31875F }).maxTrackingRange(10)); public static final EntityType<SlimeEntity> SLIME = register("slime", Builder.<SlimeEntity>create(SlimeEntity::new, SpawnGroup.MONSTER).dimensions(0.52F, 0.52F).eyeHeight(0.325F).spawnBoxScale(4.0F).maxTrackingRange(10)); public static final EntityType<SmallFireballEntity> SMALL_FIREBALL = register("small_fireball", Builder.<SmallFireballEntity>create(SmallFireballEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.3125F, 0.3125F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<SnifferEntity> SNIFFER = register("sniffer", Builder.<SnifferEntity>create(SnifferEntity::new, SpawnGroup.CREATURE).dimensions(1.9F, 1.75F).eyeHeight(1.05F).passengerAttachments(new float[] { 2.09375F }).nameTagAttachment(2.05F).maxTrackingRange(10)); public static final EntityType<SnowballEntity> SNOWBALL = register("snowball", Builder.<SnowballEntity>create(SnowballEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<SnowGolemEntity> SNOW_GOLEM = register("snow_golem", Builder.<SnowGolemEntity>create(SnowGolemEntity::new, SpawnGroup.MISC).allowSpawningInside(new Block[] { Blocks.POWDER_SNOW }).dimensions(0.7F, 1.9F).eyeHeight(1.7F).maxTrackingRange(8)); public static final EntityType<SpawnerMinecartEntity> SPAWNER_MINECART = register("spawner_minecart", Builder.<SpawnerMinecartEntity>create(SpawnerMinecartEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.98F, 0.7F).passengerAttachments(new float[] { 0.1875F }).maxTrackingRange(8)); public static final EntityType<SpectralArrowEntity> SPECTRAL_ARROW = register("spectral_arrow", Builder.<SpectralArrowEntity>create(SpectralArrowEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.5F, 0.5F).eyeHeight(0.13F).maxTrackingRange(4).trackingTickInterval(20)); public static final EntityType<SpiderEntity> SPIDER = register("spider", Builder.<SpiderEntity>create(SpiderEntity::new, SpawnGroup.MONSTER).dimensions(1.4F, 0.9F).eyeHeight(0.65F).passengerAttachments(new float[] { 0.765F }).maxTrackingRange(8));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  980 */   public static final EntityType<BoatEntity> SPRUCE_BOAT = register("spruce_boat", Builder.<BoatEntity>create(getBoatFactory(() -> Items.SPRUCE_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  988 */   public static final EntityType<ChestBoatEntity> SPRUCE_CHEST_BOAT = register("spruce_chest_boat", Builder.<ChestBoatEntity>create(getChestBoatFactory(() -> Items.SPRUCE_CHEST_BOAT), SpawnGroup.MISC).dropsNothing().dimensions(1.375F, 0.5625F).eyeHeight(0.5625F).maxTrackingRange(10)); public static final EntityType<SquidEntity> SQUID = register("squid", Builder.<SquidEntity>create(SquidEntity::new, SpawnGroup.WATER_CREATURE).dimensions(0.8F, 0.8F).eyeHeight(0.4F).maxTrackingRange(8)); public static final EntityType<StrayEntity> STRAY = register("stray", Builder.<StrayEntity>create(StrayEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.99F).eyeHeight(1.74F).vehicleAttachment(-0.7F).allowSpawningInside(new Block[] { Blocks.POWDER_SNOW }).maxTrackingRange(8)); public static final EntityType<StriderEntity> STRIDER = register("strider", Builder.<StriderEntity>create(StriderEntity::new, SpawnGroup.CREATURE).makeFireImmune().dimensions(0.9F, 1.7F).maxTrackingRange(10)); public static final EntityType<TadpoleEntity> TADPOLE = register("tadpole", Builder.<TadpoleEntity>create(TadpoleEntity::new, SpawnGroup.CREATURE).dimensions(0.4F, 0.3F).eyeHeight(0.19500001F).maxTrackingRange(10)); public static final EntityType<DisplayEntity.TextDisplayEntity> TEXT_DISPLAY = register("text_display", Builder.<DisplayEntity.TextDisplayEntity>create(net.minecraft.entity.decoration.DisplayEntity.TextDisplayEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.0F, 0.0F).maxTrackingRange(10).trackingTickInterval(1)); public static final EntityType<TntEntity> TNT = register("tnt", Builder.<TntEntity>create(TntEntity::new, SpawnGroup.MISC).dropsNothing().makeFireImmune().dimensions(0.98F, 0.98F).eyeHeight(0.15F).maxTrackingRange(10).trackingTickInterval(10)); public static final EntityType<TntMinecartEntity> TNT_MINECART = register("tnt_minecart", Builder.<TntMinecartEntity>create(TntMinecartEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.98F, 0.7F).passengerAttachments(new float[] { 0.1875F }).maxTrackingRange(8)); public static final EntityType<TraderLlamaEntity> TRADER_LLAMA = register("trader_llama", Builder.<TraderLlamaEntity>create(TraderLlamaEntity::new, SpawnGroup.CREATURE).dimensions(0.9F, 1.87F).eyeHeight(1.7765F).passengerAttachments(new Vec3d[] { new Vec3d(0.0D, 1.37D, -0.3D) }).maxTrackingRange(10)); public static final EntityType<TridentEntity> TRIDENT = register("trident", Builder.<TridentEntity>create(TridentEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.5F, 0.5F).eyeHeight(0.13F).maxTrackingRange(4).trackingTickInterval(20)); public static final EntityType<TropicalFishEntity> TROPICAL_FISH = register("tropical_fish", Builder.<TropicalFishEntity>create(TropicalFishEntity::new, SpawnGroup.WATER_AMBIENT).dimensions(0.5F, 0.4F).eyeHeight(0.26F).maxTrackingRange(4)); public static final EntityType<TurtleEntity> TURTLE = register("turtle", Builder.<TurtleEntity>create(TurtleEntity::new, SpawnGroup.CREATURE).dimensions(1.2F, 0.4F).passengerAttachments(new Vec3d[] { new Vec3d(0.0D, 0.55625D, -0.25D) }).maxTrackingRange(10)); public static final EntityType<VexEntity> VEX = register("vex", Builder.<VexEntity>create(VexEntity::new, SpawnGroup.MONSTER).makeFireImmune().dimensions(0.4F, 0.8F).eyeHeight(0.51875F).passengerAttachments(new float[] { 0.7375F }).vehicleAttachment(0.04F).maxTrackingRange(8)); public static final EntityType<VillagerEntity> VILLAGER = register("villager", Builder.<VillagerEntity>create(VillagerEntity::new, SpawnGroup.MISC).dimensions(0.6F, 1.95F).eyeHeight(1.62F).maxTrackingRange(10)); public static final EntityType<VindicatorEntity> VINDICATOR = register("vindicator", Builder.<VindicatorEntity>create(VindicatorEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).passengerAttachments(new float[] { 2.0F }).vehicleAttachment(-0.6F).maxTrackingRange(8)); public static final EntityType<WanderingTraderEntity> WANDERING_TRADER = register("wandering_trader", Builder.<WanderingTraderEntity>create(WanderingTraderEntity::new, SpawnGroup.CREATURE).dimensions(0.6F, 1.95F).eyeHeight(1.62F).maxTrackingRange(10)); public static final EntityType<WardenEntity> WARDEN = register("warden", Builder.<WardenEntity>create(WardenEntity::new, SpawnGroup.MONSTER).dimensions(0.9F, 2.9F).passengerAttachments(new float[] { 3.15F }).attachment(EntityAttachmentType.WARDEN_CHEST, 0.0F, 1.6F, 0.0F).maxTrackingRange(16).makeFireImmune()); public static final EntityType<WindChargeEntity> WIND_CHARGE = register("wind_charge", Builder.<WindChargeEntity>create(WindChargeEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.3125F, 0.3125F).eyeHeight(0.0F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<WitchEntity> WITCH = register("witch", Builder.<WitchEntity>create(WitchEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).eyeHeight(1.62F).passengerAttachments(new float[] { 2.2625F }).maxTrackingRange(8)); public static final EntityType<WitherEntity> WITHER = register("wither", Builder.<WitherEntity>create(WitherEntity::new, SpawnGroup.MONSTER).makeFireImmune().allowSpawningInside(new Block[] { Blocks.WITHER_ROSE }).dimensions(0.9F, 3.5F).maxTrackingRange(10)); public static final EntityType<WitherSkeletonEntity> WITHER_SKELETON = register("wither_skeleton", Builder.<WitherSkeletonEntity>create(WitherSkeletonEntity::new, SpawnGroup.MONSTER).makeFireImmune().allowSpawningInside(new Block[] { Blocks.WITHER_ROSE }).dimensions(0.7F, 2.4F).eyeHeight(2.1F).vehicleAttachment(-0.875F).maxTrackingRange(8)); public static final EntityType<WitherSkullEntity> WITHER_SKULL = register("wither_skull", Builder.<WitherSkullEntity>create(WitherSkullEntity::new, SpawnGroup.MISC).dropsNothing().dimensions(0.3125F, 0.3125F).maxTrackingRange(4).trackingTickInterval(10)); public static final EntityType<WolfEntity> WOLF = register("wolf", Builder.<WolfEntity>create(WolfEntity::new, SpawnGroup.CREATURE).dimensions(0.6F, 0.85F).eyeHeight(0.68F).passengerAttachments(new Vec3d[] { new Vec3d(0.0D, 0.81875D, -0.0625D) }).maxTrackingRange(10)); public static final EntityType<ZoglinEntity> ZOGLIN = register("zoglin", Builder.<ZoglinEntity>create(ZoglinEntity::new, SpawnGroup.MONSTER).makeFireImmune().dimensions(1.3964844F, 1.4F).passengerAttachments(new float[] { 1.49375F }).maxTrackingRange(8)); public static final EntityType<ZombieEntity> ZOMBIE = register("zombie", Builder.<ZombieEntity>create(ZombieEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).eyeHeight(1.74F).passengerAttachments(new float[] { 2.0125F }).vehicleAttachment(-0.7F).maxTrackingRange(8)); public static final EntityType<ZombieHorseEntity> ZOMBIE_HORSE = register("zombie_horse", Builder.<ZombieHorseEntity>create(ZombieHorseEntity::new, SpawnGroup.CREATURE).dimensions(1.3964844F, 1.6F).eyeHeight(1.52F).passengerAttachments(new float[] { 1.31875F }).maxTrackingRange(10)); public static final EntityType<ZombieVillagerEntity> ZOMBIE_VILLAGER = register("zombie_villager", Builder.<ZombieVillagerEntity>create(ZombieVillagerEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).passengerAttachments(new float[] { 2.125F }).vehicleAttachment(-0.7F).eyeHeight(1.74F).maxTrackingRange(8)); public static final EntityType<ZombifiedPiglinEntity> ZOMBIFIED_PIGLIN = register("zombified_piglin", Builder.<ZombifiedPiglinEntity>create(ZombifiedPiglinEntity::new, SpawnGroup.MONSTER).makeFireImmune().dimensions(0.6F, 1.95F).eyeHeight(1.79F).passengerAttachments(new float[] { 2.0F }).vehicleAttachment(-0.7F).maxTrackingRange(8)); public static final EntityType<PlayerEntity> PLAYER = register("player", Builder.<PlayerEntity>create(SpawnGroup.MISC).disableSaving().disableSummon().dimensions(0.6F, 1.8F).eyeHeight(1.62F).vehicleAttachment(PlayerEntity.VEHICLE_ATTACHMENT_POS).maxTrackingRange(32).trackingTickInterval(2)); public static final EntityType<FishingBobberEntity> FISHING_BOBBER = register("fishing_bobber", Builder.<FishingBobberEntity>create(FishingBobberEntity::new, SpawnGroup.MISC).dropsNothing().disableSaving().disableSummon().dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(5)); private static final Set<EntityType<?>> POTENTIALLY_EXECUTES_COMMANDS = Set.of(FALLING_BLOCK, COMMAND_BLOCK_MINECART, SPAWNER_MINECART);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static <T extends Entity> EntityType<T> register(RegistryKey<EntityType<?>> key, Builder<T> type) {
/* 1225 */     return (EntityType<T>)Registry.register((Registry)Registries.ENTITY_TYPE, key, type.build(key));
/*      */   }
/*      */   
/*      */   private static RegistryKey<EntityType<?>> keyOf(String id) {
/* 1229 */     return RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.ofVanilla(id));
/*      */   }
/*      */   
/*      */   private static <T extends Entity> EntityType<T> register(String id, Builder<T> type) {
/* 1233 */     return register(keyOf(id), type);
/*      */   }
/*      */   
/*      */   public static Identifier getId(EntityType<?> type) {
/* 1237 */     return Registries.ENTITY_TYPE.getId(type);
/*      */   }
/*      */   
/*      */   public static Optional<EntityType<?>> get(String id) {
/* 1241 */     return Registries.ENTITY_TYPE.getOptionalValue(Identifier.tryParse(id));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static final float field_30054 = 1.3964844F;
/*      */ 
/*      */ 
/*      */   
/*      */   private static final int field_42459 = 10;
/*      */ 
/*      */   
/*      */   private final EntityFactory<T> factory;
/*      */ 
/*      */   
/*      */   private final SpawnGroup spawnGroup;
/*      */ 
/*      */   
/* 1260 */   private final RegistryEntry.Reference<EntityType<?>> registryEntry = Registries.ENTITY_TYPE.createEntry(this); private final ImmutableSet<Block> canSpawnInside; private final boolean saveable; private final boolean summonable; private final boolean fireImmune; public EntityType(EntityFactory<T> factory, SpawnGroup spawnGroup, boolean saveable, boolean summonable, boolean fireImmune, boolean spawnableFarFromPlayer, ImmutableSet<Block> canSpawnInside, EntityDimensions dimensions, float spawnBoxScale, int maxTrackDistance, int trackTickInterval, String translationKey, Optional<RegistryKey<LootTable>> lootTable, FeatureSet requiredFeatures) { this.factory = factory;
/* 1261 */     this.spawnGroup = spawnGroup;
/* 1262 */     this.spawnableFarFromPlayer = spawnableFarFromPlayer;
/* 1263 */     this.saveable = saveable;
/* 1264 */     this.summonable = summonable;
/* 1265 */     this.fireImmune = fireImmune;
/* 1266 */     this.canSpawnInside = canSpawnInside;
/* 1267 */     this.dimensions = dimensions;
/* 1268 */     this.spawnBoxScale = spawnBoxScale;
/* 1269 */     this.maxTrackDistance = maxTrackDistance;
/* 1270 */     this.trackTickInterval = trackTickInterval;
/* 1271 */     this.translationKey = translationKey;
/* 1272 */     this.lootTableKey = lootTable;
/* 1273 */     this.requiredFeatures = requiredFeatures; }
/*      */   
/*      */   private final boolean spawnableFarFromPlayer; private final int maxTrackDistance; private final int trackTickInterval;
/*      */   private final String translationKey;
/*      */   
/*      */   @Nullable
/*      */   public T spawnFromItemStack(ServerWorld world, @Nullable ItemStack stack, @Nullable LivingEntity spawner, BlockPos pos, SpawnReason spawnReason, boolean alignPosition, boolean invertY) {
/*      */     Consumer<T> consumer;
/* 1281 */     if (stack != null) {
/* 1282 */       consumer = copier((World)world, stack, spawner);
/*      */     } else {
/* 1284 */       consumer = (entity -> {
/*      */         
/*      */         });
/* 1287 */     }  return spawn(world, consumer, pos, spawnReason, alignPosition, invertY);
/*      */   } @Nullable
/*      */   private Text name; private final Optional<RegistryKey<LootTable>> lootTableKey; private final EntityDimensions dimensions; private final float spawnBoxScale; private final FeatureSet requiredFeatures;
/*      */   public static <T extends Entity> Consumer<T> copier(World world, ItemStack stack, @Nullable LivingEntity spawner) {
/* 1291 */     return copier(entity -> {  }world, stack, spawner);
/*      */   }
/*      */   
/*      */   public static <T extends Entity> Consumer<T> copier(Consumer<T> chained, World world, ItemStack stack, @Nullable LivingEntity spawner) {
/* 1295 */     return nbtCopier(componentsCopier(chained, stack), world, stack, spawner);
/*      */   }
/*      */   
/*      */   public static <T extends Entity> Consumer<T> componentsCopier(Consumer<T> chained, ItemStack stack) {
/* 1299 */     return chained.andThen(entity -> entity.copyComponentsFrom(itemStack));
/*      */   }
/*      */   
/*      */   public static <T extends Entity> Consumer<T> nbtCopier(Consumer<T> chained, World world, ItemStack stack, @Nullable LivingEntity spawner) {
/* 1303 */     NbtComponent nbtComponent = (NbtComponent)stack.getOrDefault(DataComponentTypes.ENTITY_DATA, NbtComponent.DEFAULT);
/* 1304 */     return !nbtComponent.isEmpty() ? chained.andThen(entity -> loadFromEntityNbt(world, livingEntity, entity, nbtComponent)) : chained;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public T spawn(ServerWorld world, BlockPos pos, SpawnReason reason) {
/* 1309 */     return spawn(world, null, pos, reason, false, false);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public T spawn(ServerWorld world, @Nullable Consumer<T> afterConsumer, BlockPos pos, SpawnReason reason, boolean alignPosition, boolean invertY) {
/* 1314 */     T entity = create(world, afterConsumer, pos, reason, alignPosition, invertY);
/* 1315 */     if (entity != null) {
/* 1316 */       world.spawnEntityAndPassengers((Entity)entity);
/* 1317 */       if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity;
/* 1318 */         mobEntity.playAmbientSound(); }
/*      */     
/*      */     } 
/*      */     
/* 1322 */     return entity;
/*      */   }
/*      */   @Nullable
/*      */   public T create(ServerWorld world, @Nullable Consumer<T> afterConsumer, BlockPos pos, SpawnReason reason, boolean alignPosition, boolean invertY) {
/*      */     double d;
/* 1327 */     T entity = create((World)world, reason);
/* 1328 */     if (entity == null) {
/* 1329 */       return null;
/*      */     }
/*      */     
/* 1332 */     if (alignPosition) {
/* 1333 */       entity.setPosition(pos.getX() + 0.5D, (pos.getY() + 1), pos.getZ() + 0.5D);
/* 1334 */       d = getOriginY((WorldView)world, pos, invertY, entity.getBoundingBox());
/*      */     } else {
/* 1336 */       d = 0.0D;
/*      */     } 
/*      */     
/* 1339 */     entity.refreshPositionAndAngles(pos.getX() + 0.5D, pos.getY() + d, pos.getZ() + 0.5D, MathHelper.wrapDegrees(world.random.nextFloat() * 360.0F), 0.0F);
/* 1340 */     if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity;
/* 1341 */       mobEntity.headYaw = mobEntity.getYaw();
/* 1342 */       mobEntity.bodyYaw = mobEntity.getYaw();
/* 1343 */       mobEntity.initialize((ServerWorldAccess)world, world.getLocalDifficulty(mobEntity.getBlockPos()), reason, null); }
/*      */ 
/*      */     
/* 1346 */     if (afterConsumer != null) {
/* 1347 */       afterConsumer.accept(entity);
/*      */     }
/*      */     
/* 1350 */     return entity;
/*      */   }
/*      */ 
/*      */   
/*      */   protected static double getOriginY(WorldView world, BlockPos pos, boolean invertY, Box boundingBox) {
/* 1355 */     Box box = new Box(pos);
/* 1356 */     if (invertY) {
/* 1357 */       box = box.stretch(0.0D, -1.0D, 0.0D);
/*      */     }
/*      */     
/* 1360 */     Iterable<VoxelShape> iterable = world.getCollisions(null, box);
/* 1361 */     return 1.0D + VoxelShapes.calculateMaxOffset(Direction.Axis.Y, boundingBox, iterable, invertY ? -2.0D : -1.0D);
/*      */   }
/*      */   
/*      */   public static void loadFromEntityNbt(World world, @Nullable LivingEntity spawner, @Nullable Entity entity, NbtComponent nbt) {
/* 1365 */     MinecraftServer minecraftServer = world.getServer();
/* 1366 */     if (minecraftServer == null || entity == null)
/* 1367 */       return;  EntityType<?> entityType = (EntityType)nbt.getRegistryValueOfId((RegistryWrapper.WrapperLookup)minecraftServer.getRegistryManager(), RegistryKeys.ENTITY_TYPE);
/* 1368 */     if (entity.getType() != entityType)
/* 1369 */       return;  if (!world.isClient && entity.getType().canPotentiallyExecuteCommands()) if (spawner instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)spawner; if (!minecraftServer.getPlayerManager().isOperator(playerEntity.getGameProfile()))
/*      */           return;  }
/*      */       else { return; }
/* 1372 */         nbt.applyToEntity(entity);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isSaveable() {
/* 1379 */     return this.saveable;
/*      */   }
/*      */   
/*      */   public boolean isSummonable() {
/* 1383 */     return this.summonable;
/*      */   }
/*      */   
/*      */   public boolean isFireImmune() {
/* 1387 */     return this.fireImmune;
/*      */   }
/*      */   
/*      */   public boolean isSpawnableFarFromPlayer() {
/* 1391 */     return this.spawnableFarFromPlayer;
/*      */   }
/*      */   
/*      */   public SpawnGroup getSpawnGroup() {
/* 1395 */     return this.spawnGroup;
/*      */   }
/*      */   
/*      */   public String getTranslationKey() {
/* 1399 */     return this.translationKey;
/*      */   }
/*      */   
/*      */   public Text getName() {
/* 1403 */     if (this.name == null) {
/* 1404 */       this.name = (Text)Text.translatable(getTranslationKey());
/*      */     }
/*      */     
/* 1407 */     return this.name;
/*      */   }
/*      */   
/*      */   public String toString() {
/* 1411 */     return getTranslationKey();
/*      */   }
/*      */   
/*      */   public String getUntranslatedName() {
/* 1415 */     int i = getTranslationKey().lastIndexOf('.');
/* 1416 */     return (i == -1) ? getTranslationKey() : getTranslationKey().substring(i + 1);
/*      */   }
/*      */   
/*      */   public Optional<RegistryKey<LootTable>> getLootTableKey() {
/* 1420 */     return this.lootTableKey;
/*      */   }
/*      */   
/*      */   public float getWidth() {
/* 1424 */     return this.dimensions.width();
/*      */   }
/*      */   
/*      */   public float getHeight() {
/* 1428 */     return this.dimensions.height();
/*      */   }
/*      */ 
/*      */   
/*      */   public FeatureSet getRequiredFeatures() {
/* 1433 */     return this.requiredFeatures;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public T create(World world, SpawnReason reason) {
/* 1438 */     return !isEnabled(world.getEnabledFeatures()) ? null : this.factory.create(this, world);
/*      */   }
/*      */ 
/*      */   
/*      */   public static Optional<Entity> getEntityFromData(ReadView view, World world, SpawnReason reason) {
/* 1443 */     return Util.ifPresentOrElse(fromData(view).map(type -> type.create(world, spawnReason)), entity -> entity.readData(readView), () -> LOGGER.warn("Skipping Entity with id {}", readView.getString("id", "[invalid]")));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Box getSpawnBox(double x, double y, double z) {
/* 1450 */     float f = this.spawnBoxScale * getWidth() / 2.0F;
/* 1451 */     float g = this.spawnBoxScale * getHeight();
/* 1452 */     return new Box(x - f, y, z - f, x + f, y + g, z + f);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isInvalidSpawn(BlockState state) {
/* 1464 */     if (this.canSpawnInside.contains(state.getBlock())) {
/* 1465 */       return false;
/*      */     }
/* 1467 */     if (!this.fireImmune && PathNodeMaker.isFireDamaging(state))
/* 1468 */       return true; 
/* 1469 */     return (state.isOf(Blocks.WITHER_ROSE) || state.isOf(Blocks.SWEET_BERRY_BUSH) || state.isOf(Blocks.CACTUS) || state.isOf(Blocks.POWDER_SNOW));
/*      */   }
/*      */ 
/*      */   
/*      */   public EntityDimensions getDimensions() {
/* 1474 */     return this.dimensions;
/*      */   }
/*      */   
/*      */   public static Optional<EntityType<?>> fromData(ReadView view) {
/* 1478 */     return view.read("id", CODEC);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public static Entity loadEntityWithPassengers(NbtCompound nbt, World world, SpawnReason reason, Function<Entity, Entity> entityProcessor)
/*      */   {
/* 1484 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(LOGGER);
/*      */ 
/*      */ 
/*      */     
/* 1488 */     try { Entity entity = loadEntityWithPassengers(NbtReadView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)world.getRegistryManager(), nbt), world, reason, entityProcessor); logging.close(); return entity; }
/*      */     catch (Throwable throwable) { try { logging.close(); }
/*      */       catch (Throwable throwable1)
/*      */       { throwable.addSuppressed(throwable1); }
/*      */        throw throwable; }
/* 1493 */      } @Nullable public static Entity loadEntityWithPassengers(ReadView view, World world, SpawnReason reason, Function<Entity, Entity> entityProcessor) { return loadEntityFromData(view, world, reason).<Entity>map(entityProcessor).map(entity -> {
/*      */           for (ReadView readView2 : readView.getListReadView("Passengers")) {
/*      */             Entity entity2 = loadEntityWithPassengers(readView2, world, spawnReason, function);
/*      */             
/*      */             if (entity2 != null) {
/*      */               entity2.startRiding(entity, true);
/*      */             }
/*      */           } 
/*      */           return entity;
/* 1502 */         }).orElse(null); }
/*      */ 
/*      */   
/*      */   public static Stream<Entity> streamFromData(ReadView.ListReadView view, World world, SpawnReason reason) {
/* 1506 */     return view.stream().mapMulti((viewx, callback) -> loadEntityWithPassengers(viewx, world, spawnReason, ()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static Optional<Entity> loadEntityFromData(ReadView view, World world, SpawnReason reason) {
/*      */     try {
/* 1514 */       return getEntityFromData(view, world, reason);
/* 1515 */     } catch (RuntimeException runtimeException) {
/* 1516 */       LOGGER.warn("Exception loading entity: ", runtimeException);
/* 1517 */       return Optional.empty();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxTrackDistance() {
/* 1527 */     return this.maxTrackDistance;
/*      */   }
/*      */   
/*      */   public int getTrackTickInterval() {
/* 1531 */     return this.trackTickInterval;
/*      */   }
/*      */   
/*      */   public boolean alwaysUpdateVelocity() {
/* 1535 */     return (this != PLAYER && this != LLAMA_SPIT && this != WITHER && this != BAT && this != ITEM_FRAME && this != GLOW_ITEM_FRAME && this != LEASH_KNOT && this != PAINTING && this != END_CRYSTAL && this != EVOKER_FANGS);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isIn(TagKey<EntityType<?>> tag) {
/* 1548 */     return this.registryEntry.isIn(tag);
/*      */   }
/*      */   
/*      */   public boolean isIn(RegistryEntryList<EntityType<?>> entityTypeEntryList) {
/* 1552 */     return entityTypeEntryList.contains((RegistryEntry)this.registryEntry);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public T downcast(Entity entity) {
/* 1557 */     return (entity.getType() == this) ? (T)entity : null;
/*      */   }
/*      */ 
/*      */   
/*      */   public Class<? extends Entity> getBaseClass() {
/* 1562 */     return Entity.class;
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public RegistryEntry.Reference<EntityType<?>> getRegistryEntry() {
/* 1567 */     return this.registryEntry;
/*      */   }
/*      */   
/*      */   private static EntityFactory<BoatEntity> getBoatFactory(Supplier<Item> itemSupplier) {
/* 1571 */     return (type, world) -> new BoatEntity(type, world, supplier);
/*      */   }
/*      */   
/*      */   private static EntityFactory<ChestBoatEntity> getChestBoatFactory(Supplier<Item> itemSupplier) {
/* 1575 */     return (type, world) -> new ChestBoatEntity(type, world, supplier);
/*      */   }
/*      */   
/*      */   private static EntityFactory<RaftEntity> getRaftFactory(Supplier<Item> itemSupplier) {
/* 1579 */     return (type, world) -> new RaftEntity(type, world, supplier);
/*      */   }
/*      */   
/*      */   private static EntityFactory<ChestRaftEntity> getChestRaftFactory(Supplier<Item> itemSupplier) {
/* 1583 */     return (type, world) -> new ChestRaftEntity(type, world, supplier);
/*      */   }
/*      */   
/*      */   public static class Builder<T extends Entity>
/*      */     implements FabricEntityType.Builder<T> {
/*      */     private final EntityType.EntityFactory<T> factory;
/*      */     private final SpawnGroup spawnGroup;
/*      */     private ImmutableSet<Block> canSpawnInside;
/*      */     private boolean saveable;
/*      */     private boolean summonable;
/*      */     private boolean fireImmune;
/*      */     private boolean spawnableFarFromPlayer;
/*      */     private int maxTrackingRange;
/*      */     private int trackingTickInterval;
/*      */     private EntityDimensions dimensions;
/*      */     private float spawnBoxScale;
/*      */     private EntityAttachments.Builder attachments;
/*      */     private FeatureSet requiredFeatures;
/*      */     private RegistryKeyedValue<EntityType<?>, Optional<RegistryKey<LootTable>>> lootTable;
/*      */     private final RegistryKeyedValue<EntityType<?>, String> translationKey;
/*      */     
/*      */     private Builder(EntityType.EntityFactory<T> factory, SpawnGroup spawnGroup) {
/* 1605 */       this.canSpawnInside = ImmutableSet.of(); this.saveable = true; this.summonable = true; this.maxTrackingRange = 5; this.trackingTickInterval = 3; this.dimensions = EntityDimensions.changing(0.6F, 1.8F); this.spawnBoxScale = 1.0F; this.attachments = EntityAttachments.builder(); this.requiredFeatures = FeatureFlags.VANILLA_FEATURES; this.lootTable = (registryKey -> Optional.of(RegistryKey.of(RegistryKeys.LOOT_TABLE, registryKey.getValue().withPrefixedPath("entities/"))));
/*      */       
/* 1607 */       this.translationKey = (registryKey -> Util.createTranslationKey("entity", registryKey.getValue()));
/*      */ 
/*      */       
/* 1610 */       this.factory = factory;
/* 1611 */       this.spawnGroup = spawnGroup;
/* 1612 */       this.spawnableFarFromPlayer = (spawnGroup == SpawnGroup.CREATURE || spawnGroup == SpawnGroup.MISC);
/*      */     }
/*      */     
/*      */     public static <T extends Entity> Builder<T> create(EntityType.EntityFactory<T> factory, SpawnGroup spawnGroup) {
/* 1616 */       return new Builder<>(factory, spawnGroup);
/*      */     }
/*      */     
/*      */     public static <T extends Entity> Builder<T> create(SpawnGroup spawnGroup) {
/* 1620 */       return new Builder<>((type, world) -> null, spawnGroup);
/*      */     }
/*      */     
/*      */     public Builder<T> dimensions(float width, float height) {
/* 1624 */       this.dimensions = EntityDimensions.changing(width, height);
/* 1625 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> spawnBoxScale(float spawnBoxScale) {
/* 1629 */       this.spawnBoxScale = spawnBoxScale;
/* 1630 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> eyeHeight(float eyeHeight) {
/* 1634 */       this.dimensions = this.dimensions.withEyeHeight(eyeHeight);
/* 1635 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> passengerAttachments(float... offsetYs) {
/* 1639 */       for (float f : offsetYs) {
/* 1640 */         this.attachments = this.attachments.add(EntityAttachmentType.PASSENGER, 0.0F, f, 0.0F);
/*      */       }
/*      */       
/* 1643 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> passengerAttachments(Vec3d... passengerAttachments) {
/* 1647 */       for (Vec3d vec3d : passengerAttachments) {
/* 1648 */         this.attachments = this.attachments.add(EntityAttachmentType.PASSENGER, vec3d);
/*      */       }
/*      */       
/* 1651 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> vehicleAttachment(Vec3d vehicleAttachment) {
/* 1655 */       return attachment(EntityAttachmentType.VEHICLE, vehicleAttachment);
/*      */     }
/*      */     
/*      */     public Builder<T> vehicleAttachment(float offsetY) {
/* 1659 */       return attachment(EntityAttachmentType.VEHICLE, 0.0F, -offsetY, 0.0F);
/*      */     }
/*      */     
/*      */     public Builder<T> nameTagAttachment(float offsetY) {
/* 1663 */       return attachment(EntityAttachmentType.NAME_TAG, 0.0F, offsetY, 0.0F);
/*      */     }
/*      */     
/*      */     public Builder<T> attachment(EntityAttachmentType type, float offsetX, float offsetY, float offsetZ) {
/* 1667 */       this.attachments = this.attachments.add(type, offsetX, offsetY, offsetZ);
/* 1668 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> attachment(EntityAttachmentType type, Vec3d offset) {
/* 1672 */       this.attachments = this.attachments.add(type, offset);
/* 1673 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> disableSummon() {
/* 1677 */       this.summonable = false;
/* 1678 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> disableSaving() {
/* 1682 */       this.saveable = false;
/* 1683 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> makeFireImmune() {
/* 1687 */       this.fireImmune = true;
/* 1688 */       return this;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public Builder<T> allowSpawningInside(Block... blocks) {
/* 1702 */       this.canSpawnInside = ImmutableSet.copyOf((Object[])blocks);
/* 1703 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> spawnableFarFromPlayer() {
/* 1707 */       this.spawnableFarFromPlayer = true;
/* 1708 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> maxTrackingRange(int maxTrackingRange) {
/* 1712 */       this.maxTrackingRange = maxTrackingRange;
/* 1713 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> trackingTickInterval(int trackingTickInterval) {
/* 1717 */       this.trackingTickInterval = trackingTickInterval;
/* 1718 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> requires(FeatureFlag... features) {
/* 1722 */       this.requiredFeatures = FeatureFlags.FEATURE_MANAGER.featureSetOf(features);
/* 1723 */       return this;
/*      */     }
/*      */     
/*      */     public Builder<T> dropsNothing() {
/* 1727 */       this.lootTable = RegistryKeyedValue.fixed(Optional.empty());
/* 1728 */       return this;
/*      */     }
/*      */     
/*      */     public EntityType<T> build(RegistryKey<EntityType<?>> registryKey) {
/* 1732 */       if (this.saveable) {
/* 1733 */         Util.getChoiceType(TypeReferences.ENTITY_TREE, registryKey.getValue().toString());
/*      */       }
/*      */ 
/*      */       
/* 1737 */       return new EntityType<>(this.factory, this.spawnGroup, this.saveable, this.summonable, this.fireImmune, this.spawnableFarFromPlayer, this.canSpawnInside, this.dimensions.withAttachments(this.attachments), this.spawnBoxScale, this.maxTrackingRange, this.trackingTickInterval, (String)this.translationKey.get(registryKey), (Optional<RegistryKey<LootTable>>)this.lootTable.get(registryKey), this.requiredFeatures); } } public boolean canPotentiallyExecuteCommands() { return POTENTIALLY_EXECUTES_COMMANDS.contains(this); }
/*      */ 
/*      */   
/*      */   @FunctionalInterface
/*      */   public static interface EntityFactory<T extends Entity> {
/*      */     @Nullable
/*      */     T create(EntityType<T> param1EntityType, World param1World);
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EntityType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */