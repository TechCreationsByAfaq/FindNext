package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CustomRasterSourceTileData implements Serializable {
    private final Image image;
    private final CanonicalTileID tileId;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public CustomRasterSourceTileData(CanonicalTileID r12, Image r22) {
        this.tileId = r12;
        this.image = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (CustomRasterSourceTileData.class != r52.getClass()) goto L17;
        CustomRasterSourceTileData r53 = (CustomRasterSourceTileData) r52;
        if (Objects.equals(this.tileId, r53.tileId) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.image, r53.image) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public Image getImage() {
        return this.image;
    }

    public CanonicalTileID getTileId() {
        return this.tileId;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.tileId, this.image});
    }

    public String toString() {
        return "[tileId: " + RecordUtils.fieldToString(this.tileId) + ", image: " + RecordUtils.fieldToString(this.image) + "]";
    }
}
