package com.boundless.registry;

import com.boundless.BoundlessAPI;
import com.boundless.components.KeybindHoldData;
import com.boundless.components.AbilityLoadoutComponent;
import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.function.UnaryOperator;

// Todo: Clean this up!!
public class DataComponentRegistry {
    public static ComponentType<AbilityLoadoutComponent> ABILITY_LOADOUT = registerComponent("ability_loadout", builder -> ComponentType.<AbilityLoadoutComponent>builder().codec(AbilityLoadoutComponent.CODEC));
    public static ComponentType<Integer> CURSED_ENERGY = registerComponent("cursed_energy", builder -> ComponentType.<Integer>builder().codec(Codec.INT));
    public static ComponentType<Integer> CURSED_ENERGY_MAX = registerComponent("cursed_energy_max", builder -> ComponentType.<Integer>builder().codec(Codec.INT));

    public static final ComponentType<Map<Identifier, Long>> COOLDOWN_DATA = registerComponent("cooldown_data", builder -> ComponentType.<Map<Identifier, Long>>builder().codec(Codec.unboundedMap(Identifier.CODEC, Codec.LONG)));
    public static ComponentType<Long> ATTACK_START = registerComponent("attack_start", builder -> ComponentType.<Long>builder().codec(Codec.LONG));
    public static ComponentType<Long> ATTACK_END = registerComponent("attack_end", builder -> ComponentType.<Long>builder().codec(Codec.LONG));
    public static ComponentType<Long> ROLLING_END = registerComponent("rolling_end", builder -> ComponentType.<Long>builder().codec(Codec.LONG));
    public static ComponentType<Integer> SPRINT_TICKS = registerComponent("sprint_ticks", builder -> ComponentType.<Integer>builder().codec(Codec.INT));
    public static ComponentType<Integer> ATTACK_COUNT = registerComponent("attack_count", builder -> ComponentType.<Integer>builder().codec(Codec.INT));
    public static ComponentType<Boolean> COMBAT_MODE_ENABLED = DataComponentRegistry.registerComponent("combat_mode_enabled", builder -> ComponentType.<Boolean>builder().codec(Codec.BOOL));
    public static final ComponentType<Map<String, KeybindHoldData>> HELD_KEYBIND = registerComponent("held_keybind", builder -> ComponentType.<Map<String, KeybindHoldData>>builder().codec(Codec.unboundedMap(Codec.STRING, KeybindHoldData.KEYBIND_HOLD_CODEC)));

    public static ComponentType<Float> BLACK_FLASH_CHANCE = registerComponent("black_flash_chance", builder -> ComponentType.<Float>builder().codec(Codec.FLOAT));
    public static ComponentType<Float> BLACK_FLASH_DAMAGE_MULTIPLIER = registerComponent("black_flash_damage_multiplier", builder -> ComponentType.<Float>builder().codec(Codec.FLOAT));
    public static ComponentType<Float> MELEE_STRENGTH = registerComponent("melee_strength", builder -> ComponentType.<Float>builder().codec(Codec.FLOAT));
    public static ComponentType<String> MELEE_COMBO = registerComponent("melee_combo", builder -> ComponentType.<String>builder().codec(Codec.STRING));
    public static ComponentType<Boolean> MENU_TOGGLE = registerComponent("menu_toggle", builder -> ComponentType.<Boolean>builder().codec(Codec.BOOL));

    public static <T> ComponentType<T> registerComponent(String name, UnaryOperator<ComponentType.Builder<T>> builder) {
        return Registry.register(Registries.DATA_COMPONENT_TYPE, BoundlessAPI.id(name), builder.apply(ComponentType.builder()).build());
    }

    public static ComponentType<Boolean> registerBoolean(String name) {
        return registerComponent(name, builder -> ComponentType.<Boolean>builder().codec(Codec.BOOL));
    }

    public static void initialize() {}
}
