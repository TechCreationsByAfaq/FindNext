package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TilesetDescriptorOptions implements Serializable {
    private final Value extraOptions;
    private final byte maxZoom;
    private final byte minZoom;
    private final float pixelRatio;
    private final StylePackLoadOptions stylePackOptions;
    private final String styleURI;
    private final List<String> tilesets;

    /* renamed from: com.mapbox.maps.TilesetDescriptorOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Value extraOptions;
        private byte maxZoom;
        private byte minZoom;
        private float pixelRatio;
        private StylePackLoadOptions stylePackOptions;
        private String styleURI;
        private List<String> tilesets;

        public Builder() {
            this.pixelRatio = 1.0f;
        }

        public TilesetDescriptorOptions build() {
            if (this.styleURI == null) goto L7;
            return new TilesetDescriptorOptions(this.styleURI, this.minZoom, this.maxZoom, this.pixelRatio, this.tilesets, this.stylePackOptions, this.extraOptions, null);
        L7:
            throw new NullPointerException("styleURI shouldn't be null");
        }

        public Builder extraOptions(Value r12) {
            this.extraOptions = r12;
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

        public Builder pixelRatio(float r12) {
            this.pixelRatio = r12;
            return this;
        }

        public Builder stylePackOptions(StylePackLoadOptions r12) {
            this.stylePackOptions = r12;
            return this;
        }

        public Builder styleURI(String r12) {
            this.styleURI = r12;
            return this;
        }

        public Builder tilesets(List<String> r12) {
            this.tilesets = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ TilesetDescriptorOptions(String r12, byte r22, byte r32, float r42, List r52, StylePackLoadOptions r6, Value r7, AnonymousClass1 r8) {
        this(r12, r22, r32, r42, r52, r6, r7);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L32:
        return false;
    L8:
        if (TilesetDescriptorOptions.class != r52.getClass()) goto L32;
        TilesetDescriptorOptions r53 = (TilesetDescriptorOptions) r52;
        if (Objects.equals(this.styleURI, r53.styleURI) == true) goto L14;
        return false;
    L14:
        if (this.minZoom == r53.minZoom) goto L17;
        return false;
    L17:
        if (this.maxZoom == r53.maxZoom) goto L20;
        return false;
    L20:
        if (PartialEq.compare(this.pixelRatio, r53.pixelRatio) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.tilesets, r53.tilesets) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.stylePackOptions, r53.stylePackOptions) == true) goto L29;
        return false;
    L29:
        if (Objects.equals(this.extraOptions, r53.extraOptions) == true) goto L31;
        return false;
    L31:
        return true;
    }

    public Value getExtraOptions() {
        return this.extraOptions;
    }

    public byte getMaxZoom() {
        return this.maxZoom;
    }

    public byte getMinZoom() {
        return this.minZoom;
    }

    public float getPixelRatio() {
        return this.pixelRatio;
    }

    public StylePackLoadOptions getStylePackOptions() {
        return this.stylePackOptions;
    }

    public String getStyleURI() {
        return this.styleURI;
    }

    public List<String> getTilesets() {
        return this.tilesets;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.styleURI, Byte.valueOf(this.minZoom), Byte.valueOf(this.maxZoom), Float.valueOf(this.pixelRatio), this.tilesets, this.stylePackOptions, this.extraOptions});
    }

    public Builder toBuilder() {
        return new Builder().styleURI(this.styleURI).minZoom(this.minZoom).maxZoom(this.maxZoom).pixelRatio(this.pixelRatio).tilesets(this.tilesets).stylePackOptions(this.stylePackOptions).extraOptions(this.extraOptions);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[styleURI: ");
        r.z(this.styleURI, r02, ", minZoom: ");
        r02.append(RecordUtils.fieldToString(Byte.valueOf(this.minZoom)));
        r02.append(", maxZoom: ");
        r02.append(RecordUtils.fieldToString(Byte.valueOf(this.maxZoom)));
        r02.append(", pixelRatio: ");
        r02.append(RecordUtils.fieldToString(Float.valueOf(this.pixelRatio)));
        r02.append(", tilesets: ");
        r02.append(RecordUtils.fieldToString(this.tilesets));
        r02.append(", stylePackOptions: ");
        r02.append(RecordUtils.fieldToString(this.stylePackOptions));
        r02.append(", extraOptions: ");
        r02.append(RecordUtils.fieldToString(this.extraOptions));
        r02.append("]");
        return r02.toString();
    }

    private TilesetDescriptorOptions(String r12, byte r22, byte r32, float r42, List<String> r52, StylePackLoadOptions r6, Value r7) {
        this.styleURI = r12;
        this.minZoom = r22;
        this.maxZoom = r32;
        this.pixelRatio = r42;
        this.tilesets = r52;
        this.stylePackOptions = r6;
        this.extraOptions = r7;
    }

    private TilesetDescriptorOptions(String r12, byte r22, byte r32, List<String> r42, StylePackLoadOptions r52, Value r6) {
        this.styleURI = r12;
        this.minZoom = r22;
        this.maxZoom = r32;
        this.tilesets = r42;
        this.stylePackOptions = r52;
        this.extraOptions = r6;
        this.pixelRatio = 1.0f;
    }
}
