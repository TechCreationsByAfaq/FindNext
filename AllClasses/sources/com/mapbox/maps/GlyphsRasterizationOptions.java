package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class GlyphsRasterizationOptions implements Serializable {
    private final String fontFamily;
    private final GlyphsRasterizationMode rasterizationMode;

    /* renamed from: com.mapbox.maps.GlyphsRasterizationOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private String fontFamily;
        private GlyphsRasterizationMode rasterizationMode;

        public Builder() {
        }

        public GlyphsRasterizationOptions build() {
            if (this.rasterizationMode == null) goto L7;
            return new GlyphsRasterizationOptions(this.rasterizationMode, this.fontFamily, null);
        L7:
            throw new NullPointerException("rasterizationMode shouldn't be null");
        }

        public Builder fontFamily(String r12) {
            this.fontFamily = r12;
            return this;
        }

        public Builder rasterizationMode(GlyphsRasterizationMode r12) {
            this.rasterizationMode = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ GlyphsRasterizationOptions(GlyphsRasterizationMode r12, String r22, AnonymousClass1 r32) {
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
        if (GlyphsRasterizationOptions.class != r52.getClass()) goto L17;
        GlyphsRasterizationOptions r53 = (GlyphsRasterizationOptions) r52;
        if (Objects.equals(this.rasterizationMode, r53.rasterizationMode) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.fontFamily, r53.fontFamily) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public String getFontFamily() {
        return this.fontFamily;
    }

    public GlyphsRasterizationMode getRasterizationMode() {
        return this.rasterizationMode;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.rasterizationMode, this.fontFamily});
    }

    public Builder toBuilder() {
        return new Builder().rasterizationMode(this.rasterizationMode).fontFamily(this.fontFamily);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[rasterizationMode: ");
        r02.append(RecordUtils.fieldToString(this.rasterizationMode));
        r02.append(", fontFamily: ");
        return r.s(this.fontFamily, r02, "]");
    }

    private GlyphsRasterizationOptions(GlyphsRasterizationMode r12, String r22) {
        this.rasterizationMode = r12;
        this.fontFamily = r22;
    }
}
