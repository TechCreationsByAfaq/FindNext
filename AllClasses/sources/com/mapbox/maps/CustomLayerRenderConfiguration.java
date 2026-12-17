package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CustomLayerRenderConfiguration implements Serializable {
    private final boolean isRenderToTileSupported;
    private final boolean shouldRerenderTiles;

    /* renamed from: com.mapbox.maps.CustomLayerRenderConfiguration$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean isRenderToTileSupported;
        private boolean shouldRerenderTiles;

        public Builder() {
            this.isRenderToTileSupported = false;
            this.shouldRerenderTiles = false;
        }

        public CustomLayerRenderConfiguration build() {
            return new CustomLayerRenderConfiguration(this.isRenderToTileSupported, this.shouldRerenderTiles, null);
        }

        public Builder isRenderToTileSupported(boolean r12) {
            this.isRenderToTileSupported = r12;
            return this;
        }

        public Builder shouldRerenderTiles(boolean r12) {
            this.shouldRerenderTiles = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ CustomLayerRenderConfiguration(boolean r12, boolean r22, AnonymousClass1 r32) {
        this(r12, r22);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (CustomLayerRenderConfiguration.class != r52.getClass()) goto L17;
        CustomLayerRenderConfiguration r53 = (CustomLayerRenderConfiguration) r52;
        if (this.isRenderToTileSupported == r53.isRenderToTileSupported) goto L14;
        return false;
    L14:
        if (this.shouldRerenderTiles == r53.shouldRerenderTiles) goto L16;
        return false;
    L16:
        return true;
    }

    public boolean getIsRenderToTileSupported() {
        return this.isRenderToTileSupported;
    }

    public boolean getShouldRerenderTiles() {
        return this.shouldRerenderTiles;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.isRenderToTileSupported), Boolean.valueOf(this.shouldRerenderTiles)});
    }

    public Builder toBuilder() {
        return new Builder().isRenderToTileSupported(this.isRenderToTileSupported).shouldRerenderTiles(this.shouldRerenderTiles);
    }

    public String toString() {
        return "[isRenderToTileSupported: " + RecordUtils.fieldToString(Boolean.valueOf(this.isRenderToTileSupported)) + ", shouldRerenderTiles: " + RecordUtils.fieldToString(Boolean.valueOf(this.shouldRerenderTiles)) + "]";
    }

    private CustomLayerRenderConfiguration(boolean r12, boolean r22) {
        this.isRenderToTileSupported = r12;
        this.shouldRerenderTiles = r22;
    }

    private CustomLayerRenderConfiguration() {
        this.isRenderToTileSupported = false;
        this.shouldRerenderTiles = false;
    }
}
