package com.mapbox.maps;

import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MapOptions implements Serializable {
    private final ConstrainMode constrainMode;
    private final ContextMode contextMode;
    private final Boolean crossSourceCollisions;
    private final GlyphsRasterizationOptions glyphsRasterizationOptions;
    private final NorthOrientation orientation;
    private final float pixelRatio;
    private final Size size;
    private final ViewportMode viewportMode;

    /* renamed from: com.mapbox.maps.MapOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private ConstrainMode constrainMode;
        private ContextMode contextMode;
        private Boolean crossSourceCollisions;
        private GlyphsRasterizationOptions glyphsRasterizationOptions;
        private NorthOrientation orientation;
        private float pixelRatio;
        private Size size;
        private ViewportMode viewportMode;

        public Builder() {
            this.pixelRatio = 1.0f;
        }

        public MapOptions build() {
            return new MapOptions(this.contextMode, this.constrainMode, this.viewportMode, this.orientation, this.crossSourceCollisions, this.size, this.pixelRatio, this.glyphsRasterizationOptions, null);
        }

        public Builder constrainMode(ConstrainMode r12) {
            this.constrainMode = r12;
            return this;
        }

        public Builder contextMode(ContextMode r12) {
            this.contextMode = r12;
            return this;
        }

        public Builder crossSourceCollisions(Boolean r12) {
            this.crossSourceCollisions = r12;
            return this;
        }

        public Builder glyphsRasterizationOptions(GlyphsRasterizationOptions r12) {
            this.glyphsRasterizationOptions = r12;
            return this;
        }

        public Builder orientation(NorthOrientation r12) {
            this.orientation = r12;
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

        public Builder viewportMode(ViewportMode r12) {
            this.viewportMode = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ MapOptions(ContextMode r12, ConstrainMode r22, ViewportMode r32, NorthOrientation r42, Boolean r52, Size r6, float r7, GlyphsRasterizationOptions r8, AnonymousClass1 r9) {
        this(r12, r22, r32, r42, r52, r6, r7, r8);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L35:
        return false;
    L8:
        if (MapOptions.class != r52.getClass()) goto L35;
        MapOptions r53 = (MapOptions) r52;
        if (Objects.equals(this.contextMode, r53.contextMode) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.constrainMode, r53.constrainMode) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.viewportMode, r53.viewportMode) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.orientation, r53.orientation) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.crossSourceCollisions, r53.crossSourceCollisions) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.size, r53.size) == true) goto L29;
        return false;
    L29:
        if (PartialEq.compare(this.pixelRatio, r53.pixelRatio) == true) goto L32;
        return false;
    L32:
        if (Objects.equals(this.glyphsRasterizationOptions, r53.glyphsRasterizationOptions) == true) goto L34;
        return false;
    L34:
        return true;
    }

    public ConstrainMode getConstrainMode() {
        return this.constrainMode;
    }

    public ContextMode getContextMode() {
        return this.contextMode;
    }

    public Boolean getCrossSourceCollisions() {
        return this.crossSourceCollisions;
    }

    public GlyphsRasterizationOptions getGlyphsRasterizationOptions() {
        return this.glyphsRasterizationOptions;
    }

    public NorthOrientation getOrientation() {
        return this.orientation;
    }

    public float getPixelRatio() {
        return this.pixelRatio;
    }

    public Size getSize() {
        return this.size;
    }

    public ViewportMode getViewportMode() {
        return this.viewportMode;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.contextMode, this.constrainMode, this.viewportMode, this.orientation, this.crossSourceCollisions, this.size, Float.valueOf(this.pixelRatio), this.glyphsRasterizationOptions});
    }

    public Builder toBuilder() {
        return new Builder().contextMode(this.contextMode).constrainMode(this.constrainMode).viewportMode(this.viewportMode).orientation(this.orientation).crossSourceCollisions(this.crossSourceCollisions).size(this.size).pixelRatio(this.pixelRatio).glyphsRasterizationOptions(this.glyphsRasterizationOptions);
    }

    public String toString() {
        return "[contextMode: " + RecordUtils.fieldToString(this.contextMode) + ", constrainMode: " + RecordUtils.fieldToString(this.constrainMode) + ", viewportMode: " + RecordUtils.fieldToString(this.viewportMode) + ", orientation: " + RecordUtils.fieldToString(this.orientation) + ", crossSourceCollisions: " + RecordUtils.fieldToString(this.crossSourceCollisions) + ", size: " + RecordUtils.fieldToString(this.size) + ", pixelRatio: " + RecordUtils.fieldToString(Float.valueOf(this.pixelRatio)) + ", glyphsRasterizationOptions: " + RecordUtils.fieldToString(this.glyphsRasterizationOptions) + "]";
    }

    private MapOptions(ContextMode r12, ConstrainMode r22, ViewportMode r32, NorthOrientation r42, Boolean r52, Size r6, float r7, GlyphsRasterizationOptions r8) {
        this.contextMode = r12;
        this.constrainMode = r22;
        this.viewportMode = r32;
        this.orientation = r42;
        this.crossSourceCollisions = r52;
        this.size = r6;
        this.pixelRatio = r7;
        this.glyphsRasterizationOptions = r8;
    }

    private MapOptions(ContextMode r12, ConstrainMode r22, ViewportMode r32, NorthOrientation r42, Boolean r52, Size r6, GlyphsRasterizationOptions r7) {
        this.contextMode = r12;
        this.constrainMode = r22;
        this.viewportMode = r32;
        this.orientation = r42;
        this.crossSourceCollisions = r52;
        this.size = r6;
        this.glyphsRasterizationOptions = r7;
        this.pixelRatio = 1.0f;
    }
}
