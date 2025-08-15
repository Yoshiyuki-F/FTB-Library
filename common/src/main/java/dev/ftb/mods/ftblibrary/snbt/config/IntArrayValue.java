package dev.ftb.mods.ftblibrary.snbt.config;

import dev.ftb.mods.ftblibrary.config.ConfigGroup;
import dev.ftb.mods.ftblibrary.snbt.SNBTCompoundTag;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IntArrayValue extends BaseValue<int[]> {

    IntArrayValue(SNBTConfig c, String n, int[] def) {
        super(c, n, def);
        set(Arrays.copyOf(def, def.length));
    }

    @Override
    public void write(SNBTCompoundTag tag) {
        List<String> s = new ArrayList<>(comment);
        s.add("Default: " + Arrays.toString(defaultValue));
        tag.comment(key, String.join("\n", s));
        tag.putIntArray(key, get());
    }

    @Override
    public void read(SNBTCompoundTag tag) {
        int[] array = tag.getIntArray(key);
        if (array.length == 0 && tag.contains(key)) {
            // Use the value from tag if it exists
            set(array);
        } else if (!tag.contains(key)) {
            // Use default value if key doesn't exist
            set(defaultValue);
        } else {
            set(array);
        }
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void createClientConfig(ConfigGroup group) {
        // group.addList(key, value, new IntConfig(Integer.MIN_VALUE, Integer.MAX_VALUE), 0).setCanEdit(enabled.getAsBoolean());
    }
}
