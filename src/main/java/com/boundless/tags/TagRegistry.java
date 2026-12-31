package com.boundless.tags;

import com.boundless.BoundlessAPI;
import net.minecraft.util.Identifier;

public class TagRegistry {
    public static Identifier MELEE = tag("melee");
    public static Identifier RANGED = tag("ranged");
    public static Identifier AOE = tag("aoe");
    public static Identifier PASSIVE = tag("passive");
    public static Identifier UNCOPYABLE = tag("uncopyable"); // Todo: should I do copyable or uncopyable?

    public static Identifier tag(String name) {
        return BoundlessAPI.id("tags/" + name);
    }

    public static void initialize() {};
}
