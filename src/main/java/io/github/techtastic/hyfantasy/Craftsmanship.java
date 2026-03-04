package io.github.techtastic.hyfantasy;

import com.hypixel.hytale.assetstore.map.DefaultAssetMap;
import com.hypixel.hytale.server.core.asset.HytaleAssetStore;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import io.github.techtastic.hyfantasy.asset.type.material.CustomMaterial;
import io.github.techtastic.hyfantasy.commands.MaterialsCommand;

import javax.annotation.Nonnull;

public class Craftsmanship extends JavaPlugin {
    public Craftsmanship(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        this.getAssetRegistry().register(HytaleAssetStore.builder(CustomMaterial.class, new DefaultAssetMap<>())
                        .setPath("Craftsmanship/Materials")
                        .setCodec(CustomMaterial.CODEC)
                        .setKeyFunction(CustomMaterial::getId)
                        .setReplaceOnRemove(CustomMaterial::new)
                .build());

        this.getCommandRegistry().registerCommand(new MaterialsCommand());
    }
}