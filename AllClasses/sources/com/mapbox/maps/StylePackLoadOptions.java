package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class StylePackLoadOptions implements Serializable {
    private final boolean acceptExpired;
    private final Value extraOptions;
    private final GlyphsRasterizationMode glyphsRasterizationMode;
    private final Value metadata;

    /* renamed from: com.mapbox.maps.StylePackLoadOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean acceptExpired;
        private Value extraOptions;
        private GlyphsRasterizationMode glyphsRasterizationMode;
        private Value metadata;

        public Builder() {
            this.acceptExpired = false;
        }

        public Builder acceptExpired(boolean r12) {
            this.acceptExpired = r12;
            return this;
        }

        public StylePackLoadOptions build() {
            return new StylePackLoadOptions(this.glyphsRasterizationMode, this.metadata, this.acceptExpired, this.extraOptions, null);
        }

        public Builder extraOptions(Value r12) {
            this.extraOptions = r12;
            return this;
        }

        public Builder glyphsRasterizationMode(GlyphsRasterizationMode r12) {
            this.glyphsRasterizationMode = r12;
            return this;
        }

        public Builder metadata(Value r12) {
            this.metadata = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ StylePackLoadOptions(GlyphsRasterizationMode r12, Value r22, boolean r32, Value r42, AnonymousClass1 r52) {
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
        if (StylePackLoadOptions.class != r52.getClass()) goto L23;
        StylePackLoadOptions r53 = (StylePackLoadOptions) r52;
        if (Objects.equals(this.glyphsRasterizationMode, r53.glyphsRasterizationMode) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.metadata, r53.metadata) == true) goto L17;
        return false;
    L17:
        if (this.acceptExpired == r53.acceptExpired) goto L20;
        return false;
    L20:
        if (Objects.equals(this.extraOptions, r53.extraOptions) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public boolean getAcceptExpired() {
        return this.acceptExpired;
    }

    public Value getExtraOptions() {
        return this.extraOptions;
    }

    public GlyphsRasterizationMode getGlyphsRasterizationMode() {
        return this.glyphsRasterizationMode;
    }

    public Value getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.glyphsRasterizationMode, this.metadata, Boolean.valueOf(this.acceptExpired), this.extraOptions});
    }

    public Builder toBuilder() {
        return new Builder().glyphsRasterizationMode(this.glyphsRasterizationMode).metadata(this.metadata).acceptExpired(this.acceptExpired).extraOptions(this.extraOptions);
    }

    public String toString() {
        return "[glyphsRasterizationMode: " + RecordUtils.fieldToString(this.glyphsRasterizationMode) + ", metadata: " + RecordUtils.fieldToString(this.metadata) + ", acceptExpired: " + RecordUtils.fieldToString(Boolean.valueOf(this.acceptExpired)) + ", extraOptions: " + RecordUtils.fieldToString(this.extraOptions) + "]";
    }

    private StylePackLoadOptions(GlyphsRasterizationMode r12, Value r22, boolean r32, Value r42) {
        this.glyphsRasterizationMode = r12;
        this.metadata = r22;
        this.acceptExpired = r32;
        this.extraOptions = r42;
    }

    private StylePackLoadOptions(GlyphsRasterizationMode r12, Value r22, Value r32) {
        this.glyphsRasterizationMode = r12;
        this.metadata = r22;
        this.extraOptions = r32;
        this.acceptExpired = false;
    }
}
