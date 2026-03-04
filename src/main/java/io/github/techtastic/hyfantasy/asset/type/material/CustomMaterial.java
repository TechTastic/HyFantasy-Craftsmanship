package io.github.techtastic.hyfantasy.asset.type.material;

import com.hypixel.hytale.assetstore.AssetExtraInfo;
import com.hypixel.hytale.assetstore.AssetRegistry;
import com.hypixel.hytale.assetstore.AssetStore;
import com.hypixel.hytale.assetstore.codec.AssetBuilderCodec;
import com.hypixel.hytale.assetstore.codec.AssetCodec;
import com.hypixel.hytale.assetstore.map.DefaultAssetMap;
import com.hypixel.hytale.assetstore.map.JsonAssetWithMap;
import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import org.bson.BsonDocument;

public class CustomMaterial implements JsonAssetWithMap<String, DefaultAssetMap<String, CustomMaterial>> {
    private static AssetStore<String, CustomMaterial, DefaultAssetMap<String, CustomMaterial>> ASSET_STORE;

    protected AssetExtraInfo.Data data;
    protected String id;
    protected String materialType;
    protected String tintColor;
    protected BsonDocument attributes = new BsonDocument();

    public static final AssetCodec<String, CustomMaterial> CODEC = AssetBuilderCodec.builder(
            CustomMaterial.class, CustomMaterial::new, Codec.STRING,
                    (t, k) -> t.id = k, (t) -> t.id,
                    (asset, data) -> asset.data = data, (asset) -> asset.data
            ).documentation("Defines a material used in Craftsmanship.")
            .append(new KeyedCodec<>("Type", Codec.STRING),
                    (m, v) -> m.materialType = v, m -> m.materialType)
            .documentation("Determines the Material Type to be used for.").add()
            .append(new KeyedCodec<>("TintColor", Codec.STRING),
                    (m, v) -> m.tintColor = v, m -> m.tintColor)
            .documentation("Determines what color to used for tinting.").add()
            .append(new KeyedCodec<>("Attributes", Codec.BSON_DOCUMENT),
                    (m, v) -> m.attributes = v, m -> m.attributes)
            .documentation("Determines the miscellaneous attributes of the material").add()
            .build();

    public CustomMaterial(String id) {
        this.id = id;
    }

    public CustomMaterial() {}

    @Override
    public String getId() {
        return this.id;
    }

    public static AssetStore<String, CustomMaterial, DefaultAssetMap<String, CustomMaterial>> getAssetStore() {
        if (ASSET_STORE == null)
            ASSET_STORE = AssetRegistry.getAssetStore(CustomMaterial.class);
        return ASSET_STORE;
    }

    public static DefaultAssetMap<String, CustomMaterial> getAssetMap() {
        return getAssetStore().getAssetMap();
    }
}
