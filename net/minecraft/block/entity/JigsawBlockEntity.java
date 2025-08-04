/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.JigsawBlock;
/*     */ import net.minecraft.block.enums.Orientation;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.structure.pool.StructurePoolBasedGenerator;
/*     */ import net.minecraft.structure.pool.StructurePools;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JigsawBlockEntity
/*     */   extends BlockEntity
/*     */ {
/*     */   public static final Codec<RegistryKey<StructurePool>> STRUCTURE_POOL_KEY_CODEC = RegistryKey.createCodec(RegistryKeys.TEMPLATE_POOL);
/*     */   public static final Identifier DEFAULT_NAME = Identifier.ofVanilla("empty");
/*     */   private static final int DEFAULT_PLACEMENT_PRIORITY = 0;
/*     */   private static final int DEFAULT_SELECTION_PRIORITY = 0;
/*     */   public static final String TARGET_KEY = "target";
/*     */   public static final String POOL_KEY = "pool";
/*     */   public static final String JOINT_KEY = "joint";
/*     */   public static final String PLACEMENT_PRIORITY_KEY = "placement_priority";
/*     */   public static final String SELECTION_PRIORITY_KEY = "selection_priority";
/*     */   
/*     */   public JigsawBlockEntity(BlockPos pos, BlockState state) {
/*  48 */     super(BlockEntityType.JIGSAW, pos, state); this.name = DEFAULT_NAME; this.target = DEFAULT_NAME; this.pool = StructurePools.EMPTY; this.joint = Joint.ROLLABLE; this.finalState = "minecraft:air"; this.placementPriority = 0; this.selectionPriority = 0;
/*     */   }
/*     */   public static final String NAME_KEY = "name"; public static final String FINAL_STATE_KEY = "final_state"; public static final String DEFAULT_FINAL_STATE = "minecraft:air"; private Identifier name; private Identifier target; private RegistryKey<StructurePool> pool; private Joint joint; private String finalState; private int placementPriority; private int selectionPriority;
/*     */   public Identifier getName() {
/*  52 */     return this.name;
/*     */   }
/*     */   
/*     */   public Identifier getTarget() {
/*  56 */     return this.target;
/*     */   }
/*     */   
/*     */   public RegistryKey<StructurePool> getPool() {
/*  60 */     return this.pool;
/*     */   }
/*     */   
/*     */   public String getFinalState() {
/*  64 */     return this.finalState;
/*     */   }
/*     */   
/*     */   public Joint getJoint() {
/*  68 */     return this.joint;
/*     */   }
/*     */   
/*     */   public int getPlacementPriority() {
/*  72 */     return this.placementPriority;
/*     */   }
/*     */   
/*     */   public int getSelectionPriority() {
/*  76 */     return this.selectionPriority;
/*     */   }
/*     */   
/*     */   public void setName(Identifier name) {
/*  80 */     this.name = name;
/*     */   }
/*     */   
/*     */   public void setTarget(Identifier target) {
/*  84 */     this.target = target;
/*     */   }
/*     */   
/*     */   public void setPool(RegistryKey<StructurePool> pool) {
/*  88 */     this.pool = pool;
/*     */   }
/*     */   
/*     */   public void setFinalState(String finalState) {
/*  92 */     this.finalState = finalState;
/*     */   }
/*     */   
/*     */   public void setJoint(Joint joint) {
/*  96 */     this.joint = joint;
/*     */   }
/*     */   
/*     */   public void setPlacementPriority(int placementPriority) {
/* 100 */     this.placementPriority = placementPriority;
/*     */   }
/*     */   
/*     */   public void setSelectionPriority(int selectionPriority) {
/* 104 */     this.selectionPriority = selectionPriority;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 109 */     super.writeData(view);
/* 110 */     view.put("name", Identifier.CODEC, this.name);
/* 111 */     view.put("target", Identifier.CODEC, this.target);
/* 112 */     view.put("pool", STRUCTURE_POOL_KEY_CODEC, this.pool);
/* 113 */     view.putString("final_state", this.finalState);
/* 114 */     view.put("joint", (Codec)Joint.CODEC, this.joint);
/* 115 */     view.putInt("placement_priority", this.placementPriority);
/* 116 */     view.putInt("selection_priority", this.selectionPriority);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 121 */     super.readData(view);
/* 122 */     this.name = view.read("name", Identifier.CODEC).orElse(DEFAULT_NAME);
/* 123 */     this.target = view.read("target", Identifier.CODEC).orElse(DEFAULT_NAME);
/* 124 */     this.pool = view.read("pool", STRUCTURE_POOL_KEY_CODEC).orElse(StructurePools.EMPTY);
/* 125 */     this.finalState = view.getString("final_state", "minecraft:air");
/*     */     
/* 127 */     this.joint = view.read("joint", (Codec)Joint.CODEC).orElseGet(() -> StructureTemplate.getJointFromFacing(getCachedState()));
/* 128 */     this.placementPriority = view.getInt("placement_priority", 0);
/* 129 */     this.selectionPriority = view.getInt("selection_priority", 0);
/*     */   }
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 133 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 138 */     return createComponentlessNbt(registries);
/*     */   }
/*     */   
/*     */   public void generate(ServerWorld world, int maxDepth, boolean keepJigsaws) {
/* 142 */     BlockPos blockPos = getPos().offset(((Orientation)getCachedState().get((Property)JigsawBlock.ORIENTATION)).getFacing());
/* 143 */     Registry<StructurePool> registry = world.getRegistryManager().getOrThrow(RegistryKeys.TEMPLATE_POOL);
/* 144 */     RegistryEntry.Reference reference = registry.getOrThrow(this.pool);
/* 145 */     StructurePoolBasedGenerator.generate(world, (RegistryEntry)reference, this.target, maxDepth, blockPos, keepJigsaws);
/*     */   }
/*     */   
/*     */   public enum Joint
/*     */     implements StringIdentifiable {
/*     */     ROLLABLE("rollable"),
/*     */     ALIGNED("aligned");
/*     */     public static final StringIdentifiable.EnumCodec<Joint> CODEC = StringIdentifiable.createCodec(Joint::values);
/*     */     private final String name;
/*     */     
/*     */     Joint(String name) {
/* 156 */       this.name = name;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 161 */       return this.name;
/*     */     }
/*     */     
/*     */     public Text asText() {
/* 165 */       return (Text)Text.translatable("jigsaw_block.joint." + this.name);
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\JigsawBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */