package com.mapbox.maps;

import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MapSnapshotOptions implements Serializable {
    private final GlyphsRasterizationOptions glyphsRasterizationOptions;
    private final float pixelRatio;
    private final Size size;

    /* renamed from: com.mapbox.maps.MapSnapshotOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private GlyphsRasterizationOptions glyphsRasterizationOptions;
        private float pixelRatio;
        private Size size;

        public Builder() {
            this.pixelRatio = 1.0f;
        }

        public MapSnapshotOptions build() {
            if (this.size == null) goto L7;
            return new MapSnapshotOptions(this.size, this.pixelRatio, this.glyphsRasterizationOptions, null);
        L7:
            throw new NullPointerException("size shouldn't be null");
        }

        public Builder glyphsRasterizationOptions(GlyphsRasterizationOptions r12) {
            this.glyphsRasterizationOptions = r12;
            return this;
        }

        public Builder pixelRatio(float r12) {
            this.pixelRatio = r12;
            return this;
        }

        public Builder size(Size r12) {
            this.size = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ MapSnapshotOptions(Size r12, float r22, GlyphsRasterizationOptions r32, AnonymousClass1 r42) {
        this(r12, r22, r32);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (MapSnapshotOptions.class != r52.getClass()) goto L20;
        MapSnapshotOptions r53 = (MapSnapshotOptions) r52;
        if (Objects.equals(this.size, r53.size) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.pixelRatio, r53.pixelRatio) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.glyphsRasterizationOptions, r53.glyphsRasterizationOptions) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public GlyphsRasterizationOptions getGlyphsRasterizationOptions() {
        return this.glyphsRasterizationOptions;
    }

    public float getPixelRatio() {
        return this.pixelRatio;
    }

    public Size getSize() {
        return this.size;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.size, Float.valueOf(this.pixelRatio), this.glyphsRasterizationOptions});
    }

    public Builder toBuilder() {
        return new Builder().size(this.size).pixelRatio(this.pixelRatio).glyphsRasterizationOptions(this.glyphsRasterizationOptions);
    }

    public String toString() {
        return "[size: " + RecordUtils.fieldToString(this.size) + ", pixelRatio: " + RecordUtils.fieldToString(Float.valueOf(this.pixelRatio)) + ", glyphsRasterizationOptions: " + RecordUtils.fieldToString(this.glyphsRasterizationOptions) + "]";
    }

    private MapSnapshotOptions(Size r12, float r22, GlyphsRasterizationOptions r32) {
        this.size = r12;
        this.pixelRatio = r22;
        this.glyphsRasterizationOptions = r32;
    }

    private MapSnapshotOptions(Size r12, GlyphsRasterizationOptions r22) {
        this.size = r12;
        this.glyphsRasterizationOptions = r22;
        this.pixelRatio = 1.0f;
    }
}
