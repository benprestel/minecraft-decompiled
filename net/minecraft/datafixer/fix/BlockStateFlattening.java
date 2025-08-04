/*       */ package net.minecraft.datafixer.fix;
/*       */ 
/*       */ import com.mojang.datafixers.DataFixUtils;
/*       */ import com.mojang.serialization.Dynamic;
/*       */ import com.mojang.serialization.DynamicOps;
/*       */ import com.mojang.serialization.JavaOps;
/*       */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*       */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*       */ import java.util.Map;
/*       */ import net.minecraft.nbt.NbtOps;
/*       */ 
/*       */ 
/*       */ public class BlockStateFlattening
/*       */ {
/*    15 */   private static final Dynamic<?>[] OLD_STATE_TO_DYNAMIC = (Dynamic<?>[])new Dynamic[4096]; private static final Object2IntMap<Dynamic<?>> OLD_STATE_TO_ID; private static final Object2IntMap<String> OLD_BLOCK_TO_ID; static final String FILTER_ME = "%%FILTER_ME%%"; private static final Dynamic<?>[] OLD_BLOCK_TO_DYNAMIC = (Dynamic<?>[])new Dynamic[256]; private static final String NAME_KEY = "Name"; private static final String PROPERTIES_KEY = "Properties"; static { OLD_STATE_TO_ID = (Object2IntMap<Dynamic<?>>)DataFixUtils.make(new Object2IntOpenHashMap(), object2IntOpenHashMap -> object2IntOpenHashMap.defaultReturnValue(-1));
/*       */ 
/*       */     
/*    18 */     OLD_BLOCK_TO_ID = (Object2IntMap<String>)DataFixUtils.make(new Object2IntOpenHashMap(), object2IntOpenHashMap -> object2IntOpenHashMap.defaultReturnValue(-1)); } private static final Map<String, String> AGE_0 = Map.of("age", "0"), AGE_0_FACING_EAST = Map.of("age", "0", "facing", "east"), AGE_0_FACING_NORTH = Map.of("age", "0", "facing", "north"), AGE_0_FACING_SOUTH = Map.of("age", "0", "facing", "south"), AGE_0_FACING_WEST = Map.of("age", "0", "facing", "west"), AGE_1 = Map.of("age", "1"), AGE_10 = Map.of("age", "10"), AGE_11 = Map.of("age", "11"), AGE_12 = Map.of("age", "12"), AGE_13 = Map.of("age", "13"), AGE_14 = Map.of("age", "14"), AGE_15 = Map.of("age", "15"), AGE_1_FACING_EAST = Map.of("age", "1", "facing", "east"), AGE_1_FACING_NORTH = Map.of("age", "1", "facing", "north"), AGE_1_FACING_SOUTH = Map.of("age", "1", "facing", "south"), AGE_1_FACING_WEST = Map.of("age", "1", "facing", "west"), AGE_2 = Map.of("age", "2"), AGE_2_FACING_EAST = Map.of("age", "2", "facing", "east"), AGE_2_FACING_NORTH = Map.of("age", "2", "facing", "north"), AGE_2_FACING_SOUTH = Map.of("age", "2", "facing", "south"), AGE_2_FACING_WEST = Map.of("age", "2", "facing", "west"), AGE_3 = Map.of("age", "3"), AGE_4 = Map.of("age", "4"), AGE_5 = Map.of("age", "5"), AGE_6 = Map.of("age", "6"), AGE_7 = Map.of("age", "7"), AGE_8 = Map.of("age", "8"), AGE_9 = Map.of("age", "9"), AXIS_X = Map.of("axis", "x"), AXIS_Y = Map.of("axis", "y"), AXIS_Z = Map.of("axis", "z"), CHECK_DECAY_FALSE_DECAYABLE_FALSE = Map.of("check_decay", "false", "decayable", "false"), CHECK_DECAY_FALSE_DECAYABLE_TRUE = Map.of("check_decay", "false", "decayable", "true"), CHECK_DECAY_TRUE_DECAYABLE_FALSE = Map.of("check_decay", "true", "decayable", "false"), CHECK_DECAY_TRUE_DECAYABLE_TRUE = Map.of("check_decay", "true", "decayable", "true"), COLOR_BLACK = Map.of("color", "black"), COLOR_BLUE = Map.of("color", "blue"), COLOR_BROWN = Map.of("color", "brown"), COLOR_CYAN = Map.of("color", "cyan"), COLOR_GRAY = Map.of("color", "gray"), COLOR_GREEN = Map.of("color", "green"), COLOR_LIGHT_BLUE = Map.of("color", "light_blue"), COLOR_LIME = Map.of("color", "lime"), COLOR_MAGENTA = Map.of("color", "magenta"), COLOR_ORANGE = Map.of("color", "orange"), COLOR_PINK = Map.of("color", "pink"), COLOR_PURPLE = Map.of("color", "purple"), COLOR_RED = Map.of("color", "red"), COLOR_SILVER = Map.of("color", "silver"), COLOR_WHITE = Map.of("color", "white"), COLOR_YELLOW = Map.of("color", "yellow"), ATTACHED_FALSE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE = Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "false", "powered", "false", "south", "false", "west", "false"), ATTACHED_FALSE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE = Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "false", "powered", "true", "south", "false", "west", "false"), ATTACHED_FALSE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE = Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "false", "powered", "false", "south", "false", "west", "false"), ATTACHED_FALSE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE = Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "false", "powered", "true", "south", "false", "west", "false"), ATTACHED_TRUE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE = Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "false", "powered", "false", "south", "false", "west", "false"), ATTACHED_TRUE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE = Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "false", "powered", "true", "south", "false", "west", "false"), ATTACHED_TRUE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE = Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "false", "powered", "false", "south", "false", "west", "false"), FACE_CEILING_FACING_NORTH_POWERED_FALSE = Map.of("face", "ceiling", "facing", "north", "powered", "false"), FACE_CEILING_FACING_NORTH_POWERED_TRUE = Map.of("face", "ceiling", "facing", "north", "powered", "true"), FACE_FLOOR_FACING_NORTH_POWERED_FALSE = Map.of("face", "floor", "facing", "north", "powered", "false"), FACE_FLOOR_FACING_NORTH_POWERED_TRUE = Map.of("face", "floor", "facing", "north", "powered", "true"), FACE_WALL_FACING_EAST_POWERED_FALSE = Map.of("face", "wall", "facing", "east", "powered", "false"), FACE_WALL_FACING_NORTH_POWERED_FALSE = Map.of("face", "wall", "facing", "north", "powered", "false"), FACE_WALL_FACING_SOUTH_POWERED_FALSE = Map.of("face", "wall", "facing", "south", "powered", "false"), FACE_WALL_FACING_WEST_POWERED_FALSE = Map.of("face", "wall", "facing", "west", "powered", "false"), FACE_WALL_FACING_EAST_POWERED_TRUE = Map.of("face", "wall", "facing", "east", "powered", "true"), FACE_WALL_FACING_NORTH_POWERED_TRUE = Map.of("face", "wall", "facing", "north", "powered", "true"), FACE_WALL_FACING_SOUTH_POWERED_TRUE = Map.of("face", "wall", "facing", "south", "powered", "true"), FACE_WALL_FACING_WEST_POWERED_TRUE = Map.of("face", "wall", "facing", "west", "powered", "true"), FACING_DOWN = Map.of("facing", "down"), CONDITIONAL_FALSE_FACING_DOWN = Map.of("conditional", "false", "facing", "down"), CONDITIONAL_TRUE_FACING_DOWN = Map.of("conditional", "true", "facing", "down"), EXTENDED_FALSE_FACING_DOWN = Map.of("extended", "false", "facing", "down"), EXTENDED_TRUE_FACING_DOWN = Map.of("extended", "true", "facing", "down"), FACING_DOWN_POWERED_FALSE = Map.of("facing", "down", "powered", "false"), FACING_DOWN_POWERED_TRUE = Map.of("facing", "down", "powered", "true"), FACING_EAST = Map.of("facing", "east"), CONDITIONAL_FALSE_FACING_EAST = Map.of("conditional", "false", "facing", "east"), CONDITIONAL_TRUE_FACING_EAST = Map.of("conditional", "true", "facing", "east"), EXTENDED_FALSE_FACING_EAST = Map.of("extended", "false", "facing", "east"), EXTENDED_TRUE_FACING_EAST = Map.of("extended", "true", "facing", "east"), FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "false", "powered", "false"), FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "false", "powered", "false"), FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "false", "powered", "false"), FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "false", "powered", "false"), FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "false", "powered", "true"), FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "false", "powered", "true"), FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "false", "powered", "true"), FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "false", "powered", "true"), FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "true", "powered", "false"), FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "true", "powered", "false"), FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "true", "powered", "false"), FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "true", "powered", "false"), FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "true", "powered", "true"), FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "true", "powered", "true"), FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "true", "powered", "true"), FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "true", "powered", "true"), FACING_EAST_POWERED_FALSE = Map.of("facing", "east", "powered", "false"), FACING_EAST_POWERED_TRUE = Map.of("facing", "east", "powered", "true"), FACING_NORTH = Map.of("facing", "north"), CONDITIONAL_FALSE_FACING_NORTH = Map.of("conditional", "false", "facing", "north"), CONDITIONAL_TRUE_FACING_NORTH = Map.of("conditional", "true", "facing", "north"), EXTENDED_FALSE_FACING_NORTH = Map.of("extended", "false", "facing", "north"), EXTENDED_TRUE_FACING_NORTH = Map.of("extended", "true", "facing", "north"), FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "false", "powered", "false"), FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "false", "powered", "false"), FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "false", "powered", "false"), FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "false", "powered", "false"), FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "false", "powered", "true"), FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "false", "powered", "true"), FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "false", "powered", "true"), FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "false", "powered", "true"), FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "true", "powered", "false"), FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "true", "powered", "false"), FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "true", "powered", "false"), FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "true", "powered", "false"), FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "true", "powered", "true"), FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "true", "powered", "true"), FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "true", "powered", "true"), FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "true", "powered", "true"), FACING_NORTH_POWERED_FALSE = Map.of("facing", "north", "powered", "false"), FACING_NORTH_POWERED_TRUE = Map.of("facing", "north", "powered", "true"), FACING_SOUTH = Map.of("facing", "south"), CONDITIONAL_FALSE_FACING_SOUTH = Map.of("conditional", "false", "facing", "south"), CONDITIONAL_TRUE_FACING_SOUTH = Map.of("conditional", "true", "facing", "south"), EXTENDED_FALSE_FACING_SOUTH = Map.of("extended", "false", "facing", "south"), EXTENDED_TRUE_FACING_SOUTH = Map.of("extended", "true", "facing", "south"), FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "false", "powered", "false"), FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "false", "powered", "false"), FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "false", "powered", "false"), FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "false", "powered", "false"), FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "false", "powered", "true"), FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "false", "powered", "true"), FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "false", "powered", "true"), FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "false", "powered", "true"), FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "true", "powered", "false"), FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "true", "powered", "false"), FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "true", "powered", "false"), FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "true", "powered", "false"), FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "true", "powered", "true"), FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "true", "powered", "true"), FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "true", "powered", "true"), FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "true", "powered", "true"), FACING_SOUTH_POWERED_FALSE = Map.of("facing", "south", "powered", "false"), FACING_SOUTH_POWERED_TRUE = Map.of("facing", "south", "powered", "true"), FACING_UP = Map.of("facing", "up"), CONDITIONAL_FALSE_FACING_UP = Map.of("conditional", "false", "facing", "up"), CONDITIONAL_TRUE_FACING_UP = Map.of("conditional", "true", "facing", "up"), EXTENDED_FALSE_FACING_UP = Map.of("extended", "false", "facing", "up"), EXTENDED_TRUE_FACING_UP = Map.of("extended", "true", "facing", "up"), FACING_UP_POWERED_FALSE = Map.of("facing", "up", "powered", "false"), FACING_UP_POWERED_TRUE = Map.of("facing", "up", "powered", "true"), FACING_WEST = Map.of("facing", "west"), CONDITIONAL_FALSE_FACING_WEST = Map.of("conditional", "false", "facing", "west"), CONDITIONAL_TRUE_FACING_WEST = Map.of("conditional", "true", "facing", "west"), EXTENDED_FALSE_FACING_WEST = Map.of("extended", "false", "facing", "west"), EXTENDED_TRUE_FACING_WEST = Map.of("extended", "true", "facing", "west"), FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "false", "powered", "false"), FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "false", "powered", "false"), FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "false", "powered", "false"), FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "false", "powered", "false"), FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "false", "powered", "true"), FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "false", "powered", "true"), FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "false", "powered", "true"), FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "false", "powered", "true"), FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "true", "powered", "false"), FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "true", "powered", "false"), FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "true", "powered", "false"), FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "true", "powered", "false"), FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "true", "powered", "true"), FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "true", "powered", "true"), FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "true", "powered", "true"), FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "true", "powered", "true"), FACING_WEST_POWERED_FALSE = Map.of("facing", "west", "powered", "false"), FACING_WEST_POWERED_TRUE = Map.of("facing", "west", "powered", "true"), FACING_EAST_HALF_BOTTOM_OPEN_FALSE = Map.of("facing", "east", "half", "bottom", "open", "false"), FACING_NORTH_HALF_BOTTOM_OPEN_FALSE = Map.of("facing", "north", "half", "bottom", "open", "false"), FACING_SOUTH_HALF_BOTTOM_OPEN_FALSE = Map.of("facing", "south", "half", "bottom", "open", "false"), FACING_WEST_HALF_BOTTOM_OPEN_FALSE = Map.of("facing", "west", "half", "bottom", "open", "false"), FACING_EAST_HALF_BOTTOM_OPEN_TRUE = Map.of("facing", "east", "half", "bottom", "open", "true"), FACING_NORTH_HALF_BOTTOM_OPEN_TRUE = Map.of("facing", "north", "half", "bottom", "open", "true"), FACING_SOUTH_HALF_BOTTOM_OPEN_TRUE = Map.of("facing", "south", "half", "bottom", "open", "true"), FACING_WEST_HALF_BOTTOM_OPEN_TRUE = Map.of("facing", "west", "half", "bottom", "open", "true"), FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT = Map.of("facing", "east", "half", "bottom", "shape", "inner_left"), FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT = Map.of("facing", "north", "half", "bottom", "shape", "inner_left"), FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT = Map.of("facing", "south", "half", "bottom", "shape", "inner_left"), FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT = Map.of("facing", "west", "half", "bottom", "shape", "inner_left"), FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT = Map.of("facing", "east", "half", "bottom", "shape", "inner_right"), FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT = Map.of("facing", "north", "half", "bottom", "shape", "inner_right"), FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT = Map.of("facing", "south", "half", "bottom", "shape", "inner_right"), FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT = Map.of("facing", "west", "half", "bottom", "shape", "inner_right"), FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT = Map.of("facing", "east", "half", "bottom", "shape", "outer_left"), FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT = Map.of("facing", "north", "half", "bottom", "shape", "outer_left"), FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT = Map.of("facing", "south", "half", "bottom", "shape", "outer_left"), FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT = Map.of("facing", "west", "half", "bottom", "shape", "outer_left"), FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT = Map.of("facing", "east", "half", "bottom", "shape", "outer_right"), FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT = Map.of("facing", "north", "half", "bottom", "shape", "outer_right"), FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT = Map.of("facing", "south", "half", "bottom", "shape", "outer_right"), FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT = Map.of("facing", "west", "half", "bottom", "shape", "outer_right"), FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT = Map.of("facing", "east", "half", "bottom", "shape", "straight"), FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT = Map.of("facing", "north", "half", "bottom", "shape", "straight"), FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT = Map.of("facing", "south", "half", "bottom", "shape", "straight"), FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT = Map.of("facing", "west", "half", "bottom", "shape", "straight"), HALF_LOWER = Map.of("half", "lower"), FACING_EAST_HALF_TOP_OPEN_FALSE = Map.of("facing", "east", "half", "top", "open", "false"), FACING_NORTH_HALF_TOP_OPEN_FALSE = Map.of("facing", "north", "half", "top", "open", "false"), FACING_SOUTH_HALF_TOP_OPEN_FALSE = Map.of("facing", "south", "half", "top", "open", "false"), FACING_WEST_HALF_TOP_OPEN_FALSE = Map.of("facing", "west", "half", "top", "open", "false"), FACING_EAST_HALF_TOP_OPEN_TRUE = Map.of("facing", "east", "half", "top", "open", "true"), FACING_NORTH_HALF_TOP_OPEN_TRUE = Map.of("facing", "north", "half", "top", "open", "true"), FACING_SOUTH_HALF_TOP_OPEN_TRUE = Map.of("facing", "south", "half", "top", "open", "true"), FACING_WEST_HALF_TOP_OPEN_TRUE = Map.of("facing", "west", "half", "top", "open", "true"), FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT = Map.of("facing", "east", "half", "top", "shape", "inner_left"), FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT = Map.of("facing", "north", "half", "top", "shape", "inner_left"), FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT = Map.of("facing", "south", "half", "top", "shape", "inner_left"), FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT = Map.of("facing", "west", "half", "top", "shape", "inner_left"), FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT = Map.of("facing", "east", "half", "top", "shape", "inner_right"), FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT = Map.of("facing", "north", "half", "top", "shape", "inner_right"), FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT = Map.of("facing", "south", "half", "top", "shape", "inner_right"), FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT = Map.of("facing", "west", "half", "top", "shape", "inner_right"), FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT = Map.of("facing", "east", "half", "top", "shape", "outer_left"), FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT = Map.of("facing", "north", "half", "top", "shape", "outer_left"), FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT = Map.of("facing", "south", "half", "top", "shape", "outer_left"), FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT = Map.of("facing", "west", "half", "top", "shape", "outer_left"), FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT = Map.of("facing", "east", "half", "top", "shape", "outer_right"), FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT = Map.of("facing", "north", "half", "top", "shape", "outer_right"), FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT = Map.of("facing", "south", "half", "top", "shape", "outer_right"), FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT = Map.of("facing", "west", "half", "top", "shape", "outer_right"), FACING_EAST_HALF_TOP_SHAPE_STRAIGHT = Map.of("facing", "east", "half", "top", "shape", "straight"), FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT = Map.of("facing", "north", "half", "top", "shape", "straight"), FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT = Map.of("facing", "south", "half", "top", "shape", "straight"), FACING_WEST_HALF_TOP_SHAPE_STRAIGHT = Map.of("facing", "west", "half", "top", "shape", "straight"), HALF_UPPER = Map.of("half", "upper"), LEVEL_0 = Map.of("level", "0"), LEVEL_1 = Map.of("level", "1"), LEVEL_10 = Map.of("level", "10"), LEVEL_11 = Map.of("level", "11"), LEVEL_12 = Map.of("level", "12"), LEVEL_13 = Map.of("level", "13"), LEVEL_14 = Map.of("level", "14"), LEVEL_15 = Map.of("level", "15"), LEVEL_2 = Map.of("level", "2"), LEVEL_3 = Map.of("level", "3"), LEVEL_4 = Map.of("level", "4"), LEVEL_5 = Map.of("level", "5"), LEVEL_6 = Map.of("level", "6"), LEVEL_7 = Map.of("level", "7"), LEVEL_8 = Map.of("level", "8"), LEVEL_9 = Map.of("level", "9"), LIT_FALSE = Map.of("lit", "false"), LIT_TRUE = Map.of("lit", "true"), DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE = Map.of("down", "false", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false"), DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_FALSE = Map.of("down", "false", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false"), DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_FALSE = Map.of("down", "false", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false"), DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_TRUE = Map.of("down", "false", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true"), DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_TRUE = Map.of("down", "false", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true"), DOWN_FALSE_EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_FALSE = Map.of("down", "false", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false"), DOWN_FALSE_EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_FALSE = Map.of("down", "false", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false"), DOWN_FALSE_EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_FALSE = Map.of("down", "false", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false"), DOWN_FALSE_EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_TRUE = Map.of("down", "false", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true"), DOWN_FALSE_EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_UP_FALSE_WEST_TRUE = Map.of("down", "false", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true"), DOWN_FALSE_EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_FALSE = Map.of("down", "false", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false"), DOWN_TRUE_EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_UP_TRUE_WEST_TRUE = Map.of("down", "true", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true"), POWERED_FALSE = Map.of("powered", "false"), FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "east", "in_wall", "false", "open", "false", "powered", "false"), FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "north", "in_wall", "false", "open", "false", "powered", "false"), FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "south", "in_wall", "false", "open", "false", "powered", "false"), FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "west", "in_wall", "false", "open", "false", "powered", "false"), FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "east", "in_wall", "false", "open", "true", "powered", "false"), FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "north", "in_wall", "false", "open", "true", "powered", "false"), FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "south", "in_wall", "false", "open", "true", "powered", "false"), FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "west", "in_wall", "false", "open", "true", "powered", "false"), FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "east", "in_wall", "true", "open", "false", "powered", "false"), FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "north", "in_wall", "true", "open", "false", "powered", "false"), FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "south", "in_wall", "true", "open", "false", "powered", "false"), FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE = Map.of("facing", "west", "in_wall", "true", "open", "false", "powered", "false"), FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "east", "in_wall", "true", "open", "true", "powered", "false"), FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "north", "in_wall", "true", "open", "true", "powered", "false"), FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "south", "in_wall", "true", "open", "true", "powered", "false"), FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE = Map.of("facing", "west", "in_wall", "true", "open", "true", "powered", "false"), FACING_EAST_MODE_COMPARE_POWERED_FALSE = Map.of("facing", "east", "mode", "compare", "powered", "false"), FACING_NORTH_MODE_COMPARE_POWERED_FALSE = Map.of("facing", "north", "mode", "compare", "powered", "false"), FACING_SOUTH_MODE_COMPARE_POWERED_FALSE = Map.of("facing", "south", "mode", "compare", "powered", "false"), FACING_WEST_MODE_COMPARE_POWERED_FALSE = Map.of("facing", "west", "mode", "compare", "powered", "false"), FACING_EAST_MODE_SUBTRACT_POWERED_FALSE = Map.of("facing", "east", "mode", "subtract", "powered", "false"), FACING_NORTH_MODE_SUBTRACT_POWERED_FALSE = Map.of("facing", "north", "mode", "subtract", "powered", "false"), FACING_SOUTH_MODE_SUBTRACT_POWERED_FALSE = Map.of("facing", "south", "mode", "subtract", "powered", "false"), FACING_WEST_MODE_SUBTRACT_POWERED_FALSE = Map.of("facing", "west", "mode", "subtract", "powered", "false"), POWERED_TRUE = Map.of("powered", "true"), FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "east", "in_wall", "false", "open", "false", "powered", "true"), FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "north", "in_wall", "false", "open", "false", "powered", "true"), FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "south", "in_wall", "false", "open", "false", "powered", "true"), FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "west", "in_wall", "false", "open", "false", "powered", "true"), FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "east", "in_wall", "false", "open", "true", "powered", "true"), FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "north", "in_wall", "false", "open", "true", "powered", "true"), FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "south", "in_wall", "false", "open", "true", "powered", "true"), FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "west", "in_wall", "false", "open", "true", "powered", "true"), FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "east", "in_wall", "true", "open", "false", "powered", "true"), FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "north", "in_wall", "true", "open", "false", "powered", "true"), FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "south", "in_wall", "true", "open", "false", "powered", "true"), FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE = Map.of("facing", "west", "in_wall", "true", "open", "false", "powered", "true"), FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "east", "in_wall", "true", "open", "true", "powered", "true"), FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "north", "in_wall", "true", "open", "true", "powered", "true"), FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "south", "in_wall", "true", "open", "true", "powered", "true"), FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE = Map.of("facing", "west", "in_wall", "true", "open", "true", "powered", "true"), FACING_EAST_MODE_COMPARE_POWERED_TRUE = Map.of("facing", "east", "mode", "compare", "powered", "true"), FACING_NORTH_MODE_COMPARE_POWERED_TRUE = Map.of("facing", "north", "mode", "compare", "powered", "true"), FACING_SOUTH_MODE_COMPARE_POWERED_TRUE = Map.of("facing", "south", "mode", "compare", "powered", "true"), FACING_WEST_MODE_COMPARE_POWERED_TRUE = Map.of("facing", "west", "mode", "compare", "powered", "true"), FACING_EAST_MODE_SUBTRACT_POWERED_TRUE = Map.of("facing", "east", "mode", "subtract", "powered", "true"), FACING_NORTH_MODE_SUBTRACT_POWERED_TRUE = Map.of("facing", "north", "mode", "subtract", "powered", "true"), FACING_SOUTH_MODE_SUBTRACT_POWERED_TRUE = Map.of("facing", "south", "mode", "subtract", "powered", "true"), FACING_WEST_MODE_SUBTRACT_POWERED_TRUE = Map.of("facing", "west", "mode", "subtract", "powered", "true"), POWER_0 = Map.of("power", "0"), POWER_1 = Map.of("power", "1"), POWER_10 = Map.of("power", "10"), POWER_11 = Map.of("power", "11"), POWER_12 = Map.of("power", "12"), POWER_13 = Map.of("power", "13"), POWER_14 = Map.of("power", "14"), POWER_15 = Map.of("power", "15"), POWER_2 = Map.of("power", "2"), POWER_3 = Map.of("power", "3"), POWER_4 = Map.of("power", "4"), POWER_5 = Map.of("power", "5"), POWER_6 = Map.of("power", "6"), POWER_7 = Map.of("power", "7"), POWER_8 = Map.of("power", "8"), POWER_9 = Map.of("power", "9"), ROTATION_0 = Map.of("rotation", "0"), ROTATION_1 = Map.of("rotation", "1"), ROTATION_10 = Map.of("rotation", "10"), ROTATION_11 = Map.of("rotation", "11"), ROTATION_12 = Map.of("rotation", "12"), ROTATION_13 = Map.of("rotation", "13"), ROTATION_14 = Map.of("rotation", "14"), ROTATION_15 = Map.of("rotation", "15"), ROTATION_2 = Map.of("rotation", "2"), ROTATION_3 = Map.of("rotation", "3"), ROTATION_4 = Map.of("rotation", "4"), ROTATION_5 = Map.of("rotation", "5"), ROTATION_6 = Map.of("rotation", "6"), ROTATION_7 = Map.of("rotation", "7"), ROTATION_8 = Map.of("rotation", "8"), ROTATION_9 = Map.of("rotation", "9"), POWERED_FALSE_SHAPE_ASCENDING_EAST = Map.of("powered", "false", "shape", "ascending_east"), POWERED_TRUE_SHAPE_ASCENDING_EAST = Map.of("powered", "true", "shape", "ascending_east"), POWERED_FALSE_SHAPE_ASCENDING_NORTH = Map.of("powered", "false", "shape", "ascending_north"), POWERED_TRUE_SHAPE_ASCENDING_NORTH = Map.of("powered", "true", "shape", "ascending_north"), POWERED_FALSE_SHAPE_ASCENDING_SOUTH = Map.of("powered", "false", "shape", "ascending_south"), POWERED_TRUE_SHAPE_ASCENDING_SOUTH = Map.of("powered", "true", "shape", "ascending_south"), POWERED_FALSE_SHAPE_ASCENDING_WEST = Map.of("powered", "false", "shape", "ascending_west"), POWERED_TRUE_SHAPE_ASCENDING_WEST = Map.of("powered", "true", "shape", "ascending_west"), POWERED_FALSE_SHAPE_EAST_WEST = Map.of("powered", "false", "shape", "east_west"), POWERED_TRUE_SHAPE_EAST_WEST = Map.of("powered", "true", "shape", "east_west"), POWERED_FALSE_SHAPE_NORTH_SOUTH = Map.of("powered", "false", "shape", "north_south"), POWERED_TRUE_SHAPE_NORTH_SOUTH = Map.of("powered", "true", "shape", "north_south"), SNOWY_FALSE = Map.of("snowy", "false"), STAGE_0 = Map.of("stage", "0"), STAGE_1 = Map.of("stage", "1"), FACING_DOWN_TRIGGERED_FALSE = Map.of("facing", "down", "triggered", "false"), FACING_EAST_TRIGGERED_FALSE = Map.of("facing", "east", "triggered", "false"), FACING_NORTH_TRIGGERED_FALSE = Map.of("facing", "north", "triggered", "false"), FACING_SOUTH_TRIGGERED_FALSE = Map.of("facing", "south", "triggered", "false"), FACING_UP_TRIGGERED_FALSE = Map.of("facing", "up", "triggered", "false"), FACING_WEST_TRIGGERED_FALSE = Map.of("facing", "west", "triggered", "false"), FACING_DOWN_TRIGGERED_TRUE = Map.of("facing", "down", "triggered", "true"), FACING_EAST_TRIGGERED_TRUE = Map.of("facing", "east", "triggered", "true"), FACING_NORTH_TRIGGERED_TRUE = Map.of("facing", "north", "triggered", "true"), FACING_SOUTH_TRIGGERED_TRUE = Map.of("facing", "south", "triggered", "true"), FACING_UP_TRIGGERED_TRUE = Map.of("facing", "up", "triggered", "true"), FACING_WEST_TRIGGERED_TRUE = Map.of("facing", "west", "triggered", "true"), TYPE_BOTTOM = Map.of("type", "bottom"), TYPE_DOUBLE = Map.of("type", "double"), TYPE_TOP = Map.of("type", "top"), EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE = Map.of("east", "false", "north", "false", "south", "false", "up", "false", "west", "false"), EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE = Map.of("east", "false", "north", "false", "south", "false", "west", "false"), EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE = Map.of("east", "true", "north", "false", "south", "false", "west", "false"), EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE = Map.of("east", "false", "north", "false", "south", "true", "west", "false"), EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE = Map.of("east", "true", "north", "false", "south", "true", "west", "false"), EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE = Map.of("east", "false", "north", "true", "south", "false", "west", "false"), EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE = Map.of("east", "true", "north", "true", "south", "false", "west", "false"), EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE = Map.of("east", "false", "north", "true", "south", "true", "west", "false"), EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE = Map.of("east", "true", "north", "true", "south", "true", "west", "false"), EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE = Map.of("east", "false", "north", "false", "south", "false", "west", "true"), EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE = Map.of("east", "true", "north", "false", "south", "false", "west", "true"), EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE = Map.of("east", "false", "north", "false", "south", "true", "west", "true"), EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE = Map.of("east", "true", "north", "false", "south", "true", "west", "true"), EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE = Map.of("east", "false", "north", "true", "south", "false", "west", "true"), EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE = Map.of("east", "true", "north", "true", "south", "false", "west", "true"), EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE = Map.of("east", "false", "north", "true", "south", "true", "west", "true"), EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE = Map.of("east", "true", "north", "true", "south", "true", "west", "true");
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static Dynamic<?> createStateDynamic(String name) {
/*   672 */     return (new Dynamic((DynamicOps)JavaOps.INSTANCE, Map.of("Name", name))).convert((DynamicOps)NbtOps.INSTANCE);
/*       */   }
/*       */   
/*       */   private static Dynamic<?> createStateDynamic(String name, Map<String, String> properties) {
/*   676 */     return (new Dynamic((DynamicOps)JavaOps.INSTANCE, Map.of("Name", name, "Properties", properties))).convert((DynamicOps)NbtOps.INSTANCE);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStates(int oldIdAndMeta, Dynamic<?> newStateDynamic, Dynamic<?>... oldStateDynamics) {
/*   683 */     OLD_STATE_TO_DYNAMIC[oldIdAndMeta] = newStateDynamic;
/*   684 */     int i = oldIdAndMeta >> 4;
/*   685 */     if (OLD_BLOCK_TO_DYNAMIC[i] == null) {
/*   686 */       OLD_BLOCK_TO_DYNAMIC[i] = newStateDynamic;
/*       */     }
/*       */     
/*   689 */     for (Dynamic<?> dynamic : oldStateDynamics) {
/*   690 */       String string = dynamic.get("Name").asString("");
/*   691 */       OLD_BLOCK_TO_ID.putIfAbsent(string, oldIdAndMeta);
/*   692 */       OLD_STATE_TO_ID.put(dynamic, oldIdAndMeta);
/*       */     } 
/*       */   }
/*       */   
/*       */   private static void fillEmptyStates() {
/*   697 */     for (int i = 0; i < OLD_STATE_TO_DYNAMIC.length; i++) {
/*   698 */       if (OLD_STATE_TO_DYNAMIC[i] == null) {
/*   699 */         OLD_STATE_TO_DYNAMIC[i] = OLD_BLOCK_TO_DYNAMIC[i >> 4];
/*       */       }
/*       */     } 
/*       */   }
/*       */   
/*       */   public static Dynamic<?> lookupState(Dynamic<?> dynamic) {
/*   705 */     int i = OLD_STATE_TO_ID.getInt(dynamic);
/*   706 */     if (i < 0 || i >= OLD_STATE_TO_DYNAMIC.length)
/*       */     {
/*       */ 
/*       */       
/*   710 */       return dynamic; } 
/*       */     Dynamic<?> dynamic2 = OLD_STATE_TO_DYNAMIC[i];
/*       */     return (dynamic2 == null) ? dynamic : dynamic2;
/*       */   }
/*       */   public static String lookupBlock(String oldBlockName) {
/*   715 */     int i = OLD_BLOCK_TO_ID.getInt(oldBlockName);
/*   716 */     if (i < 0 || i >= OLD_STATE_TO_DYNAMIC.length)
/*       */     {
/*       */ 
/*       */       
/*   720 */       return oldBlockName; } 
/*       */     Dynamic<?> dynamic = OLD_STATE_TO_DYNAMIC[i];
/*       */     return (dynamic == null) ? oldBlockName : dynamic.get("Name").asString("");
/*       */   }
/*       */   public static String lookupStateBlock(int stateId) {
/*   725 */     if (stateId < 0 || stateId >= OLD_STATE_TO_DYNAMIC.length)
/*       */     {
/*       */ 
/*       */       
/*   729 */       return "minecraft:air"; } 
/*       */     Dynamic<?> dynamic = OLD_STATE_TO_DYNAMIC[stateId];
/*       */     return (dynamic == null) ? "minecraft:air" : dynamic.get("Name").asString("");
/*       */   }
/*       */   public static Dynamic<?> lookupState(int stateId) {
/*   734 */     Dynamic<?> dynamic = null;
/*   735 */     if (stateId >= 0 && stateId < OLD_STATE_TO_DYNAMIC.length) {
/*   736 */       dynamic = OLD_STATE_TO_DYNAMIC[stateId];
/*       */     }
/*       */     
/*   739 */     return (dynamic == null) ? OLD_STATE_TO_DYNAMIC[0] : dynamic;
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks0To15() {
/*   746 */     putStates(0, createStateDynamic("minecraft:air"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:air") });
/*   747 */     putStates(16, createStateDynamic("minecraft:stone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone", Map.of("variant", "stone")) });
/*   748 */     putStates(17, createStateDynamic("minecraft:granite"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone", Map.of("variant", "granite")) });
/*   749 */     putStates(18, createStateDynamic("minecraft:polished_granite"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone", Map.of("variant", "smooth_granite")) });
/*   750 */     putStates(19, createStateDynamic("minecraft:diorite"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone", Map.of("variant", "diorite")) });
/*   751 */     putStates(20, createStateDynamic("minecraft:polished_diorite"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone", Map.of("variant", "smooth_diorite")) });
/*   752 */     putStates(21, createStateDynamic("minecraft:andesite"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone", Map.of("variant", "andesite")) });
/*   753 */     putStates(22, createStateDynamic("minecraft:polished_andesite"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone", Map.of("variant", "smooth_andesite")) });
/*       */     
/*   755 */     putStates(32, createStateDynamic("minecraft:grass_block", SNOWY_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:grass", SNOWY_FALSE), createStateDynamic("minecraft:grass", Map.of("snowy", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   761 */     putStates(48, createStateDynamic("minecraft:dirt"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dirt", Map.of("snowy", "false", "variant", "dirt")), createStateDynamic("minecraft:dirt", Map.of("snowy", "true", "variant", "dirt")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   767 */     putStates(49, createStateDynamic("minecraft:coarse_dirt"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dirt", Map.of("snowy", "false", "variant", "coarse_dirt")), createStateDynamic("minecraft:dirt", Map.of("snowy", "true", "variant", "coarse_dirt")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   773 */     putStates(50, createStateDynamic("minecraft:podzol", SNOWY_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dirt", Map.of("snowy", "false", "variant", "podzol")), createStateDynamic("minecraft:dirt", Map.of("snowy", "true", "variant", "podzol")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   778 */     putStates(64, createStateDynamic("minecraft:cobblestone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cobblestone") });
/*   779 */     putStates(80, createStateDynamic("minecraft:oak_planks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:planks", Map.of("variant", "oak")) });
/*   780 */     putStates(81, createStateDynamic("minecraft:spruce_planks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:planks", Map.of("variant", "spruce")) });
/*   781 */     putStates(82, createStateDynamic("minecraft:birch_planks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:planks", Map.of("variant", "birch")) });
/*   782 */     putStates(83, createStateDynamic("minecraft:jungle_planks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:planks", Map.of("variant", "jungle")) });
/*   783 */     putStates(84, createStateDynamic("minecraft:acacia_planks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:planks", Map.of("variant", "acacia")) });
/*   784 */     putStates(85, createStateDynamic("minecraft:dark_oak_planks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:planks", Map.of("variant", "dark_oak")) });
/*   785 */     putStates(96, createStateDynamic("minecraft:oak_sapling", STAGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "0", "type", "oak")) });
/*   786 */     putStates(97, createStateDynamic("minecraft:spruce_sapling", STAGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "0", "type", "spruce")) });
/*   787 */     putStates(98, createStateDynamic("minecraft:birch_sapling", STAGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "0", "type", "birch")) });
/*   788 */     putStates(99, createStateDynamic("minecraft:jungle_sapling", STAGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "0", "type", "jungle")) });
/*   789 */     putStates(100, createStateDynamic("minecraft:acacia_sapling", STAGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "0", "type", "acacia")) });
/*   790 */     putStates(101, createStateDynamic("minecraft:dark_oak_sapling", STAGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "0", "type", "dark_oak")) });
/*   791 */     putStates(104, createStateDynamic("minecraft:oak_sapling", STAGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "1", "type", "oak")) });
/*   792 */     putStates(105, createStateDynamic("minecraft:spruce_sapling", STAGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "1", "type", "spruce")) });
/*   793 */     putStates(106, createStateDynamic("minecraft:birch_sapling", STAGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "1", "type", "birch")) });
/*   794 */     putStates(107, createStateDynamic("minecraft:jungle_sapling", STAGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "1", "type", "jungle")) });
/*   795 */     putStates(108, createStateDynamic("minecraft:acacia_sapling", STAGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "1", "type", "acacia")) });
/*   796 */     putStates(109, createStateDynamic("minecraft:dark_oak_sapling", STAGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sapling", Map.of("stage", "1", "type", "dark_oak")) });
/*   797 */     putStates(112, createStateDynamic("minecraft:bedrock"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bedrock") });
/*   798 */     putStates(128, createStateDynamic("minecraft:water", LEVEL_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_0) });
/*   799 */     putStates(129, createStateDynamic("minecraft:water", LEVEL_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_1) });
/*   800 */     putStates(130, createStateDynamic("minecraft:water", LEVEL_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_2) });
/*   801 */     putStates(131, createStateDynamic("minecraft:water", LEVEL_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_3) });
/*   802 */     putStates(132, createStateDynamic("minecraft:water", LEVEL_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_4) });
/*   803 */     putStates(133, createStateDynamic("minecraft:water", LEVEL_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_5) });
/*   804 */     putStates(134, createStateDynamic("minecraft:water", LEVEL_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_6) });
/*   805 */     putStates(135, createStateDynamic("minecraft:water", LEVEL_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_7) });
/*   806 */     putStates(136, createStateDynamic("minecraft:water", LEVEL_8), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_8) });
/*   807 */     putStates(137, createStateDynamic("minecraft:water", LEVEL_9), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_9) });
/*   808 */     putStates(138, createStateDynamic("minecraft:water", LEVEL_10), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_10) });
/*   809 */     putStates(139, createStateDynamic("minecraft:water", LEVEL_11), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_11) });
/*   810 */     putStates(140, createStateDynamic("minecraft:water", LEVEL_12), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_12) });
/*   811 */     putStates(141, createStateDynamic("minecraft:water", LEVEL_13), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_13) });
/*   812 */     putStates(142, createStateDynamic("minecraft:water", LEVEL_14), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_14) });
/*   813 */     putStates(143, createStateDynamic("minecraft:water", LEVEL_15), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_water", LEVEL_15) });
/*   814 */     putStates(144, createStateDynamic("minecraft:water", LEVEL_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_0) });
/*   815 */     putStates(145, createStateDynamic("minecraft:water", LEVEL_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_1) });
/*   816 */     putStates(146, createStateDynamic("minecraft:water", LEVEL_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_2) });
/*   817 */     putStates(147, createStateDynamic("minecraft:water", LEVEL_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_3) });
/*   818 */     putStates(148, createStateDynamic("minecraft:water", LEVEL_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_4) });
/*   819 */     putStates(149, createStateDynamic("minecraft:water", LEVEL_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_5) });
/*   820 */     putStates(150, createStateDynamic("minecraft:water", LEVEL_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_6) });
/*   821 */     putStates(151, createStateDynamic("minecraft:water", LEVEL_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_7) });
/*   822 */     putStates(152, createStateDynamic("minecraft:water", LEVEL_8), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_8) });
/*   823 */     putStates(153, createStateDynamic("minecraft:water", LEVEL_9), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_9) });
/*   824 */     putStates(154, createStateDynamic("minecraft:water", LEVEL_10), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_10) });
/*   825 */     putStates(155, createStateDynamic("minecraft:water", LEVEL_11), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_11) });
/*   826 */     putStates(156, createStateDynamic("minecraft:water", LEVEL_12), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_12) });
/*   827 */     putStates(157, createStateDynamic("minecraft:water", LEVEL_13), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_13) });
/*   828 */     putStates(158, createStateDynamic("minecraft:water", LEVEL_14), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_14) });
/*   829 */     putStates(159, createStateDynamic("minecraft:water", LEVEL_15), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:water", LEVEL_15) });
/*   830 */     putStates(160, createStateDynamic("minecraft:lava", LEVEL_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_0) });
/*   831 */     putStates(161, createStateDynamic("minecraft:lava", LEVEL_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_1) });
/*   832 */     putStates(162, createStateDynamic("minecraft:lava", LEVEL_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_2) });
/*   833 */     putStates(163, createStateDynamic("minecraft:lava", LEVEL_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_3) });
/*   834 */     putStates(164, createStateDynamic("minecraft:lava", LEVEL_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_4) });
/*   835 */     putStates(165, createStateDynamic("minecraft:lava", LEVEL_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_5) });
/*   836 */     putStates(166, createStateDynamic("minecraft:lava", LEVEL_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_6) });
/*   837 */     putStates(167, createStateDynamic("minecraft:lava", LEVEL_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_7) });
/*   838 */     putStates(168, createStateDynamic("minecraft:lava", LEVEL_8), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_8) });
/*   839 */     putStates(169, createStateDynamic("minecraft:lava", LEVEL_9), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_9) });
/*   840 */     putStates(170, createStateDynamic("minecraft:lava", LEVEL_10), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_10) });
/*   841 */     putStates(171, createStateDynamic("minecraft:lava", LEVEL_11), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_11) });
/*   842 */     putStates(172, createStateDynamic("minecraft:lava", LEVEL_12), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_12) });
/*   843 */     putStates(173, createStateDynamic("minecraft:lava", LEVEL_13), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_13) });
/*   844 */     putStates(174, createStateDynamic("minecraft:lava", LEVEL_14), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_14) });
/*   845 */     putStates(175, createStateDynamic("minecraft:lava", LEVEL_15), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flowing_lava", LEVEL_15) });
/*   846 */     putStates(176, createStateDynamic("minecraft:lava", LEVEL_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_0) });
/*   847 */     putStates(177, createStateDynamic("minecraft:lava", LEVEL_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_1) });
/*   848 */     putStates(178, createStateDynamic("minecraft:lava", LEVEL_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_2) });
/*   849 */     putStates(179, createStateDynamic("minecraft:lava", LEVEL_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_3) });
/*   850 */     putStates(180, createStateDynamic("minecraft:lava", LEVEL_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_4) });
/*   851 */     putStates(181, createStateDynamic("minecraft:lava", LEVEL_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_5) });
/*   852 */     putStates(182, createStateDynamic("minecraft:lava", LEVEL_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_6) });
/*   853 */     putStates(183, createStateDynamic("minecraft:lava", LEVEL_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_7) });
/*   854 */     putStates(184, createStateDynamic("minecraft:lava", LEVEL_8), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_8) });
/*   855 */     putStates(185, createStateDynamic("minecraft:lava", LEVEL_9), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_9) });
/*   856 */     putStates(186, createStateDynamic("minecraft:lava", LEVEL_10), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_10) });
/*   857 */     putStates(187, createStateDynamic("minecraft:lava", LEVEL_11), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_11) });
/*   858 */     putStates(188, createStateDynamic("minecraft:lava", LEVEL_12), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_12) });
/*   859 */     putStates(189, createStateDynamic("minecraft:lava", LEVEL_13), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_13) });
/*   860 */     putStates(190, createStateDynamic("minecraft:lava", LEVEL_14), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_14) });
/*   861 */     putStates(191, createStateDynamic("minecraft:lava", LEVEL_15), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lava", LEVEL_15) });
/*   862 */     putStates(192, createStateDynamic("minecraft:sand"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sand", Map.of("variant", "sand")) });
/*   863 */     putStates(193, createStateDynamic("minecraft:red_sand"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sand", Map.of("variant", "red_sand")) });
/*   864 */     putStates(208, createStateDynamic("minecraft:gravel"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gravel") });
/*   865 */     putStates(224, createStateDynamic("minecraft:gold_ore"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gold_ore") });
/*   866 */     putStates(240, createStateDynamic("minecraft:iron_ore"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_ore") });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks16To31() {
/*   873 */     putStates(256, createStateDynamic("minecraft:coal_ore"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:coal_ore") });
/*   874 */     putStates(272, createStateDynamic("minecraft:oak_log", AXIS_Y), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "y", "variant", "oak")) });
/*   875 */     putStates(273, createStateDynamic("minecraft:spruce_log", AXIS_Y), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "y", "variant", "spruce")) });
/*   876 */     putStates(274, createStateDynamic("minecraft:birch_log", AXIS_Y), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "y", "variant", "birch")) });
/*   877 */     putStates(275, createStateDynamic("minecraft:jungle_log", AXIS_Y), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "y", "variant", "jungle")) });
/*   878 */     putStates(276, createStateDynamic("minecraft:oak_log", AXIS_X), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "x", "variant", "oak")) });
/*   879 */     putStates(277, createStateDynamic("minecraft:spruce_log", AXIS_X), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "x", "variant", "spruce")) });
/*   880 */     putStates(278, createStateDynamic("minecraft:birch_log", AXIS_X), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "x", "variant", "birch")) });
/*   881 */     putStates(279, createStateDynamic("minecraft:jungle_log", AXIS_X), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "x", "variant", "jungle")) });
/*   882 */     putStates(280, createStateDynamic("minecraft:oak_log", AXIS_Z), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "z", "variant", "oak")) });
/*   883 */     putStates(281, createStateDynamic("minecraft:spruce_log", AXIS_Z), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "z", "variant", "spruce")) });
/*   884 */     putStates(282, createStateDynamic("minecraft:birch_log", AXIS_Z), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "z", "variant", "birch")) });
/*   885 */     putStates(283, createStateDynamic("minecraft:jungle_log", AXIS_Z), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "z", "variant", "jungle")) });
/*   886 */     putStates(284, createStateDynamic("minecraft:oak_bark"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "none", "variant", "oak")) });
/*   887 */     putStates(285, createStateDynamic("minecraft:spruce_bark"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "none", "variant", "spruce")) });
/*   888 */     putStates(286, createStateDynamic("minecraft:birch_bark"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "none", "variant", "birch")) });
/*   889 */     putStates(287, createStateDynamic("minecraft:jungle_bark"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log", Map.of("axis", "none", "variant", "jungle")) });
/*       */     
/*   891 */     putStates(288, createStateDynamic("minecraft:oak_leaves", CHECK_DECAY_FALSE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "false", "decayable", "true", "variant", "oak")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   896 */     putStates(289, createStateDynamic("minecraft:spruce_leaves", CHECK_DECAY_FALSE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "false", "decayable", "true", "variant", "spruce")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   901 */     putStates(290, createStateDynamic("minecraft:birch_leaves", CHECK_DECAY_FALSE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "false", "decayable", "true", "variant", "birch")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   906 */     putStates(291, createStateDynamic("minecraft:jungle_leaves", CHECK_DECAY_FALSE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "false", "decayable", "true", "variant", "jungle")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   911 */     putStates(292, createStateDynamic("minecraft:oak_leaves", CHECK_DECAY_FALSE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "false", "decayable", "false", "variant", "oak")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   916 */     putStates(293, createStateDynamic("minecraft:spruce_leaves", CHECK_DECAY_FALSE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "false", "decayable", "false", "variant", "spruce")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   921 */     putStates(294, createStateDynamic("minecraft:birch_leaves", CHECK_DECAY_FALSE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "false", "decayable", "false", "variant", "birch")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   926 */     putStates(295, createStateDynamic("minecraft:jungle_leaves", CHECK_DECAY_FALSE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "false", "decayable", "false", "variant", "jungle")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   931 */     putStates(296, createStateDynamic("minecraft:oak_leaves", CHECK_DECAY_TRUE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "true", "decayable", "true", "variant", "oak")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   936 */     putStates(297, createStateDynamic("minecraft:spruce_leaves", CHECK_DECAY_TRUE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "true", "decayable", "true", "variant", "spruce")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   941 */     putStates(298, createStateDynamic("minecraft:birch_leaves", CHECK_DECAY_TRUE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "true", "decayable", "true", "variant", "birch")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   946 */     putStates(299, createStateDynamic("minecraft:jungle_leaves", CHECK_DECAY_TRUE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "true", "decayable", "true", "variant", "jungle")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   951 */     putStates(300, createStateDynamic("minecraft:oak_leaves", CHECK_DECAY_TRUE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "true", "decayable", "false", "variant", "oak")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   956 */     putStates(301, createStateDynamic("minecraft:spruce_leaves", CHECK_DECAY_TRUE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "true", "decayable", "false", "variant", "spruce")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   961 */     putStates(302, createStateDynamic("minecraft:birch_leaves", CHECK_DECAY_TRUE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "true", "decayable", "false", "variant", "birch")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*   966 */     putStates(303, createStateDynamic("minecraft:jungle_leaves", CHECK_DECAY_TRUE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves", Map.of("check_decay", "true", "decayable", "false", "variant", "jungle")) });
/*       */ 
/*       */ 
/*       */     
/*   970 */     putStates(304, createStateDynamic("minecraft:sponge"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sponge", Map.of("wet", "false")) });
/*   971 */     putStates(305, createStateDynamic("minecraft:wet_sponge"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sponge", Map.of("wet", "true")) });
/*   972 */     putStates(320, createStateDynamic("minecraft:glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:glass") });
/*   973 */     putStates(336, createStateDynamic("minecraft:lapis_ore"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lapis_ore") });
/*   974 */     putStates(352, createStateDynamic("minecraft:lapis_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lapis_block") });
/*   975 */     putStates(368, createStateDynamic("minecraft:dispenser", FACING_DOWN_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_DOWN_TRIGGERED_FALSE) });
/*   976 */     putStates(369, createStateDynamic("minecraft:dispenser", FACING_UP_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_UP_TRIGGERED_FALSE) });
/*       */     
/*   978 */     putStates(370, createStateDynamic("minecraft:dispenser", FACING_NORTH_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_NORTH_TRIGGERED_FALSE) });
/*       */ 
/*       */     
/*   981 */     putStates(371, createStateDynamic("minecraft:dispenser", FACING_SOUTH_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_SOUTH_TRIGGERED_FALSE) });
/*       */     
/*   983 */     putStates(372, createStateDynamic("minecraft:dispenser", FACING_WEST_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_WEST_TRIGGERED_FALSE) });
/*   984 */     putStates(373, createStateDynamic("minecraft:dispenser", FACING_EAST_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_EAST_TRIGGERED_FALSE) });
/*   985 */     putStates(376, createStateDynamic("minecraft:dispenser", FACING_DOWN_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_DOWN_TRIGGERED_TRUE) });
/*   986 */     putStates(377, createStateDynamic("minecraft:dispenser", FACING_UP_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_UP_TRIGGERED_TRUE) });
/*   987 */     putStates(378, createStateDynamic("minecraft:dispenser", FACING_NORTH_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_NORTH_TRIGGERED_TRUE) });
/*   988 */     putStates(379, createStateDynamic("minecraft:dispenser", FACING_SOUTH_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_SOUTH_TRIGGERED_TRUE) });
/*   989 */     putStates(380, createStateDynamic("minecraft:dispenser", FACING_WEST_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_WEST_TRIGGERED_TRUE) });
/*   990 */     putStates(381, createStateDynamic("minecraft:dispenser", FACING_EAST_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dispenser", FACING_EAST_TRIGGERED_TRUE) });
/*   991 */     putStates(384, createStateDynamic("minecraft:sandstone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sandstone", Map.of("type", "sandstone")) });
/*   992 */     putStates(385, createStateDynamic("minecraft:chiseled_sandstone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sandstone", Map.of("type", "chiseled_sandstone")) });
/*   993 */     putStates(386, createStateDynamic("minecraft:cut_sandstone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sandstone", Map.of("type", "smooth_sandstone")) });
/*   994 */     putStates(400, createStateDynamic("minecraft:note_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:noteblock") });
/*       */     
/*   996 */     putStates(416, createStateDynamic("minecraft:red_bed", Map.of("facing", "south", "occupied", "false", "part", "foot")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "south", "occupied", "false", "part", "foot")), createStateDynamic("minecraft:bed", Map.of("facing", "south", "occupied", "true", "part", "foot")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1002 */     putStates(417, createStateDynamic("minecraft:red_bed", Map.of("facing", "west", "occupied", "false", "part", "foot")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "west", "occupied", "false", "part", "foot")), createStateDynamic("minecraft:bed", Map.of("facing", "west", "occupied", "true", "part", "foot")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1008 */     putStates(418, createStateDynamic("minecraft:red_bed", Map.of("facing", "north", "occupied", "false", "part", "foot")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "north", "occupied", "false", "part", "foot")), createStateDynamic("minecraft:bed", Map.of("facing", "north", "occupied", "true", "part", "foot")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1014 */     putStates(419, createStateDynamic("minecraft:red_bed", Map.of("facing", "east", "occupied", "false", "part", "foot")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "east", "occupied", "false", "part", "foot")), createStateDynamic("minecraft:bed", Map.of("facing", "east", "occupied", "true", "part", "foot")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1020 */     putStates(424, createStateDynamic("minecraft:red_bed", Map.of("facing", "south", "occupied", "false", "part", "head")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "south", "occupied", "false", "part", "head")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1025 */     putStates(425, createStateDynamic("minecraft:red_bed", Map.of("facing", "west", "occupied", "false", "part", "head")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "west", "occupied", "false", "part", "head")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1030 */     putStates(426, createStateDynamic("minecraft:red_bed", Map.of("facing", "north", "occupied", "false", "part", "head")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "north", "occupied", "false", "part", "head")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1035 */     putStates(427, createStateDynamic("minecraft:red_bed", Map.of("facing", "east", "occupied", "false", "part", "head")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "east", "occupied", "false", "part", "head")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1040 */     putStates(428, createStateDynamic("minecraft:red_bed", Map.of("facing", "south", "occupied", "true", "part", "head")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "south", "occupied", "true", "part", "head")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1045 */     putStates(429, createStateDynamic("minecraft:red_bed", Map.of("facing", "west", "occupied", "true", "part", "head")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "west", "occupied", "true", "part", "head")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1050 */     putStates(430, createStateDynamic("minecraft:red_bed", Map.of("facing", "north", "occupied", "true", "part", "head")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "north", "occupied", "true", "part", "head")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1055 */     putStates(431, createStateDynamic("minecraft:red_bed", Map.of("facing", "east", "occupied", "true", "part", "head")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bed", Map.of("facing", "east", "occupied", "true", "part", "head")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1060 */     putStates(432, createStateDynamic("minecraft:powered_rail", POWERED_FALSE_SHAPE_NORTH_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_FALSE_SHAPE_NORTH_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1065 */     putStates(433, createStateDynamic("minecraft:powered_rail", POWERED_FALSE_SHAPE_EAST_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_FALSE_SHAPE_EAST_WEST) });
/*       */ 
/*       */     
/*  1068 */     putStates(434, createStateDynamic("minecraft:powered_rail", POWERED_FALSE_SHAPE_ASCENDING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_FALSE_SHAPE_ASCENDING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1073 */     putStates(435, createStateDynamic("minecraft:powered_rail", POWERED_FALSE_SHAPE_ASCENDING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_FALSE_SHAPE_ASCENDING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1078 */     putStates(436, createStateDynamic("minecraft:powered_rail", POWERED_FALSE_SHAPE_ASCENDING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_FALSE_SHAPE_ASCENDING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1083 */     putStates(437, createStateDynamic("minecraft:powered_rail", POWERED_FALSE_SHAPE_ASCENDING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_FALSE_SHAPE_ASCENDING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1088 */     putStates(440, createStateDynamic("minecraft:powered_rail", POWERED_TRUE_SHAPE_NORTH_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_TRUE_SHAPE_NORTH_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1093 */     putStates(441, createStateDynamic("minecraft:powered_rail", POWERED_TRUE_SHAPE_EAST_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_TRUE_SHAPE_EAST_WEST) });
/*       */ 
/*       */     
/*  1096 */     putStates(442, createStateDynamic("minecraft:powered_rail", POWERED_TRUE_SHAPE_ASCENDING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_TRUE_SHAPE_ASCENDING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1101 */     putStates(443, createStateDynamic("minecraft:powered_rail", POWERED_TRUE_SHAPE_ASCENDING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_TRUE_SHAPE_ASCENDING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1106 */     putStates(444, createStateDynamic("minecraft:powered_rail", POWERED_TRUE_SHAPE_ASCENDING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_TRUE_SHAPE_ASCENDING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1111 */     putStates(445, createStateDynamic("minecraft:powered_rail", POWERED_TRUE_SHAPE_ASCENDING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:golden_rail", POWERED_TRUE_SHAPE_ASCENDING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1116 */     putStates(448, createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_NORTH_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_NORTH_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1121 */     putStates(449, createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_EAST_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_EAST_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1126 */     putStates(450, createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_ASCENDING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_ASCENDING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1131 */     putStates(451, createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_ASCENDING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_ASCENDING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1136 */     putStates(452, createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_ASCENDING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_ASCENDING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1141 */     putStates(453, createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_ASCENDING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_FALSE_SHAPE_ASCENDING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1146 */     putStates(456, createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_NORTH_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_NORTH_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1151 */     putStates(457, createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_EAST_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_EAST_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1156 */     putStates(458, createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_ASCENDING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_ASCENDING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1161 */     putStates(459, createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_ASCENDING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_ASCENDING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1166 */     putStates(460, createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_ASCENDING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_ASCENDING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1171 */     putStates(461, createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_ASCENDING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:detector_rail", POWERED_TRUE_SHAPE_ASCENDING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1176 */     putStates(464, createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_DOWN) });
/*       */ 
/*       */     
/*  1179 */     putStates(465, createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_UP) });
/*       */ 
/*       */     
/*  1182 */     putStates(466, createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_NORTH) });
/*       */ 
/*       */     
/*  1185 */     putStates(467, createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_SOUTH) });
/*       */ 
/*       */     
/*  1188 */     putStates(468, createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_WEST) });
/*       */ 
/*       */     
/*  1191 */     putStates(469, createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_FALSE_FACING_EAST) });
/*       */ 
/*       */     
/*  1194 */     putStates(472, createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_DOWN) });
/*       */     
/*  1196 */     putStates(473, createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_UP) });
/*       */     
/*  1198 */     putStates(474, createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_NORTH) });
/*       */ 
/*       */     
/*  1201 */     putStates(475, createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_SOUTH) });
/*       */ 
/*       */     
/*  1204 */     putStates(476, createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_WEST) });
/*       */ 
/*       */     
/*  1207 */     putStates(477, createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sticky_piston", EXTENDED_TRUE_FACING_EAST) });
/*       */     
/*  1209 */     putStates(480, createStateDynamic("minecraft:cobweb"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:web") });
/*  1210 */     putStates(496, createStateDynamic("minecraft:dead_bush"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tallgrass", Map.of("type", "dead_bush")) });
/*  1211 */     putStates(497, createStateDynamic("minecraft:grass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tallgrass", Map.of("type", "tall_grass")) });
/*  1212 */     putStates(498, createStateDynamic("minecraft:fern"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tallgrass", Map.of("type", "fern")) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks32To47() {
/*  1219 */     putStates(512, createStateDynamic("minecraft:dead_bush"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:deadbush") });
/*  1220 */     putStates(528, createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_DOWN) });
/*  1221 */     putStates(529, createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_UP) });
/*  1222 */     putStates(530, createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_NORTH) });
/*  1223 */     putStates(531, createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_SOUTH) });
/*  1224 */     putStates(532, createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_WEST) });
/*  1225 */     putStates(533, createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_FALSE_FACING_EAST) });
/*  1226 */     putStates(536, createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_DOWN) });
/*  1227 */     putStates(537, createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_UP) });
/*  1228 */     putStates(538, createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_NORTH) });
/*  1229 */     putStates(539, createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_SOUTH) });
/*  1230 */     putStates(540, createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_WEST) });
/*  1231 */     putStates(541, createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston", EXTENDED_TRUE_FACING_EAST) });
/*       */     
/*  1233 */     putStates(544, createStateDynamic("minecraft:piston_head", Map.of("facing", "down", "short", "false", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "down", "short", "false", "type", "normal")), createStateDynamic("minecraft:piston_head", Map.of("facing", "down", "short", "true", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1239 */     putStates(545, createStateDynamic("minecraft:piston_head", Map.of("facing", "up", "short", "false", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "up", "short", "false", "type", "normal")), createStateDynamic("minecraft:piston_head", Map.of("facing", "up", "short", "true", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1245 */     putStates(546, createStateDynamic("minecraft:piston_head", Map.of("facing", "north", "short", "false", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "north", "short", "false", "type", "normal")), createStateDynamic("minecraft:piston_head", Map.of("facing", "north", "short", "true", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1251 */     putStates(547, createStateDynamic("minecraft:piston_head", Map.of("facing", "south", "short", "false", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "south", "short", "false", "type", "normal")), createStateDynamic("minecraft:piston_head", Map.of("facing", "south", "short", "true", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1257 */     putStates(548, createStateDynamic("minecraft:piston_head", Map.of("facing", "west", "short", "false", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "west", "short", "false", "type", "normal")), createStateDynamic("minecraft:piston_head", Map.of("facing", "west", "short", "true", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1263 */     putStates(549, createStateDynamic("minecraft:piston_head", Map.of("facing", "east", "short", "false", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "east", "short", "false", "type", "normal")), createStateDynamic("minecraft:piston_head", Map.of("facing", "east", "short", "true", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1269 */     putStates(552, createStateDynamic("minecraft:piston_head", Map.of("facing", "down", "short", "false", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "down", "short", "false", "type", "sticky")), createStateDynamic("minecraft:piston_head", Map.of("facing", "down", "short", "true", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1275 */     putStates(553, createStateDynamic("minecraft:piston_head", Map.of("facing", "up", "short", "false", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "up", "short", "false", "type", "sticky")), createStateDynamic("minecraft:piston_head", Map.of("facing", "up", "short", "true", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1281 */     putStates(554, createStateDynamic("minecraft:piston_head", Map.of("facing", "north", "short", "false", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "north", "short", "false", "type", "sticky")), createStateDynamic("minecraft:piston_head", Map.of("facing", "north", "short", "true", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1287 */     putStates(555, createStateDynamic("minecraft:piston_head", Map.of("facing", "south", "short", "false", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "south", "short", "false", "type", "sticky")), createStateDynamic("minecraft:piston_head", Map.of("facing", "south", "short", "true", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1293 */     putStates(556, createStateDynamic("minecraft:piston_head", Map.of("facing", "west", "short", "false", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "west", "short", "false", "type", "sticky")), createStateDynamic("minecraft:piston_head", Map.of("facing", "west", "short", "true", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1299 */     putStates(557, createStateDynamic("minecraft:piston_head", Map.of("facing", "east", "short", "false", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_head", Map.of("facing", "east", "short", "false", "type", "sticky")), createStateDynamic("minecraft:piston_head", Map.of("facing", "east", "short", "true", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1304 */     putStates(560, createStateDynamic("minecraft:white_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_WHITE) });
/*  1305 */     putStates(561, createStateDynamic("minecraft:orange_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_ORANGE) });
/*  1306 */     putStates(562, createStateDynamic("minecraft:magenta_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_MAGENTA) });
/*  1307 */     putStates(563, createStateDynamic("minecraft:light_blue_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_LIGHT_BLUE) });
/*  1308 */     putStates(564, createStateDynamic("minecraft:yellow_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_YELLOW) });
/*  1309 */     putStates(565, createStateDynamic("minecraft:lime_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_LIME) });
/*  1310 */     putStates(566, createStateDynamic("minecraft:pink_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_PINK) });
/*  1311 */     putStates(567, createStateDynamic("minecraft:gray_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_GRAY) });
/*  1312 */     putStates(568, createStateDynamic("minecraft:light_gray_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_SILVER) });
/*  1313 */     putStates(569, createStateDynamic("minecraft:cyan_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_CYAN) });
/*  1314 */     putStates(570, createStateDynamic("minecraft:purple_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_PURPLE) });
/*  1315 */     putStates(571, createStateDynamic("minecraft:blue_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_BLUE) });
/*  1316 */     putStates(572, createStateDynamic("minecraft:brown_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_BROWN) });
/*  1317 */     putStates(573, createStateDynamic("minecraft:green_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_GREEN) });
/*  1318 */     putStates(574, createStateDynamic("minecraft:red_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_RED) });
/*  1319 */     putStates(575, createStateDynamic("minecraft:black_wool"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wool", COLOR_BLACK) });
/*       */     
/*  1321 */     putStates(576, createStateDynamic("minecraft:moving_piston", Map.of("facing", "down", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "down", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1326 */     putStates(577, createStateDynamic("minecraft:moving_piston", Map.of("facing", "up", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "up", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1331 */     putStates(578, createStateDynamic("minecraft:moving_piston", Map.of("facing", "north", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "north", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1336 */     putStates(579, createStateDynamic("minecraft:moving_piston", Map.of("facing", "south", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "south", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1341 */     putStates(580, createStateDynamic("minecraft:moving_piston", Map.of("facing", "west", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "west", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1346 */     putStates(581, createStateDynamic("minecraft:moving_piston", Map.of("facing", "east", "type", "normal")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "east", "type", "normal")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1351 */     putStates(584, createStateDynamic("minecraft:moving_piston", Map.of("facing", "down", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "down", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1356 */     putStates(585, createStateDynamic("minecraft:moving_piston", Map.of("facing", "up", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "up", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1361 */     putStates(586, createStateDynamic("minecraft:moving_piston", Map.of("facing", "north", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "north", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1366 */     putStates(587, createStateDynamic("minecraft:moving_piston", Map.of("facing", "south", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "south", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1371 */     putStates(588, createStateDynamic("minecraft:moving_piston", Map.of("facing", "west", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "west", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1376 */     putStates(589, createStateDynamic("minecraft:moving_piston", Map.of("facing", "east", "type", "sticky")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:piston_extension", Map.of("facing", "east", "type", "sticky")) });
/*       */ 
/*       */ 
/*       */     
/*  1380 */     putStates(592, createStateDynamic("minecraft:dandelion"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:yellow_flower", Map.of("type", "dandelion")) });
/*  1381 */     putStates(608, createStateDynamic("minecraft:poppy"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_flower", Map.of("type", "poppy")) });
/*  1382 */     putStates(609, createStateDynamic("minecraft:blue_orchid"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_flower", Map.of("type", "blue_orchid")) });
/*  1383 */     putStates(610, createStateDynamic("minecraft:allium"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_flower", Map.of("type", "allium")) });
/*  1384 */     putStates(611, createStateDynamic("minecraft:azure_bluet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_flower", Map.of("type", "houstonia")) });
/*  1385 */     putStates(612, createStateDynamic("minecraft:red_tulip"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_flower", Map.of("type", "red_tulip")) });
/*  1386 */     putStates(613, createStateDynamic("minecraft:orange_tulip"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_flower", Map.of("type", "orange_tulip")) });
/*  1387 */     putStates(614, createStateDynamic("minecraft:white_tulip"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_flower", Map.of("type", "white_tulip")) });
/*  1388 */     putStates(615, createStateDynamic("minecraft:pink_tulip"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_flower", Map.of("type", "pink_tulip")) });
/*  1389 */     putStates(616, createStateDynamic("minecraft:oxeye_daisy"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_flower", Map.of("type", "oxeye_daisy")) });
/*  1390 */     putStates(624, createStateDynamic("minecraft:brown_mushroom"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom") });
/*  1391 */     putStates(640, createStateDynamic("minecraft:red_mushroom"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom") });
/*  1392 */     putStates(656, createStateDynamic("minecraft:gold_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gold_block") });
/*  1393 */     putStates(672, createStateDynamic("minecraft:iron_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_block") });
/*       */     
/*  1395 */     putStates(688, createStateDynamic("minecraft:stone_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "false", "variant", "stone")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1400 */     putStates(689, createStateDynamic("minecraft:sandstone_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "false", "variant", "sandstone")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1405 */     putStates(690, createStateDynamic("minecraft:petrified_oak_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "false", "variant", "wood_old")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1410 */     putStates(691, createStateDynamic("minecraft:cobblestone_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "false", "variant", "cobblestone")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1415 */     putStates(692, createStateDynamic("minecraft:brick_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "false", "variant", "brick")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1420 */     putStates(693, createStateDynamic("minecraft:stone_brick_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "false", "variant", "stone_brick")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1425 */     putStates(694, createStateDynamic("minecraft:nether_brick_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "false", "variant", "nether_brick")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1430 */     putStates(695, createStateDynamic("minecraft:quartz_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "false", "variant", "quartz")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1435 */     putStates(696, createStateDynamic("minecraft:smooth_stone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "true", "variant", "stone")) });
/*       */ 
/*       */     
/*  1438 */     putStates(697, createStateDynamic("minecraft:smooth_sandstone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "true", "variant", "sandstone")) });
/*       */ 
/*       */     
/*  1441 */     putStates(698, createStateDynamic("minecraft:petrified_oak_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "true", "variant", "wood_old")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1446 */     putStates(699, createStateDynamic("minecraft:cobblestone_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "true", "variant", "cobblestone")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1451 */     putStates(700, createStateDynamic("minecraft:brick_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "true", "variant", "brick")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1456 */     putStates(701, createStateDynamic("minecraft:stone_brick_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "true", "variant", "stone_brick")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1461 */     putStates(702, createStateDynamic("minecraft:nether_brick_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "true", "variant", "nether_brick")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1466 */     putStates(703, createStateDynamic("minecraft:smooth_quartz"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab", Map.of("seamless", "true", "variant", "quartz")) });
/*       */ 
/*       */     
/*  1469 */     putStates(704, createStateDynamic("minecraft:stone_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "bottom", "variant", "stone")) });
/*       */ 
/*       */     
/*  1472 */     putStates(705, createStateDynamic("minecraft:sandstone_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "bottom", "variant", "sandstone")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1477 */     putStates(706, createStateDynamic("minecraft:petrified_oak_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "bottom", "variant", "wood_old")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1482 */     putStates(707, createStateDynamic("minecraft:cobblestone_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "bottom", "variant", "cobblestone")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1487 */     putStates(708, createStateDynamic("minecraft:brick_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "bottom", "variant", "brick")) });
/*       */ 
/*       */     
/*  1490 */     putStates(709, createStateDynamic("minecraft:stone_brick_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "bottom", "variant", "stone_brick")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1495 */     putStates(710, createStateDynamic("minecraft:nether_brick_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "bottom", "variant", "nether_brick")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1500 */     putStates(711, createStateDynamic("minecraft:quartz_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "bottom", "variant", "quartz")) });
/*       */     
/*  1502 */     putStates(712, createStateDynamic("minecraft:stone_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "top", "variant", "stone")) });
/*       */     
/*  1504 */     putStates(713, createStateDynamic("minecraft:sandstone_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "top", "variant", "sandstone")) });
/*       */ 
/*       */     
/*  1507 */     putStates(714, createStateDynamic("minecraft:petrified_oak_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "top", "variant", "wood_old")) });
/*       */ 
/*       */     
/*  1510 */     putStates(715, createStateDynamic("minecraft:cobblestone_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "top", "variant", "cobblestone")) });
/*       */     
/*  1512 */     putStates(716, createStateDynamic("minecraft:brick_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "top", "variant", "brick")) });
/*       */     
/*  1514 */     putStates(717, createStateDynamic("minecraft:stone_brick_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "top", "variant", "stone_brick")) });
/*       */ 
/*       */     
/*  1517 */     putStates(718, createStateDynamic("minecraft:nether_brick_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "top", "variant", "nether_brick")) });
/*       */ 
/*       */ 
/*       */     
/*  1521 */     putStates(719, createStateDynamic("minecraft:quartz_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab", Map.of("half", "top", "variant", "quartz")) });
/*  1522 */     putStates(720, createStateDynamic("minecraft:bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brick_block") });
/*  1523 */     putStates(736, createStateDynamic("minecraft:tnt", Map.of("unstable", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tnt", Map.of("explode", "false")) });
/*  1524 */     putStates(737, createStateDynamic("minecraft:tnt", Map.of("unstable", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tnt", Map.of("explode", "true")) });
/*  1525 */     putStates(752, createStateDynamic("minecraft:bookshelf"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bookshelf") });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks48To51() {
/*  1532 */     putStates(768, createStateDynamic("minecraft:mossy_cobblestone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:mossy_cobblestone") });
/*  1533 */     putStates(784, createStateDynamic("minecraft:obsidian"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:obsidian") });
/*  1534 */     putStates(801, createStateDynamic("minecraft:wall_torch", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:torch", FACING_EAST) });
/*  1535 */     putStates(802, createStateDynamic("minecraft:wall_torch", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:torch", FACING_WEST) });
/*  1536 */     putStates(803, createStateDynamic("minecraft:wall_torch", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:torch", FACING_SOUTH) });
/*  1537 */     putStates(804, createStateDynamic("minecraft:wall_torch", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:torch", FACING_NORTH) });
/*  1538 */     putStates(805, createStateDynamic("minecraft:torch"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:torch", FACING_UP) });
/*       */     
/*  1540 */     putStates(816, createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "0", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1576 */     putStates(817, createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "1", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1612 */     putStates(818, createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "2", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1648 */     putStates(819, createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "3", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1684 */     putStates(820, createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "4", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1720 */     putStates(821, createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "5", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1756 */     putStates(822, createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "6", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1792 */     putStates(823, createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "7", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1828 */     putStates(824, createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "8", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1864 */     putStates(825, createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "9", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1900 */     putStates(826, createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "10", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1936 */     putStates(827, createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "11", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1972 */     putStates(828, createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "12", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2008 */     putStates(829, createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "13", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2044 */     putStates(830, createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "14", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2080 */     putStates(831, createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:fire", Map.of("age", "15", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks52To63() {
/*  2121 */     putStates(832, createStateDynamic("minecraft:mob_spawner"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:mob_spawner") });
/*       */     
/*  2123 */     putStates(848, createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2132 */     putStates(849, createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2141 */     putStates(850, createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2150 */     putStates(851, createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2159 */     putStates(852, createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2168 */     putStates(853, createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2177 */     putStates(854, createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2186 */     putStates(855, createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2194 */     putStates(866, createStateDynamic("minecraft:chest", Map.of("facing", "north", "type", "single")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chest", FACING_NORTH) });
/*  2195 */     putStates(867, createStateDynamic("minecraft:chest", Map.of("facing", "south", "type", "single")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chest", FACING_SOUTH) });
/*  2196 */     putStates(868, createStateDynamic("minecraft:chest", Map.of("facing", "west", "type", "single")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chest", FACING_WEST) });
/*  2197 */     putStates(869, createStateDynamic("minecraft:chest", Map.of("facing", "east", "type", "single")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chest", FACING_EAST) });
/*       */     
/*  2199 */     putStates(880, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "0", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "0", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "0", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "0", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "0", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "0", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "0", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "0", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "0", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "0", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "0", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "0", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "0", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "0", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "0", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "0", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "0", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "0", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "0", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "0", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "0", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "0", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "0", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "0", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "0", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "0", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "0", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "0", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "0", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "0", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "0", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "0", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "0", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "0", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "0", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "0", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "0", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "0", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "0", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "0", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "0", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "0", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "0", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "0", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "0", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "0", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "0", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "0", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "0", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "0", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "0", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "0", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "0", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "0", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "0", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "0", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "0", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "0", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "0", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "0", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "0", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "0", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "0", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "0", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "0", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "0", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "0", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "0", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "0", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "0", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "0", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "0", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "0", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "0", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "0", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "0", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "0", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "0", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "0", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "0", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "0", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "0", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2284 */     putStates(881, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "1", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "1", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "1", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "1", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "1", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "1", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "1", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "1", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "1", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "1", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "1", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "1", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "1", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "1", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "1", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "1", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "1", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "1", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "1", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "1", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "1", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "1", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "1", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "1", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "1", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "1", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "1", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "1", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "1", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "1", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "1", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "1", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "1", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "1", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "1", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "1", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "1", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "1", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "1", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "1", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "1", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "1", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "1", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "1", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "1", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "1", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "1", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "1", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "1", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "1", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "1", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "1", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "1", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "1", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "1", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "1", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "1", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "1", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "1", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "1", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "1", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "1", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "1", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "1", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "1", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "1", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "1", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "1", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "1", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "1", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "1", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "1", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "1", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "1", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "1", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "1", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "1", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "1", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "1", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "1", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "1", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "1", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2369 */     putStates(882, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "2", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "2", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "2", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "2", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "2", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "2", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "2", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "2", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "2", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "2", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "2", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "2", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "2", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "2", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "2", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "2", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "2", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "2", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "2", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "2", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "2", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "2", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "2", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "2", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "2", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "2", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "2", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "2", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "2", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "2", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "2", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "2", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "2", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "2", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "2", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "2", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "2", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "2", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "2", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "2", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "2", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "2", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "2", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "2", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "2", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "2", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "2", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "2", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "2", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "2", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "2", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "2", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "2", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "2", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "2", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "2", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "2", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "2", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "2", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "2", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "2", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "2", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "2", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "2", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "2", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "2", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "2", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "2", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "2", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "2", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "2", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "2", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "2", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "2", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "2", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "2", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "2", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "2", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "2", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "2", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "2", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "2", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2454 */     putStates(883, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "3", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "3", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "3", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "3", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "3", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "3", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "3", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "3", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "3", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "3", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "3", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "3", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "3", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "3", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "3", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "3", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "3", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "3", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "3", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "3", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "3", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "3", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "3", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "3", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "3", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "3", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "3", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "3", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "3", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "3", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "3", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "3", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "3", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "3", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "3", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "3", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "3", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "3", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "3", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "3", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "3", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "3", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "3", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "3", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "3", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "3", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "3", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "3", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "3", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "3", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "3", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "3", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "3", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "3", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "3", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "3", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "3", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "3", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "3", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "3", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "3", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "3", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "3", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "3", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "3", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "3", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "3", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "3", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "3", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "3", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "3", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "3", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "3", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "3", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "3", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "3", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "3", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "3", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "3", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "3", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "3", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "3", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2539 */     putStates(884, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "4", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "4", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "4", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "4", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "4", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "4", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "4", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "4", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "4", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "4", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "4", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "4", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "4", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "4", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "4", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "4", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "4", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "4", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "4", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "4", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "4", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "4", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "4", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "4", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "4", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "4", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "4", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "4", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "4", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "4", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "4", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "4", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "4", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "4", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "4", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "4", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "4", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "4", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "4", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "4", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "4", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "4", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "4", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "4", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "4", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "4", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "4", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "4", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "4", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "4", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "4", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "4", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "4", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "4", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "4", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "4", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "4", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "4", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "4", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "4", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "4", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "4", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "4", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "4", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "4", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "4", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "4", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "4", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "4", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "4", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "4", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "4", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "4", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "4", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "4", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "4", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "4", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "4", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "4", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "4", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "4", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "4", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2624 */     putStates(885, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "5", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "5", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "5", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "5", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "5", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "5", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "5", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "5", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "5", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "5", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "5", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "5", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "5", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "5", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "5", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "5", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "5", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "5", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "5", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "5", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "5", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "5", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "5", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "5", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "5", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "5", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "5", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "5", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "5", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "5", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "5", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "5", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "5", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "5", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "5", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "5", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "5", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "5", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "5", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "5", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "5", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "5", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "5", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "5", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "5", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "5", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "5", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "5", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "5", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "5", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "5", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "5", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "5", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "5", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "5", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "5", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "5", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "5", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "5", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "5", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "5", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "5", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "5", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "5", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "5", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "5", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "5", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "5", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "5", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "5", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "5", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "5", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "5", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "5", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "5", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "5", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "5", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "5", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "5", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "5", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "5", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "5", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2709 */     putStates(886, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "6", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "6", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "6", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "6", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "6", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "6", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "6", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "6", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "6", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "6", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "6", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "6", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "6", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "6", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "6", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "6", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "6", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "6", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "6", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "6", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "6", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "6", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "6", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "6", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "6", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "6", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "6", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "6", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "6", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "6", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "6", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "6", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "6", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "6", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "6", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "6", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "6", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "6", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "6", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "6", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "6", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "6", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "6", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "6", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "6", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "6", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "6", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "6", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "6", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "6", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "6", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "6", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "6", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "6", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "6", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "6", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "6", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "6", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "6", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "6", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "6", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "6", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "6", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "6", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "6", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "6", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "6", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "6", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "6", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "6", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "6", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "6", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "6", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "6", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "6", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "6", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "6", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "6", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "6", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "6", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "6", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "6", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2794 */     putStates(887, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "7", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "7", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "7", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "7", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "7", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "7", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "7", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "7", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "7", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "7", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "7", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "7", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "7", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "7", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "7", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "7", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "7", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "7", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "7", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "7", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "7", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "7", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "7", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "7", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "7", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "7", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "7", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "7", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "7", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "7", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "7", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "7", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "7", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "7", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "7", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "7", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "7", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "7", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "7", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "7", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "7", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "7", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "7", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "7", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "7", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "7", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "7", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "7", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "7", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "7", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "7", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "7", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "7", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "7", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "7", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "7", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "7", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "7", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "7", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "7", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "7", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "7", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "7", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "7", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "7", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "7", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "7", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "7", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "7", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "7", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "7", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "7", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "7", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "7", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "7", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "7", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "7", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "7", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "7", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "7", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "7", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "7", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2879 */     putStates(888, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "8", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "8", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "8", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "8", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "8", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "8", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "8", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "8", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "8", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "8", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "8", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "8", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "8", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "8", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "8", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "8", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "8", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "8", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "8", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "8", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "8", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "8", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "8", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "8", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "8", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "8", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "8", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "8", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "8", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "8", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "8", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "8", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "8", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "8", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "8", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "8", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "8", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "8", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "8", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "8", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "8", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "8", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "8", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "8", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "8", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "8", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "8", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "8", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "8", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "8", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "8", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "8", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "8", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "8", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "8", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "8", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "8", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "8", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "8", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "8", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "8", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "8", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "8", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "8", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "8", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "8", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "8", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "8", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "8", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "8", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "8", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "8", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "8", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "8", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "8", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "8", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "8", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "8", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "8", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "8", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "8", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "8", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2964 */     putStates(889, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "9", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "9", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "9", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "9", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "9", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "9", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "9", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "9", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "9", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "9", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "9", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "9", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "9", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "9", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "9", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "9", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "9", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "9", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "9", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "9", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "9", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "9", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "9", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "9", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "9", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "9", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "9", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "9", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "9", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "9", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "9", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "9", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "9", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "9", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "9", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "9", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "9", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "9", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "9", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "9", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "9", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "9", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "9", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "9", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "9", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "9", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "9", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "9", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "9", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "9", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "9", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "9", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "9", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "9", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "9", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "9", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "9", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "9", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "9", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "9", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "9", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "9", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "9", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "9", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "9", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "9", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "9", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "9", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "9", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "9", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "9", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "9", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "9", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "9", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "9", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "9", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "9", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "9", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "9", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "9", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "9", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "9", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3049 */     putStates(890, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "10", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "10", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "10", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "10", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "10", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "10", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "10", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "10", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "10", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "10", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "10", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "10", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "10", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "10", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "10", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "10", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "10", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "10", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "10", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "10", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "10", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "10", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "10", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "10", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "10", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "10", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "10", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "10", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "10", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "10", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "10", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "10", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "10", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "10", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "10", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "10", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "10", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "10", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "10", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "10", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "10", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "10", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "10", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "10", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "10", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "10", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "10", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "10", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "10", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "10", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "10", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "10", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "10", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "10", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "10", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "10", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "10", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "10", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "10", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "10", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "10", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "10", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "10", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "10", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "10", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "10", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "10", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "10", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "10", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "10", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "10", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "10", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "10", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "10", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "10", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "10", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "10", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "10", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "10", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "10", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "10", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "10", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3134 */     putStates(891, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "11", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "11", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "11", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "11", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "11", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "11", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "11", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "11", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "11", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "11", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "11", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "11", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "11", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "11", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "11", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "11", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "11", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "11", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "11", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "11", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "11", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "11", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "11", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "11", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "11", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "11", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "11", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "11", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "11", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "11", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "11", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "11", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "11", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "11", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "11", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "11", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "11", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "11", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "11", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "11", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "11", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "11", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "11", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "11", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "11", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "11", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "11", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "11", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "11", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "11", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "11", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "11", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "11", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "11", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "11", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "11", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "11", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "11", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "11", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "11", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "11", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "11", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "11", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "11", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "11", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "11", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "11", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "11", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "11", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "11", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "11", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "11", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "11", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "11", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "11", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "11", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "11", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "11", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "11", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "11", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "11", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "11", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3219 */     putStates(892, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "12", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "12", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "12", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "12", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "12", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "12", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "12", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "12", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "12", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "12", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "12", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "12", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "12", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "12", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "12", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "12", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "12", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "12", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "12", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "12", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "12", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "12", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "12", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "12", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "12", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "12", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "12", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "12", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "12", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "12", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "12", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "12", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "12", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "12", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "12", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "12", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "12", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "12", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "12", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "12", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "12", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "12", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "12", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "12", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "12", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "12", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "12", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "12", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "12", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "12", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "12", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "12", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "12", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "12", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "12", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "12", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "12", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "12", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "12", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "12", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "12", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "12", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "12", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "12", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "12", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "12", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "12", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "12", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "12", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "12", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "12", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "12", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "12", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "12", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "12", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "12", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "12", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "12", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "12", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "12", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "12", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "12", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3304 */     putStates(893, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "13", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "13", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "13", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "13", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "13", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "13", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "13", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "13", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "13", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "13", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "13", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "13", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "13", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "13", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "13", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "13", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "13", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "13", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "13", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "13", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "13", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "13", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "13", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "13", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "13", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "13", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "13", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "13", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "13", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "13", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "13", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "13", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "13", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "13", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "13", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "13", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "13", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "13", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "13", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "13", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "13", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "13", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "13", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "13", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "13", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "13", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "13", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "13", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "13", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "13", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "13", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "13", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "13", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "13", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "13", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "13", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "13", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "13", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "13", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "13", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "13", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "13", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "13", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "13", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "13", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "13", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "13", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "13", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "13", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "13", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "13", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "13", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "13", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "13", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "13", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "13", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "13", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "13", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "13", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "13", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "13", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "13", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3389 */     putStates(894, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "14", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "14", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "14", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "14", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "14", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "14", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "14", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "14", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "14", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "14", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "14", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "14", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "14", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "14", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "14", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "14", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "14", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "14", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "14", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "14", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "14", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "14", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "14", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "14", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "14", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "14", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "14", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "14", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "14", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "14", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "14", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "14", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "14", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "14", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "14", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "14", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "14", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "14", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "14", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "14", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "14", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "14", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "14", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "14", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "14", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "14", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "14", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "14", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "14", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "14", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "14", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "14", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "14", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "14", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "14", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "14", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "14", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "14", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "14", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "14", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "14", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "14", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "14", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "14", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "14", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "14", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "14", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "14", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "14", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "14", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "14", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "14", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "14", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "14", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "14", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "14", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "14", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "14", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "14", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "14", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "14", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "14", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3474 */     putStates(895, createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "15", "south", "none", "west", "none")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "15", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "15", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "15", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "15", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "15", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "15", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "15", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "15", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "none", "power", "15", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "15", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "15", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "15", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "15", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "15", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "15", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "15", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "15", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "side", "power", "15", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "15", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "15", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "15", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "15", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "15", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "15", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "15", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "15", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "none", "north", "up", "power", "15", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "15", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "15", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "15", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "15", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "15", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "15", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "15", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "15", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "none", "power", "15", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "15", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "15", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "15", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "15", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "15", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "15", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "15", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "15", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "side", "power", "15", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "15", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "15", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "15", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "15", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "15", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "15", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "15", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "15", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "side", "north", "up", "power", "15", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "15", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "15", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "15", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "15", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "15", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "15", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "15", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "15", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "none", "power", "15", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "15", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "15", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "15", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "15", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "15", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "15", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "15", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "15", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "side", "power", "15", "south", "up", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "15", "south", "none", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "15", "south", "none", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "15", "south", "none", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "15", "south", "side", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "15", "south", "side", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "15", "south", "side", "west", "up")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "15", "south", "up", "west", "none")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "15", "south", "up", "west", "side")), createStateDynamic("minecraft:redstone_wire", Map.of("east", "up", "north", "up", "power", "15", "south", "up", "west", "up")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3558 */     putStates(896, createStateDynamic("minecraft:diamond_ore"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:diamond_ore") });
/*  3559 */     putStates(912, createStateDynamic("minecraft:diamond_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:diamond_block") });
/*  3560 */     putStates(928, createStateDynamic("minecraft:crafting_table"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:crafting_table") });
/*  3561 */     putStates(944, createStateDynamic("minecraft:wheat", AGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wheat", AGE_0) });
/*  3562 */     putStates(945, createStateDynamic("minecraft:wheat", AGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wheat", AGE_1) });
/*  3563 */     putStates(946, createStateDynamic("minecraft:wheat", AGE_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wheat", AGE_2) });
/*  3564 */     putStates(947, createStateDynamic("minecraft:wheat", AGE_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wheat", AGE_3) });
/*  3565 */     putStates(948, createStateDynamic("minecraft:wheat", AGE_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wheat", AGE_4) });
/*  3566 */     putStates(949, createStateDynamic("minecraft:wheat", AGE_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wheat", AGE_5) });
/*  3567 */     putStates(950, createStateDynamic("minecraft:wheat", AGE_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wheat", AGE_6) });
/*  3568 */     putStates(951, createStateDynamic("minecraft:wheat", AGE_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wheat", AGE_7) });
/*  3569 */     putStates(960, createStateDynamic("minecraft:farmland", Map.of("moisture", "0")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:farmland", Map.of("moisture", "0")) });
/*  3570 */     putStates(961, createStateDynamic("minecraft:farmland", Map.of("moisture", "1")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:farmland", Map.of("moisture", "1")) });
/*  3571 */     putStates(962, createStateDynamic("minecraft:farmland", Map.of("moisture", "2")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:farmland", Map.of("moisture", "2")) });
/*  3572 */     putStates(963, createStateDynamic("minecraft:farmland", Map.of("moisture", "3")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:farmland", Map.of("moisture", "3")) });
/*  3573 */     putStates(964, createStateDynamic("minecraft:farmland", Map.of("moisture", "4")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:farmland", Map.of("moisture", "4")) });
/*  3574 */     putStates(965, createStateDynamic("minecraft:farmland", Map.of("moisture", "5")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:farmland", Map.of("moisture", "5")) });
/*  3575 */     putStates(966, createStateDynamic("minecraft:farmland", Map.of("moisture", "6")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:farmland", Map.of("moisture", "6")) });
/*  3576 */     putStates(967, createStateDynamic("minecraft:farmland", Map.of("moisture", "7")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:farmland", Map.of("moisture", "7")) });
/*  3577 */     putStates(978, createStateDynamic("minecraft:furnace", Map.of("facing", "north", "lit", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:furnace", FACING_NORTH) });
/*  3578 */     putStates(979, createStateDynamic("minecraft:furnace", Map.of("facing", "south", "lit", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:furnace", FACING_SOUTH) });
/*  3579 */     putStates(980, createStateDynamic("minecraft:furnace", Map.of("facing", "west", "lit", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:furnace", FACING_WEST) });
/*  3580 */     putStates(981, createStateDynamic("minecraft:furnace", Map.of("facing", "east", "lit", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:furnace", FACING_EAST) });
/*  3581 */     putStates(994, createStateDynamic("minecraft:furnace", Map.of("facing", "north", "lit", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lit_furnace", FACING_NORTH) });
/*  3582 */     putStates(995, createStateDynamic("minecraft:furnace", Map.of("facing", "south", "lit", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lit_furnace", FACING_SOUTH) });
/*  3583 */     putStates(996, createStateDynamic("minecraft:furnace", Map.of("facing", "west", "lit", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lit_furnace", FACING_WEST) });
/*  3584 */     putStates(997, createStateDynamic("minecraft:furnace", Map.of("facing", "east", "lit", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lit_furnace", FACING_EAST) });
/*  3585 */     putStates(1008, createStateDynamic("minecraft:sign", ROTATION_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_0) });
/*  3586 */     putStates(1009, createStateDynamic("minecraft:sign", ROTATION_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_1) });
/*  3587 */     putStates(1010, createStateDynamic("minecraft:sign", ROTATION_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_2) });
/*  3588 */     putStates(1011, createStateDynamic("minecraft:sign", ROTATION_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_3) });
/*  3589 */     putStates(1012, createStateDynamic("minecraft:sign", ROTATION_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_4) });
/*  3590 */     putStates(1013, createStateDynamic("minecraft:sign", ROTATION_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_5) });
/*  3591 */     putStates(1014, createStateDynamic("minecraft:sign", ROTATION_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_6) });
/*  3592 */     putStates(1015, createStateDynamic("minecraft:sign", ROTATION_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_7) });
/*  3593 */     putStates(1016, createStateDynamic("minecraft:sign", ROTATION_8), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_8) });
/*  3594 */     putStates(1017, createStateDynamic("minecraft:sign", ROTATION_9), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_9) });
/*  3595 */     putStates(1018, createStateDynamic("minecraft:sign", ROTATION_10), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_10) });
/*  3596 */     putStates(1019, createStateDynamic("minecraft:sign", ROTATION_11), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_11) });
/*  3597 */     putStates(1020, createStateDynamic("minecraft:sign", ROTATION_12), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_12) });
/*  3598 */     putStates(1021, createStateDynamic("minecraft:sign", ROTATION_13), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_13) });
/*  3599 */     putStates(1022, createStateDynamic("minecraft:sign", ROTATION_14), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_14) });
/*  3600 */     putStates(1023, createStateDynamic("minecraft:sign", ROTATION_15), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_sign", ROTATION_15) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks64To79() {
/*  3608 */     putStates(1024, createStateDynamic("minecraft:oak_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3616 */     putStates(1025, createStateDynamic("minecraft:oak_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3624 */     putStates(1026, createStateDynamic("minecraft:oak_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3632 */     putStates(1027, createStateDynamic("minecraft:oak_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3640 */     putStates(1028, createStateDynamic("minecraft:oak_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3648 */     putStates(1029, createStateDynamic("minecraft:oak_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3656 */     putStates(1030, createStateDynamic("minecraft:oak_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3664 */     putStates(1031, createStateDynamic("minecraft:oak_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3672 */     putStates(1032, createStateDynamic("minecraft:oak_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3684 */     putStates(1033, createStateDynamic("minecraft:oak_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3696 */     putStates(1034, createStateDynamic("minecraft:oak_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3708 */     putStates(1035, createStateDynamic("minecraft:oak_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:wooden_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3719 */     putStates(1036, createStateDynamic("minecraft:oak_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  3720 */     putStates(1037, createStateDynamic("minecraft:oak_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  3721 */     putStates(1038, createStateDynamic("minecraft:oak_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  3722 */     putStates(1039, createStateDynamic("minecraft:oak_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  3723 */     putStates(1042, createStateDynamic("minecraft:ladder", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:ladder", FACING_NORTH) });
/*  3724 */     putStates(1043, createStateDynamic("minecraft:ladder", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:ladder", FACING_SOUTH) });
/*  3725 */     putStates(1044, createStateDynamic("minecraft:ladder", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:ladder", FACING_WEST) });
/*  3726 */     putStates(1045, createStateDynamic("minecraft:ladder", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:ladder", FACING_EAST) });
/*  3727 */     putStates(1056, createStateDynamic("minecraft:rail", Map.of("shape", "north_south")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:rail", Map.of("shape", "north_south")) });
/*  3728 */     putStates(1057, createStateDynamic("minecraft:rail", Map.of("shape", "east_west")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:rail", Map.of("shape", "east_west")) });
/*       */     
/*  3730 */     putStates(1058, createStateDynamic("minecraft:rail", Map.of("shape", "ascending_east")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:rail", Map.of("shape", "ascending_east")) });
/*       */ 
/*       */     
/*  3733 */     putStates(1059, createStateDynamic("minecraft:rail", Map.of("shape", "ascending_west")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:rail", Map.of("shape", "ascending_west")) });
/*       */ 
/*       */     
/*  3736 */     putStates(1060, createStateDynamic("minecraft:rail", Map.of("shape", "ascending_north")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:rail", Map.of("shape", "ascending_north")) });
/*       */ 
/*       */     
/*  3739 */     putStates(1061, createStateDynamic("minecraft:rail", Map.of("shape", "ascending_south")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:rail", Map.of("shape", "ascending_south")) });
/*       */     
/*  3741 */     putStates(1062, createStateDynamic("minecraft:rail", Map.of("shape", "south_east")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:rail", Map.of("shape", "south_east")) });
/*  3742 */     putStates(1063, createStateDynamic("minecraft:rail", Map.of("shape", "south_west")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:rail", Map.of("shape", "south_west")) });
/*  3743 */     putStates(1064, createStateDynamic("minecraft:rail", Map.of("shape", "north_west")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:rail", Map.of("shape", "north_west")) });
/*  3744 */     putStates(1065, createStateDynamic("minecraft:rail", Map.of("shape", "north_east")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:rail", Map.of("shape", "north_east")) });
/*       */     
/*  3746 */     putStates(1072, createStateDynamic("minecraft:cobblestone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3755 */     putStates(1073, createStateDynamic("minecraft:cobblestone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3764 */     putStates(1074, createStateDynamic("minecraft:cobblestone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3773 */     putStates(1075, createStateDynamic("minecraft:cobblestone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3782 */     putStates(1076, createStateDynamic("minecraft:cobblestone_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3791 */     putStates(1077, createStateDynamic("minecraft:cobblestone_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3800 */     putStates(1078, createStateDynamic("minecraft:cobblestone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3809 */     putStates(1079, createStateDynamic("minecraft:cobblestone_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3817 */     putStates(1090, createStateDynamic("minecraft:wall_sign", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wall_sign", FACING_NORTH) });
/*  3818 */     putStates(1091, createStateDynamic("minecraft:wall_sign", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wall_sign", FACING_SOUTH) });
/*  3819 */     putStates(1092, createStateDynamic("minecraft:wall_sign", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wall_sign", FACING_WEST) });
/*  3820 */     putStates(1093, createStateDynamic("minecraft:wall_sign", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wall_sign", FACING_EAST) });
/*       */     
/*  3822 */     putStates(1104, createStateDynamic("minecraft:lever", Map.of("face", "ceiling", "facing", "west", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", Map.of("facing", "down_x", "powered", "false")) });
/*       */ 
/*       */ 
/*       */     
/*  3826 */     putStates(1105, createStateDynamic("minecraft:lever", FACE_WALL_FACING_EAST_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", FACING_EAST_POWERED_FALSE) });
/*  3827 */     putStates(1106, createStateDynamic("minecraft:lever", FACE_WALL_FACING_WEST_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", FACING_WEST_POWERED_FALSE) });
/*       */     
/*  3829 */     putStates(1107, createStateDynamic("minecraft:lever", FACE_WALL_FACING_SOUTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", FACING_SOUTH_POWERED_FALSE) });
/*       */ 
/*       */     
/*  3832 */     putStates(1108, createStateDynamic("minecraft:lever", FACE_WALL_FACING_NORTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", FACING_NORTH_POWERED_FALSE) });
/*       */ 
/*       */     
/*  3835 */     putStates(1109, createStateDynamic("minecraft:lever", FACE_FLOOR_FACING_NORTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", Map.of("facing", "up_z", "powered", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3840 */     putStates(1110, createStateDynamic("minecraft:lever", Map.of("face", "floor", "facing", "west", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", Map.of("facing", "up_x", "powered", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3845 */     putStates(1111, createStateDynamic("minecraft:lever", FACE_CEILING_FACING_NORTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", Map.of("facing", "down_z", "powered", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3850 */     putStates(1112, createStateDynamic("minecraft:lever", Map.of("face", "ceiling", "facing", "west", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", Map.of("facing", "down_x", "powered", "true")) });
/*       */ 
/*       */ 
/*       */     
/*  3854 */     putStates(1113, createStateDynamic("minecraft:lever", FACE_WALL_FACING_EAST_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", FACING_EAST_POWERED_TRUE) });
/*  3855 */     putStates(1114, createStateDynamic("minecraft:lever", FACE_WALL_FACING_WEST_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", FACING_WEST_POWERED_TRUE) });
/*  3856 */     putStates(1115, createStateDynamic("minecraft:lever", FACE_WALL_FACING_SOUTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", FACING_SOUTH_POWERED_TRUE) });
/*  3857 */     putStates(1116, createStateDynamic("minecraft:lever", FACE_WALL_FACING_NORTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", FACING_NORTH_POWERED_TRUE) });
/*       */     
/*  3859 */     putStates(1117, createStateDynamic("minecraft:lever", FACE_FLOOR_FACING_NORTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", Map.of("facing", "up_z", "powered", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3864 */     putStates(1118, createStateDynamic("minecraft:lever", Map.of("face", "floor", "facing", "west", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", Map.of("facing", "up_x", "powered", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3869 */     putStates(1119, createStateDynamic("minecraft:lever", FACE_CEILING_FACING_NORTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lever", Map.of("facing", "down_z", "powered", "true")) });
/*       */ 
/*       */ 
/*       */     
/*  3873 */     putStates(1120, createStateDynamic("minecraft:stone_pressure_plate", POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_pressure_plate", POWERED_FALSE) });
/*  3874 */     putStates(1121, createStateDynamic("minecraft:stone_pressure_plate", POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_pressure_plate", POWERED_TRUE) });
/*       */     
/*  3876 */     putStates(1136, createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3884 */     putStates(1137, createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3892 */     putStates(1138, createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3900 */     putStates(1139, createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3908 */     putStates(1140, createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3916 */     putStates(1141, createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3924 */     putStates(1142, createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3932 */     putStates(1143, createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3940 */     putStates(1144, createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3952 */     putStates(1145, createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3964 */     putStates(1146, createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3976 */     putStates(1147, createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3987 */     putStates(1148, createStateDynamic("minecraft:iron_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  3988 */     putStates(1149, createStateDynamic("minecraft:iron_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  3989 */     putStates(1150, createStateDynamic("minecraft:iron_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  3990 */     putStates(1151, createStateDynamic("minecraft:iron_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  3991 */     putStates(1152, createStateDynamic("minecraft:oak_pressure_plate", POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_pressure_plate", POWERED_FALSE) });
/*  3992 */     putStates(1153, createStateDynamic("minecraft:oak_pressure_plate", POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_pressure_plate", POWERED_TRUE) });
/*  3993 */     putStates(1168, createStateDynamic("minecraft:redstone_ore", LIT_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_ore") });
/*  3994 */     putStates(1184, createStateDynamic("minecraft:redstone_ore", LIT_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lit_redstone_ore") });
/*       */     
/*  3996 */     putStates(1201, createStateDynamic("minecraft:redstone_wall_torch", Map.of("facing", "east", "lit", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unlit_redstone_torch", FACING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4001 */     putStates(1202, createStateDynamic("minecraft:redstone_wall_torch", Map.of("facing", "west", "lit", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unlit_redstone_torch", FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4006 */     putStates(1203, createStateDynamic("minecraft:redstone_wall_torch", Map.of("facing", "south", "lit", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unlit_redstone_torch", FACING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4011 */     putStates(1204, createStateDynamic("minecraft:redstone_wall_torch", Map.of("facing", "north", "lit", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unlit_redstone_torch", FACING_NORTH) });
/*       */ 
/*       */ 
/*       */     
/*  4015 */     putStates(1205, createStateDynamic("minecraft:redstone_torch", LIT_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unlit_redstone_torch", FACING_UP) });
/*       */     
/*  4017 */     putStates(1217, createStateDynamic("minecraft:redstone_wall_torch", Map.of("facing", "east", "lit", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_torch", FACING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4022 */     putStates(1218, createStateDynamic("minecraft:redstone_wall_torch", Map.of("facing", "west", "lit", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_torch", FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4027 */     putStates(1219, createStateDynamic("minecraft:redstone_wall_torch", Map.of("facing", "south", "lit", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_torch", FACING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4032 */     putStates(1220, createStateDynamic("minecraft:redstone_wall_torch", Map.of("facing", "north", "lit", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_torch", FACING_NORTH) });
/*       */ 
/*       */ 
/*       */     
/*  4036 */     putStates(1221, createStateDynamic("minecraft:redstone_torch", LIT_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_torch", FACING_UP) });
/*       */     
/*  4038 */     putStates(1232, createStateDynamic("minecraft:stone_button", FACE_CEILING_FACING_NORTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_DOWN_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4043 */     putStates(1233, createStateDynamic("minecraft:stone_button", FACE_WALL_FACING_EAST_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_EAST_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4048 */     putStates(1234, createStateDynamic("minecraft:stone_button", FACE_WALL_FACING_WEST_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_WEST_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4053 */     putStates(1235, createStateDynamic("minecraft:stone_button", FACE_WALL_FACING_SOUTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_SOUTH_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4058 */     putStates(1236, createStateDynamic("minecraft:stone_button", FACE_WALL_FACING_NORTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_NORTH_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4063 */     putStates(1237, createStateDynamic("minecraft:stone_button", FACE_FLOOR_FACING_NORTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_UP_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4068 */     putStates(1240, createStateDynamic("minecraft:stone_button", FACE_CEILING_FACING_NORTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_DOWN_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4073 */     putStates(1241, createStateDynamic("minecraft:stone_button", FACE_WALL_FACING_EAST_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_EAST_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4078 */     putStates(1242, createStateDynamic("minecraft:stone_button", FACE_WALL_FACING_WEST_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_WEST_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4083 */     putStates(1243, createStateDynamic("minecraft:stone_button", FACE_WALL_FACING_SOUTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_SOUTH_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4088 */     putStates(1244, createStateDynamic("minecraft:stone_button", FACE_WALL_FACING_NORTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_NORTH_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4093 */     putStates(1245, createStateDynamic("minecraft:stone_button", FACE_FLOOR_FACING_NORTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_button", FACING_UP_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */     
/*  4097 */     putStates(1248, createStateDynamic("minecraft:snow", Map.of("layers", "1")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:snow_layer", Map.of("layers", "1")) });
/*  4098 */     putStates(1249, createStateDynamic("minecraft:snow", Map.of("layers", "2")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:snow_layer", Map.of("layers", "2")) });
/*  4099 */     putStates(1250, createStateDynamic("minecraft:snow", Map.of("layers", "3")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:snow_layer", Map.of("layers", "3")) });
/*  4100 */     putStates(1251, createStateDynamic("minecraft:snow", Map.of("layers", "4")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:snow_layer", Map.of("layers", "4")) });
/*  4101 */     putStates(1252, createStateDynamic("minecraft:snow", Map.of("layers", "5")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:snow_layer", Map.of("layers", "5")) });
/*  4102 */     putStates(1253, createStateDynamic("minecraft:snow", Map.of("layers", "6")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:snow_layer", Map.of("layers", "6")) });
/*  4103 */     putStates(1254, createStateDynamic("minecraft:snow", Map.of("layers", "7")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:snow_layer", Map.of("layers", "7")) });
/*  4104 */     putStates(1255, createStateDynamic("minecraft:snow", Map.of("layers", "8")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:snow_layer", Map.of("layers", "8")) });
/*  4105 */     putStates(1264, createStateDynamic("minecraft:ice"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:ice") });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks80To95() {
/*  4112 */     putStates(1280, createStateDynamic("minecraft:snow_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:snow") });
/*  4113 */     putStates(1296, createStateDynamic("minecraft:cactus", AGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_0) });
/*  4114 */     putStates(1297, createStateDynamic("minecraft:cactus", AGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_1) });
/*  4115 */     putStates(1298, createStateDynamic("minecraft:cactus", AGE_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_2) });
/*  4116 */     putStates(1299, createStateDynamic("minecraft:cactus", AGE_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_3) });
/*  4117 */     putStates(1300, createStateDynamic("minecraft:cactus", AGE_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_4) });
/*  4118 */     putStates(1301, createStateDynamic("minecraft:cactus", AGE_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_5) });
/*  4119 */     putStates(1302, createStateDynamic("minecraft:cactus", AGE_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_6) });
/*  4120 */     putStates(1303, createStateDynamic("minecraft:cactus", AGE_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_7) });
/*  4121 */     putStates(1304, createStateDynamic("minecraft:cactus", AGE_8), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_8) });
/*  4122 */     putStates(1305, createStateDynamic("minecraft:cactus", AGE_9), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_9) });
/*  4123 */     putStates(1306, createStateDynamic("minecraft:cactus", AGE_10), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_10) });
/*  4124 */     putStates(1307, createStateDynamic("minecraft:cactus", AGE_11), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_11) });
/*  4125 */     putStates(1308, createStateDynamic("minecraft:cactus", AGE_12), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_12) });
/*  4126 */     putStates(1309, createStateDynamic("minecraft:cactus", AGE_13), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_13) });
/*  4127 */     putStates(1310, createStateDynamic("minecraft:cactus", AGE_14), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_14) });
/*  4128 */     putStates(1311, createStateDynamic("minecraft:cactus", AGE_15), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cactus", AGE_15) });
/*  4129 */     putStates(1312, createStateDynamic("minecraft:clay"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:clay") });
/*  4130 */     putStates(1328, createStateDynamic("minecraft:sugar_cane", AGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_0) });
/*  4131 */     putStates(1329, createStateDynamic("minecraft:sugar_cane", AGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_1) });
/*  4132 */     putStates(1330, createStateDynamic("minecraft:sugar_cane", AGE_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_2) });
/*  4133 */     putStates(1331, createStateDynamic("minecraft:sugar_cane", AGE_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_3) });
/*  4134 */     putStates(1332, createStateDynamic("minecraft:sugar_cane", AGE_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_4) });
/*  4135 */     putStates(1333, createStateDynamic("minecraft:sugar_cane", AGE_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_5) });
/*  4136 */     putStates(1334, createStateDynamic("minecraft:sugar_cane", AGE_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_6) });
/*  4137 */     putStates(1335, createStateDynamic("minecraft:sugar_cane", AGE_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_7) });
/*  4138 */     putStates(1336, createStateDynamic("minecraft:sugar_cane", AGE_8), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_8) });
/*  4139 */     putStates(1337, createStateDynamic("minecraft:sugar_cane", AGE_9), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_9) });
/*  4140 */     putStates(1338, createStateDynamic("minecraft:sugar_cane", AGE_10), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_10) });
/*  4141 */     putStates(1339, createStateDynamic("minecraft:sugar_cane", AGE_11), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_11) });
/*  4142 */     putStates(1340, createStateDynamic("minecraft:sugar_cane", AGE_12), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_12) });
/*  4143 */     putStates(1341, createStateDynamic("minecraft:sugar_cane", AGE_13), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_13) });
/*  4144 */     putStates(1342, createStateDynamic("minecraft:sugar_cane", AGE_14), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_14) });
/*  4145 */     putStates(1343, createStateDynamic("minecraft:sugar_cane", AGE_15), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:reeds", AGE_15) });
/*       */     
/*  4147 */     putStates(1344, createStateDynamic("minecraft:jukebox", Map.of("has_record", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jukebox", Map.of("has_record", "false")) });
/*       */     
/*  4149 */     putStates(1345, createStateDynamic("minecraft:jukebox", Map.of("has_record", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jukebox", Map.of("has_record", "true")) });
/*       */     
/*  4151 */     putStates(1360, createStateDynamic("minecraft:oak_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4170 */     putStates(1376, createStateDynamic("minecraft:carved_pumpkin", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin", FACING_SOUTH) });
/*  4171 */     putStates(1377, createStateDynamic("minecraft:carved_pumpkin", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin", FACING_WEST) });
/*  4172 */     putStates(1378, createStateDynamic("minecraft:carved_pumpkin", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin", FACING_NORTH) });
/*  4173 */     putStates(1379, createStateDynamic("minecraft:carved_pumpkin", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin", FACING_EAST) });
/*  4174 */     putStates(1392, createStateDynamic("minecraft:netherrack"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:netherrack") });
/*  4175 */     putStates(1408, createStateDynamic("minecraft:soul_sand"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:soul_sand") });
/*  4176 */     putStates(1424, createStateDynamic("minecraft:glowstone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:glowstone") });
/*  4177 */     putStates(1441, createStateDynamic("minecraft:portal", AXIS_X), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:portal", AXIS_X) });
/*  4178 */     putStates(1442, createStateDynamic("minecraft:portal", AXIS_Z), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:portal", AXIS_Z) });
/*  4179 */     putStates(1456, createStateDynamic("minecraft:jack_o_lantern", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lit_pumpkin", FACING_SOUTH) });
/*  4180 */     putStates(1457, createStateDynamic("minecraft:jack_o_lantern", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lit_pumpkin", FACING_WEST) });
/*  4181 */     putStates(1458, createStateDynamic("minecraft:jack_o_lantern", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lit_pumpkin", FACING_NORTH) });
/*  4182 */     putStates(1459, createStateDynamic("minecraft:jack_o_lantern", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lit_pumpkin", FACING_EAST) });
/*  4183 */     putStates(1472, createStateDynamic("minecraft:cake", Map.of("bites", "0")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cake", Map.of("bites", "0")) });
/*  4184 */     putStates(1473, createStateDynamic("minecraft:cake", Map.of("bites", "1")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cake", Map.of("bites", "1")) });
/*  4185 */     putStates(1474, createStateDynamic("minecraft:cake", Map.of("bites", "2")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cake", Map.of("bites", "2")) });
/*  4186 */     putStates(1475, createStateDynamic("minecraft:cake", Map.of("bites", "3")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cake", Map.of("bites", "3")) });
/*  4187 */     putStates(1476, createStateDynamic("minecraft:cake", Map.of("bites", "4")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cake", Map.of("bites", "4")) });
/*  4188 */     putStates(1477, createStateDynamic("minecraft:cake", Map.of("bites", "5")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cake", Map.of("bites", "5")) });
/*  4189 */     putStates(1478, createStateDynamic("minecraft:cake", Map.of("bites", "6")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cake", Map.of("bites", "6")) });
/*       */     
/*  4191 */     putStates(1488, createStateDynamic("minecraft:repeater", Map.of("delay", "1", "facing", "south", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "1", "facing", "south", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "1", "facing", "south", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4197 */     putStates(1489, createStateDynamic("minecraft:repeater", Map.of("delay", "1", "facing", "west", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "1", "facing", "west", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "1", "facing", "west", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4203 */     putStates(1490, createStateDynamic("minecraft:repeater", Map.of("delay", "1", "facing", "north", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "1", "facing", "north", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "1", "facing", "north", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4209 */     putStates(1491, createStateDynamic("minecraft:repeater", Map.of("delay", "1", "facing", "east", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "1", "facing", "east", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "1", "facing", "east", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4215 */     putStates(1492, createStateDynamic("minecraft:repeater", Map.of("delay", "2", "facing", "south", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "2", "facing", "south", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "2", "facing", "south", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4221 */     putStates(1493, createStateDynamic("minecraft:repeater", Map.of("delay", "2", "facing", "west", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "2", "facing", "west", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "2", "facing", "west", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4227 */     putStates(1494, createStateDynamic("minecraft:repeater", Map.of("delay", "2", "facing", "north", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "2", "facing", "north", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "2", "facing", "north", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4233 */     putStates(1495, createStateDynamic("minecraft:repeater", Map.of("delay", "2", "facing", "east", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "2", "facing", "east", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "2", "facing", "east", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4239 */     putStates(1496, createStateDynamic("minecraft:repeater", Map.of("delay", "3", "facing", "south", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "3", "facing", "south", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "3", "facing", "south", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4245 */     putStates(1497, createStateDynamic("minecraft:repeater", Map.of("delay", "3", "facing", "west", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "3", "facing", "west", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "3", "facing", "west", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4251 */     putStates(1498, createStateDynamic("minecraft:repeater", Map.of("delay", "3", "facing", "north", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "3", "facing", "north", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "3", "facing", "north", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4257 */     putStates(1499, createStateDynamic("minecraft:repeater", Map.of("delay", "3", "facing", "east", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "3", "facing", "east", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "3", "facing", "east", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4263 */     putStates(1500, createStateDynamic("minecraft:repeater", Map.of("delay", "4", "facing", "south", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "4", "facing", "south", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "4", "facing", "south", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4269 */     putStates(1501, createStateDynamic("minecraft:repeater", Map.of("delay", "4", "facing", "west", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "4", "facing", "west", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "4", "facing", "west", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4275 */     putStates(1502, createStateDynamic("minecraft:repeater", Map.of("delay", "4", "facing", "north", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "4", "facing", "north", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "4", "facing", "north", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4281 */     putStates(1503, createStateDynamic("minecraft:repeater", Map.of("delay", "4", "facing", "east", "locked", "false", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "4", "facing", "east", "locked", "false")), createStateDynamic("minecraft:unpowered_repeater", Map.of("delay", "4", "facing", "east", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4287 */     putStates(1504, createStateDynamic("minecraft:repeater", Map.of("delay", "1", "facing", "south", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "1", "facing", "south", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "1", "facing", "south", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4293 */     putStates(1505, createStateDynamic("minecraft:repeater", Map.of("delay", "1", "facing", "west", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "1", "facing", "west", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "1", "facing", "west", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4299 */     putStates(1506, createStateDynamic("minecraft:repeater", Map.of("delay", "1", "facing", "north", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "1", "facing", "north", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "1", "facing", "north", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4305 */     putStates(1507, createStateDynamic("minecraft:repeater", Map.of("delay", "1", "facing", "east", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "1", "facing", "east", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "1", "facing", "east", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4311 */     putStates(1508, createStateDynamic("minecraft:repeater", Map.of("delay", "2", "facing", "south", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "2", "facing", "south", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "2", "facing", "south", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4317 */     putStates(1509, createStateDynamic("minecraft:repeater", Map.of("delay", "2", "facing", "west", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "2", "facing", "west", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "2", "facing", "west", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4323 */     putStates(1510, createStateDynamic("minecraft:repeater", Map.of("delay", "2", "facing", "north", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "2", "facing", "north", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "2", "facing", "north", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4329 */     putStates(1511, createStateDynamic("minecraft:repeater", Map.of("delay", "2", "facing", "east", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "2", "facing", "east", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "2", "facing", "east", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4335 */     putStates(1512, createStateDynamic("minecraft:repeater", Map.of("delay", "3", "facing", "south", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "3", "facing", "south", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "3", "facing", "south", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4341 */     putStates(1513, createStateDynamic("minecraft:repeater", Map.of("delay", "3", "facing", "west", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "3", "facing", "west", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "3", "facing", "west", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4347 */     putStates(1514, createStateDynamic("minecraft:repeater", Map.of("delay", "3", "facing", "north", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "3", "facing", "north", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "3", "facing", "north", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4353 */     putStates(1515, createStateDynamic("minecraft:repeater", Map.of("delay", "3", "facing", "east", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "3", "facing", "east", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "3", "facing", "east", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4359 */     putStates(1516, createStateDynamic("minecraft:repeater", Map.of("delay", "4", "facing", "south", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "4", "facing", "south", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "4", "facing", "south", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4365 */     putStates(1517, createStateDynamic("minecraft:repeater", Map.of("delay", "4", "facing", "west", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "4", "facing", "west", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "4", "facing", "west", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4371 */     putStates(1518, createStateDynamic("minecraft:repeater", Map.of("delay", "4", "facing", "north", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "4", "facing", "north", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "4", "facing", "north", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4377 */     putStates(1519, createStateDynamic("minecraft:repeater", Map.of("delay", "4", "facing", "east", "locked", "false", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_repeater", Map.of("delay", "4", "facing", "east", "locked", "false")), createStateDynamic("minecraft:powered_repeater", Map.of("delay", "4", "facing", "east", "locked", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4382 */     putStates(1520, createStateDynamic("minecraft:white_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_WHITE) });
/*  4383 */     putStates(1521, createStateDynamic("minecraft:orange_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_ORANGE) });
/*  4384 */     putStates(1522, createStateDynamic("minecraft:magenta_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_MAGENTA) });
/*  4385 */     putStates(1523, createStateDynamic("minecraft:light_blue_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_LIGHT_BLUE) });
/*  4386 */     putStates(1524, createStateDynamic("minecraft:yellow_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_YELLOW) });
/*  4387 */     putStates(1525, createStateDynamic("minecraft:lime_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_LIME) });
/*  4388 */     putStates(1526, createStateDynamic("minecraft:pink_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_PINK) });
/*  4389 */     putStates(1527, createStateDynamic("minecraft:gray_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_GRAY) });
/*  4390 */     putStates(1528, createStateDynamic("minecraft:light_gray_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_SILVER) });
/*  4391 */     putStates(1529, createStateDynamic("minecraft:cyan_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_CYAN) });
/*  4392 */     putStates(1530, createStateDynamic("minecraft:purple_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_PURPLE) });
/*  4393 */     putStates(1531, createStateDynamic("minecraft:blue_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_BLUE) });
/*  4394 */     putStates(1532, createStateDynamic("minecraft:brown_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_BROWN) });
/*  4395 */     putStates(1533, createStateDynamic("minecraft:green_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_GREEN) });
/*  4396 */     putStates(1534, createStateDynamic("minecraft:red_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_RED) });
/*  4397 */     putStates(1535, createStateDynamic("minecraft:black_stained_glass"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass", COLOR_BLACK) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks96To111() {
/*  4405 */     putStates(1536, createStateDynamic("minecraft:oak_trapdoor", FACING_NORTH_HALF_BOTTOM_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_NORTH_HALF_BOTTOM_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4410 */     putStates(1537, createStateDynamic("minecraft:oak_trapdoor", FACING_SOUTH_HALF_BOTTOM_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_SOUTH_HALF_BOTTOM_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4415 */     putStates(1538, createStateDynamic("minecraft:oak_trapdoor", FACING_WEST_HALF_BOTTOM_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_WEST_HALF_BOTTOM_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4420 */     putStates(1539, createStateDynamic("minecraft:oak_trapdoor", FACING_EAST_HALF_BOTTOM_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_EAST_HALF_BOTTOM_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4425 */     putStates(1540, createStateDynamic("minecraft:oak_trapdoor", FACING_NORTH_HALF_BOTTOM_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_NORTH_HALF_BOTTOM_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4430 */     putStates(1541, createStateDynamic("minecraft:oak_trapdoor", FACING_SOUTH_HALF_BOTTOM_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_SOUTH_HALF_BOTTOM_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4435 */     putStates(1542, createStateDynamic("minecraft:oak_trapdoor", FACING_WEST_HALF_BOTTOM_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_WEST_HALF_BOTTOM_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4440 */     putStates(1543, createStateDynamic("minecraft:oak_trapdoor", FACING_EAST_HALF_BOTTOM_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_EAST_HALF_BOTTOM_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4445 */     putStates(1544, createStateDynamic("minecraft:oak_trapdoor", FACING_NORTH_HALF_TOP_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_NORTH_HALF_TOP_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4450 */     putStates(1545, createStateDynamic("minecraft:oak_trapdoor", FACING_SOUTH_HALF_TOP_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_SOUTH_HALF_TOP_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4455 */     putStates(1546, createStateDynamic("minecraft:oak_trapdoor", FACING_WEST_HALF_TOP_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_WEST_HALF_TOP_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4460 */     putStates(1547, createStateDynamic("minecraft:oak_trapdoor", FACING_EAST_HALF_TOP_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_EAST_HALF_TOP_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4465 */     putStates(1548, createStateDynamic("minecraft:oak_trapdoor", FACING_NORTH_HALF_TOP_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_NORTH_HALF_TOP_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4470 */     putStates(1549, createStateDynamic("minecraft:oak_trapdoor", FACING_SOUTH_HALF_TOP_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_SOUTH_HALF_TOP_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4475 */     putStates(1550, createStateDynamic("minecraft:oak_trapdoor", FACING_WEST_HALF_TOP_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_WEST_HALF_TOP_OPEN_TRUE) });
/*       */ 
/*       */     
/*  4478 */     putStates(1551, createStateDynamic("minecraft:oak_trapdoor", FACING_EAST_HALF_TOP_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapdoor", FACING_EAST_HALF_TOP_OPEN_TRUE) });
/*       */     
/*  4480 */     putStates(1552, createStateDynamic("minecraft:infested_stone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:monster_egg", Map.of("variant", "stone")) });
/*  4481 */     putStates(1553, createStateDynamic("minecraft:infested_cobblestone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:monster_egg", Map.of("variant", "cobblestone")) });
/*  4482 */     putStates(1554, createStateDynamic("minecraft:infested_stone_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:monster_egg", Map.of("variant", "stone_brick")) });
/*  4483 */     putStates(1555, createStateDynamic("minecraft:infested_mossy_stone_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:monster_egg", Map.of("variant", "mossy_brick")) });
/*       */     
/*  4485 */     putStates(1556, createStateDynamic("minecraft:infested_cracked_stone_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:monster_egg", Map.of("variant", "cracked_brick")) });
/*       */ 
/*       */     
/*  4488 */     putStates(1557, createStateDynamic("minecraft:infested_chiseled_stone_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:monster_egg", Map.of("variant", "chiseled_brick")) });
/*       */     
/*  4490 */     putStates(1568, createStateDynamic("minecraft:stone_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stonebrick", Map.of("variant", "stonebrick")) });
/*  4491 */     putStates(1569, createStateDynamic("minecraft:mossy_stone_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stonebrick", Map.of("variant", "mossy_stonebrick")) });
/*  4492 */     putStates(1570, createStateDynamic("minecraft:cracked_stone_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stonebrick", Map.of("variant", "cracked_stonebrick")) });
/*  4493 */     putStates(1571, createStateDynamic("minecraft:chiseled_stone_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stonebrick", Map.of("variant", "chiseled_stonebrick")) });
/*       */     
/*  4495 */     putStates(1584, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "all_inside")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4500 */     putStates(1585, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "north_west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4505 */     putStates(1586, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "north")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4510 */     putStates(1587, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "north_east")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4515 */     putStates(1588, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4520 */     putStates(1589, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "center")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4525 */     putStates(1590, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "east")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4530 */     putStates(1591, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "south_west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4535 */     putStates(1592, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "south")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4540 */     putStates(1593, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "south_east")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4545 */     putStates(1594, createStateDynamic("minecraft:mushroom_stem", DOWN_FALSE_EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_UP_FALSE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "stem")) });
/*       */ 
/*       */ 
/*       */     
/*  4549 */     putStates(1595, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  4550 */     putStates(1596, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  4551 */     putStates(1597, createStateDynamic("minecraft:brown_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*       */     
/*  4553 */     putStates(1598, createStateDynamic("minecraft:brown_mushroom_block", DOWN_TRUE_EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_UP_TRUE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "all_outside")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4558 */     putStates(1599, createStateDynamic("minecraft:mushroom_stem", DOWN_TRUE_EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_UP_TRUE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_mushroom_block", Map.of("variant", "all_stem")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4563 */     putStates(1600, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "all_inside")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4568 */     putStates(1601, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "north_west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4573 */     putStates(1602, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "north")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4578 */     putStates(1603, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "north_east")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4583 */     putStates(1604, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4588 */     putStates(1605, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "center")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4593 */     putStates(1606, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "east")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4598 */     putStates(1607, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "south_west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4603 */     putStates(1608, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "south")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4608 */     putStates(1609, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "south_east")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4613 */     putStates(1610, createStateDynamic("minecraft:mushroom_stem", DOWN_FALSE_EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_UP_FALSE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "stem")) });
/*       */ 
/*       */ 
/*       */     
/*  4617 */     putStates(1611, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  4618 */     putStates(1612, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  4619 */     putStates(1613, createStateDynamic("minecraft:red_mushroom_block", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*       */     
/*  4621 */     putStates(1614, createStateDynamic("minecraft:red_mushroom_block", DOWN_TRUE_EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_UP_TRUE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "all_outside")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4626 */     putStates(1615, createStateDynamic("minecraft:mushroom_stem", DOWN_TRUE_EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_UP_TRUE_WEST_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_mushroom_block", Map.of("variant", "all_stem")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4631 */     putStates(1616, createStateDynamic("minecraft:iron_bars", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_bars", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:iron_bars", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:iron_bars", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:iron_bars", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:iron_bars", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:iron_bars", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:iron_bars", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:iron_bars", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:iron_bars", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:iron_bars", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:iron_bars", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:iron_bars", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:iron_bars", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:iron_bars", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:iron_bars", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:iron_bars", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4651 */     putStates(1632, createStateDynamic("minecraft:glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:glass_pane", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:glass_pane", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:glass_pane", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:glass_pane", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:glass_pane", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:glass_pane", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:glass_pane", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:glass_pane", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:glass_pane", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:glass_pane", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:glass_pane", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:glass_pane", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4670 */     putStates(1648, createStateDynamic("minecraft:melon_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:melon_block") });
/*       */     
/*  4672 */     putStates(1664, createStateDynamic("minecraft:pumpkin_stem", AGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin_stem", AGE_0_FACING_EAST), createStateDynamic("minecraft:pumpkin_stem", AGE_0_FACING_NORTH), createStateDynamic("minecraft:pumpkin_stem", AGE_0_FACING_SOUTH), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "0", "facing", "up")), createStateDynamic("minecraft:pumpkin_stem", AGE_0_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4681 */     putStates(1665, createStateDynamic("minecraft:pumpkin_stem", AGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin_stem", AGE_1_FACING_EAST), createStateDynamic("minecraft:pumpkin_stem", AGE_1_FACING_NORTH), createStateDynamic("minecraft:pumpkin_stem", AGE_1_FACING_SOUTH), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "1", "facing", "up")), createStateDynamic("minecraft:pumpkin_stem", AGE_1_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4690 */     putStates(1666, createStateDynamic("minecraft:pumpkin_stem", AGE_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin_stem", AGE_2_FACING_EAST), createStateDynamic("minecraft:pumpkin_stem", AGE_2_FACING_NORTH), createStateDynamic("minecraft:pumpkin_stem", AGE_2_FACING_SOUTH), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "2", "facing", "up")), createStateDynamic("minecraft:pumpkin_stem", AGE_2_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4699 */     putStates(1667, createStateDynamic("minecraft:pumpkin_stem", AGE_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "3", "facing", "east")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "3", "facing", "north")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "3", "facing", "south")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "3", "facing", "up")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "3", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4708 */     putStates(1668, createStateDynamic("minecraft:pumpkin_stem", AGE_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "4", "facing", "east")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "4", "facing", "north")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "4", "facing", "south")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "4", "facing", "up")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "4", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4717 */     putStates(1669, createStateDynamic("minecraft:pumpkin_stem", AGE_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "5", "facing", "east")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "5", "facing", "north")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "5", "facing", "south")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "5", "facing", "up")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "5", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4726 */     putStates(1670, createStateDynamic("minecraft:pumpkin_stem", AGE_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "6", "facing", "east")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "6", "facing", "north")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "6", "facing", "south")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "6", "facing", "up")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "6", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4735 */     putStates(1671, createStateDynamic("minecraft:pumpkin_stem", AGE_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "7", "facing", "east")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "7", "facing", "north")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "7", "facing", "south")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "7", "facing", "up")), createStateDynamic("minecraft:pumpkin_stem", Map.of("age", "7", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4744 */     putStates(1680, createStateDynamic("minecraft:melon_stem", AGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:melon_stem", AGE_0_FACING_EAST), createStateDynamic("minecraft:melon_stem", AGE_0_FACING_NORTH), createStateDynamic("minecraft:melon_stem", AGE_0_FACING_SOUTH), createStateDynamic("minecraft:melon_stem", Map.of("age", "0", "facing", "up")), createStateDynamic("minecraft:melon_stem", AGE_0_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4753 */     putStates(1681, createStateDynamic("minecraft:melon_stem", AGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:melon_stem", AGE_1_FACING_EAST), createStateDynamic("minecraft:melon_stem", AGE_1_FACING_NORTH), createStateDynamic("minecraft:melon_stem", AGE_1_FACING_SOUTH), createStateDynamic("minecraft:melon_stem", Map.of("age", "1", "facing", "up")), createStateDynamic("minecraft:melon_stem", AGE_1_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4762 */     putStates(1682, createStateDynamic("minecraft:melon_stem", AGE_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:melon_stem", AGE_2_FACING_EAST), createStateDynamic("minecraft:melon_stem", AGE_2_FACING_NORTH), createStateDynamic("minecraft:melon_stem", AGE_2_FACING_SOUTH), createStateDynamic("minecraft:melon_stem", Map.of("age", "2", "facing", "up")), createStateDynamic("minecraft:melon_stem", AGE_2_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4771 */     putStates(1683, createStateDynamic("minecraft:melon_stem", AGE_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:melon_stem", Map.of("age", "3", "facing", "east")), createStateDynamic("minecraft:melon_stem", Map.of("age", "3", "facing", "north")), createStateDynamic("minecraft:melon_stem", Map.of("age", "3", "facing", "south")), createStateDynamic("minecraft:melon_stem", Map.of("age", "3", "facing", "up")), createStateDynamic("minecraft:melon_stem", Map.of("age", "3", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4780 */     putStates(1684, createStateDynamic("minecraft:melon_stem", AGE_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:melon_stem", Map.of("age", "4", "facing", "east")), createStateDynamic("minecraft:melon_stem", Map.of("age", "4", "facing", "north")), createStateDynamic("minecraft:melon_stem", Map.of("age", "4", "facing", "south")), createStateDynamic("minecraft:melon_stem", Map.of("age", "4", "facing", "up")), createStateDynamic("minecraft:melon_stem", Map.of("age", "4", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4789 */     putStates(1685, createStateDynamic("minecraft:melon_stem", AGE_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:melon_stem", Map.of("age", "5", "facing", "east")), createStateDynamic("minecraft:melon_stem", Map.of("age", "5", "facing", "north")), createStateDynamic("minecraft:melon_stem", Map.of("age", "5", "facing", "south")), createStateDynamic("minecraft:melon_stem", Map.of("age", "5", "facing", "up")), createStateDynamic("minecraft:melon_stem", Map.of("age", "5", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4798 */     putStates(1686, createStateDynamic("minecraft:melon_stem", AGE_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:melon_stem", Map.of("age", "6", "facing", "east")), createStateDynamic("minecraft:melon_stem", Map.of("age", "6", "facing", "north")), createStateDynamic("minecraft:melon_stem", Map.of("age", "6", "facing", "south")), createStateDynamic("minecraft:melon_stem", Map.of("age", "6", "facing", "up")), createStateDynamic("minecraft:melon_stem", Map.of("age", "6", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4807 */     putStates(1687, createStateDynamic("minecraft:melon_stem", AGE_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:melon_stem", Map.of("age", "7", "facing", "east")), createStateDynamic("minecraft:melon_stem", Map.of("age", "7", "facing", "north")), createStateDynamic("minecraft:melon_stem", Map.of("age", "7", "facing", "south")), createStateDynamic("minecraft:melon_stem", Map.of("age", "7", "facing", "up")), createStateDynamic("minecraft:melon_stem", Map.of("age", "7", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4816 */     putStates(1696, createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "false", "south", "false", "up", "true", "west", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4822 */     putStates(1697, createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "false", "south", "true", "up", "true", "west", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4828 */     putStates(1698, createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "false", "south", "false", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4834 */     putStates(1699, createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "false", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4840 */     putStates(1700, createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "false", "up", "true", "west", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4846 */     putStates(1701, createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "true", "up", "true", "west", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4852 */     putStates(1702, createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "false", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4858 */     putStates(1703, createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:vine", Map.of("east", "false", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4864 */     putStates(1704, createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "false", "up", "true", "west", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4870 */     putStates(1705, createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "true", "up", "true", "west", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4876 */     putStates(1706, createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "false", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4882 */     putStates(1707, createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "false", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4888 */     putStates(1708, createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "false", "up", "true", "west", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4894 */     putStates(1709, createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "true", "up", "true", "west", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4900 */     putStates(1710, createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "false", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4906 */     putStates(1711, createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "true", "up", "true", "west", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:vine", Map.of("east", "true", "north", "true", "south", "true", "up", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4912 */     putStates(1712, createStateDynamic("minecraft:oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4918 */     putStates(1713, createStateDynamic("minecraft:oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4924 */     putStates(1714, createStateDynamic("minecraft:oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4930 */     putStates(1715, createStateDynamic("minecraft:oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4936 */     putStates(1716, createStateDynamic("minecraft:oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4942 */     putStates(1717, createStateDynamic("minecraft:oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4948 */     putStates(1718, createStateDynamic("minecraft:oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4954 */     putStates(1719, createStateDynamic("minecraft:oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4960 */     putStates(1720, createStateDynamic("minecraft:oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4966 */     putStates(1721, createStateDynamic("minecraft:oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4972 */     putStates(1722, createStateDynamic("minecraft:oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4978 */     putStates(1723, createStateDynamic("minecraft:oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4984 */     putStates(1724, createStateDynamic("minecraft:oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4990 */     putStates(1725, createStateDynamic("minecraft:oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4996 */     putStates(1726, createStateDynamic("minecraft:oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5002 */     putStates(1727, createStateDynamic("minecraft:oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5008 */     putStates(1728, createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5017 */     putStates(1729, createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5026 */     putStates(1730, createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5035 */     putStates(1731, createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5044 */     putStates(1732, createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5053 */     putStates(1733, createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5062 */     putStates(1734, createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5071 */     putStates(1735, createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5080 */     putStates(1744, createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5089 */     putStates(1745, createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5098 */     putStates(1746, createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5107 */     putStates(1747, createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5116 */     putStates(1748, createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5125 */     putStates(1749, createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5134 */     putStates(1750, createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5143 */     putStates(1751, createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:stone_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5152 */     putStates(1760, createStateDynamic("minecraft:mycelium", SNOWY_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:mycelium", SNOWY_FALSE), createStateDynamic("minecraft:mycelium", Map.of("snowy", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5157 */     putStates(1776, createStateDynamic("minecraft:lily_pad"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:waterlily") });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks112To127() {
/*  5164 */     putStates(1792, createStateDynamic("minecraft:nether_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_brick") });
/*       */     
/*  5166 */     putStates(1808, createStateDynamic("minecraft:nether_brick_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_brick_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:nether_brick_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:nether_brick_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:nether_brick_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:nether_brick_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:nether_brick_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:nether_brick_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:nether_brick_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:nether_brick_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:nether_brick_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:nether_brick_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:nether_brick_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:nether_brick_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:nether_brick_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:nether_brick_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:nether_brick_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5186 */     putStates(1824, createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5195 */     putStates(1825, createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5204 */     putStates(1826, createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5213 */     putStates(1827, createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5222 */     putStates(1828, createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5231 */     putStates(1829, createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5240 */     putStates(1830, createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5249 */     putStates(1831, createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:nether_brick_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5257 */     putStates(1840, createStateDynamic("minecraft:nether_wart", AGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_wart", AGE_0) });
/*  5258 */     putStates(1841, createStateDynamic("minecraft:nether_wart", AGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_wart", AGE_1) });
/*  5259 */     putStates(1842, createStateDynamic("minecraft:nether_wart", AGE_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_wart", AGE_2) });
/*  5260 */     putStates(1843, createStateDynamic("minecraft:nether_wart", AGE_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_wart", AGE_3) });
/*  5261 */     putStates(1856, createStateDynamic("minecraft:enchanting_table"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:enchanting_table") });
/*       */     
/*  5263 */     putStates(1872, createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "false", "has_bottle_1", "false", "has_bottle_2", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "false", "has_bottle_1", "false", "has_bottle_2", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5268 */     putStates(1873, createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "true", "has_bottle_1", "false", "has_bottle_2", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "true", "has_bottle_1", "false", "has_bottle_2", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5273 */     putStates(1874, createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "false", "has_bottle_1", "true", "has_bottle_2", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "false", "has_bottle_1", "true", "has_bottle_2", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5278 */     putStates(1875, createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "true", "has_bottle_1", "true", "has_bottle_2", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "true", "has_bottle_1", "true", "has_bottle_2", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5283 */     putStates(1876, createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "false", "has_bottle_1", "false", "has_bottle_2", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "false", "has_bottle_1", "false", "has_bottle_2", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5288 */     putStates(1877, createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "true", "has_bottle_1", "false", "has_bottle_2", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "true", "has_bottle_1", "false", "has_bottle_2", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5293 */     putStates(1878, createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "false", "has_bottle_1", "true", "has_bottle_2", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "false", "has_bottle_1", "true", "has_bottle_2", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5298 */     putStates(1879, createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "true", "has_bottle_1", "true", "has_bottle_2", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brewing_stand", Map.of("has_bottle_0", "true", "has_bottle_1", "true", "has_bottle_2", "true")) });
/*       */ 
/*       */ 
/*       */     
/*  5302 */     putStates(1888, createStateDynamic("minecraft:cauldron", LEVEL_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cauldron", LEVEL_0) });
/*  5303 */     putStates(1889, createStateDynamic("minecraft:cauldron", LEVEL_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cauldron", LEVEL_1) });
/*  5304 */     putStates(1890, createStateDynamic("minecraft:cauldron", LEVEL_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cauldron", LEVEL_2) });
/*  5305 */     putStates(1891, createStateDynamic("minecraft:cauldron", LEVEL_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cauldron", LEVEL_3) });
/*  5306 */     putStates(1904, createStateDynamic("minecraft:end_portal"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_portal") });
/*       */     
/*  5308 */     putStates(1920, createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "false", "facing", "south")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "false", "facing", "south")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5313 */     putStates(1921, createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "false", "facing", "west")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "false", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5318 */     putStates(1922, createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "false", "facing", "north")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "false", "facing", "north")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5323 */     putStates(1923, createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "false", "facing", "east")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "false", "facing", "east")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5328 */     putStates(1924, createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "true", "facing", "south")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "true", "facing", "south")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5333 */     putStates(1925, createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "true", "facing", "west")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "true", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5338 */     putStates(1926, createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "true", "facing", "north")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "true", "facing", "north")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5343 */     putStates(1927, createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "true", "facing", "east")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_portal_frame", Map.of("eye", "true", "facing", "east")) });
/*       */ 
/*       */ 
/*       */     
/*  5347 */     putStates(1936, createStateDynamic("minecraft:end_stone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_stone") });
/*  5348 */     putStates(1952, createStateDynamic("minecraft:dragon_egg"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dragon_egg") });
/*  5349 */     putStates(1968, createStateDynamic("minecraft:redstone_lamp", LIT_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_lamp") });
/*  5350 */     putStates(1984, createStateDynamic("minecraft:redstone_lamp", LIT_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lit_redstone_lamp") });
/*  5351 */     putStates(2000, createStateDynamic("minecraft:oak_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_wooden_slab", Map.of("variant", "oak")) });
/*  5352 */     putStates(2001, createStateDynamic("minecraft:spruce_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_wooden_slab", Map.of("variant", "spruce")) });
/*  5353 */     putStates(2002, createStateDynamic("minecraft:birch_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_wooden_slab", Map.of("variant", "birch")) });
/*  5354 */     putStates(2003, createStateDynamic("minecraft:jungle_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_wooden_slab", Map.of("variant", "jungle")) });
/*  5355 */     putStates(2004, createStateDynamic("minecraft:acacia_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_wooden_slab", Map.of("variant", "acacia")) });
/*  5356 */     putStates(2005, createStateDynamic("minecraft:dark_oak_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_wooden_slab", Map.of("variant", "dark_oak")) });
/*       */     
/*  5358 */     putStates(2016, createStateDynamic("minecraft:oak_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "bottom", "variant", "oak")) });
/*       */ 
/*       */     
/*  5361 */     putStates(2017, createStateDynamic("minecraft:spruce_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "bottom", "variant", "spruce")) });
/*       */ 
/*       */     
/*  5364 */     putStates(2018, createStateDynamic("minecraft:birch_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "bottom", "variant", "birch")) });
/*       */ 
/*       */     
/*  5367 */     putStates(2019, createStateDynamic("minecraft:jungle_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "bottom", "variant", "jungle")) });
/*       */ 
/*       */     
/*  5370 */     putStates(2020, createStateDynamic("minecraft:acacia_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "bottom", "variant", "acacia")) });
/*       */ 
/*       */     
/*  5373 */     putStates(2021, createStateDynamic("minecraft:dark_oak_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "bottom", "variant", "dark_oak")) });
/*       */ 
/*       */ 
/*       */     
/*  5377 */     putStates(2024, createStateDynamic("minecraft:oak_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "top", "variant", "oak")) });
/*       */     
/*  5379 */     putStates(2025, createStateDynamic("minecraft:spruce_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "top", "variant", "spruce")) });
/*       */     
/*  5381 */     putStates(2026, createStateDynamic("minecraft:birch_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "top", "variant", "birch")) });
/*       */     
/*  5383 */     putStates(2027, createStateDynamic("minecraft:jungle_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "top", "variant", "jungle")) });
/*       */ 
/*       */     
/*  5386 */     putStates(2028, createStateDynamic("minecraft:acacia_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "top", "variant", "acacia")) });
/*       */ 
/*       */     
/*  5389 */     putStates(2029, createStateDynamic("minecraft:dark_oak_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_slab", Map.of("half", "top", "variant", "dark_oak")) });
/*       */     
/*  5391 */     putStates(2032, createStateDynamic("minecraft:cocoa", AGE_0_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_0_FACING_SOUTH) });
/*  5392 */     putStates(2033, createStateDynamic("minecraft:cocoa", AGE_0_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_0_FACING_WEST) });
/*  5393 */     putStates(2034, createStateDynamic("minecraft:cocoa", AGE_0_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_0_FACING_NORTH) });
/*  5394 */     putStates(2035, createStateDynamic("minecraft:cocoa", AGE_0_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_0_FACING_EAST) });
/*  5395 */     putStates(2036, createStateDynamic("minecraft:cocoa", AGE_1_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_1_FACING_SOUTH) });
/*  5396 */     putStates(2037, createStateDynamic("minecraft:cocoa", AGE_1_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_1_FACING_WEST) });
/*  5397 */     putStates(2038, createStateDynamic("minecraft:cocoa", AGE_1_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_1_FACING_NORTH) });
/*  5398 */     putStates(2039, createStateDynamic("minecraft:cocoa", AGE_1_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_1_FACING_EAST) });
/*  5399 */     putStates(2040, createStateDynamic("minecraft:cocoa", AGE_2_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_2_FACING_SOUTH) });
/*  5400 */     putStates(2041, createStateDynamic("minecraft:cocoa", AGE_2_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_2_FACING_WEST) });
/*  5401 */     putStates(2042, createStateDynamic("minecraft:cocoa", AGE_2_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_2_FACING_NORTH) });
/*  5402 */     putStates(2043, createStateDynamic("minecraft:cocoa", AGE_2_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cocoa", AGE_2_FACING_EAST) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks128To143() {
/*  5410 */     putStates(2048, createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5419 */     putStates(2049, createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5428 */     putStates(2050, createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5437 */     putStates(2051, createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5446 */     putStates(2052, createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5455 */     putStates(2053, createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5464 */     putStates(2054, createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5473 */     putStates(2055, createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5481 */     putStates(2064, createStateDynamic("minecraft:emerald_ore"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:emerald_ore") });
/*  5482 */     putStates(2082, createStateDynamic("minecraft:ender_chest", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:ender_chest", FACING_NORTH) });
/*  5483 */     putStates(2083, createStateDynamic("minecraft:ender_chest", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:ender_chest", FACING_SOUTH) });
/*  5484 */     putStates(2084, createStateDynamic("minecraft:ender_chest", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:ender_chest", FACING_WEST) });
/*  5485 */     putStates(2085, createStateDynamic("minecraft:ender_chest", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:ender_chest", FACING_EAST) });
/*       */     
/*  5487 */     putStates(2096, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "south", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "south", "powered", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5492 */     putStates(2097, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "west", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "west", "powered", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5497 */     putStates(2098, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "north", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "north", "powered", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5502 */     putStates(2099, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "east", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "east", "powered", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5507 */     putStates(2100, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "south", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "south", "powered", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5512 */     putStates(2101, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "west", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "west", "powered", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5517 */     putStates(2102, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "north", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "north", "powered", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5522 */     putStates(2103, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "east", "powered", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "east", "powered", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5527 */     putStates(2104, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "south", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "south", "powered", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5532 */     putStates(2105, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "west", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "west", "powered", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5537 */     putStates(2106, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "north", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "north", "powered", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5542 */     putStates(2107, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "east", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "false", "facing", "east", "powered", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5547 */     putStates(2108, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "south", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "south", "powered", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5552 */     putStates(2109, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "west", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "west", "powered", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5557 */     putStates(2110, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "north", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "north", "powered", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5562 */     putStates(2111, createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "east", "powered", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire_hook", Map.of("attached", "true", "facing", "east", "powered", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5567 */     putStates(2112, createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "false", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "false", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "false", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "true", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "true", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "true", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "true", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "false", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "false", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "false", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "false", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "true", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "true", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "true", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "true", "powered", "false", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5632 */     putStates(2113, createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "false", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "false", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "false", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "true", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "true", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "true", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "false", "north", "true", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "false", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "false", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "false", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "false", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "true", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "true", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "true", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "false", "east", "true", "north", "true", "powered", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5695 */     putStates(2114, createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  5696 */     putStates(2115, createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*       */     
/*  5698 */     putStates(2116, createStateDynamic("minecraft:tripwire", ATTACHED_TRUE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire", ATTACHED_TRUE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "false", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "false", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "false", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "true", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "true", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "true", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "true", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "false", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "false", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "false", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "false", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "true", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "true", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "true", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "true", "powered", "false", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5762 */     putStates(2117, createStateDynamic("minecraft:tripwire", ATTACHED_TRUE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire", ATTACHED_TRUE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "false", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "false", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "false", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "true", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "true", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "true", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "false", "north", "true", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "false", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "false", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "false", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "false", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "true", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "true", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "true", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "false", "east", "true", "north", "true", "powered", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5821 */     putStates(2118, createStateDynamic("minecraft:tripwire", ATTACHED_TRUE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  5822 */     putStates(2119, createStateDynamic("minecraft:tripwire", ATTACHED_TRUE_DISARMED_FALSE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*       */     
/*  5824 */     putStates(2120, createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "false", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "false", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "false", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "true", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "true", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "true", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "true", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "false", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "false", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "false", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "false", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "true", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "true", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "true", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "true", "powered", "false", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5888 */     putStates(2121, createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "false", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "false", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "false", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "true", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "true", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "true", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "false", "north", "true", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "false", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "false", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "false", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "false", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "true", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "true", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "true", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "false", "disarmed", "true", "east", "true", "north", "true", "powered", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5947 */     putStates(2122, createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  5948 */     putStates(2123, createStateDynamic("minecraft:tripwire", ATTACHED_FALSE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_TRUE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*       */     
/*  5950 */     putStates(2124, createStateDynamic("minecraft:tripwire", ATTACHED_TRUE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire", ATTACHED_TRUE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "false", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "false", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "false", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "true", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "true", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "true", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "true", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "false", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "false", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "false", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "false", "powered", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "true", "powered", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "true", "powered", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "true", "powered", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "true", "powered", "false", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6010 */     putStates(2125, createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "false", "powered", "true", "south", "false", "west", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "false", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "false", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "false", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "false", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "true", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "true", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "true", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "false", "north", "true", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "false", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "false", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "false", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "false", "powered", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "true", "powered", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "true", "powered", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "true", "powered", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:tripwire", Map.of("attached", "true", "disarmed", "true", "east", "true", "north", "true", "powered", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6069 */     putStates(2126, createStateDynamic("minecraft:tripwire", ATTACHED_TRUE_DISARMED_TRUE_EAST_FALSE_NORTH_FALSE_POWERED_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[0]);
/*  6070 */     putStates(2128, createStateDynamic("minecraft:emerald_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:emerald_block") });
/*       */     
/*  6072 */     putStates(2144, createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6081 */     putStates(2145, createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6090 */     putStates(2146, createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6099 */     putStates(2147, createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6108 */     putStates(2148, createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6117 */     putStates(2149, createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6126 */     putStates(2150, createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6135 */     putStates(2151, createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:spruce_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6144 */     putStates(2160, createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6153 */     putStates(2161, createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6162 */     putStates(2162, createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6171 */     putStates(2163, createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6180 */     putStates(2164, createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6189 */     putStates(2165, createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6198 */     putStates(2166, createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6207 */     putStates(2167, createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:birch_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6216 */     putStates(2176, createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6225 */     putStates(2177, createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6234 */     putStates(2178, createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6243 */     putStates(2179, createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6252 */     putStates(2180, createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6261 */     putStates(2181, createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6270 */     putStates(2182, createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6279 */     putStates(2183, createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:jungle_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6288 */     putStates(2192, createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_DOWN) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6293 */     putStates(2193, createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_UP) });
/*       */ 
/*       */     
/*  6296 */     putStates(2194, createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6301 */     putStates(2195, createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6306 */     putStates(2196, createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6311 */     putStates(2197, createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_FALSE_FACING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6316 */     putStates(2200, createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_DOWN) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6321 */     putStates(2201, createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_UP) });
/*       */ 
/*       */     
/*  6324 */     putStates(2202, createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6329 */     putStates(2203, createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6334 */     putStates(2204, createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6339 */     putStates(2205, createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:command_block", CONDITIONAL_TRUE_FACING_EAST) });
/*       */ 
/*       */ 
/*       */     
/*  6343 */     putStates(2208, createStateDynamic("minecraft:beacon"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:beacon") });
/*       */     
/*  6345 */     putStates(2224, createStateDynamic("minecraft:cobblestone_wall", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "false", "up", "false", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "false", "up", "false", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "false", "up", "true", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "false", "up", "true", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "true", "up", "false", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "true", "up", "false", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "true", "up", "true", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "true", "up", "true", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "false", "up", "false", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "false", "up", "false", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "false", "up", "true", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "false", "up", "true", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "true", "up", "false", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "true", "up", "false", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "true", "up", "true", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "true", "up", "true", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "false", "up", "false", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "false", "up", "false", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "false", "up", "true", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "false", "up", "true", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "true", "up", "false", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "true", "up", "false", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "true", "up", "true", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "true", "up", "true", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "false", "up", "false", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "false", "up", "false", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "false", "up", "true", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "false", "up", "true", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "true", "up", "false", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "true", "up", "false", "variant", "cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "true", "up", "true", "variant", "cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "true", "up", "true", "variant", "cobblestone", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6445 */     putStates(2225, createStateDynamic("minecraft:mossy_cobblestone_wall", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "false", "up", "false", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "false", "up", "false", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "false", "up", "true", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "false", "up", "true", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "true", "up", "false", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "true", "up", "false", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "true", "up", "true", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "false", "south", "true", "up", "true", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "false", "up", "false", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "false", "up", "false", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "false", "up", "true", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "false", "up", "true", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "true", "up", "false", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "true", "up", "false", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "true", "up", "true", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "false", "north", "true", "south", "true", "up", "true", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "false", "up", "false", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "false", "up", "false", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "false", "up", "true", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "false", "up", "true", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "true", "up", "false", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "true", "up", "false", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "true", "up", "true", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "false", "south", "true", "up", "true", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "false", "up", "false", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "false", "up", "false", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "false", "up", "true", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "false", "up", "true", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "true", "up", "false", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "true", "up", "false", "variant", "mossy_cobblestone", "west", "true")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "true", "up", "true", "variant", "mossy_cobblestone", "west", "false")), createStateDynamic("minecraft:cobblestone_wall", Map.of("east", "true", "north", "true", "south", "true", "up", "true", "variant", "mossy_cobblestone", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6545 */     putStates(2240, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "0")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "0")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6571 */     putStates(2241, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "1")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "1")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6597 */     putStates(2242, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "2")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "2")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6623 */     putStates(2243, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "3")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "3")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6649 */     putStates(2244, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "4")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "4")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6675 */     putStates(2245, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "5")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "5")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6701 */     putStates(2246, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "6")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "6")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6727 */     putStates(2247, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "7")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "7")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6753 */     putStates(2248, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "8")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "8")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6779 */     putStates(2249, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "9")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "9")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6805 */     putStates(2250, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "10")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "10")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6831 */     putStates(2251, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "11")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "11")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6857 */     putStates(2252, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "12")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "12")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6883 */     putStates(2253, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "13")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "13")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6909 */     putStates(2254, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "14")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "14")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6935 */     putStates(2255, createStateDynamic("minecraft:potted_cactus"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:flower_pot", Map.of("contents", "acacia_sapling", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "allium", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "birch_sapling", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "blue_orchid", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "cactus", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dandelion", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dark_oak_sapling", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "dead_bush", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "empty", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "fern", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "houstonia", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "jungle_sapling", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_brown", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "mushroom_red", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oak_sapling", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "orange_tulip", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "oxeye_daisy", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "pink_tulip", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "red_tulip", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "rose", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "spruce_sapling", "legacy_data", "15")), createStateDynamic("minecraft:flower_pot", Map.of("contents", "white_tulip", "legacy_data", "15")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6960 */     putStates(2256, createStateDynamic("minecraft:carrots", AGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carrots", AGE_0) });
/*  6961 */     putStates(2257, createStateDynamic("minecraft:carrots", AGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carrots", AGE_1) });
/*  6962 */     putStates(2258, createStateDynamic("minecraft:carrots", AGE_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carrots", AGE_2) });
/*  6963 */     putStates(2259, createStateDynamic("minecraft:carrots", AGE_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carrots", AGE_3) });
/*  6964 */     putStates(2260, createStateDynamic("minecraft:carrots", AGE_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carrots", AGE_4) });
/*  6965 */     putStates(2261, createStateDynamic("minecraft:carrots", AGE_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carrots", AGE_5) });
/*  6966 */     putStates(2262, createStateDynamic("minecraft:carrots", AGE_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carrots", AGE_6) });
/*  6967 */     putStates(2263, createStateDynamic("minecraft:carrots", AGE_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carrots", AGE_7) });
/*  6968 */     putStates(2272, createStateDynamic("minecraft:potatoes", AGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:potatoes", AGE_0) });
/*  6969 */     putStates(2273, createStateDynamic("minecraft:potatoes", AGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:potatoes", AGE_1) });
/*  6970 */     putStates(2274, createStateDynamic("minecraft:potatoes", AGE_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:potatoes", AGE_2) });
/*  6971 */     putStates(2275, createStateDynamic("minecraft:potatoes", AGE_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:potatoes", AGE_3) });
/*  6972 */     putStates(2276, createStateDynamic("minecraft:potatoes", AGE_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:potatoes", AGE_4) });
/*  6973 */     putStates(2277, createStateDynamic("minecraft:potatoes", AGE_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:potatoes", AGE_5) });
/*  6974 */     putStates(2278, createStateDynamic("minecraft:potatoes", AGE_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:potatoes", AGE_6) });
/*  6975 */     putStates(2279, createStateDynamic("minecraft:potatoes", AGE_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:potatoes", AGE_7) });
/*       */     
/*  6977 */     putStates(2288, createStateDynamic("minecraft:oak_button", FACE_CEILING_FACING_NORTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_DOWN_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6982 */     putStates(2289, createStateDynamic("minecraft:oak_button", FACE_WALL_FACING_EAST_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_EAST_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6987 */     putStates(2290, createStateDynamic("minecraft:oak_button", FACE_WALL_FACING_WEST_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_WEST_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6992 */     putStates(2291, createStateDynamic("minecraft:oak_button", FACE_WALL_FACING_SOUTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_SOUTH_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6997 */     putStates(2292, createStateDynamic("minecraft:oak_button", FACE_WALL_FACING_NORTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_NORTH_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7002 */     putStates(2293, createStateDynamic("minecraft:oak_button", FACE_FLOOR_FACING_NORTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_UP_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7007 */     putStates(2296, createStateDynamic("minecraft:oak_button", FACE_CEILING_FACING_NORTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_DOWN_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7012 */     putStates(2297, createStateDynamic("minecraft:oak_button", FACE_WALL_FACING_EAST_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_EAST_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7017 */     putStates(2298, createStateDynamic("minecraft:oak_button", FACE_WALL_FACING_WEST_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_WEST_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7022 */     putStates(2299, createStateDynamic("minecraft:oak_button", FACE_WALL_FACING_SOUTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_SOUTH_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7027 */     putStates(2300, createStateDynamic("minecraft:oak_button", FACE_WALL_FACING_NORTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_NORTH_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7032 */     putStates(2301, createStateDynamic("minecraft:oak_button", FACE_FLOOR_FACING_NORTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wooden_button", FACING_UP_POWERED_TRUE) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks144To159() {
/*  7043 */     putStates(2304, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "down", "nodrop", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "down", "nodrop", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7048 */     putStates(2305, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "up", "nodrop", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "up", "nodrop", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7053 */     putStates(2306, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "north", "nodrop", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "north", "nodrop", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7058 */     putStates(2307, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "south", "nodrop", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "south", "nodrop", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7063 */     putStates(2308, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "west", "nodrop", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "west", "nodrop", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7068 */     putStates(2309, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "east", "nodrop", "false")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "east", "nodrop", "false")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7073 */     putStates(2312, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "down", "nodrop", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "down", "nodrop", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7078 */     putStates(2313, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "up", "nodrop", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "up", "nodrop", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7083 */     putStates(2314, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "north", "nodrop", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "north", "nodrop", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7088 */     putStates(2315, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "south", "nodrop", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "south", "nodrop", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7093 */     putStates(2316, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "west", "nodrop", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "west", "nodrop", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7098 */     putStates(2317, createStateDynamic("%%FILTER_ME%%", Map.of("facing", "east", "nodrop", "true")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:skull", Map.of("facing", "east", "nodrop", "true")) });
/*       */ 
/*       */ 
/*       */     
/*  7102 */     putStates(2320, createStateDynamic("minecraft:anvil", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "0", "facing", "south")) });
/*  7103 */     putStates(2321, createStateDynamic("minecraft:anvil", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "0", "facing", "west")) });
/*  7104 */     putStates(2322, createStateDynamic("minecraft:anvil", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "0", "facing", "north")) });
/*  7105 */     putStates(2323, createStateDynamic("minecraft:anvil", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "0", "facing", "east")) });
/*  7106 */     putStates(2324, createStateDynamic("minecraft:chipped_anvil", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "1", "facing", "south")) });
/*  7107 */     putStates(2325, createStateDynamic("minecraft:chipped_anvil", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "1", "facing", "west")) });
/*  7108 */     putStates(2326, createStateDynamic("minecraft:chipped_anvil", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "1", "facing", "north")) });
/*  7109 */     putStates(2327, createStateDynamic("minecraft:chipped_anvil", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "1", "facing", "east")) });
/*  7110 */     putStates(2328, createStateDynamic("minecraft:damaged_anvil", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "2", "facing", "south")) });
/*  7111 */     putStates(2329, createStateDynamic("minecraft:damaged_anvil", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "2", "facing", "west")) });
/*  7112 */     putStates(2330, createStateDynamic("minecraft:damaged_anvil", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "2", "facing", "north")) });
/*  7113 */     putStates(2331, createStateDynamic("minecraft:damaged_anvil", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:anvil", Map.of("damage", "2", "facing", "east")) });
/*       */     
/*  7115 */     putStates(2338, createStateDynamic("minecraft:trapped_chest", Map.of("facing", "north", "type", "single")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapped_chest", FACING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7120 */     putStates(2339, createStateDynamic("minecraft:trapped_chest", Map.of("facing", "south", "type", "single")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapped_chest", FACING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7125 */     putStates(2340, createStateDynamic("minecraft:trapped_chest", Map.of("facing", "west", "type", "single")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapped_chest", FACING_WEST) });
/*       */ 
/*       */     
/*  7128 */     putStates(2341, createStateDynamic("minecraft:trapped_chest", Map.of("facing", "east", "type", "single")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:trapped_chest", FACING_EAST) });
/*       */ 
/*       */     
/*  7131 */     putStates(2352, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_0) });
/*       */ 
/*       */     
/*  7134 */     putStates(2353, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_1) });
/*       */ 
/*       */     
/*  7137 */     putStates(2354, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_2) });
/*       */ 
/*       */     
/*  7140 */     putStates(2355, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_3) });
/*       */ 
/*       */     
/*  7143 */     putStates(2356, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_4) });
/*       */ 
/*       */     
/*  7146 */     putStates(2357, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_5) });
/*       */ 
/*       */     
/*  7149 */     putStates(2358, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_6) });
/*       */ 
/*       */     
/*  7152 */     putStates(2359, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_7) });
/*       */ 
/*       */     
/*  7155 */     putStates(2360, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_8), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_8) });
/*       */ 
/*       */     
/*  7158 */     putStates(2361, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_9), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_9) });
/*       */ 
/*       */     
/*  7161 */     putStates(2362, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_10), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_10) });
/*       */ 
/*       */     
/*  7164 */     putStates(2363, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_11), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_11) });
/*       */ 
/*       */     
/*  7167 */     putStates(2364, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_12), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_12) });
/*       */ 
/*       */     
/*  7170 */     putStates(2365, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_13), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_13) });
/*       */ 
/*       */     
/*  7173 */     putStates(2366, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_14), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_14) });
/*       */ 
/*       */     
/*  7176 */     putStates(2367, createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_15), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_weighted_pressure_plate", POWER_15) });
/*       */ 
/*       */     
/*  7179 */     putStates(2368, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_0) });
/*       */ 
/*       */     
/*  7182 */     putStates(2369, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_1) });
/*       */ 
/*       */     
/*  7185 */     putStates(2370, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_2) });
/*       */ 
/*       */     
/*  7188 */     putStates(2371, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_3) });
/*       */ 
/*       */     
/*  7191 */     putStates(2372, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_4) });
/*       */ 
/*       */     
/*  7194 */     putStates(2373, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_5) });
/*       */ 
/*       */     
/*  7197 */     putStates(2374, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_6) });
/*       */ 
/*       */     
/*  7200 */     putStates(2375, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_7) });
/*       */ 
/*       */     
/*  7203 */     putStates(2376, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_8), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_8) });
/*       */ 
/*       */     
/*  7206 */     putStates(2377, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_9), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_9) });
/*       */ 
/*       */     
/*  7209 */     putStates(2378, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_10), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_10) });
/*       */ 
/*       */     
/*  7212 */     putStates(2379, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_11), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_11) });
/*       */ 
/*       */     
/*  7215 */     putStates(2380, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_12), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_12) });
/*       */ 
/*       */     
/*  7218 */     putStates(2381, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_13), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_13) });
/*       */ 
/*       */     
/*  7221 */     putStates(2382, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_14), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_14) });
/*       */ 
/*       */     
/*  7224 */     putStates(2383, createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_15), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:heavy_weighted_pressure_plate", POWER_15) });
/*       */ 
/*       */     
/*  7227 */     putStates(2384, createStateDynamic("minecraft:comparator", FACING_SOUTH_MODE_COMPARE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_SOUTH_MODE_COMPARE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7232 */     putStates(2385, createStateDynamic("minecraft:comparator", FACING_WEST_MODE_COMPARE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_WEST_MODE_COMPARE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7237 */     putStates(2386, createStateDynamic("minecraft:comparator", FACING_NORTH_MODE_COMPARE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_NORTH_MODE_COMPARE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7242 */     putStates(2387, createStateDynamic("minecraft:comparator", FACING_EAST_MODE_COMPARE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_EAST_MODE_COMPARE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7247 */     putStates(2388, createStateDynamic("minecraft:comparator", FACING_SOUTH_MODE_SUBTRACT_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_SOUTH_MODE_SUBTRACT_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7252 */     putStates(2389, createStateDynamic("minecraft:comparator", FACING_WEST_MODE_SUBTRACT_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_WEST_MODE_SUBTRACT_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7257 */     putStates(2390, createStateDynamic("minecraft:comparator", FACING_NORTH_MODE_SUBTRACT_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_NORTH_MODE_SUBTRACT_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7262 */     putStates(2391, createStateDynamic("minecraft:comparator", FACING_EAST_MODE_SUBTRACT_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_EAST_MODE_SUBTRACT_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7267 */     putStates(2392, createStateDynamic("minecraft:comparator", FACING_SOUTH_MODE_COMPARE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_SOUTH_MODE_COMPARE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7272 */     putStates(2393, createStateDynamic("minecraft:comparator", FACING_WEST_MODE_COMPARE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_WEST_MODE_COMPARE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7277 */     putStates(2394, createStateDynamic("minecraft:comparator", FACING_NORTH_MODE_COMPARE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_NORTH_MODE_COMPARE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7282 */     putStates(2395, createStateDynamic("minecraft:comparator", FACING_EAST_MODE_COMPARE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_EAST_MODE_COMPARE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7287 */     putStates(2396, createStateDynamic("minecraft:comparator", FACING_SOUTH_MODE_SUBTRACT_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_SOUTH_MODE_SUBTRACT_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7292 */     putStates(2397, createStateDynamic("minecraft:comparator", FACING_WEST_MODE_SUBTRACT_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_WEST_MODE_SUBTRACT_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7297 */     putStates(2398, createStateDynamic("minecraft:comparator", FACING_NORTH_MODE_SUBTRACT_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_NORTH_MODE_SUBTRACT_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7302 */     putStates(2399, createStateDynamic("minecraft:comparator", FACING_EAST_MODE_SUBTRACT_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:unpowered_comparator", FACING_EAST_MODE_SUBTRACT_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7307 */     putStates(2400, createStateDynamic("minecraft:comparator", FACING_SOUTH_MODE_COMPARE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_SOUTH_MODE_COMPARE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7312 */     putStates(2401, createStateDynamic("minecraft:comparator", FACING_WEST_MODE_COMPARE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_WEST_MODE_COMPARE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7317 */     putStates(2402, createStateDynamic("minecraft:comparator", FACING_NORTH_MODE_COMPARE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_NORTH_MODE_COMPARE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7322 */     putStates(2403, createStateDynamic("minecraft:comparator", FACING_EAST_MODE_COMPARE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_EAST_MODE_COMPARE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7327 */     putStates(2404, createStateDynamic("minecraft:comparator", FACING_SOUTH_MODE_SUBTRACT_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_SOUTH_MODE_SUBTRACT_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7332 */     putStates(2405, createStateDynamic("minecraft:comparator", FACING_WEST_MODE_SUBTRACT_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_WEST_MODE_SUBTRACT_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7337 */     putStates(2406, createStateDynamic("minecraft:comparator", FACING_NORTH_MODE_SUBTRACT_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_NORTH_MODE_SUBTRACT_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7342 */     putStates(2407, createStateDynamic("minecraft:comparator", FACING_EAST_MODE_SUBTRACT_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_EAST_MODE_SUBTRACT_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7347 */     putStates(2408, createStateDynamic("minecraft:comparator", FACING_SOUTH_MODE_COMPARE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_SOUTH_MODE_COMPARE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7352 */     putStates(2409, createStateDynamic("minecraft:comparator", FACING_WEST_MODE_COMPARE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_WEST_MODE_COMPARE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7357 */     putStates(2410, createStateDynamic("minecraft:comparator", FACING_NORTH_MODE_COMPARE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_NORTH_MODE_COMPARE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7362 */     putStates(2411, createStateDynamic("minecraft:comparator", FACING_EAST_MODE_COMPARE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_EAST_MODE_COMPARE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7367 */     putStates(2412, createStateDynamic("minecraft:comparator", FACING_SOUTH_MODE_SUBTRACT_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_SOUTH_MODE_SUBTRACT_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7372 */     putStates(2413, createStateDynamic("minecraft:comparator", FACING_WEST_MODE_SUBTRACT_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_WEST_MODE_SUBTRACT_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7377 */     putStates(2414, createStateDynamic("minecraft:comparator", FACING_NORTH_MODE_SUBTRACT_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_NORTH_MODE_SUBTRACT_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7382 */     putStates(2415, createStateDynamic("minecraft:comparator", FACING_EAST_MODE_SUBTRACT_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:powered_comparator", FACING_EAST_MODE_SUBTRACT_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7387 */     putStates(2416, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "0")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_0) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7392 */     putStates(2417, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "1")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_1) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7397 */     putStates(2418, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "2")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_2) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7402 */     putStates(2419, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "3")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_3) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7407 */     putStates(2420, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "4")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_4) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7412 */     putStates(2421, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "5")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_5) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7417 */     putStates(2422, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "6")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_6) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7422 */     putStates(2423, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "7")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_7) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7427 */     putStates(2424, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "8")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_8) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7432 */     putStates(2425, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "9")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_9) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7437 */     putStates(2426, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "10")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_10) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7442 */     putStates(2427, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "11")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_11) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7447 */     putStates(2428, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "12")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_12) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7452 */     putStates(2429, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "13")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_13) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7457 */     putStates(2430, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "14")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_14) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7462 */     putStates(2431, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "false", "power", "15")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector", POWER_15) });
/*       */ 
/*       */ 
/*       */     
/*  7466 */     putStates(2432, createStateDynamic("minecraft:redstone_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:redstone_block") });
/*  7467 */     putStates(2448, createStateDynamic("minecraft:nether_quartz_ore"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_ore") });
/*       */     
/*  7469 */     putStates(2464, createStateDynamic("minecraft:hopper", Map.of("enabled", "true", "facing", "down")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hopper", Map.of("enabled", "true", "facing", "down")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7474 */     putStates(2466, createStateDynamic("minecraft:hopper", Map.of("enabled", "true", "facing", "north")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hopper", Map.of("enabled", "true", "facing", "north")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7479 */     putStates(2467, createStateDynamic("minecraft:hopper", Map.of("enabled", "true", "facing", "south")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hopper", Map.of("enabled", "true", "facing", "south")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7484 */     putStates(2468, createStateDynamic("minecraft:hopper", Map.of("enabled", "true", "facing", "west")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hopper", Map.of("enabled", "true", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7489 */     putStates(2469, createStateDynamic("minecraft:hopper", Map.of("enabled", "true", "facing", "east")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hopper", Map.of("enabled", "true", "facing", "east")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7494 */     putStates(2472, createStateDynamic("minecraft:hopper", Map.of("enabled", "false", "facing", "down")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hopper", Map.of("enabled", "false", "facing", "down")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7499 */     putStates(2474, createStateDynamic("minecraft:hopper", Map.of("enabled", "false", "facing", "north")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hopper", Map.of("enabled", "false", "facing", "north")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7504 */     putStates(2475, createStateDynamic("minecraft:hopper", Map.of("enabled", "false", "facing", "south")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hopper", Map.of("enabled", "false", "facing", "south")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7509 */     putStates(2476, createStateDynamic("minecraft:hopper", Map.of("enabled", "false", "facing", "west")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hopper", Map.of("enabled", "false", "facing", "west")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7514 */     putStates(2477, createStateDynamic("minecraft:hopper", Map.of("enabled", "false", "facing", "east")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hopper", Map.of("enabled", "false", "facing", "east")) });
/*       */ 
/*       */ 
/*       */     
/*  7518 */     putStates(2480, createStateDynamic("minecraft:quartz_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_block", Map.of("variant", "default")) });
/*  7519 */     putStates(2481, createStateDynamic("minecraft:chiseled_quartz_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_block", Map.of("variant", "chiseled")) });
/*  7520 */     putStates(2482, createStateDynamic("minecraft:quartz_pillar", AXIS_Y), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_block", Map.of("variant", "lines_y")) });
/*  7521 */     putStates(2483, createStateDynamic("minecraft:quartz_pillar", AXIS_X), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_block", Map.of("variant", "lines_x")) });
/*  7522 */     putStates(2484, createStateDynamic("minecraft:quartz_pillar", AXIS_Z), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_block", Map.of("variant", "lines_z")) });
/*       */     
/*  7524 */     putStates(2496, createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7533 */     putStates(2497, createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7542 */     putStates(2498, createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7551 */     putStates(2499, createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7560 */     putStates(2500, createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7569 */     putStates(2501, createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7578 */     putStates(2502, createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7587 */     putStates(2503, createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:quartz_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7596 */     putStates(2512, createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_NORTH_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_NORTH_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7601 */     putStates(2513, createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_EAST_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_EAST_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7606 */     putStates(2514, createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_ASCENDING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_ASCENDING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7611 */     putStates(2515, createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_ASCENDING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_ASCENDING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7616 */     putStates(2516, createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_ASCENDING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_ASCENDING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7621 */     putStates(2517, createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_ASCENDING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_FALSE_SHAPE_ASCENDING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7626 */     putStates(2520, createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_NORTH_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_NORTH_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7631 */     putStates(2521, createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_EAST_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_EAST_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7636 */     putStates(2522, createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_ASCENDING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_ASCENDING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7641 */     putStates(2523, createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_ASCENDING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_ASCENDING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7646 */     putStates(2524, createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_ASCENDING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_ASCENDING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7651 */     putStates(2525, createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_ASCENDING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:activator_rail", POWERED_TRUE_SHAPE_ASCENDING_SOUTH) });
/*       */ 
/*       */ 
/*       */     
/*  7655 */     putStates(2528, createStateDynamic("minecraft:dropper", FACING_DOWN_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_DOWN_TRIGGERED_FALSE) });
/*  7656 */     putStates(2529, createStateDynamic("minecraft:dropper", FACING_UP_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_UP_TRIGGERED_FALSE) });
/*  7657 */     putStates(2530, createStateDynamic("minecraft:dropper", FACING_NORTH_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_NORTH_TRIGGERED_FALSE) });
/*  7658 */     putStates(2531, createStateDynamic("minecraft:dropper", FACING_SOUTH_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_SOUTH_TRIGGERED_FALSE) });
/*  7659 */     putStates(2532, createStateDynamic("minecraft:dropper", FACING_WEST_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_WEST_TRIGGERED_FALSE) });
/*  7660 */     putStates(2533, createStateDynamic("minecraft:dropper", FACING_EAST_TRIGGERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_EAST_TRIGGERED_FALSE) });
/*  7661 */     putStates(2536, createStateDynamic("minecraft:dropper", FACING_DOWN_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_DOWN_TRIGGERED_TRUE) });
/*  7662 */     putStates(2537, createStateDynamic("minecraft:dropper", FACING_UP_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_UP_TRIGGERED_TRUE) });
/*  7663 */     putStates(2538, createStateDynamic("minecraft:dropper", FACING_NORTH_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_NORTH_TRIGGERED_TRUE) });
/*  7664 */     putStates(2539, createStateDynamic("minecraft:dropper", FACING_SOUTH_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_SOUTH_TRIGGERED_TRUE) });
/*  7665 */     putStates(2540, createStateDynamic("minecraft:dropper", FACING_WEST_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_WEST_TRIGGERED_TRUE) });
/*  7666 */     putStates(2541, createStateDynamic("minecraft:dropper", FACING_EAST_TRIGGERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dropper", FACING_EAST_TRIGGERED_TRUE) });
/*  7667 */     putStates(2544, createStateDynamic("minecraft:white_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_WHITE) });
/*  7668 */     putStates(2545, createStateDynamic("minecraft:orange_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_ORANGE) });
/*  7669 */     putStates(2546, createStateDynamic("minecraft:magenta_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_MAGENTA) });
/*  7670 */     putStates(2547, createStateDynamic("minecraft:light_blue_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_LIGHT_BLUE) });
/*  7671 */     putStates(2548, createStateDynamic("minecraft:yellow_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_YELLOW) });
/*  7672 */     putStates(2549, createStateDynamic("minecraft:lime_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_LIME) });
/*  7673 */     putStates(2550, createStateDynamic("minecraft:pink_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_PINK) });
/*  7674 */     putStates(2551, createStateDynamic("minecraft:gray_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_GRAY) });
/*  7675 */     putStates(2552, createStateDynamic("minecraft:light_gray_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_SILVER) });
/*  7676 */     putStates(2553, createStateDynamic("minecraft:cyan_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_CYAN) });
/*  7677 */     putStates(2554, createStateDynamic("minecraft:purple_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_PURPLE) });
/*  7678 */     putStates(2555, createStateDynamic("minecraft:blue_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_BLUE) });
/*  7679 */     putStates(2556, createStateDynamic("minecraft:brown_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_BROWN) });
/*  7680 */     putStates(2557, createStateDynamic("minecraft:green_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_GREEN) });
/*  7681 */     putStates(2558, createStateDynamic("minecraft:red_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_RED) });
/*  7682 */     putStates(2559, createStateDynamic("minecraft:black_terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_hardened_clay", COLOR_BLACK) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks160To175() {
/*  7690 */     putStates(2560, createStateDynamic("minecraft:white_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "white", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7710 */     putStates(2561, createStateDynamic("minecraft:orange_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "orange", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7730 */     putStates(2562, createStateDynamic("minecraft:magenta_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "magenta", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7750 */     putStates(2563, createStateDynamic("minecraft:light_blue_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "light_blue", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7770 */     putStates(2564, createStateDynamic("minecraft:yellow_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "yellow", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7790 */     putStates(2565, createStateDynamic("minecraft:lime_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "lime", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7810 */     putStates(2566, createStateDynamic("minecraft:pink_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "pink", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7830 */     putStates(2567, createStateDynamic("minecraft:gray_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "gray", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7850 */     putStates(2568, createStateDynamic("minecraft:light_gray_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "silver", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7870 */     putStates(2569, createStateDynamic("minecraft:cyan_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "cyan", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7890 */     putStates(2570, createStateDynamic("minecraft:purple_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "purple", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7910 */     putStates(2571, createStateDynamic("minecraft:blue_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "blue", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7930 */     putStates(2572, createStateDynamic("minecraft:brown_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "brown", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7950 */     putStates(2573, createStateDynamic("minecraft:green_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "green", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7970 */     putStates(2574, createStateDynamic("minecraft:red_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "red", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7990 */     putStates(2575, createStateDynamic("minecraft:black_stained_glass_pane", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "false", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "false", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "false", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "false", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "false", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "false", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "false", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "false", "north", "true", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "true", "north", "false", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "true", "north", "false", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "true", "north", "false", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "true", "north", "false", "south", "true", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "true", "north", "true", "south", "false", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "true", "north", "true", "south", "false", "west", "true")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "true", "north", "true", "south", "true", "west", "false")), createStateDynamic("minecraft:stained_glass_pane", Map.of("color", "black", "east", "true", "north", "true", "south", "true", "west", "true")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8010 */     putStates(2576, createStateDynamic("minecraft:acacia_leaves", CHECK_DECAY_FALSE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves2", Map.of("check_decay", "false", "decayable", "true", "variant", "acacia")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8015 */     putStates(2577, createStateDynamic("minecraft:dark_oak_leaves", CHECK_DECAY_FALSE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves2", Map.of("check_decay", "false", "decayable", "true", "variant", "dark_oak")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8020 */     putStates(2580, createStateDynamic("minecraft:acacia_leaves", CHECK_DECAY_FALSE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves2", Map.of("check_decay", "false", "decayable", "false", "variant", "acacia")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8025 */     putStates(2581, createStateDynamic("minecraft:dark_oak_leaves", CHECK_DECAY_FALSE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves2", Map.of("check_decay", "false", "decayable", "false", "variant", "dark_oak")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8030 */     putStates(2584, createStateDynamic("minecraft:acacia_leaves", CHECK_DECAY_TRUE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves2", Map.of("check_decay", "true", "decayable", "true", "variant", "acacia")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8035 */     putStates(2585, createStateDynamic("minecraft:dark_oak_leaves", CHECK_DECAY_TRUE_DECAYABLE_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves2", Map.of("check_decay", "true", "decayable", "true", "variant", "dark_oak")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8040 */     putStates(2588, createStateDynamic("minecraft:acacia_leaves", CHECK_DECAY_TRUE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves2", Map.of("check_decay", "true", "decayable", "false", "variant", "acacia")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8045 */     putStates(2589, createStateDynamic("minecraft:dark_oak_leaves", CHECK_DECAY_TRUE_DECAYABLE_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:leaves2", Map.of("check_decay", "true", "decayable", "false", "variant", "dark_oak")) });
/*       */ 
/*       */ 
/*       */     
/*  8049 */     putStates(2592, createStateDynamic("minecraft:acacia_log", AXIS_Y), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log2", Map.of("axis", "y", "variant", "acacia")) });
/*  8050 */     putStates(2593, createStateDynamic("minecraft:dark_oak_log", AXIS_Y), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log2", Map.of("axis", "y", "variant", "dark_oak")) });
/*  8051 */     putStates(2596, createStateDynamic("minecraft:acacia_log", AXIS_X), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log2", Map.of("axis", "x", "variant", "acacia")) });
/*  8052 */     putStates(2597, createStateDynamic("minecraft:dark_oak_log", AXIS_X), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log2", Map.of("axis", "x", "variant", "dark_oak")) });
/*  8053 */     putStates(2600, createStateDynamic("minecraft:acacia_log", AXIS_Z), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log2", Map.of("axis", "z", "variant", "acacia")) });
/*  8054 */     putStates(2601, createStateDynamic("minecraft:dark_oak_log", AXIS_Z), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log2", Map.of("axis", "z", "variant", "dark_oak")) });
/*  8055 */     putStates(2604, createStateDynamic("minecraft:acacia_bark"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log2", Map.of("axis", "none", "variant", "acacia")) });
/*  8056 */     putStates(2605, createStateDynamic("minecraft:dark_oak_bark"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:log2", Map.of("axis", "none", "variant", "dark_oak")) });
/*       */     
/*  8058 */     putStates(2608, createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8067 */     putStates(2609, createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8076 */     putStates(2610, createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8085 */     putStates(2611, createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8094 */     putStates(2612, createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8103 */     putStates(2613, createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8112 */     putStates(2614, createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8121 */     putStates(2615, createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:acacia_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8130 */     putStates(2624, createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8139 */     putStates(2625, createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8148 */     putStates(2626, createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8157 */     putStates(2627, createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8166 */     putStates(2628, createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8175 */     putStates(2629, createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8184 */     putStates(2630, createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8193 */     putStates(2631, createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:dark_oak_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8201 */     putStates(2640, createStateDynamic("minecraft:slime_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:slime") });
/*  8202 */     putStates(2656, createStateDynamic("minecraft:barrier"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:barrier") });
/*       */     
/*  8204 */     putStates(2672, createStateDynamic("minecraft:iron_trapdoor", FACING_NORTH_HALF_BOTTOM_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_NORTH_HALF_BOTTOM_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8209 */     putStates(2673, createStateDynamic("minecraft:iron_trapdoor", FACING_SOUTH_HALF_BOTTOM_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_SOUTH_HALF_BOTTOM_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8214 */     putStates(2674, createStateDynamic("minecraft:iron_trapdoor", FACING_WEST_HALF_BOTTOM_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_WEST_HALF_BOTTOM_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8219 */     putStates(2675, createStateDynamic("minecraft:iron_trapdoor", FACING_EAST_HALF_BOTTOM_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_EAST_HALF_BOTTOM_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8224 */     putStates(2676, createStateDynamic("minecraft:iron_trapdoor", FACING_NORTH_HALF_BOTTOM_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_NORTH_HALF_BOTTOM_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8229 */     putStates(2677, createStateDynamic("minecraft:iron_trapdoor", FACING_SOUTH_HALF_BOTTOM_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_SOUTH_HALF_BOTTOM_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8234 */     putStates(2678, createStateDynamic("minecraft:iron_trapdoor", FACING_WEST_HALF_BOTTOM_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_WEST_HALF_BOTTOM_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8239 */     putStates(2679, createStateDynamic("minecraft:iron_trapdoor", FACING_EAST_HALF_BOTTOM_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_EAST_HALF_BOTTOM_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8244 */     putStates(2680, createStateDynamic("minecraft:iron_trapdoor", FACING_NORTH_HALF_TOP_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_NORTH_HALF_TOP_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8249 */     putStates(2681, createStateDynamic("minecraft:iron_trapdoor", FACING_SOUTH_HALF_TOP_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_SOUTH_HALF_TOP_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8254 */     putStates(2682, createStateDynamic("minecraft:iron_trapdoor", FACING_WEST_HALF_TOP_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_WEST_HALF_TOP_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8259 */     putStates(2683, createStateDynamic("minecraft:iron_trapdoor", FACING_EAST_HALF_TOP_OPEN_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_EAST_HALF_TOP_OPEN_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8264 */     putStates(2684, createStateDynamic("minecraft:iron_trapdoor", FACING_NORTH_HALF_TOP_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_NORTH_HALF_TOP_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8269 */     putStates(2685, createStateDynamic("minecraft:iron_trapdoor", FACING_SOUTH_HALF_TOP_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_SOUTH_HALF_TOP_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8274 */     putStates(2686, createStateDynamic("minecraft:iron_trapdoor", FACING_WEST_HALF_TOP_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_WEST_HALF_TOP_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8279 */     putStates(2687, createStateDynamic("minecraft:iron_trapdoor", FACING_EAST_HALF_TOP_OPEN_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:iron_trapdoor", FACING_EAST_HALF_TOP_OPEN_TRUE) });
/*       */ 
/*       */ 
/*       */     
/*  8283 */     putStates(2688, createStateDynamic("minecraft:prismarine"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:prismarine", Map.of("variant", "prismarine")) });
/*  8284 */     putStates(2689, createStateDynamic("minecraft:prismarine_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:prismarine", Map.of("variant", "prismarine_bricks")) });
/*  8285 */     putStates(2690, createStateDynamic("minecraft:dark_prismarine"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:prismarine", Map.of("variant", "dark_prismarine")) });
/*  8286 */     putStates(2704, createStateDynamic("minecraft:sea_lantern"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:sea_lantern") });
/*  8287 */     putStates(2720, createStateDynamic("minecraft:hay_block", AXIS_Y), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hay_block", AXIS_Y) });
/*  8288 */     putStates(2724, createStateDynamic("minecraft:hay_block", AXIS_X), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hay_block", AXIS_X) });
/*  8289 */     putStates(2728, createStateDynamic("minecraft:hay_block", AXIS_Z), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hay_block", AXIS_Z) });
/*  8290 */     putStates(2736, createStateDynamic("minecraft:white_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_WHITE) });
/*  8291 */     putStates(2737, createStateDynamic("minecraft:orange_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_ORANGE) });
/*  8292 */     putStates(2738, createStateDynamic("minecraft:magenta_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_MAGENTA) });
/*  8293 */     putStates(2739, createStateDynamic("minecraft:light_blue_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_LIGHT_BLUE) });
/*  8294 */     putStates(2740, createStateDynamic("minecraft:yellow_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_YELLOW) });
/*  8295 */     putStates(2741, createStateDynamic("minecraft:lime_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_LIME) });
/*  8296 */     putStates(2742, createStateDynamic("minecraft:pink_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_PINK) });
/*  8297 */     putStates(2743, createStateDynamic("minecraft:gray_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_GRAY) });
/*  8298 */     putStates(2744, createStateDynamic("minecraft:light_gray_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_SILVER) });
/*  8299 */     putStates(2745, createStateDynamic("minecraft:cyan_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_CYAN) });
/*  8300 */     putStates(2746, createStateDynamic("minecraft:purple_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_PURPLE) });
/*  8301 */     putStates(2747, createStateDynamic("minecraft:blue_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_BLUE) });
/*  8302 */     putStates(2748, createStateDynamic("minecraft:brown_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_BROWN) });
/*  8303 */     putStates(2749, createStateDynamic("minecraft:green_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_GREEN) });
/*  8304 */     putStates(2750, createStateDynamic("minecraft:red_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_RED) });
/*  8305 */     putStates(2751, createStateDynamic("minecraft:black_carpet"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:carpet", COLOR_BLACK) });
/*  8306 */     putStates(2752, createStateDynamic("minecraft:terracotta"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:hardened_clay") });
/*  8307 */     putStates(2768, createStateDynamic("minecraft:coal_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:coal_block") });
/*  8308 */     putStates(2784, createStateDynamic("minecraft:packed_ice"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:packed_ice") });
/*       */     
/*  8310 */     putStates(2800, createStateDynamic("minecraft:sunflower", HALF_LOWER), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "lower", "variant", "sunflower")), createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "lower", "variant", "sunflower")), createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "lower", "variant", "sunflower")), createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "lower", "variant", "sunflower")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8318 */     putStates(2801, createStateDynamic("minecraft:lilac", HALF_LOWER), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "lower", "variant", "syringa")), createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "lower", "variant", "syringa")), createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "lower", "variant", "syringa")), createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "lower", "variant", "syringa")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8326 */     putStates(2802, createStateDynamic("minecraft:tall_grass", HALF_LOWER), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "lower", "variant", "double_grass")), createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "lower", "variant", "double_grass")), createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "lower", "variant", "double_grass")), createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "lower", "variant", "double_grass")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8334 */     putStates(2803, createStateDynamic("minecraft:large_fern", HALF_LOWER), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "lower", "variant", "double_fern")), createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "lower", "variant", "double_fern")), createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "lower", "variant", "double_fern")), createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "lower", "variant", "double_fern")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8342 */     putStates(2804, createStateDynamic("minecraft:rose_bush", HALF_LOWER), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "lower", "variant", "double_rose")), createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "lower", "variant", "double_rose")), createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "lower", "variant", "double_rose")), createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "lower", "variant", "double_rose")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8350 */     putStates(2805, createStateDynamic("minecraft:peony", HALF_LOWER), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "lower", "variant", "paeonia")), createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "lower", "variant", "paeonia")), createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "lower", "variant", "paeonia")), createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "lower", "variant", "paeonia")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8358 */     putStates(2808, createStateDynamic("minecraft:peony", HALF_UPPER), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "upper", "variant", "double_fern")), createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "upper", "variant", "double_grass")), createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "upper", "variant", "double_rose")), createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "upper", "variant", "paeonia")), createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "upper", "variant", "sunflower")), createStateDynamic("minecraft:double_plant", Map.of("facing", "south", "half", "upper", "variant", "syringa")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8368 */     putStates(2809, createStateDynamic("minecraft:peony", HALF_UPPER), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "upper", "variant", "double_fern")), createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "upper", "variant", "double_grass")), createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "upper", "variant", "double_rose")), createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "upper", "variant", "paeonia")), createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "upper", "variant", "sunflower")), createStateDynamic("minecraft:double_plant", Map.of("facing", "west", "half", "upper", "variant", "syringa")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8378 */     putStates(2810, createStateDynamic("minecraft:peony", HALF_UPPER), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "upper", "variant", "double_fern")), createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "upper", "variant", "double_grass")), createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "upper", "variant", "double_rose")), createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "upper", "variant", "paeonia")), createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "upper", "variant", "sunflower")), createStateDynamic("minecraft:double_plant", Map.of("facing", "north", "half", "upper", "variant", "syringa")) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8388 */     putStates(2811, createStateDynamic("minecraft:peony", HALF_UPPER), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "upper", "variant", "double_fern")), createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "upper", "variant", "double_grass")), createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "upper", "variant", "double_rose")), createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "upper", "variant", "paeonia")), createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "upper", "variant", "sunflower")), createStateDynamic("minecraft:double_plant", Map.of("facing", "east", "half", "upper", "variant", "syringa")) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks176To191() {
/*  8403 */     putStates(2816, createStateDynamic("minecraft:white_banner", ROTATION_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_0) });
/*  8404 */     putStates(2817, createStateDynamic("minecraft:white_banner", ROTATION_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_1) });
/*  8405 */     putStates(2818, createStateDynamic("minecraft:white_banner", ROTATION_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_2) });
/*  8406 */     putStates(2819, createStateDynamic("minecraft:white_banner", ROTATION_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_3) });
/*  8407 */     putStates(2820, createStateDynamic("minecraft:white_banner", ROTATION_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_4) });
/*  8408 */     putStates(2821, createStateDynamic("minecraft:white_banner", ROTATION_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_5) });
/*  8409 */     putStates(2822, createStateDynamic("minecraft:white_banner", ROTATION_6), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_6) });
/*  8410 */     putStates(2823, createStateDynamic("minecraft:white_banner", ROTATION_7), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_7) });
/*  8411 */     putStates(2824, createStateDynamic("minecraft:white_banner", ROTATION_8), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_8) });
/*  8412 */     putStates(2825, createStateDynamic("minecraft:white_banner", ROTATION_9), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_9) });
/*  8413 */     putStates(2826, createStateDynamic("minecraft:white_banner", ROTATION_10), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_10) });
/*  8414 */     putStates(2827, createStateDynamic("minecraft:white_banner", ROTATION_11), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_11) });
/*  8415 */     putStates(2828, createStateDynamic("minecraft:white_banner", ROTATION_12), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_12) });
/*  8416 */     putStates(2829, createStateDynamic("minecraft:white_banner", ROTATION_13), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_13) });
/*  8417 */     putStates(2830, createStateDynamic("minecraft:white_banner", ROTATION_14), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_14) });
/*  8418 */     putStates(2831, createStateDynamic("minecraft:white_banner", ROTATION_15), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:standing_banner", ROTATION_15) });
/*  8419 */     putStates(2834, createStateDynamic("minecraft:white_wall_banner", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wall_banner", FACING_NORTH) });
/*  8420 */     putStates(2835, createStateDynamic("minecraft:white_wall_banner", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wall_banner", FACING_SOUTH) });
/*  8421 */     putStates(2836, createStateDynamic("minecraft:white_wall_banner", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wall_banner", FACING_WEST) });
/*  8422 */     putStates(2837, createStateDynamic("minecraft:white_wall_banner", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:wall_banner", FACING_EAST) });
/*       */     
/*  8424 */     putStates(2848, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "0")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_0) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8429 */     putStates(2849, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "1")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_1) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8434 */     putStates(2850, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "2")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_2) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8439 */     putStates(2851, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "3")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_3) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8444 */     putStates(2852, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "4")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_4) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8449 */     putStates(2853, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "5")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_5) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8454 */     putStates(2854, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "6")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_6) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8459 */     putStates(2855, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "7")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_7) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8464 */     putStates(2856, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "8")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_8) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8469 */     putStates(2857, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "9")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_9) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8474 */     putStates(2858, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "10")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_10) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8479 */     putStates(2859, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "11")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_11) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8484 */     putStates(2860, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "12")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_12) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8489 */     putStates(2861, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "13")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_13) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8494 */     putStates(2862, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "14")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_14) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8499 */     putStates(2863, createStateDynamic("minecraft:daylight_detector", Map.of("inverted", "true", "power", "15")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:daylight_detector_inverted", POWER_15) });
/*       */ 
/*       */ 
/*       */     
/*  8503 */     putStates(2864, createStateDynamic("minecraft:red_sandstone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_sandstone", Map.of("type", "red_sandstone")) });
/*       */     
/*  8505 */     putStates(2865, createStateDynamic("minecraft:chiseled_red_sandstone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_sandstone", Map.of("type", "chiseled_red_sandstone")) });
/*       */     
/*  8507 */     putStates(2866, createStateDynamic("minecraft:cut_red_sandstone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_sandstone", Map.of("type", "smooth_red_sandstone")) });
/*       */     
/*  8509 */     putStates(2880, createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8518 */     putStates(2881, createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8527 */     putStates(2882, createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8536 */     putStates(2883, createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8545 */     putStates(2884, createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8554 */     putStates(2885, createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8563 */     putStates(2886, createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8572 */     putStates(2887, createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:red_sandstone_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8581 */     putStates(2896, createStateDynamic("minecraft:red_sandstone_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab2", Map.of("seamless", "false", "variant", "red_sandstone")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8586 */     putStates(2904, createStateDynamic("minecraft:smooth_red_sandstone"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:double_stone_slab2", Map.of("seamless", "true", "variant", "red_sandstone")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8591 */     putStates(2912, createStateDynamic("minecraft:red_sandstone_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab2", Map.of("half", "bottom", "variant", "red_sandstone")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8596 */     putStates(2920, createStateDynamic("minecraft:red_sandstone_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:stone_slab2", Map.of("half", "top", "variant", "red_sandstone")) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8601 */     putStates(2928, createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8607 */     putStates(2929, createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8613 */     putStates(2930, createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8619 */     putStates(2931, createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8625 */     putStates(2932, createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8631 */     putStates(2933, createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8637 */     putStates(2934, createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8643 */     putStates(2935, createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8649 */     putStates(2936, createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8655 */     putStates(2937, createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8661 */     putStates(2938, createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8667 */     putStates(2939, createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8673 */     putStates(2940, createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8679 */     putStates(2941, createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8685 */     putStates(2942, createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8691 */     putStates(2943, createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8697 */     putStates(2944, createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8703 */     putStates(2945, createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8709 */     putStates(2946, createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8715 */     putStates(2947, createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8721 */     putStates(2948, createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8727 */     putStates(2949, createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8733 */     putStates(2950, createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8739 */     putStates(2951, createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8745 */     putStates(2952, createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8751 */     putStates(2953, createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8757 */     putStates(2954, createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8763 */     putStates(2955, createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8769 */     putStates(2956, createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8775 */     putStates(2957, createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8781 */     putStates(2958, createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8787 */     putStates(2959, createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8793 */     putStates(2960, createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8799 */     putStates(2961, createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8805 */     putStates(2962, createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8811 */     putStates(2963, createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8817 */     putStates(2964, createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8823 */     putStates(2965, createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8829 */     putStates(2966, createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8835 */     putStates(2967, createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8841 */     putStates(2968, createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8847 */     putStates(2969, createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8853 */     putStates(2970, createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8859 */     putStates(2971, createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8865 */     putStates(2972, createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8871 */     putStates(2973, createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8877 */     putStates(2974, createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8883 */     putStates(2975, createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8889 */     putStates(2976, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8895 */     putStates(2977, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8901 */     putStates(2978, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8907 */     putStates(2979, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8913 */     putStates(2980, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8919 */     putStates(2981, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8925 */     putStates(2982, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8931 */     putStates(2983, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8937 */     putStates(2984, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8943 */     putStates(2985, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8949 */     putStates(2986, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8955 */     putStates(2987, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8961 */     putStates(2988, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8967 */     putStates(2989, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8973 */     putStates(2990, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8979 */     putStates(2991, createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8985 */     putStates(2992, createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8991 */     putStates(2993, createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8997 */     putStates(2994, createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9003 */     putStates(2995, createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9009 */     putStates(2996, createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9015 */     putStates(2997, createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9021 */     putStates(2998, createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9027 */     putStates(2999, createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9033 */     putStates(3000, createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9039 */     putStates(3001, createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9045 */     putStates(3002, createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9051 */     putStates(3003, createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9057 */     putStates(3004, createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_fence_gate", FACING_SOUTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9063 */     putStates(3005, createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_fence_gate", FACING_WEST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9069 */     putStates(3006, createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_fence_gate", FACING_NORTH_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9075 */     putStates(3007, createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_FALSE_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_fence_gate", FACING_EAST_IN_WALL_TRUE_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9081 */     putStates(3008, createStateDynamic("minecraft:spruce_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:spruce_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:spruce_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:spruce_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:spruce_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:spruce_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:spruce_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:spruce_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:spruce_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:spruce_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:spruce_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:spruce_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:spruce_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:spruce_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:spruce_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:spruce_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9101 */     putStates(3024, createStateDynamic("minecraft:birch_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:birch_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:birch_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:birch_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:birch_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:birch_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:birch_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:birch_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:birch_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:birch_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:birch_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:birch_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:birch_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:birch_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:birch_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:birch_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9121 */     putStates(3040, createStateDynamic("minecraft:jungle_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:jungle_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:jungle_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:jungle_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:jungle_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:jungle_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:jungle_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:jungle_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:jungle_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:jungle_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:jungle_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:jungle_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:jungle_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:jungle_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:jungle_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:jungle_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9141 */     putStates(3056, createStateDynamic("minecraft:dark_oak_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:dark_oak_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:dark_oak_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:dark_oak_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:dark_oak_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:dark_oak_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:dark_oak_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:dark_oak_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:dark_oak_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:dark_oak_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:dark_oak_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:dark_oak_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:dark_oak_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:dark_oak_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:dark_oak_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:dark_oak_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks192To207() {
/*  9167 */     putStates(3072, createStateDynamic("minecraft:acacia_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:acacia_fence", EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:acacia_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:acacia_fence", EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:acacia_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:acacia_fence", EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:acacia_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:acacia_fence", EAST_FALSE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:acacia_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:acacia_fence", EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:acacia_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:acacia_fence", EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_WEST_TRUE), createStateDynamic("minecraft:acacia_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_FALSE), createStateDynamic("minecraft:acacia_fence", EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_WEST_TRUE), createStateDynamic("minecraft:acacia_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_FALSE), createStateDynamic("minecraft:acacia_fence", EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_WEST_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9187 */     putStates(3088, createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9195 */     putStates(3089, createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9203 */     putStates(3090, createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9211 */     putStates(3091, createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9219 */     putStates(3092, createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9227 */     putStates(3093, createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9235 */     putStates(3094, createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9243 */     putStates(3095, createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9251 */     putStates(3096, createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9263 */     putStates(3097, createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9275 */     putStates(3098, createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9287 */     putStates(3099, createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:spruce_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9299 */     putStates(3104, createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9307 */     putStates(3105, createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9315 */     putStates(3106, createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9323 */     putStates(3107, createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9331 */     putStates(3108, createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9339 */     putStates(3109, createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9347 */     putStates(3110, createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9355 */     putStates(3111, createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9363 */     putStates(3112, createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9375 */     putStates(3113, createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9387 */     putStates(3114, createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9399 */     putStates(3115, createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:birch_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9411 */     putStates(3120, createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9419 */     putStates(3121, createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9427 */     putStates(3122, createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9435 */     putStates(3123, createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9443 */     putStates(3124, createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9451 */     putStates(3125, createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9459 */     putStates(3126, createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9467 */     putStates(3127, createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9475 */     putStates(3128, createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9487 */     putStates(3129, createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9499 */     putStates(3130, createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9511 */     putStates(3131, createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:jungle_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9523 */     putStates(3136, createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9531 */     putStates(3137, createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9539 */     putStates(3138, createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9547 */     putStates(3139, createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9555 */     putStates(3140, createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9563 */     putStates(3141, createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9571 */     putStates(3142, createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9579 */     putStates(3143, createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9587 */     putStates(3144, createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9599 */     putStates(3145, createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9611 */     putStates(3146, createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9623 */     putStates(3147, createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:acacia_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9635 */     putStates(3152, createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9643 */     putStates(3153, createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9651 */     putStates(3154, createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9659 */     putStates(3155, createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9667 */     putStates(3156, createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9675 */     putStates(3157, createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9683 */     putStates(3158, createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9691 */     putStates(3159, createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_LOWER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_LOWER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9699 */     putStates(3160, createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9711 */     putStates(3161, createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_FALSE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_FALSE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9723 */     putStates(3162, createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_UPPER_HINGE_LEFT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9735 */     putStates(3163, createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_EAST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_NORTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_SOUTH_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_FALSE_POWERED_TRUE), createStateDynamic("minecraft:dark_oak_door", FACING_WEST_HALF_UPPER_HINGE_RIGHT_OPEN_TRUE_POWERED_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9746 */     putStates(3168, createStateDynamic("minecraft:end_rod", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_rod", FACING_DOWN) });
/*  9747 */     putStates(3169, createStateDynamic("minecraft:end_rod", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_rod", FACING_UP) });
/*  9748 */     putStates(3170, createStateDynamic("minecraft:end_rod", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_rod", FACING_NORTH) });
/*  9749 */     putStates(3171, createStateDynamic("minecraft:end_rod", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_rod", FACING_SOUTH) });
/*  9750 */     putStates(3172, createStateDynamic("minecraft:end_rod", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_rod", FACING_WEST) });
/*  9751 */     putStates(3173, createStateDynamic("minecraft:end_rod", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_rod", FACING_EAST) });
/*       */     
/*  9753 */     putStates(3184, createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_FALSE_WEST_FALSE), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_TRUE), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_FALSE), createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_FALSE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_TRUE), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_FALSE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_TRUE), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_TRUE_NORTH_FALSE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_TRUE_NORTH_FALSE_SOUTH_TRUE_UP_TRUE_WEST_FALSE), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_TRUE_NORTH_TRUE_SOUTH_FALSE_UP_TRUE_WEST_FALSE), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", DOWN_FALSE_EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_UP_FALSE_WEST_TRUE), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "false", "east", "true", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "false", "north", "true", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "false", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "false", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "false", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "false", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "false", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "false", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "false", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "false", "south", "true", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "true", "south", "false", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "true", "south", "false", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "true", "south", "false", "up", "true", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "true", "south", "false", "up", "true", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "true", "south", "true", "up", "false", "west", "false")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "true", "south", "true", "up", "false", "west", "true")), createStateDynamic("minecraft:chorus_plant", Map.of("down", "true", "east", "true", "north", "true", "south", "true", "up", "true", "west", "false")), createStateDynamic("minecraft:chorus_plant", DOWN_TRUE_EAST_TRUE_NORTH_TRUE_SOUTH_TRUE_UP_TRUE_WEST_TRUE) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9820 */     putStates(3200, createStateDynamic("minecraft:chorus_flower", AGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chorus_flower", AGE_0) });
/*  9821 */     putStates(3201, createStateDynamic("minecraft:chorus_flower", AGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chorus_flower", AGE_1) });
/*  9822 */     putStates(3202, createStateDynamic("minecraft:chorus_flower", AGE_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chorus_flower", AGE_2) });
/*  9823 */     putStates(3203, createStateDynamic("minecraft:chorus_flower", AGE_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chorus_flower", AGE_3) });
/*  9824 */     putStates(3204, createStateDynamic("minecraft:chorus_flower", AGE_4), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chorus_flower", AGE_4) });
/*  9825 */     putStates(3205, createStateDynamic("minecraft:chorus_flower", AGE_5), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chorus_flower", AGE_5) });
/*  9826 */     putStates(3216, createStateDynamic("minecraft:purpur_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_block") });
/*  9827 */     putStates(3232, createStateDynamic("minecraft:purpur_pillar", AXIS_Y), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_pillar", AXIS_Y) });
/*  9828 */     putStates(3236, createStateDynamic("minecraft:purpur_pillar", AXIS_X), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_pillar", AXIS_X) });
/*  9829 */     putStates(3240, createStateDynamic("minecraft:purpur_pillar", AXIS_Z), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_pillar", AXIS_Z) });
/*       */     
/*  9831 */     putStates(3248, createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9840 */     putStates(3249, createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9849 */     putStates(3250, createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9858 */     putStates(3251, createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_BOTTOM_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9867 */     putStates(3252, createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_EAST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9876 */     putStates(3253, createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_WEST_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9885 */     putStates(3254, createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_SOUTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9894 */     putStates(3255, createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_TOP_SHAPE_INNER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_LEFT), createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_TOP_SHAPE_OUTER_RIGHT), createStateDynamic("minecraft:purpur_stairs", FACING_NORTH_HALF_TOP_SHAPE_STRAIGHT) });
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9902 */     putStates(3264, createStateDynamic("minecraft:purpur_slab", TYPE_DOUBLE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_double_slab", Map.of("variant", "default")) });
/*       */     
/*  9904 */     putStates(3280, createStateDynamic("minecraft:purpur_slab", TYPE_BOTTOM), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_slab", Map.of("half", "bottom", "variant", "default")) });
/*       */ 
/*       */     
/*  9907 */     putStates(3288, createStateDynamic("minecraft:purpur_slab", TYPE_TOP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purpur_slab", Map.of("half", "top", "variant", "default")) });
/*       */     
/*  9909 */     putStates(3296, createStateDynamic("minecraft:end_stone_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_bricks") });
/*  9910 */     putStates(3312, createStateDynamic("minecraft:beetroots", AGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:beetroots", AGE_0) });
/*  9911 */     putStates(3313, createStateDynamic("minecraft:beetroots", AGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:beetroots", AGE_1) });
/*  9912 */     putStates(3314, createStateDynamic("minecraft:beetroots", AGE_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:beetroots", AGE_2) });
/*  9913 */     putStates(3315, createStateDynamic("minecraft:beetroots", AGE_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:beetroots", AGE_3) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks208To223() {
/*  9920 */     putStates(3328, createStateDynamic("minecraft:grass_path"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:grass_path") });
/*  9921 */     putStates(3344, createStateDynamic("minecraft:end_gateway"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:end_gateway") });
/*       */     
/*  9923 */     putStates(3360, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_DOWN) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9928 */     putStates(3361, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_UP) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9933 */     putStates(3362, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9938 */     putStates(3363, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9943 */     putStates(3364, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9948 */     putStates(3365, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_FALSE_FACING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9953 */     putStates(3368, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_DOWN) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9958 */     putStates(3369, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_UP) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9963 */     putStates(3370, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9968 */     putStates(3371, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9973 */     putStates(3372, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9978 */     putStates(3373, createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:repeating_command_block", CONDITIONAL_TRUE_FACING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9983 */     putStates(3376, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_DOWN) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9988 */     putStates(3377, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_UP) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9993 */     putStates(3378, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9998 */     putStates(3379, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10003 */     putStates(3380, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10008 */     putStates(3381, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_FALSE_FACING_EAST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10013 */     putStates(3384, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_DOWN) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10018 */     putStates(3385, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_UP) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10023 */     putStates(3386, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_NORTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10028 */     putStates(3387, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_SOUTH) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10033 */     putStates(3388, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_WEST) });
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10038 */     putStates(3389, createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:chain_command_block", CONDITIONAL_TRUE_FACING_EAST) });
/*       */ 
/*       */ 
/*       */     
/* 10042 */     putStates(3392, createStateDynamic("minecraft:frosted_ice", AGE_0), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:frosted_ice", AGE_0) });
/* 10043 */     putStates(3393, createStateDynamic("minecraft:frosted_ice", AGE_1), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:frosted_ice", AGE_1) });
/* 10044 */     putStates(3394, createStateDynamic("minecraft:frosted_ice", AGE_2), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:frosted_ice", AGE_2) });
/* 10045 */     putStates(3395, createStateDynamic("minecraft:frosted_ice", AGE_3), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:frosted_ice", AGE_3) });
/* 10046 */     putStates(3408, createStateDynamic("minecraft:magma_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:magma") });
/* 10047 */     putStates(3424, createStateDynamic("minecraft:nether_wart_block"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:nether_wart_block") });
/* 10048 */     putStates(3440, createStateDynamic("minecraft:red_nether_bricks"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_nether_brick") });
/* 10049 */     putStates(3456, createStateDynamic("minecraft:bone_block", AXIS_Y), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bone_block", AXIS_Y) });
/* 10050 */     putStates(3460, createStateDynamic("minecraft:bone_block", AXIS_X), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bone_block", AXIS_X) });
/* 10051 */     putStates(3464, createStateDynamic("minecraft:bone_block", AXIS_Z), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:bone_block", AXIS_Z) });
/* 10052 */     putStates(3472, createStateDynamic("minecraft:structure_void"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:structure_void") });
/* 10053 */     putStates(3488, createStateDynamic("minecraft:observer", FACING_DOWN_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_DOWN_POWERED_FALSE) });
/* 10054 */     putStates(3489, createStateDynamic("minecraft:observer", FACING_UP_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_UP_POWERED_FALSE) });
/* 10055 */     putStates(3490, createStateDynamic("minecraft:observer", FACING_NORTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_NORTH_POWERED_FALSE) });
/* 10056 */     putStates(3491, createStateDynamic("minecraft:observer", FACING_SOUTH_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_SOUTH_POWERED_FALSE) });
/* 10057 */     putStates(3492, createStateDynamic("minecraft:observer", FACING_WEST_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_WEST_POWERED_FALSE) });
/* 10058 */     putStates(3493, createStateDynamic("minecraft:observer", FACING_EAST_POWERED_FALSE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_EAST_POWERED_FALSE) });
/* 10059 */     putStates(3496, createStateDynamic("minecraft:observer", FACING_DOWN_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_DOWN_POWERED_TRUE) });
/* 10060 */     putStates(3497, createStateDynamic("minecraft:observer", FACING_UP_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_UP_POWERED_TRUE) });
/* 10061 */     putStates(3498, createStateDynamic("minecraft:observer", FACING_NORTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_NORTH_POWERED_TRUE) });
/* 10062 */     putStates(3499, createStateDynamic("minecraft:observer", FACING_SOUTH_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_SOUTH_POWERED_TRUE) });
/* 10063 */     putStates(3500, createStateDynamic("minecraft:observer", FACING_WEST_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_WEST_POWERED_TRUE) });
/* 10064 */     putStates(3501, createStateDynamic("minecraft:observer", FACING_EAST_POWERED_TRUE), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:observer", FACING_EAST_POWERED_TRUE) });
/* 10065 */     putStates(3504, createStateDynamic("minecraft:white_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:white_shulker_box", FACING_DOWN) });
/* 10066 */     putStates(3505, createStateDynamic("minecraft:white_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:white_shulker_box", FACING_UP) });
/* 10067 */     putStates(3506, createStateDynamic("minecraft:white_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:white_shulker_box", FACING_NORTH) });
/* 10068 */     putStates(3507, createStateDynamic("minecraft:white_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:white_shulker_box", FACING_SOUTH) });
/* 10069 */     putStates(3508, createStateDynamic("minecraft:white_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:white_shulker_box", FACING_WEST) });
/* 10070 */     putStates(3509, createStateDynamic("minecraft:white_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:white_shulker_box", FACING_EAST) });
/* 10071 */     putStates(3520, createStateDynamic("minecraft:orange_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:orange_shulker_box", FACING_DOWN) });
/* 10072 */     putStates(3521, createStateDynamic("minecraft:orange_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:orange_shulker_box", FACING_UP) });
/* 10073 */     putStates(3522, createStateDynamic("minecraft:orange_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:orange_shulker_box", FACING_NORTH) });
/* 10074 */     putStates(3523, createStateDynamic("minecraft:orange_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:orange_shulker_box", FACING_SOUTH) });
/* 10075 */     putStates(3524, createStateDynamic("minecraft:orange_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:orange_shulker_box", FACING_WEST) });
/* 10076 */     putStates(3525, createStateDynamic("minecraft:orange_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:orange_shulker_box", FACING_EAST) });
/* 10077 */     putStates(3536, createStateDynamic("minecraft:magenta_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:magenta_shulker_box", FACING_DOWN) });
/* 10078 */     putStates(3537, createStateDynamic("minecraft:magenta_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:magenta_shulker_box", FACING_UP) });
/* 10079 */     putStates(3538, createStateDynamic("minecraft:magenta_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:magenta_shulker_box", FACING_NORTH) });
/* 10080 */     putStates(3539, createStateDynamic("minecraft:magenta_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:magenta_shulker_box", FACING_SOUTH) });
/* 10081 */     putStates(3540, createStateDynamic("minecraft:magenta_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:magenta_shulker_box", FACING_WEST) });
/* 10082 */     putStates(3541, createStateDynamic("minecraft:magenta_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:magenta_shulker_box", FACING_EAST) });
/* 10083 */     putStates(3552, createStateDynamic("minecraft:light_blue_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_blue_shulker_box", FACING_DOWN) });
/* 10084 */     putStates(3553, createStateDynamic("minecraft:light_blue_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_blue_shulker_box", FACING_UP) });
/* 10085 */     putStates(3554, createStateDynamic("minecraft:light_blue_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_blue_shulker_box", FACING_NORTH) });
/* 10086 */     putStates(3555, createStateDynamic("minecraft:light_blue_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_blue_shulker_box", FACING_SOUTH) });
/* 10087 */     putStates(3556, createStateDynamic("minecraft:light_blue_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_blue_shulker_box", FACING_WEST) });
/* 10088 */     putStates(3557, createStateDynamic("minecraft:light_blue_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_blue_shulker_box", FACING_EAST) });
/* 10089 */     putStates(3568, createStateDynamic("minecraft:yellow_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:yellow_shulker_box", FACING_DOWN) });
/* 10090 */     putStates(3569, createStateDynamic("minecraft:yellow_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:yellow_shulker_box", FACING_UP) });
/* 10091 */     putStates(3570, createStateDynamic("minecraft:yellow_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:yellow_shulker_box", FACING_NORTH) });
/* 10092 */     putStates(3571, createStateDynamic("minecraft:yellow_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:yellow_shulker_box", FACING_SOUTH) });
/* 10093 */     putStates(3572, createStateDynamic("minecraft:yellow_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:yellow_shulker_box", FACING_WEST) });
/* 10094 */     putStates(3573, createStateDynamic("minecraft:yellow_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:yellow_shulker_box", FACING_EAST) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks224To239() {
/* 10101 */     putStates(3584, createStateDynamic("minecraft:lime_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lime_shulker_box", FACING_DOWN) });
/* 10102 */     putStates(3585, createStateDynamic("minecraft:lime_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lime_shulker_box", FACING_UP) });
/* 10103 */     putStates(3586, createStateDynamic("minecraft:lime_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lime_shulker_box", FACING_NORTH) });
/* 10104 */     putStates(3587, createStateDynamic("minecraft:lime_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lime_shulker_box", FACING_SOUTH) });
/* 10105 */     putStates(3588, createStateDynamic("minecraft:lime_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lime_shulker_box", FACING_WEST) });
/* 10106 */     putStates(3589, createStateDynamic("minecraft:lime_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lime_shulker_box", FACING_EAST) });
/* 10107 */     putStates(3600, createStateDynamic("minecraft:pink_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pink_shulker_box", FACING_DOWN) });
/* 10108 */     putStates(3601, createStateDynamic("minecraft:pink_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pink_shulker_box", FACING_UP) });
/* 10109 */     putStates(3602, createStateDynamic("minecraft:pink_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pink_shulker_box", FACING_NORTH) });
/* 10110 */     putStates(3603, createStateDynamic("minecraft:pink_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pink_shulker_box", FACING_SOUTH) });
/* 10111 */     putStates(3604, createStateDynamic("minecraft:pink_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pink_shulker_box", FACING_WEST) });
/* 10112 */     putStates(3605, createStateDynamic("minecraft:pink_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pink_shulker_box", FACING_EAST) });
/* 10113 */     putStates(3616, createStateDynamic("minecraft:gray_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gray_shulker_box", FACING_DOWN) });
/* 10114 */     putStates(3617, createStateDynamic("minecraft:gray_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gray_shulker_box", FACING_UP) });
/* 10115 */     putStates(3618, createStateDynamic("minecraft:gray_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gray_shulker_box", FACING_NORTH) });
/* 10116 */     putStates(3619, createStateDynamic("minecraft:gray_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gray_shulker_box", FACING_SOUTH) });
/* 10117 */     putStates(3620, createStateDynamic("minecraft:gray_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gray_shulker_box", FACING_WEST) });
/* 10118 */     putStates(3621, createStateDynamic("minecraft:gray_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gray_shulker_box", FACING_EAST) });
/* 10119 */     putStates(3632, createStateDynamic("minecraft:light_gray_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:silver_shulker_box", FACING_DOWN) });
/* 10120 */     putStates(3633, createStateDynamic("minecraft:light_gray_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:silver_shulker_box", FACING_UP) });
/* 10121 */     putStates(3634, createStateDynamic("minecraft:light_gray_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:silver_shulker_box", FACING_NORTH) });
/* 10122 */     putStates(3635, createStateDynamic("minecraft:light_gray_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:silver_shulker_box", FACING_SOUTH) });
/* 10123 */     putStates(3636, createStateDynamic("minecraft:light_gray_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:silver_shulker_box", FACING_WEST) });
/* 10124 */     putStates(3637, createStateDynamic("minecraft:light_gray_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:silver_shulker_box", FACING_EAST) });
/* 10125 */     putStates(3648, createStateDynamic("minecraft:cyan_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cyan_shulker_box", FACING_DOWN) });
/* 10126 */     putStates(3649, createStateDynamic("minecraft:cyan_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cyan_shulker_box", FACING_UP) });
/* 10127 */     putStates(3650, createStateDynamic("minecraft:cyan_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cyan_shulker_box", FACING_NORTH) });
/* 10128 */     putStates(3651, createStateDynamic("minecraft:cyan_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cyan_shulker_box", FACING_SOUTH) });
/* 10129 */     putStates(3652, createStateDynamic("minecraft:cyan_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cyan_shulker_box", FACING_WEST) });
/* 10130 */     putStates(3653, createStateDynamic("minecraft:cyan_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cyan_shulker_box", FACING_EAST) });
/* 10131 */     putStates(3664, createStateDynamic("minecraft:purple_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purple_shulker_box", FACING_DOWN) });
/* 10132 */     putStates(3665, createStateDynamic("minecraft:purple_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purple_shulker_box", FACING_UP) });
/* 10133 */     putStates(3666, createStateDynamic("minecraft:purple_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purple_shulker_box", FACING_NORTH) });
/* 10134 */     putStates(3667, createStateDynamic("minecraft:purple_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purple_shulker_box", FACING_SOUTH) });
/* 10135 */     putStates(3668, createStateDynamic("minecraft:purple_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purple_shulker_box", FACING_WEST) });
/* 10136 */     putStates(3669, createStateDynamic("minecraft:purple_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purple_shulker_box", FACING_EAST) });
/* 10137 */     putStates(3680, createStateDynamic("minecraft:blue_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:blue_shulker_box", FACING_DOWN) });
/* 10138 */     putStates(3681, createStateDynamic("minecraft:blue_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:blue_shulker_box", FACING_UP) });
/* 10139 */     putStates(3682, createStateDynamic("minecraft:blue_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:blue_shulker_box", FACING_NORTH) });
/* 10140 */     putStates(3683, createStateDynamic("minecraft:blue_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:blue_shulker_box", FACING_SOUTH) });
/* 10141 */     putStates(3684, createStateDynamic("minecraft:blue_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:blue_shulker_box", FACING_WEST) });
/* 10142 */     putStates(3685, createStateDynamic("minecraft:blue_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:blue_shulker_box", FACING_EAST) });
/* 10143 */     putStates(3696, createStateDynamic("minecraft:brown_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_shulker_box", FACING_DOWN) });
/* 10144 */     putStates(3697, createStateDynamic("minecraft:brown_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_shulker_box", FACING_UP) });
/* 10145 */     putStates(3698, createStateDynamic("minecraft:brown_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_shulker_box", FACING_NORTH) });
/* 10146 */     putStates(3699, createStateDynamic("minecraft:brown_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_shulker_box", FACING_SOUTH) });
/* 10147 */     putStates(3700, createStateDynamic("minecraft:brown_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_shulker_box", FACING_WEST) });
/* 10148 */     putStates(3701, createStateDynamic("minecraft:brown_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_shulker_box", FACING_EAST) });
/* 10149 */     putStates(3712, createStateDynamic("minecraft:green_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:green_shulker_box", FACING_DOWN) });
/* 10150 */     putStates(3713, createStateDynamic("minecraft:green_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:green_shulker_box", FACING_UP) });
/* 10151 */     putStates(3714, createStateDynamic("minecraft:green_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:green_shulker_box", FACING_NORTH) });
/* 10152 */     putStates(3715, createStateDynamic("minecraft:green_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:green_shulker_box", FACING_SOUTH) });
/* 10153 */     putStates(3716, createStateDynamic("minecraft:green_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:green_shulker_box", FACING_WEST) });
/* 10154 */     putStates(3717, createStateDynamic("minecraft:green_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:green_shulker_box", FACING_EAST) });
/* 10155 */     putStates(3728, createStateDynamic("minecraft:red_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_shulker_box", FACING_DOWN) });
/* 10156 */     putStates(3729, createStateDynamic("minecraft:red_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_shulker_box", FACING_UP) });
/* 10157 */     putStates(3730, createStateDynamic("minecraft:red_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_shulker_box", FACING_NORTH) });
/* 10158 */     putStates(3731, createStateDynamic("minecraft:red_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_shulker_box", FACING_SOUTH) });
/* 10159 */     putStates(3732, createStateDynamic("minecraft:red_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_shulker_box", FACING_WEST) });
/* 10160 */     putStates(3733, createStateDynamic("minecraft:red_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_shulker_box", FACING_EAST) });
/* 10161 */     putStates(3744, createStateDynamic("minecraft:black_shulker_box", FACING_DOWN), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:black_shulker_box", FACING_DOWN) });
/* 10162 */     putStates(3745, createStateDynamic("minecraft:black_shulker_box", FACING_UP), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:black_shulker_box", FACING_UP) });
/* 10163 */     putStates(3746, createStateDynamic("minecraft:black_shulker_box", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:black_shulker_box", FACING_NORTH) });
/* 10164 */     putStates(3747, createStateDynamic("minecraft:black_shulker_box", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:black_shulker_box", FACING_SOUTH) });
/* 10165 */     putStates(3748, createStateDynamic("minecraft:black_shulker_box", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:black_shulker_box", FACING_WEST) });
/* 10166 */     putStates(3749, createStateDynamic("minecraft:black_shulker_box", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:black_shulker_box", FACING_EAST) });
/* 10167 */     putStates(3760, createStateDynamic("minecraft:white_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:white_glazed_terracotta", FACING_SOUTH) });
/* 10168 */     putStates(3761, createStateDynamic("minecraft:white_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:white_glazed_terracotta", FACING_WEST) });
/* 10169 */     putStates(3762, createStateDynamic("minecraft:white_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:white_glazed_terracotta", FACING_NORTH) });
/* 10170 */     putStates(3763, createStateDynamic("minecraft:white_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:white_glazed_terracotta", FACING_EAST) });
/*       */     
/* 10172 */     putStates(3776, createStateDynamic("minecraft:orange_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:orange_glazed_terracotta", FACING_SOUTH) });
/*       */     
/* 10174 */     putStates(3777, createStateDynamic("minecraft:orange_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:orange_glazed_terracotta", FACING_WEST) });
/*       */     
/* 10176 */     putStates(3778, createStateDynamic("minecraft:orange_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:orange_glazed_terracotta", FACING_NORTH) });
/*       */     
/* 10178 */     putStates(3779, createStateDynamic("minecraft:orange_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:orange_glazed_terracotta", FACING_EAST) });
/*       */     
/* 10180 */     putStates(3792, createStateDynamic("minecraft:magenta_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:magenta_glazed_terracotta", FACING_SOUTH) });
/*       */ 
/*       */     
/* 10183 */     putStates(3793, createStateDynamic("minecraft:magenta_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:magenta_glazed_terracotta", FACING_WEST) });
/*       */ 
/*       */     
/* 10186 */     putStates(3794, createStateDynamic("minecraft:magenta_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:magenta_glazed_terracotta", FACING_NORTH) });
/*       */ 
/*       */     
/* 10189 */     putStates(3795, createStateDynamic("minecraft:magenta_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:magenta_glazed_terracotta", FACING_EAST) });
/*       */ 
/*       */     
/* 10192 */     putStates(3808, createStateDynamic("minecraft:light_blue_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_blue_glazed_terracotta", FACING_SOUTH) });
/*       */ 
/*       */     
/* 10195 */     putStates(3809, createStateDynamic("minecraft:light_blue_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_blue_glazed_terracotta", FACING_WEST) });
/*       */ 
/*       */     
/* 10198 */     putStates(3810, createStateDynamic("minecraft:light_blue_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_blue_glazed_terracotta", FACING_NORTH) });
/*       */ 
/*       */     
/* 10201 */     putStates(3811, createStateDynamic("minecraft:light_blue_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:light_blue_glazed_terracotta", FACING_EAST) });
/*       */ 
/*       */     
/* 10204 */     putStates(3824, createStateDynamic("minecraft:yellow_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:yellow_glazed_terracotta", FACING_SOUTH) });
/*       */     
/* 10206 */     putStates(3825, createStateDynamic("minecraft:yellow_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:yellow_glazed_terracotta", FACING_WEST) });
/*       */     
/* 10208 */     putStates(3826, createStateDynamic("minecraft:yellow_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:yellow_glazed_terracotta", FACING_NORTH) });
/*       */     
/* 10210 */     putStates(3827, createStateDynamic("minecraft:yellow_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:yellow_glazed_terracotta", FACING_EAST) });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private static void putStatesFromBlocks240To255() {
/* 10217 */     putStates(3840, createStateDynamic("minecraft:lime_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lime_glazed_terracotta", FACING_SOUTH) });
/* 10218 */     putStates(3841, createStateDynamic("minecraft:lime_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lime_glazed_terracotta", FACING_WEST) });
/* 10219 */     putStates(3842, createStateDynamic("minecraft:lime_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lime_glazed_terracotta", FACING_NORTH) });
/* 10220 */     putStates(3843, createStateDynamic("minecraft:lime_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:lime_glazed_terracotta", FACING_EAST) });
/* 10221 */     putStates(3856, createStateDynamic("minecraft:pink_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pink_glazed_terracotta", FACING_SOUTH) });
/* 10222 */     putStates(3857, createStateDynamic("minecraft:pink_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pink_glazed_terracotta", FACING_WEST) });
/* 10223 */     putStates(3858, createStateDynamic("minecraft:pink_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pink_glazed_terracotta", FACING_NORTH) });
/* 10224 */     putStates(3859, createStateDynamic("minecraft:pink_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:pink_glazed_terracotta", FACING_EAST) });
/* 10225 */     putStates(3872, createStateDynamic("minecraft:gray_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gray_glazed_terracotta", FACING_SOUTH) });
/* 10226 */     putStates(3873, createStateDynamic("minecraft:gray_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gray_glazed_terracotta", FACING_WEST) });
/* 10227 */     putStates(3874, createStateDynamic("minecraft:gray_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gray_glazed_terracotta", FACING_NORTH) });
/* 10228 */     putStates(3875, createStateDynamic("minecraft:gray_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:gray_glazed_terracotta", FACING_EAST) });
/*       */     
/* 10230 */     putStates(3888, createStateDynamic("minecraft:light_gray_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:silver_glazed_terracotta", FACING_SOUTH) });
/*       */ 
/*       */     
/* 10233 */     putStates(3889, createStateDynamic("minecraft:light_gray_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:silver_glazed_terracotta", FACING_WEST) });
/*       */ 
/*       */     
/* 10236 */     putStates(3890, createStateDynamic("minecraft:light_gray_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:silver_glazed_terracotta", FACING_NORTH) });
/*       */ 
/*       */     
/* 10239 */     putStates(3891, createStateDynamic("minecraft:light_gray_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:silver_glazed_terracotta", FACING_EAST) });
/*       */     
/* 10241 */     putStates(3904, createStateDynamic("minecraft:cyan_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cyan_glazed_terracotta", FACING_SOUTH) });
/* 10242 */     putStates(3905, createStateDynamic("minecraft:cyan_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cyan_glazed_terracotta", FACING_WEST) });
/* 10243 */     putStates(3906, createStateDynamic("minecraft:cyan_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cyan_glazed_terracotta", FACING_NORTH) });
/* 10244 */     putStates(3907, createStateDynamic("minecraft:cyan_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:cyan_glazed_terracotta", FACING_EAST) });
/*       */     
/* 10246 */     putStates(3920, createStateDynamic("minecraft:purple_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purple_glazed_terracotta", FACING_SOUTH) });
/*       */     
/* 10248 */     putStates(3921, createStateDynamic("minecraft:purple_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purple_glazed_terracotta", FACING_WEST) });
/*       */     
/* 10250 */     putStates(3922, createStateDynamic("minecraft:purple_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purple_glazed_terracotta", FACING_NORTH) });
/*       */     
/* 10252 */     putStates(3923, createStateDynamic("minecraft:purple_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:purple_glazed_terracotta", FACING_EAST) });
/* 10253 */     putStates(3936, createStateDynamic("minecraft:blue_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:blue_glazed_terracotta", FACING_SOUTH) });
/* 10254 */     putStates(3937, createStateDynamic("minecraft:blue_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:blue_glazed_terracotta", FACING_WEST) });
/* 10255 */     putStates(3938, createStateDynamic("minecraft:blue_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:blue_glazed_terracotta", FACING_NORTH) });
/* 10256 */     putStates(3939, createStateDynamic("minecraft:blue_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:blue_glazed_terracotta", FACING_EAST) });
/* 10257 */     putStates(3952, createStateDynamic("minecraft:brown_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_glazed_terracotta", FACING_SOUTH) });
/* 10258 */     putStates(3953, createStateDynamic("minecraft:brown_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_glazed_terracotta", FACING_WEST) });
/* 10259 */     putStates(3954, createStateDynamic("minecraft:brown_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_glazed_terracotta", FACING_NORTH) });
/* 10260 */     putStates(3955, createStateDynamic("minecraft:brown_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:brown_glazed_terracotta", FACING_EAST) });
/* 10261 */     putStates(3968, createStateDynamic("minecraft:green_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:green_glazed_terracotta", FACING_SOUTH) });
/* 10262 */     putStates(3969, createStateDynamic("minecraft:green_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:green_glazed_terracotta", FACING_WEST) });
/* 10263 */     putStates(3970, createStateDynamic("minecraft:green_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:green_glazed_terracotta", FACING_NORTH) });
/* 10264 */     putStates(3971, createStateDynamic("minecraft:green_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:green_glazed_terracotta", FACING_EAST) });
/* 10265 */     putStates(3984, createStateDynamic("minecraft:red_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_glazed_terracotta", FACING_SOUTH) });
/* 10266 */     putStates(3985, createStateDynamic("minecraft:red_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_glazed_terracotta", FACING_WEST) });
/* 10267 */     putStates(3986, createStateDynamic("minecraft:red_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_glazed_terracotta", FACING_NORTH) });
/* 10268 */     putStates(3987, createStateDynamic("minecraft:red_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:red_glazed_terracotta", FACING_EAST) });
/* 10269 */     putStates(4000, createStateDynamic("minecraft:black_glazed_terracotta", FACING_SOUTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:black_glazed_terracotta", FACING_SOUTH) });
/* 10270 */     putStates(4001, createStateDynamic("minecraft:black_glazed_terracotta", FACING_WEST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:black_glazed_terracotta", FACING_WEST) });
/* 10271 */     putStates(4002, createStateDynamic("minecraft:black_glazed_terracotta", FACING_NORTH), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:black_glazed_terracotta", FACING_NORTH) });
/* 10272 */     putStates(4003, createStateDynamic("minecraft:black_glazed_terracotta", FACING_EAST), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:black_glazed_terracotta", FACING_EAST) });
/* 10273 */     putStates(4016, createStateDynamic("minecraft:white_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_WHITE) });
/* 10274 */     putStates(4017, createStateDynamic("minecraft:orange_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_ORANGE) });
/* 10275 */     putStates(4018, createStateDynamic("minecraft:magenta_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_MAGENTA) });
/* 10276 */     putStates(4019, createStateDynamic("minecraft:light_blue_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_LIGHT_BLUE) });
/* 10277 */     putStates(4020, createStateDynamic("minecraft:yellow_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_YELLOW) });
/* 10278 */     putStates(4021, createStateDynamic("minecraft:lime_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_LIME) });
/* 10279 */     putStates(4022, createStateDynamic("minecraft:pink_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_PINK) });
/* 10280 */     putStates(4023, createStateDynamic("minecraft:gray_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_GRAY) });
/* 10281 */     putStates(4024, createStateDynamic("minecraft:light_gray_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_SILVER) });
/* 10282 */     putStates(4025, createStateDynamic("minecraft:cyan_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_CYAN) });
/* 10283 */     putStates(4026, createStateDynamic("minecraft:purple_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_PURPLE) });
/* 10284 */     putStates(4027, createStateDynamic("minecraft:blue_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_BLUE) });
/* 10285 */     putStates(4028, createStateDynamic("minecraft:brown_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_BROWN) });
/* 10286 */     putStates(4029, createStateDynamic("minecraft:green_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_GREEN) });
/* 10287 */     putStates(4030, createStateDynamic("minecraft:red_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_RED) });
/* 10288 */     putStates(4031, createStateDynamic("minecraft:black_concrete"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete", COLOR_BLACK) });
/* 10289 */     putStates(4032, createStateDynamic("minecraft:white_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_WHITE) });
/* 10290 */     putStates(4033, createStateDynamic("minecraft:orange_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_ORANGE) });
/* 10291 */     putStates(4034, createStateDynamic("minecraft:magenta_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_MAGENTA) });
/* 10292 */     putStates(4035, createStateDynamic("minecraft:light_blue_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_LIGHT_BLUE) });
/* 10293 */     putStates(4036, createStateDynamic("minecraft:yellow_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_YELLOW) });
/* 10294 */     putStates(4037, createStateDynamic("minecraft:lime_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_LIME) });
/* 10295 */     putStates(4038, createStateDynamic("minecraft:pink_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_PINK) });
/* 10296 */     putStates(4039, createStateDynamic("minecraft:gray_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_GRAY) });
/* 10297 */     putStates(4040, createStateDynamic("minecraft:light_gray_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_SILVER) });
/* 10298 */     putStates(4041, createStateDynamic("minecraft:cyan_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_CYAN) });
/* 10299 */     putStates(4042, createStateDynamic("minecraft:purple_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_PURPLE) });
/* 10300 */     putStates(4043, createStateDynamic("minecraft:blue_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_BLUE) });
/* 10301 */     putStates(4044, createStateDynamic("minecraft:brown_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_BROWN) });
/* 10302 */     putStates(4045, createStateDynamic("minecraft:green_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_GREEN) });
/* 10303 */     putStates(4046, createStateDynamic("minecraft:red_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_RED) });
/* 10304 */     putStates(4047, createStateDynamic("minecraft:black_concrete_powder"), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:concrete_powder", COLOR_BLACK) });
/*       */     
/* 10306 */     putStates(4080, createStateDynamic("minecraft:structure_block", Map.of("mode", "save")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:structure_block", Map.of("mode", "save")) });
/*       */ 
/*       */     
/* 10309 */     putStates(4081, createStateDynamic("minecraft:structure_block", Map.of("mode", "load")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:structure_block", Map.of("mode", "load")) });
/*       */ 
/*       */     
/* 10312 */     putStates(4082, createStateDynamic("minecraft:structure_block", Map.of("mode", "corner")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:structure_block", Map.of("mode", "corner")) });
/*       */ 
/*       */     
/* 10315 */     putStates(4083, createStateDynamic("minecraft:structure_block", Map.of("mode", "data")), (Dynamic<?>[])new Dynamic[] { createStateDynamic("minecraft:structure_block", Map.of("mode", "data")) });
/*       */   }
/*       */ 
/*       */   
/*       */   static {
/* 10320 */     OLD_STATE_TO_ID.defaultReturnValue(-1);
/* 10321 */     putStatesFromBlocks0To15();
/* 10322 */     putStatesFromBlocks16To31();
/* 10323 */     putStatesFromBlocks32To47();
/* 10324 */     putStatesFromBlocks48To51();
/* 10325 */     putStatesFromBlocks52To63();
/* 10326 */     putStatesFromBlocks64To79();
/* 10327 */     putStatesFromBlocks80To95();
/* 10328 */     putStatesFromBlocks96To111();
/* 10329 */     putStatesFromBlocks112To127();
/* 10330 */     putStatesFromBlocks128To143();
/* 10331 */     putStatesFromBlocks144To159();
/* 10332 */     putStatesFromBlocks160To175();
/* 10333 */     putStatesFromBlocks176To191();
/* 10334 */     putStatesFromBlocks192To207();
/* 10335 */     putStatesFromBlocks208To223();
/* 10336 */     putStatesFromBlocks224To239();
/* 10337 */     putStatesFromBlocks240To255();
/* 10338 */     fillEmptyStates();
/*       */   }
/*       */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockStateFlattening.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */