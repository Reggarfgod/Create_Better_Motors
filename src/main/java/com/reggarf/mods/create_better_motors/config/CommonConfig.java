package com.reggarf.mods.create_better_motors.config;

import com.electronwill.nightconfig.core.CommentedConfig;
import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.IConfigSpec;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

import static com.reggarf.mods.create_better_motors.Create_better_motors.MOD_ID;

@EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class CommonConfig {

    private static final ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
    public static ModConfigSpec COMMON_CONFIG;

    // ====== General Categories ======
    public static final String CATEGORY_GENERAL = "general";
    public static final String CATAGORY_MESSAGES = "Messages";
    public static final String CATAGORY_WIRES = "wires";
    public static final String CATAGORY_ACCUMULATOR = "accumulator";

    public static final int CURRENT_CONFIG_VERSION = 2;

    // ====== Motor Categories ======
    public static final String CATAGORY_STARTER_MOTOR = "starter_motor";
    public static final String CATAGORY_BASIC_MOTOR = "basic_motor";
    public static final String CATAGORY_HARDENED_MOTOR = "hardened_motor";
    public static final String CATAGORY_BLAZING_MOTOR = "blazing_motor";
    public static final String CATAGORY_NIOTIC_MOTOR = "niotic_motor";
    public static final String CATAGORY_SPIRITED_MOTOR = "spirited_motor";
    public static final String CATAGORY_NITRO_MOTOR = "nitro_motor";

    // ====== Alternator Categories ======
    public static final String CATAGORY_ANDESITE_ALTERNATOR = "andesite_alternator";
    public static final String CATAGORY_COPPER_ALTERNATOR = "copper_alternator";
    public static final String CATAGORY_BRASS_ALTERNATOR = "brass_alternator";

    // ====== General Config ======
    public static ModConfigSpec.IntValue CONFIG_VERSION;

    // ====== Message Config ======
    public static ModConfigSpec.BooleanValue MESSAGES_ENABLED;

    // ====== Wires ======
    public static ModConfigSpec.IntValue HEAVY_CONNECTOR_MAX_INPUT;
    public static ModConfigSpec.IntValue HEAVY_CONNECTOR_MAX_OUTPUT;
    public static ModConfigSpec.IntValue HEAVY_CONNECTOR_MAX_LENGTH;

    // ====== Accumulator ======
    public static ModConfigSpec.IntValue ACCUMULATOR_MAX_INPUT;
    public static ModConfigSpec.IntValue ACCUMULATOR_MAX_OUTPUT;

    // ====== Motor Configs (Grouped Struct) ======
    public static class MotorConfig {
        public ModConfigSpec.IntValue RPM_RANGE;
        public ModConfigSpec.IntValue MIN_CONSUMPTION;
        public ModConfigSpec.IntValue MAX_INPUT;
        public ModConfigSpec.IntValue CAPACITY;
        public ModConfigSpec.IntValue FE_RPM;
        public ModConfigSpec.IntValue MAX_STRESS;
        public ModConfigSpec.BooleanValue AUDIO_ENABLED;
    }

    public static MotorConfig STARTER_MOTOR;
    public static MotorConfig BASIC_MOTOR;
    public static MotorConfig HARDENED_MOTOR;
    public static MotorConfig BLAZING_MOTOR;
    public static MotorConfig NIOTIC_MOTOR;
    public static MotorConfig SPIRITED_MOTOR;
    public static MotorConfig NITRO_MOTOR;

    // ====== Alternator Config Struct ======
    public static class AlternatorConfig {
        public ModConfigSpec.IntValue MAX_OUTPUT;
        public ModConfigSpec.IntValue CAPACITY;
        public ModConfigSpec.DoubleValue EFFICIENCY;
        public ModConfigSpec.IntValue FE_RPM;
        public ModConfigSpec.IntValue MAX_STRESS;
        public ModConfigSpec.BooleanValue AUDIO_ENABLED;
    }

    public static AlternatorConfig ANDESITE_ALTERNATOR;
    public static AlternatorConfig COPPER_ALTERNATOR;
    public static AlternatorConfig BRASS_ALTERNATOR;

    static {
        builder.comment("General configuration for Create: Better Motors");

        // ===== General =====
        builder.comment("General").push(CATEGORY_GENERAL);
        CONFIG_VERSION = builder.comment("Internal config version for balance migrations. Do not edit manually.")
                .defineInRange("config_version", 1, 1, Integer.MAX_VALUE);
        builder.pop();

        // ===== Messages =====
        builder.comment("Messages").push(CATAGORY_MESSAGES);
        MESSAGES_ENABLED = builder.comment("Enable or disable update messages.")
                .define("messages_enabled", true);
        builder.pop();

        // ===== Accumulator =====
        builder.comment("Accumulator").push(CATAGORY_ACCUMULATOR);
        ACCUMULATOR_MAX_INPUT = builder.comment("Max input in FE/t").defineInRange("max_input", 800000, 0, Integer.MAX_VALUE);
        ACCUMULATOR_MAX_OUTPUT = builder.comment("Max output in FE/t").defineInRange("max_output", 800000, 0, Integer.MAX_VALUE);
        builder.pop();

        // ===== Wires =====
        builder.comment("Wires").push(CATAGORY_WIRES);
        HEAVY_CONNECTOR_MAX_INPUT = builder.comment("Heavy Connector max input in FE/t").defineInRange("max_input", 90000, 0, Integer.MAX_VALUE);
        HEAVY_CONNECTOR_MAX_OUTPUT = builder.comment("Heavy Connector max output in FE/t").defineInRange("max_output", 90000, 0, Integer.MAX_VALUE);
        HEAVY_CONNECTOR_MAX_LENGTH = builder.comment("Heavy Connector max length in blocks").defineInRange("max_length", 48, 0, 256);
        builder.pop();

        // ===== Motors =====
        // Scaled so every motor tier stays strictly less SU/FE efficient than the alternator break-even
        // threshold (prevents FE -> SU -> FE perpetual motion loops across all tiers and Create Additions).
        STARTER_MOTOR = motor(builder, CATAGORY_STARTER_MOTOR, 256, 8, 80000, 100000, 1040, 35768);
        BASIC_MOTOR = motor(builder, CATAGORY_BASIC_MOTOR, 256, 8, 80000, 100000, 2176, 75768);
        HARDENED_MOTOR = motor(builder, CATAGORY_HARDENED_MOTOR, 256, 8, 80000, 100000, 4576, 161536);
        BLAZING_MOTOR = motor(builder, CATAGORY_BLAZING_MOTOR, 256, 8, 80000, 500000, 7104, 253072);
        NIOTIC_MOTOR = motor(builder, CATAGORY_NIOTIC_MOTOR, 256, 8, 80000, 600000, 19712, 710144);
        SPIRITED_MOTOR = motor(builder, CATAGORY_SPIRITED_MOTOR, 256, 8, 80000, 700000, 35648, 1298288);
        NITRO_MOTOR = motor(builder, CATAGORY_NITRO_MOTOR, 256, 8, 85000, 800000, 67840, 2499576);

        // ===== Alternators =====
        ANDESITE_ALTERNATOR = alternator(builder, CATAGORY_ANDESITE_ALTERNATOR, 5000, 5000, 0.75d, 1056, 35768);
        COPPER_ALTERNATOR = alternator(builder, CATAGORY_COPPER_ALTERNATOR, 5000, 5000, 0.80d, 2160, 75384);
        BRASS_ALTERNATOR = alternator(builder, CATAGORY_BRASS_ALTERNATOR, 10000, 10000, 0.85d, 4480, 159708);

        COMMON_CONFIG = builder.build();
    }

    /** Helper for motor config creation */
    private static MotorConfig motor(ModConfigSpec.Builder builder, String category,
                                     int rpmRange, int minConsumption, int maxInput,
                                     int capacity, int feRpm, int maxStress) {
        builder.comment(category).push(category);
        MotorConfig config = new MotorConfig();
        config.RPM_RANGE = builder.comment("Motor RPM range").defineInRange("rpm_range", rpmRange, 1, Integer.MAX_VALUE);
        config.MIN_CONSUMPTION = builder.comment("Minimum FE/t consumption").defineInRange("min_consumption", minConsumption, 0, Integer.MAX_VALUE);
        config.MAX_INPUT = builder.comment("Max FE/t input").defineInRange("max_input", maxInput, 0, Integer.MAX_VALUE);
        config.CAPACITY = builder.comment("Internal FE capacity").defineInRange("capacity", capacity, 0, Integer.MAX_VALUE);
        config.FE_RPM = builder.comment("FE/t at 256 RPM").defineInRange("fe_at_max_rpm", feRpm, 0, Integer.MAX_VALUE);
        config.MAX_STRESS = builder.comment("Max stress in SU at 256 RPM").defineInRange("max_stress", maxStress, 0, Integer.MAX_VALUE);
        config.AUDIO_ENABLED = builder.comment("Enable motor audio").define("audio_enabled", true);
        builder.pop();
        return config;
    }

    /** Helper for alternator config creation */
    private static AlternatorConfig alternator(ModConfigSpec.Builder builder, String category,
                                               int maxOutput, int capacity, double efficiency,
                                               int feRpm, int maxStress) {
        builder.comment(category).push(category);
        AlternatorConfig config = new AlternatorConfig();
        config.MAX_OUTPUT = builder.comment("Alternator max FE/t output").defineInRange("max_output", maxOutput, 0, Integer.MAX_VALUE);
        config.CAPACITY = builder.comment("Alternator FE capacity").defineInRange("capacity", capacity, 0, Integer.MAX_VALUE);
        config.EFFICIENCY = builder.comment("Efficiency (0.0 - 1.0)").defineInRange("efficiency", efficiency, 0.01d, 1.0d);
        config.FE_RPM = builder.comment("FE/t at 256 RPM").defineInRange("fe_at_max_rpm", feRpm, 0, Integer.MAX_VALUE);
        config.MAX_STRESS = builder.comment("Max stress at 256 RPM").defineInRange("max_stress", maxStress, 0, Integer.MAX_VALUE);
        config.AUDIO_ENABLED = builder.comment("Enable alternator audio").define("audio_enabled", true);
        builder.pop();
        return config;
    }

    /**
     * Computes motor energy consumption (FE/t) at the given RPM, rounding up fractional rates
     * so low or non-power-of-two RPMs never undercharge FE per SU.
     */
    public static int getMotorEnergyConsumption(MotorConfig config, float rpm) {
        return getMotorEnergyConsumption(config.FE_RPM.get(), config.MIN_CONSUMPTION.get(), rpm);
    }

    public static int getMotorEnergyConsumption(int feAtMaxRpm, int minConsumption, float rpm) {
        float absRpm = Math.abs(rpm);
        if (!(absRpm > 0f)) {
            return 0;
        }
        double scaled = Math.ceil(feAtMaxRpm * (absRpm / 256d));
        return (int) Math.max(scaled, minConsumption);
    }

    /**
     * Computes alternator energy production (FE/t) at the given RPM, flooring fractional rates
     * so partial RPMs never generate extra FE.
     */
    public static int getAlternatorEnergyProduction(AlternatorConfig config, int rpm) {
        return getAlternatorEnergyProduction(config.FE_RPM.get(), config.EFFICIENCY.get(), rpm);
    }

    public static int getAlternatorEnergyProduction(int feAtMaxRpm, double efficiency, int rpm) {
        int absRpm = rpm == Integer.MIN_VALUE ? Integer.MAX_VALUE : Math.abs(rpm);
        if (absRpm <= 0) {
            return 0;
        }
        double produced = feAtMaxRpm * ((double) absRpm / 256d) * efficiency;
        return Math.max(0, (int) Math.floor(produced));
    }

    // ===== Config Loading & Migration =====
    @SubscribeEvent
    public static void onLoad(ModConfigEvent.Loading event) {
        if (event.getConfig().getSpec() != COMMON_CONFIG) {
            return;
        }
        IConfigSpec.ILoadedConfig loaded = event.getConfig().getLoadedConfig();
        if (loaded != null && migrateLegacyConfig(loaded.config())) {
            COMMON_CONFIG.acceptConfig(loaded);
            loaded.save();
        }
    }

    public static void loadConfig(ModConfigSpec spec, java.nio.file.Path path) {
        final CommentedFileConfig configData = CommentedFileConfig.builder(path)
                .sync().autosave()
                .writingMode(WritingMode.REPLACE)
                .build();
        configData.load();
        spec.correct(configData);
        if (spec == COMMON_CONFIG && migrateLegacyConfig(configData)) {
            configData.save();
        }
        configData.close();
    }

    /**
     * Migrates unmodified v1 default motor/alternator values to balanced v2 defaults while
     * preserving any user-customized values.
     */
    public static boolean migrateLegacyConfig(CommentedConfig config) {
        Integer version = readInt(config, CONFIG_VERSION.getPath());
        if (version != null && version >= CURRENT_CONFIG_VERSION) {
            return false;
        }

        migrateMotorFe(config, STARTER_MOTOR, 960, 35768, 1040);
        migrateMotorFe(config, BASIC_MOTOR, 1920, 75768, 2176);
        migrateMotorFe(config, HARDENED_MOTOR, 3840, 161536, 4576);
        migrateMotorFe(config, BLAZING_MOTOR, 7680, 253072, 7104);
        migrateMotorFe(config, NIOTIC_MOTOR, 19360, 710144, 19712);
        migrateMotorFe(config, SPIRITED_MOTOR, 41720, 1298288, 35648);
        migrateMotorFe(config, NITRO_MOTOR, 72440, 2499576, 67840);

        migrateAlternator(config, ANDESITE_ALTERNATOR, 0.85d, 1260, 35768, 0.75d, 1056);
        migrateAlternator(config, COPPER_ALTERNATOR, 0.90d, 2400, 75384, 0.80d, 2160);
        migrateAlternator(config, BRASS_ALTERNATOR, 0.90d, 4240, 159708, 0.85d, 4480);

        config.set(CONFIG_VERSION.getPath(), CURRENT_CONFIG_VERSION);
        return true;
    }

    private static void migrateMotorFe(CommentedConfig config, MotorConfig motor,
                                       int oldFeRpm, int oldMaxStress, int newFeRpm) {
        Integer feRpm = readInt(config, motor.FE_RPM.getPath());
        Integer maxStress = readInt(config, motor.MAX_STRESS.getPath());
        if (feRpm != null && maxStress != null && feRpm == oldFeRpm && maxStress == oldMaxStress) {
            config.set(motor.FE_RPM.getPath(), newFeRpm);
        }
    }

    private static void migrateAlternator(CommentedConfig config, AlternatorConfig alternator,
                                          double oldEfficiency, int oldFeRpm, int oldMaxStress,
                                          double newEfficiency, int newFeRpm) {
        Double efficiency = readDouble(config, alternator.EFFICIENCY.getPath());
        Integer feRpm = readInt(config, alternator.FE_RPM.getPath());
        Integer maxStress = readInt(config, alternator.MAX_STRESS.getPath());
        if (efficiency != null && feRpm != null && maxStress != null
                && Math.abs(efficiency - oldEfficiency) < 1e-6d
                && feRpm == oldFeRpm
                && maxStress == oldMaxStress) {
            config.set(alternator.EFFICIENCY.getPath(), newEfficiency);
            config.set(alternator.FE_RPM.getPath(), newFeRpm);
        }
    }

    private static Integer readInt(CommentedConfig config, List<String> path) {
        Object value = config.get(path);
        return value instanceof Number number ? number.intValue() : null;
    }

    private static Double readDouble(CommentedConfig config, List<String> path) {
        Object value = config.get(path);
        return value instanceof Number number ? number.doubleValue() : null;
    }
}
