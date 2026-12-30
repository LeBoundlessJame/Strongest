package com.boundless.client.anims;

import com.boundless.BoundlessAPI;
import com.zigythebird.playeranimcore.animation.Animation;
import com.zigythebird.playeranimcore.loading.UniversalAnimLoader;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceReloader;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.Identifier;
import net.minecraft.util.profiler.Profiler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class BoundlessAnimResources implements SynchronousResourceReloader, IdentifiableResourceReloadListener {
    public static final Identifier KEY = BoundlessAPI.id("animation");
    private static final Map<Identifier, Animation> ANIMATIONS = new Object2ObjectOpenHashMap<>();

    private static boolean hasLoaded = false;

    /**
     * Get an animation from the registry, using Identifier(mod_id, animation_name) as the key.
     * @return animation, <code>null</code> if no animation
     */
    public static @Nullable Animation getAnimation(Identifier id) {
        return ANIMATIONS.get(id);
    }

    /**
     * Get Optional animation from registry
     * @param identifier identifier
     * @return Optional animation
     */
    @NotNull
    public static Optional<Animation> getAnimationOptional(@NotNull Identifier identifier) {
        return Optional.ofNullable(getAnimation(identifier));
    }

    /**
     * @return an unmodifiable map of all the animations
     */
    public static Map<Identifier, Animation> getAnimations() {
        return Collections.unmodifiableMap(ANIMATIONS);
    }

    /**
     * Returns the animations of a specific mod/namespace
     * @param modid namespace (assets/modid)
     * @return map of path and animations
     */
    @NotNull
    public static Map<String, Animation> getModAnimations(@NotNull String modid) {
        HashMap<String, Animation> map = new HashMap<>();
        for (Map.Entry<Identifier, Animation> entry: ANIMATIONS.entrySet()) {
            if (entry.getKey().getNamespace().equals(modid)) {
                map.put(entry.getKey().getPath(), entry.getValue());
            }
        }
        return map;
    }

    /**
     * @param id ID of the desired animation.
     * @return Returns true if that animation is available.
     */
    public static boolean hasAnimation(Identifier id) {
        return ANIMATIONS.containsKey(id);
    }

    public static boolean hasLoaded() {
        return hasLoaded;
    }

    /**
     * Load animations using ResourceManager
     * Internal use only!
     */
    @Override
    public void reload(ResourceManager manager) {
        ANIMATIONS.clear();
        hasLoaded = true;

        for (var resource : manager.findResources("boundless_animations", resourceLocation -> resourceLocation.getPath().endsWith(".json")).entrySet()) {
            String namespace = resource.getKey().getNamespace();
            try (InputStream is = resource.getValue().getInputStream()) {
                for (var entry : UniversalAnimLoader.loadAnimations(is).entrySet()) {
                    ANIMATIONS.put(Identifier.of(namespace, entry.getKey()), entry.getValue());
                }
            } catch (Exception e) {
                BoundlessAPI.LOGGER.error("Boundless API failed to load animation {} because:", resource.getKey(), e);
            }
        }
    }

    @Override
    public @NotNull CompletableFuture<Void> reload(ResourceReloader.Synchronizer preparationBarrier, ResourceManager resourceManager, Profiler preparationsProfiler, Profiler reloadProfiler, Executor backgroundExecutor, Executor gameExecutor) {
        return CompletableFuture.runAsync(() -> reload(resourceManager), backgroundExecutor).thenCompose(preparationBarrier::whenPrepared);
    }

    @Override
    public Identifier getFabricId() {
        return KEY;
    }
}
