package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CustomGeometrySourceOptions implements Serializable {
    private final TileFunctionCallback cancelTileFunction;
    private final TileFunctionCallback fetchTileFunction;
    private final byte maxZoom;
    private final byte minZoom;
    private final TileOptions tileOptions;

    /* renamed from: com.mapbox.maps.CustomGeometrySourceOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private TileFunctionCallback cancelTileFunction;
        private TileFunctionCallback fetchTileFunction;
        private byte maxZoom;
        private byte minZoom;
        private TileOptions tileOptions;

        public Builder() {
            this.minZoom = 0;
            this.maxZoom = 18;
        }

        public CustomGeometrySourceOptions build() {
            if (this.fetchTileFunction == null) goto L15;
            if (this.cancelTileFunction == null) goto L13;
            if (this.tileOptions == null) goto L11;
            return new CustomGeometrySourceOptions(this.fetchTileFunction, this.cancelTileFunction, this.minZoom, this.maxZoom, this.tileOptions, null);
        L11:
            throw new NullPointerException("tileOptions shouldn't be null");
        L13:
            throw new NullPointerException("cancelTileFunction shouldn't be null");
        L15:
            throw new NullPointerException("fetchTileFunction shouldn't be null");
        }

        public Builder cancelTileFunction(TileFunctionCallback r12) {
            this.cancelTileFunction = r12;
            return this;
        }

        public Builder fetchTileFunction(TileFunctionCallback r12) {
            this.fetchTileFunction = r12;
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

        public Builder tileOptions(TileOptions r12) {
            this.tileOptions = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ CustomGeometrySourceOptions(TileFunctionCallback r12, TileFunctionCallback r22, byte r32, byte r42, TileOptions r52, AnonymousClass1 r6) {
        this(r12, r22, r32, r42, r52);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L26:
        return false;
    L8:
        if (CustomGeometrySourceOptions.class != r52.getClass()) goto L26;
        CustomGeometrySourceOptions r53 = (CustomGeometrySourceOptions) r52;
        if (Objects.equals(this.fetchTileFunction, r53.fetchTileFunction) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.cancelTileFunction, r53.cancelTileFunction) == true) goto L17;
        return false;
    L17:
        if (this.minZoom == r53.minZoom) goto L20;
        return false;
    L20:
        if (this.maxZoom == r53.maxZoom) goto L23;
        return false;
    L23:
        if (Objects.equals(this.tileOptions, r53.tileOptions) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public TileFunctionCallback getCancelTileFunction() {
        return this.cancelTileFunction;
    }

    public TileFunctionCallback getFetchTileFunction() {
        return this.fetchTileFunction;
    }

    public byte getMaxZoom() {
        return this.maxZoom;
    }

    public byte getMinZoom() {
        return this.minZoom;
    }

    public TileOptions getTileOptions() {
        return this.tileOptions;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.fetchTileFunction, this.cancelTileFunction, Byte.valueOf(this.minZoom), Byte.valueOf(this.maxZoom), this.tileOptions});
    }

    public Builder toBuilder() {
        return new Builder().fetchTileFunction(this.fetchTileFunction).cancelTileFunction(this.cancelTileFunction).minZoom(this.minZoom).maxZoom(this.maxZoom).tileOptions(this.tileOptions);
    }

    public String toString() {
        return "[fetchTileFunction: " + RecordUtils.fieldToString(this.fetchTileFunction) + ", cancelTileFunction: " + RecordUtils.fieldToString(this.cancelTileFunction) + ", minZoom: " + RecordUtils.fieldToString(Byte.valueOf(this.minZoom)) + ", maxZoom: " + RecordUtils.fieldToString(Byte.valueOf(this.maxZoom)) + ", tileOptions: " + RecordUtils.fieldToString(this.tileOptions) + "]";
    }

    private CustomGeometrySourceOptions(TileFunctionCallback r12, TileFunctionCallback r22, byte r32, byte r42, TileOptions r52) {
        this.fetchTileFunction = r12;
        this.cancelTileFunction = r22;
        this.minZoom = r32;
        this.maxZoom = r42;
        this.tileOptions = r52;
    }

    private CustomGeometrySourceOptions(TileFunctionCallback r12, TileFunctionCallback r22, TileOptions r32) {
        this.fetchTileFunction = r12;
        this.cancelTileFunction = r22;
        this.tileOptions = r32;
        this.minZoom = 0;
        this.maxZoom = 18;
    }
}
