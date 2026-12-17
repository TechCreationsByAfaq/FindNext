package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CanonicalTileID implements Serializable {

    /* renamed from: x, reason: collision with root package name */
    private final int f10943x;

    /* renamed from: y, reason: collision with root package name */
    private final int f10944y;

    /* renamed from: z, reason: collision with root package name */
    private final byte f10945z;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public CanonicalTileID(byte r12, int r22, int r32) {
        this.f10945z = r12;
        this.f10943x = r22;
        this.f10944y = r32;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (CanonicalTileID.class != r52.getClass()) goto L20;
        CanonicalTileID r53 = (CanonicalTileID) r52;
        if (this.f10945z == r53.f10945z) goto L14;
        return false;
    L14:
        if (this.f10943x == r53.f10943x) goto L17;
        return false;
    L17:
        if (this.f10944y == r53.f10944y) goto L19;
        return false;
    L19:
        return true;
    }

    public int getX() {
        return this.f10943x;
    }

    public int getY() {
        return this.f10944y;
    }

    public byte getZ() {
        return this.f10945z;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Byte.valueOf(this.f10945z), Integer.valueOf(this.f10943x), Integer.valueOf(this.f10944y)});
    }

    public String toString() {
        return "[z: " + RecordUtils.fieldToString(Byte.valueOf(this.f10945z)) + ", x: " + RecordUtils.fieldToString(Integer.valueOf(this.f10943x)) + ", y: " + RecordUtils.fieldToString(Integer.valueOf(this.f10944y)) + "]";
    }
}
