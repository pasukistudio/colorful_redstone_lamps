package de.pasuki.colorful_redstone_lamps.registry;

import de.pasuki.colorful_redstone_lamps.ColorfulRedstoneLamps;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/** Content of one registry, declared in common code and registered by each loader. */
public final class ModRegistry<T> {
    private final List<Entry<T>> entries = new ArrayList<>();

    public Entry<T> register(String name, Supplier<? extends T> factory) {
        Entry<T> entry = new Entry<>(name, factory);
        entries.add(entry);
        return entry;
    }

    /** Hands every entry to the loader in declaration order. */
    public void registerAll(BiConsumer<String, Supplier<T>> sink) {
        entries.forEach(entry -> sink.accept(entry.name, entry::create));
    }

    public static final class Entry<T> implements Supplier<T> {
        private final String name;
        private final Supplier<? extends T> factory;
        private T value;

        private Entry(String name, Supplier<? extends T> factory) {
            this.name = name;
            this.factory = factory;
        }

        private T create() {
            value = factory.get();
            return value;
        }

        public Identifier getId() {
            return Identifier.fromNamespaceAndPath(ColorfulRedstoneLamps.MOD_ID, name);
        }

        @Override
        public T get() {
            if (value == null) {
                throw new IllegalStateException(getId() + " is not registered yet");
            }
            return value;
        }
    }
}
