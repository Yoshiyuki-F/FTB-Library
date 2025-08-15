package dev.ftb.mods.ftblibrary.integration;

import dev.architectury.injectables.annotations.ExpectPlatform;
import dev.ftb.mods.ftblibrary.util.client.PositionedIngredient;
import net.minecraft.resources.ResourceLocation;

import java.util.Optional;

// Temporarily disabled due to JEI dependency issues
public class JEIIntegration {
    public static Object runtime = null;

    @ExpectPlatform
    public static Optional<Object> handleExtraIngredientTypes(Object runtime, PositionedIngredient underMouse) {
        return Optional.empty();
    }

    public void onRuntimeAvailable(Object r) {
        runtime = r;
    }

    public ResourceLocation getPluginUid() {
        return ResourceLocation.parse("ftblibrary:jei");
    }
}