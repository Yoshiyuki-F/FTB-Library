package dev.ftb.mods.ftblibrary.snbt;

import net.minecraft.nbt.CollectionTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.EndTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;


public class SNBTCompoundTag {
    boolean singleLine;
    private HashMap<String, SNBTTagProperties> properties;
    private final CompoundTag internalTag;

    public SNBTCompoundTag() {
        this.internalTag = new CompoundTag();
        singleLine = false;
    }

    public SNBTCompoundTag(CompoundTag existingTag) {
        this.internalTag = existingTag.copy();
        singleLine = false;
    }

    public static SNBTCompoundTag of(@Nullable Tag tag) {
        if (tag instanceof SNBTCompoundTag) {
            return (SNBTCompoundTag) tag;
        } else if (tag instanceof CompoundTag c) {
            var tag1 = new SNBTCompoundTag();

            for (var s : c.keySet()) {
                tag1.put(s, c.get(s));
            }

            return tag1;
        }

        return new SNBTCompoundTag();
    }

    SNBTTagProperties getOrCreateProperties(String key) {
        if (properties == null) {
            properties = new HashMap<>();
        }

        var p = properties.get(key);

        if (p == null) {
            p = new SNBTTagProperties();
            properties.put(key, p);
        }

        return p;
    }

    SNBTTagProperties getProperties(String key) {
        if (properties != null) {
            var p = properties.get(key);

            if (p != null) {
                return p;
            }
        }

        return SNBTTagProperties.DEFAULT;
    }

    public void comment(String key, String... comment) {
        if (comment.length > 0) {
            comment(key, String.join("\n", comment));
        }
    }

    public void comment(String key, String comment) {
        var s = comment == null ? "" : comment.trim();

        if (!s.isEmpty()) {
            getOrCreateProperties(key).comment = comment;
        }
    }

    public String getComment(String key) {
        return getProperties(key).comment;
    }

    public void singleLine() {
        singleLine = true;
    }

    public void singleLine(String key) {
        getOrCreateProperties(key).singleLine = true;
    }

    public void putBoolean(String key, boolean value) {
        getOrCreateProperties(key).valueType = value ? SNBTTagProperties.TYPE_TRUE : SNBTTagProperties.TYPE_FALSE;
        internalTag.putBoolean(key, value);
    }

    public boolean isBoolean(String key) {
        var t = getProperties(key).valueType;
        return t == SNBTTagProperties.TYPE_TRUE || t == SNBTTagProperties.TYPE_FALSE;
    }

    // TODO: verify this isn't needed
//    @Override
//    public Optional<CompoundTag> getCompound(String string) {
//        return Optional.of(of(get(string)));
//    }

    public SNBTCompoundTag getAsSnbtComponent(String string) {
        return of(get(string));
    }

    public void putNumber(String key, Number number) {
        if (number instanceof Double) {
            putDouble(key, number.doubleValue());
        } else if (number instanceof Float) {
            putFloat(key, number.floatValue());
        } else if (number instanceof Long) {
            putLong(key, number.longValue());
        } else if (number instanceof Integer) {
            putInt(key, number.intValue());
        } else if (number instanceof Short) {
            putShort(key, number.shortValue());
        } else if (number instanceof Byte) {
            putByte(key, number.byteValue());
        } else if (number.toString().contains(".")) {
            putDouble(key, number.doubleValue());
        } else {
            putInt(key, number.intValue());
        }
    }

    public void putNull(String key) {
        put(key, EndTag.INSTANCE);
    }

    // Basic object methods
    public SNBTCompoundTag copy() {
        SNBTCompoundTag copy = new SNBTCompoundTag(internalTag);
        copy.singleLine = this.singleLine;
        if (this.properties != null) {
            copy.properties = new HashMap<>(this.properties);
        }
        return copy;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj instanceof SNBTCompoundTag other) {
            return internalTag.equals(other.internalTag);
        }
        if (obj instanceof CompoundTag other) {
            return internalTag.equals(other);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return internalTag.hashCode();
    }

    @Override
    public String toString() {
        return internalTag.toString();
    }

    // Delegation methods for CompoundTag functionality
    public void put(String key, Tag tag) {
        if (tag instanceof SNBTCompoundTag snbtTag) {
            internalTag.put(key, snbtTag.asCompoundTag());
        } else {
            internalTag.put(key, tag);
        }
    }

    public void put(String key, SNBTCompoundTag tag) {
        internalTag.put(key, tag.asCompoundTag());
    }

    public Tag get(String key) {
        return internalTag.get(key);
    }

