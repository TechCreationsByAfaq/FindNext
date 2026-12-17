package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TileOptions implements Serializable {
    private final short buffer;
    private final boolean clip;
    private final short tileSize;
    private final double tolerance;
    private final boolean wrap;

    /* renamed from: com.mapbox.maps.TileOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private short buffer;
        private boolean clip;
        private short tileSize;
        private double tolerance;
        private boolean wrap;

        public Builder() {
            this.tolerance = 0.375d;
            this.tileSize = 512;
            this.buffer = 128;
            this.clip = false;
            this.wrap = false;
        }

        public Builder buffer(short r12) {
            this.buffer = r12;
            return this;
        }

        public TileOptions build() {
            return new TileOptions(this.tolerance, this.tileSize, this.buffer, this.clip, this.wrap, null);
        }

        public Builder clip(boolean r12) {
            this.clip = r12;
            return this;
        }

        public Builder tileSize(short r12) {
            this.tileSize = r12;
            return this;
        }

        public Builder tolerance(double r12) {
            this.tolerance = r12;
            return this;
        }

        public Builder wrap(boolean r12) {
            this.wrap = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ TileOptions(double r12, short r32, short r42, boolean r52, boolean r6, AnonymousClass1 r7) {
        this(r12, r32, r42, r52, r6);
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L26:
        return false;
    L8:
        if (TileOptions.class != r7.getClass()) goto L26;
        TileOptions r72 = (TileOptions) r7;
        if (PartialEq.compare(this.tolerance, r72.tolerance) == true) goto L14;
        return false;
    L14:
        if (this.tileSize == r72.tileSize) goto L17;
        return false;
    L17:
        if (this.buffer == r72.buffer) goto L20;
        return false;
    L20:
        if (this.clip == r72.clip) goto L23;
        return false;
    L23:
        if (this.wrap == r72.wrap) goto L25;
        return false;
    L25:
        return true;
    }

    public short getBuffer() {
        return this.buffer;
    }

    public boolean getClip() {
        return this.clip;
    }

    public short getTileSize() {
        return this.tileSize;
    }

    public double getTolerance() {
        return this.tolerance;
    }

    public boolean getWrap() {
        return this.wrap;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.tolerance), Short.valueOf(this.tileSize), Short.valueOf(this.buffer), Boolean.valueOf(this.clip), Boolean.valueOf(this.wrap)});
    }

    public Builder toBuilder() {
        return new Builder().tolerance(this.tolerance).tileSize(this.tileSize).buffer(this.buffer).clip(this.clip).wrap(this.wrap);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[tolerance: ");
        r.x(this.tolerance, r02, ", tileSize: ");
        r02.append(RecordUtils.fieldToString(Short.valueOf(this.tileSize)));
        r02.append(", buffer: ");
        r02.append(RecordUtils.fieldToString(Short.valueOf(this.buffer)));
        r02.append(", clip: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.clip)));
        r02.append(", wrap: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.wrap)));
        r02.append("]");
        return r02.toString();
    }

    private TileOptions(double r12, short r32, short r42, boolean r52, boolean r6) {
        this.tolerance = r12;
        this.tileSize = r32;
        this.buffer = r42;
        this.clip = r52;
        this.wrap = r6;
    }

    private TileOptions() {
        this.tolerance = 0.375d;
        this.tileSize = 512;
        this.buffer = 128;
        this.clip = false;
        this.wrap = false;
    }
}
