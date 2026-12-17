package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

@Deprecated
/* loaded from: classes.dex */
public final class OfflineRegionTilePyramidDefinition implements Serializable {
    private final CoordinateBounds bounds;
    private final GlyphsRasterizationMode glyphsRasterizationMode;
    private final double maxZoom;
    private final double minZoom;
    private final float pixelRatio;
    private final String styleURL;

    /* renamed from: com.mapbox.maps.OfflineRegionTilePyramidDefinition$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private CoordinateBounds bounds;
        private GlyphsRasterizationMode glyphsRasterizationMode;
        private double maxZoom;
        private double minZoom;
        private float pixelRatio;
        private String styleURL;

        public Builder() {
        }

        public Builder bounds(CoordinateBounds r12) {
            this.bounds = r12;
            return this;
        }

        public OfflineRegionTilePyramidDefinition build() {
            if (this.styleURL == null) goto L15;
            if (this.bounds == null) goto L13;
            if (this.glyphsRasterizationMode == null) goto L11;
            return new OfflineRegionTilePyramidDefinition(this.styleURL, this.bounds, this.minZoom, this.maxZoom, this.pixelRatio, this.glyphsRasterizationMode, null);
        L11:
            throw new NullPointerException("glyphsRasterizationMode shouldn't be null");
        L13:
            throw new NullPointerException("bounds shouldn't be null");
        L15:
            throw new NullPointerException("styleURL shouldn't be null");
        }

        public Builder glyphsRasterizationMode(GlyphsRasterizationMode r12) {
            this.glyphsRasterizationMode = r12;
            return this;
        }

        public Builder maxZoom(double r12) {
            this.maxZoom = r12;
            return this;
        }

        public Builder minZoom(double r12) {
            this.minZoom = r12;
            return this;
        }

        public Builder pixelRatio(float r12) {
            this.pixelRatio = r12;
            return this;
        }

        public Builder styleURL(String r12) {
            this.styleURL = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ OfflineRegionTilePyramidDefinition(String r12, CoordinateBounds r22, double r32, double r52, float r7, GlyphsRasterizationMode r8, AnonymousClass1 r9) {
        this(r12, r22, r32, r52, r7, r8);
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L29:
        return false;
    L8:
        if (OfflineRegionTilePyramidDefinition.class != r7.getClass()) goto L29;
        OfflineRegionTilePyramidDefinition r72 = (OfflineRegionTilePyramidDefinition) r7;
        if (Objects.equals(this.styleURL, r72.styleURL) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.bounds, r72.bounds) == true) goto L17;
        return false;
    L17:
        if (PartialEq.compare(this.minZoom, r72.minZoom) == true) goto L20;
        return false;
    L20:
        if (PartialEq.compare(this.maxZoom, r72.maxZoom) == true) goto L23;
        return false;
    L23:
        if (PartialEq.compare(this.pixelRatio, r72.pixelRatio) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.glyphsRasterizationMode, r72.glyphsRasterizationMode) == true) goto L28;
        return false;
    L28:
        return true;
    }

    public CoordinateBounds getBounds() {
        return this.bounds;
    }

    public GlyphsRasterizationMode getGlyphsRasterizationMode() {
        return this.glyphsRasterizationMode;
    }

    public double getMaxZoom() {
        return this.maxZoom;
    }

    public double getMinZoom() {
        return this.minZoom;
    }

    public float getPixelRatio() {
        return this.pixelRatio;
    }

    public String getStyleURL() {
        return this.styleURL;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.styleURL, this.bounds, Double.valueOf(this.minZoom), Double.valueOf(this.maxZoom), Float.valueOf(this.pixelRatio), this.glyphsRasterizationMode});
    }

    public Builder toBuilder() {
        return new Builder().styleURL(this.styleURL).bounds(this.bounds).minZoom(this.minZoom).maxZoom(this.maxZoom).pixelRatio(this.pixelRatio).glyphsRasterizationMode(this.glyphsRasterizationMode);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[styleURL: ");
        r.z(this.styleURL, r02, ", bounds: ");
        r02.append(RecordUtils.fieldToString(this.bounds));
        r02.append(", minZoom: ");
        r.x(this.minZoom, r02, ", maxZoom: ");
        r.x(this.maxZoom, r02, ", pixelRatio: ");
        r02.append(RecordUtils.fieldToString(Float.valueOf(this.pixelRatio)));
        r02.append(", glyphsRasterizationMode: ");
        r02.append(RecordUtils.fieldToString(this.glyphsRasterizationMode));
        r02.append("]");
        return r02.toString();
    }

    private OfflineRegionTilePyramidDefinition(String r12, CoordinateBounds r22, double r32, double r52, float r7, GlyphsRasterizationMode r8) {
        this.styleURL = r12;
        this.bounds = r22;
        this.minZoom = r32;
        this.maxZoom = r52;
        this.pixelRatio = r7;
        this.glyphsRasterizationMode = r8;
    }
}
