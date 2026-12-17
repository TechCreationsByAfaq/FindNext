package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TileCoverOptions implements Serializable {
    private final Byte maxZoom;
    private final Byte minZoom;
    private final Boolean roundZoom;
    private final Short tileSize;

    /* renamed from: com.mapbox.maps.TileCoverOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Byte maxZoom;
        private Byte minZoom;
        private Boolean roundZoom;
        private Short tileSize;

        public Builder() {
        }

        public TileCoverOptions build() {
            return new TileCoverOptions(this.tileSize, this.minZoom, this.maxZoom, this.roundZoom, null);
        }

        public Builder maxZoom(Byte r12) {
            this.maxZoom = r12;
            return this;
        }

        public Builder minZoom(Byte r12) {
            this.minZoom = r12;
            return this;
        }

        public Builder roundZoom(Boolean r12) {
            this.roundZoom = r12;
            return this;
        }

        public Builder tileSize(Short r12) {
            this.tileSize = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ TileCoverOptions(Short r12, Byte r22, Byte r32, Boolean r42, AnonymousClass1 r52) {
        this(r12, r22, r32, r42);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if (TileCoverOptions.class != r52.getClass()) goto L23;
        TileCoverOptions r53 = (TileCoverOptions) r52;
        if (Objects.equals(this.tileSize, r53.tileSize) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.minZoom, r53.minZoom) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.maxZoom, r53.maxZoom) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.roundZoom, r53.roundZoom) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public Byte getMaxZoom() {
        return this.maxZoom;
    }

    public Byte getMinZoom() {
        return this.minZoom;
    }

    public Boolean getRoundZoom() {
        return this.roundZoom;
    }

    public Short getTileSize() {
        return this.tileSize;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.tileSize, this.minZoom, this.maxZoom, this.roundZoom});
    }

    public Builder toBuilder() {
        return new Builder().tileSize(this.tileSize).minZoom(this.minZoom).maxZoom(this.maxZoom).roundZoom(this.roundZoom);
    }

    public String toString() {
        return "[tileSize: " + RecordUtils.fieldToString(this.tileSize) + ", minZoom: " + RecordUtils.fieldToString(this.minZoom) + ", maxZoom: " + RecordUtils.fieldToString(this.maxZoom) + ", roundZoom: " + RecordUtils.fieldToString(this.roundZoom) + "]";
    }

    private TileCoverOptions(Short r12, Byte r22, Byte r32, Boolean r42) {
        this.tileSize = r12;
        this.minZoom = r22;
        this.maxZoom = r32;
        this.roundZoom = r42;
    }
}
