package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class CameraBoundsOptions implements Serializable {
    private final CoordinateBounds bounds;
    private final Double maxPitch;
    private final Double maxZoom;
    private final Double minPitch;
    private final Double minZoom;

    /* renamed from: com.mapbox.maps.CameraBoundsOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private CoordinateBounds bounds;
        private Double maxPitch;
        private Double maxZoom;
        private Double minPitch;
        private Double minZoom;

        public Builder() {
        }

        public Builder bounds(CoordinateBounds r12) {
            this.bounds = r12;
            return this;
        }

        public CameraBoundsOptions build() {
            return new CameraBoundsOptions(this.bounds, this.maxZoom, this.minZoom, this.maxPitch, this.minPitch, null);
        }

        public Builder maxPitch(Double r12) {
            this.maxPitch = r12;
            return this;
        }

        public Builder maxZoom(Double r12) {
            this.maxZoom = r12;
            return this;
        }

        public Builder minPitch(Double r12) {
            this.minPitch = r12;
            return this;
        }

        public Builder minZoom(Double r12) {
            this.minZoom = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ CameraBoundsOptions(CoordinateBounds r12, Double r22, Double r32, Double r42, Double r52, AnonymousClass1 r6) {
        this(r12, r22, r32, r42, r52);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L26:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L26;
        CameraBoundsOptions r53 = (CameraBoundsOptions) r52;
        if (Objects.equals(this.bounds, r53.bounds) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.maxZoom, r53.maxZoom) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.minZoom, r53.minZoom) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.maxPitch, r53.maxPitch) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.minPitch, r53.minPitch) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public CoordinateBounds getBounds() {
        return this.bounds;
    }

    public Double getMaxPitch() {
        return this.maxPitch;
    }

    public Double getMaxZoom() {
        return this.maxZoom;
    }

    public Double getMinPitch() {
        return this.minPitch;
    }

    public Double getMinZoom() {
        return this.minZoom;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.bounds, this.maxZoom, this.minZoom, this.maxPitch, this.minPitch});
    }

    public Builder toBuilder() {
        return new Builder().bounds(this.bounds).maxZoom(this.maxZoom).minZoom(this.minZoom).maxPitch(this.maxPitch).minPitch(this.minPitch);
    }

    public String toString() {
        return "[bounds: " + RecordUtils.fieldToString(this.bounds) + ", maxZoom: " + RecordUtils.fieldToString(this.maxZoom) + ", minZoom: " + RecordUtils.fieldToString(this.minZoom) + ", maxPitch: " + RecordUtils.fieldToString(this.maxPitch) + ", minPitch: " + RecordUtils.fieldToString(this.minPitch) + "]";
    }

    private CameraBoundsOptions(CoordinateBounds r12, Double r22, Double r32, Double r42, Double r52) {
        this.bounds = r12;
        this.maxZoom = r22;
        this.minZoom = r32;
        this.maxPitch = r42;
        this.minPitch = r52;
    }
}