    public boolean contains(String key) {
        return internalTag.contains(key);
    }

    public Set<String> keySet() {
        return internalTag.keySet();
    }

    public boolean isEmpty() {
        return internalTag.isEmpty();
    }

    public int size() {
        return internalTag.size();
    }

    public void putByte(String key, byte value) {
        internalTag.putByte(key, value);
    }

    public void putShort(String key, short value) {
        internalTag.putShort(key, value);
    }

    public void putInt(String key, int value) {
        internalTag.putInt(key, value);
    }

    public void putLong(String key, long value) {
        internalTag.putLong(key, value);
    }

    public void putFloat(String key, float value) {
        internalTag.putFloat(key, value);
    }

    public void putDouble(String key, double value) {
        internalTag.putDouble(key, value);
    }

    public void putString(String key, String value) {
        internalTag.putString(key, value);
    }

    public void putByteArray(String key, byte[] value) {
        internalTag.putByteArray(key, value);
    }

    public void putIntArray(String key, int[] value) {
        internalTag.putIntArray(key, value);
    }

    public void putLongArray(String key, long[] value) {
        internalTag.putLongArray(key, value);
    }

    public byte getByte(String key) {
        return internalTag.getByte(key).orElse((byte) 0);
    }

    public short getShort(String key) {
        return internalTag.getShort(key).orElse((short) 0);
    }

    public int getInt(String key) {
        return internalTag.getInt(key).orElse(0);
    }

    public long getLong(String key) {
        return internalTag.getLong(key).orElse(0L);
    }

    public float getFloat(String key) {
        return internalTag.getFloat(key).orElse(0.0f);
    }

    public double getDouble(String key) {
        return internalTag.getDouble(key).orElse(0.0);
    }

    public String getString(String key) {
        return internalTag.getString(key).orElse("");
    }

    public byte[] getByteArray(String key) {
        return internalTag.getByteArray(key).orElse(new byte[0]);
    }

    public int[] getIntArray(String key) {
        return internalTag.getIntArray(key).orElse(new int[0]);
    }

    public long[] getLongArray(String key) {
        return internalTag.getLongArray(key).orElse(new long[0]);
    }

    public boolean getBoolean(String key) {
        return internalTag.getBoolean(key).orElse(false);
    }

    public void remove(String key) {
        internalTag.remove(key);
    }

    public java.util.Optional<CompoundTag> getCompound(String key) {
        return internalTag.getCompound(key);
    }

    public CompoundTag asCompoundTag() {
        return internalTag;
    }

    // "OrElse" methods for compatibility with existing code
    public boolean getBooleanOr(String key, boolean defaultValue) {
        return internalTag.getBoolean(key).orElse(defaultValue);
    }

    public int getIntOr(String key, int defaultValue) {
        return internalTag.getInt(key).orElse(defaultValue);
    }

    public long getLongOr(String key, long defaultValue) {
        return internalTag.getLong(key).orElse(defaultValue);
    }

    public double getDoubleOr(String key, double defaultValue) {
        return internalTag.getDouble(key).orElse(defaultValue);
    }

    public String getStringOr(String key, String defaultValue) {
        return internalTag.getString(key).orElse(defaultValue);
    }

    @SuppressWarnings("unchecked")
    public <T extends Tag> List<T> getList(String key, Class<T> type) {
        var tag = get(key);

        if (!(tag instanceof CollectionTag l)) {
            return Collections.emptyList();
        }

        if (l.isEmpty()) {
            return Collections.emptyList();
        }

        List<T> list = new ArrayList<>(l.size());

        for (Tag t : l) {
            if (type.isAssignableFrom(t.getClass())) {
                list.add((T) t);
            }
        }

        return list;
    }

    /**
     * Recursively merge another compound tag into this one.
     * @param into the compound tag to merge into
     * @param from the compound tag to merge from
     * @param overwrite allow fields in the "from" compound tag to overwrite fields in the "into" compound tag
     * @return the "into" tag, modified in-place
     */
    public static CompoundTag merge(CompoundTag into, CompoundTag from, boolean overwrite) {
        for (String key : from.keySet()) {
            Tag subTag = from.get(key);
            if (subTag != null && (overwrite || !into.contains(key))) {
                if (subTag.getId() == Tag.TAG_COMPOUND) {
                    if (into.contains(key)) {
                        merge(into.getCompound(key).orElseThrow(), from, overwrite);
                    } else {
                        into.put(key, subTag.copy());
                    }
                } else {
                    into.put(key, subTag.copy());
                }
            }
        }

        return into;
    }
}
