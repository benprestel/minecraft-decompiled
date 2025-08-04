/*     */ package net.minecraft.entity.data;
/*     */ 
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.LazyEntityReference;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.decoration.painting.PaintingVariant;
/*     */ import net.minecraft.entity.passive.ArmadilloEntity;
/*     */ import net.minecraft.entity.passive.CatVariant;
/*     */ import net.minecraft.entity.passive.ChickenVariant;
/*     */ import net.minecraft.entity.passive.CowVariant;
/*     */ import net.minecraft.entity.passive.FrogVariant;
/*     */ import net.minecraft.entity.passive.PigVariant;
/*     */ import net.minecraft.entity.passive.SnifferEntity;
/*     */ import net.minecraft.entity.passive.WolfSoundVariant;
/*     */ import net.minecraft.entity.passive.WolfVariant;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.network.encoding.VarInts;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.collection.IndexedIterable;
/*     */ import net.minecraft.util.collection.Int2ObjectBiMap;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.EulerAngle;
/*     */ import net.minecraft.util.math.GlobalPos;
/*     */ import net.minecraft.village.VillagerData;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TrackedDataHandlerRegistry
/*     */ {
/*     */   public static void register(TrackedDataHandler<?> handler) {
/* 132 */     DATA_HANDLERS.add(handler);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static TrackedDataHandler<?> get(int id) {
/* 137 */     return (TrackedDataHandler)DATA_HANDLERS.get(id);
/*     */   }
/*     */   
/*     */   public static int getId(TrackedDataHandler<?> handler) {
/* 141 */     return DATA_HANDLERS.getRawId(handler);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 148 */   private static final Int2ObjectBiMap<TrackedDataHandler<?>> DATA_HANDLERS = Int2ObjectBiMap.create(16); public static final TrackedDataHandler<Byte> BYTE = TrackedDataHandler.create(PacketCodecs.BYTE); public static final TrackedDataHandler<Integer> INTEGER = TrackedDataHandler.create(PacketCodecs.VAR_INT); public static final TrackedDataHandler<Long> LONG = TrackedDataHandler.create(PacketCodecs.VAR_LONG); public static final TrackedDataHandler<Float> FLOAT = TrackedDataHandler.create(PacketCodecs.FLOAT); public static final TrackedDataHandler<String> STRING = TrackedDataHandler.create(PacketCodecs.STRING); public static final TrackedDataHandler<Text> TEXT_COMPONENT = TrackedDataHandler.create(TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC); public static final TrackedDataHandler<Optional<Text>> OPTIONAL_TEXT_COMPONENT = TrackedDataHandler.create(TextCodecs.OPTIONAL_UNLIMITED_REGISTRY_PACKET_CODEC); public static final TrackedDataHandler<ItemStack> ITEM_STACK = new TrackedDataHandler<ItemStack>() { public PacketCodec<? super RegistryByteBuf, ItemStack> codec() { return ItemStack.OPTIONAL_PACKET_CODEC; } public ItemStack copy(ItemStack itemStack) { return itemStack.copy(); } }; public static final TrackedDataHandler<BlockState> BLOCK_STATE = TrackedDataHandler.create(PacketCodecs.entryOf((IndexedIterable)Block.STATE_IDS)); private static final PacketCodec<ByteBuf, Optional<BlockState>> OPTIONAL_BLOCK_STATE_CODEC = new PacketCodec<ByteBuf, Optional<BlockState>>() { public void encode(ByteBuf byteBuf, Optional<BlockState> optional) { if (optional.isPresent()) { VarInts.write(byteBuf, Block.getRawIdFromState(optional.get())); } else { VarInts.write(byteBuf, 0); }  } public Optional<BlockState> decode(ByteBuf byteBuf) { int i = VarInts.read(byteBuf); return (i == 0) ? Optional.empty() : Optional.of(Block.getStateFromRawId(i)); } }; public static final TrackedDataHandler<Optional<BlockState>> OPTIONAL_BLOCK_STATE = TrackedDataHandler.create((PacketCodec)OPTIONAL_BLOCK_STATE_CODEC); public static final TrackedDataHandler<Boolean> BOOLEAN = TrackedDataHandler.create(PacketCodecs.BOOLEAN); public static final TrackedDataHandler<ParticleEffect> PARTICLE = TrackedDataHandler.create(ParticleTypes.PACKET_CODEC); public static final TrackedDataHandler<List<ParticleEffect>> PARTICLE_LIST = TrackedDataHandler.create(ParticleTypes.PACKET_CODEC.collect(PacketCodecs.toList())); public static final TrackedDataHandler<EulerAngle> ROTATION = TrackedDataHandler.create(EulerAngle.PACKET_CODEC); public static final TrackedDataHandler<BlockPos> BLOCK_POS = TrackedDataHandler.create(BlockPos.PACKET_CODEC); public static final TrackedDataHandler<Optional<BlockPos>> OPTIONAL_BLOCK_POS = TrackedDataHandler.create(BlockPos.PACKET_CODEC.collect(PacketCodecs::optional)); public static final TrackedDataHandler<Direction> FACING = TrackedDataHandler.create(Direction.PACKET_CODEC); public static final TrackedDataHandler<Optional<LazyEntityReference<LivingEntity>>> LAZY_ENTITY_REFERENCE = TrackedDataHandler.create(LazyEntityReference.createPacketCodec().collect(PacketCodecs::optional)); public static final TrackedDataHandler<Optional<GlobalPos>> OPTIONAL_GLOBAL_POS = TrackedDataHandler.create(GlobalPos.PACKET_CODEC.collect(PacketCodecs::optional)); public static final TrackedDataHandler<NbtCompound> NBT_COMPOUND = new TrackedDataHandler<NbtCompound>() { public PacketCodec<? super RegistryByteBuf, NbtCompound> codec() { return PacketCodecs.UNLIMITED_NBT_COMPOUND; } public NbtCompound copy(NbtCompound nbtCompound) { return nbtCompound.copy(); } }; public static final TrackedDataHandler<VillagerData> VILLAGER_DATA = TrackedDataHandler.create(VillagerData.PACKET_CODEC); private static final PacketCodec<ByteBuf, OptionalInt> OPTIONAL_INT_CODEC = new PacketCodec<ByteBuf, OptionalInt>() { public OptionalInt decode(ByteBuf byteBuf) { int i = VarInts.read(byteBuf); return (i == 0) ? OptionalInt.empty() : OptionalInt.of(i - 1); } public void encode(ByteBuf byteBuf, OptionalInt optionalInt) { VarInts.write(byteBuf, optionalInt.orElse(-1) + 1); } }; public static final TrackedDataHandler<OptionalInt> OPTIONAL_INT = TrackedDataHandler.create((PacketCodec)OPTIONAL_INT_CODEC); public static final TrackedDataHandler<EntityPose> ENTITY_POSE = TrackedDataHandler.create(EntityPose.PACKET_CODEC); public static final TrackedDataHandler<RegistryEntry<CatVariant>> CAT_VARIANT = TrackedDataHandler.create(CatVariant.PACKET_CODEC); public static final TrackedDataHandler<RegistryEntry<ChickenVariant>> CHICKEN_VARIANT = TrackedDataHandler.create(ChickenVariant.ENTRY_PACKET_CODEC); public static final TrackedDataHandler<RegistryEntry<CowVariant>> COW_VARIANT = TrackedDataHandler.create(CowVariant.ENTRY_PACKET_CODEC); public static final TrackedDataHandler<RegistryEntry<WolfVariant>> WOLF_VARIANT = TrackedDataHandler.create(WolfVariant.ENTRY_PACKET_CODEC); public static final TrackedDataHandler<RegistryEntry<WolfSoundVariant>> WOLF_SOUND_VARIANT = TrackedDataHandler.create(WolfSoundVariant.PACKET_CODEC); public static final TrackedDataHandler<RegistryEntry<FrogVariant>> FROG_VARIANT = TrackedDataHandler.create(FrogVariant.PACKET_CODEC); public static final TrackedDataHandler<RegistryEntry<PigVariant>> PIG_VARIANT = TrackedDataHandler.create(PigVariant.ENTRY_PACKET_CODEC); public static final TrackedDataHandler<RegistryEntry<PaintingVariant>> PAINTING_VARIANT = TrackedDataHandler.create(PaintingVariant.ENTRY_PACKET_CODEC); public static final TrackedDataHandler<ArmadilloEntity.State> ARMADILLO_STATE = TrackedDataHandler.create(ArmadilloEntity.State.PACKET_CODEC); public static final TrackedDataHandler<SnifferEntity.State> SNIFFER_STATE = TrackedDataHandler.create(SnifferEntity.State.PACKET_CODEC); public static final TrackedDataHandler<Vector3f> VECTOR_3F = TrackedDataHandler.create(PacketCodecs.VECTOR_3F); public static final TrackedDataHandler<Quaternionf> QUATERNION_F = TrackedDataHandler.create(PacketCodecs.QUATERNION_F); static { register(BYTE);
/* 149 */     register(INTEGER);
/* 150 */     register(LONG);
/* 151 */     register(FLOAT);
/* 152 */     register(STRING);
/* 153 */     register(TEXT_COMPONENT);
/* 154 */     register(OPTIONAL_TEXT_COMPONENT);
/* 155 */     register(ITEM_STACK);
/* 156 */     register(BOOLEAN);
/* 157 */     register(ROTATION);
/* 158 */     register(BLOCK_POS);
/* 159 */     register(OPTIONAL_BLOCK_POS);
/* 160 */     register(FACING);
/* 161 */     register(LAZY_ENTITY_REFERENCE);
/* 162 */     register(BLOCK_STATE);
/* 163 */     register(OPTIONAL_BLOCK_STATE);
/* 164 */     register(NBT_COMPOUND);
/* 165 */     register(PARTICLE);
/* 166 */     register(PARTICLE_LIST);
/* 167 */     register(VILLAGER_DATA);
/* 168 */     register(OPTIONAL_INT);
/* 169 */     register(ENTITY_POSE);
/* 170 */     register(CAT_VARIANT);
/* 171 */     register(COW_VARIANT);
/* 172 */     register(WOLF_VARIANT);
/* 173 */     register(WOLF_SOUND_VARIANT);
/* 174 */     register(FROG_VARIANT);
/* 175 */     register(PIG_VARIANT);
/* 176 */     register(CHICKEN_VARIANT);
/* 177 */     register(OPTIONAL_GLOBAL_POS);
/* 178 */     register(PAINTING_VARIANT);
/* 179 */     register(SNIFFER_STATE);
/* 180 */     register(ARMADILLO_STATE);
/* 181 */     register(VECTOR_3F);
/* 182 */     register(QUATERNION_F); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\data\TrackedDataHandlerRegistry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */