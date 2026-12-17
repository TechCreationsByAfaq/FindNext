package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* loaded from: classes.dex */
public final class StylePack implements Serializable {
    private final long completedResourceCount;
    private final long completedResourceSize;
    private final Date expires;
    private final Value extraData;
    private final GlyphsRasterizationMode glyphsRasterizationMode;
    private final long requiredResourceCount;
    private final String styleURI;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public StylePack(String r12, GlyphsRasterizationMode r22, long r32, long r52, long r7, Date r9, Value r10) {
        this.styleURI = r12;
        this.glyphsRasterizationMode = r22;
        this.requiredResourceCount = r32;
        this.completedResourceCount = r52;
        this.completedResourceSize = r7;
        this.expires = r9;
        this.extraData = r10;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L32:
        return false;
    L8:
        if (StylePack.class != r7.getClass()) goto L32;
        StylePack r72 = (StylePack) r7;
        if (Objects.equals(this.styleURI, r72.styleURI) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.glyphsRasterizationMode, r72.glyphsRasterizationMode) == true) goto L17;
        return false;
    L17:
        if (this.requiredResourceCount == r72.requiredResourceCount) goto L20;
        return false;
    L20:
        if (this.completedResourceCount == r72.completedResourceCount) goto L23;
        return false;
    L23:
        if (this.completedResourceSize == r72.completedResourceSize) goto L26;
        return false;
    L26:
        if (Objects.equals(this.expires, r72.expires) == true) goto L29;
        return false;
    L29:
        if (Objects.equals(this.extraData, r72.extraData) == true) goto L31;
        return false;
    L31:
        return true;
    }

    public long getCompletedResourceCount() {
        return this.completedResourceCount;
    }

    public long getCompletedResourceSize() {
        return this.completedResourceSize;
    }

    public Date getExpires() {
        return this.expires;
    }

    public Value getExtraData() {
        return this.extraData;
    }

    public GlyphsRasterizationMode getGlyphsRasterizationMode() {
        return this.glyphsRasterizationMode;
    }

    public long getRequiredResourceCount() {
        return this.requiredResourceCount;
    }

    public String getStyleURI() {
        return this.styleURI;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.styleURI, this.glyphsRasterizationMode, Long.valueOf(this.requiredResourceCount), Long.valueOf(this.completedResourceCount), Long.valueOf(this.completedResourceSize), this.expires, this.extraData});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[styleURI: ");
        r.z(this.styleURI, r02, ", glyphsRasterizationMode: ");
        r02.append(RecordUtils.fieldToString(this.glyphsRasterizationMode));
        r02.append(", requiredResourceCount: ");
        r.y(this.requiredResourceCount, r02, ", completedResourceCount: ");
        r.y(this.completedResourceCount, r02, ", completedResourceSize: ");
        r.y(this.completedResourceSize, r02, ", expires: ");
        r02.append(RecordUtils.fieldToString(this.expires));
        r02.append(", extraData: ");
        r02.append(RecordUtils.fieldToString(this.extraData));
        r02.append("]");
        return r02.toString();
    }
}
