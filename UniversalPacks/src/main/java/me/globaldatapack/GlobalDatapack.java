package me.globaldatapack;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class GlobalDatapack implements ModInitializer {
    public static Path folder() {
        return FabricLoader.getInstance().getGameDir().resolve("datapacks");
    }

    @Override
    public void onInitialize() {
        try {
            Files.createDirectories(folder()); // does nothing if it already exists
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
