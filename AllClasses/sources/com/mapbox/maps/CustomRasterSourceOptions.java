package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CustomRasterSourceOptions implements Serializable {
    private final CustomRasterSourceClient clientCallback;
    private final byte maxZoom;
    private final byte minZoom;
    private final short tileSize;

    /* renamed from: com.mapbox.maps.CustomRasterSourceOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private CustomRasterSourceClient clientCallback;
        private byte maxZoom;
        private byte minZoom;
        private short tileSize;

        public Builder() {
            this.minZoom = 0;
            this.maxZoom = 18;
            this.tileSize = 512;
        }

        public CustomRasterSourceOptions build() {
            if (this.clientCallback == null) goto L7;
            return new CustomRasterSourceOptions(this.clientCallback, this.minZoom, this.maxZoom, this.tileSize, null);
        L7:
            throw new NullPointerException("clientCallback shouldn't be null");
        }

        public Builder clientCallback(CustomRasterSourceClient r12) {
            this.clientCallback = r12;
            return this;
        }

        public Builder maxZoom(byte r12) {
            this.maxZoom = r12;
            return this;
        }

        public Builder minZoom(byte r12) {
            this.minZoom = r12;
            return this;
        }

        public Builder tileSize(short r12) {
            this.tileSize = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ CustomRasterSourceOptions(CustomRasterSourceClient r12, byte r22, byte r32, short r42, AnonymousClass1 r52) {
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
        if (CustomRasterSourceOptions.class != r52.getClass()) goto L23;
        CustomRasterSourceOptions r53 = (CustomRasterSourceOptions) r52;
        if (Objects.equals(this.clientCallback, r53.clientCallback) == true) goto L14;
        return false;
    L14:
        if (this.minZoom == r53.minZoom) goto L17;
        return false;
    L17:
        if (this.maxZoom == r53.maxZoom) goto L20;
        return false;
    L20:
        if (this.tileSize == r53.tileSize) goto L22;
        return false;
    L22:
        return true;
    }

    public CustomRasterSourceClient getClientCallback() {
        return this.clientCallback;
    }

    public byte getMaxZoom() {
        return this.maxZoom;
    }

    public byte getMinZoom() {
        return this.minZoom;
    }

    public short getTileSize() {
        return this.tileSize;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.clientCallback, Byte.valueOf(this.minZoom), Byte.valueOf(this.maxZoom), Short.valueOf(this.tileSize)});
    }

    public Builder toBuilder() {
        return new Builder().clientCallback(this.clientCallback).minZoom(this.minZoom).maxZoom(this.maxZoom).tileSize(this.tileSize);
    }

    public String toString() {
        return "[clientCallback: " + RecordUtils.fieldToString(this.clientCallback) + ", minZoom: " + RecordUtils.fieldToString(Byte.valueOf(this.minZoom)) + ", maxZoom: " + RecordUtils.fieldToString(Byte.valueOf(this.maxZoom)) + ", tileSize: " + RecordUtils.fieldToString(Short.valueOf(this.tileSize)) + "]";
    }

    private CustomRasterSourceOptions(CustomRasterSourceClient r12, byte r22, byte r32, short r42) {
        this.clientCallback = r12;
        this.minZoom = r22;
        this.maxZoom = r32;
        this.tileSize = r42;
    }

    private CustomRasterSourceOptions(CustomRasterSourceClient r12) {
        this.clientCallback = r12;
        this.minZoom = 0;
        this.maxZoom = 18;
        this.tileSize = 512;
    }
}
