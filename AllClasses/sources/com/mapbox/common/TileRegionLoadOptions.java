package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TileRegionLoadOptions implements Serializable {
    private final boolean acceptExpired;
    private final Integer averageBytesPerSecond;
    private final List<TilesetDescriptor> descriptors;
    private final Value extraOptions;
    private final Geometry geometry;
    private final Value metadata;
    private final NetworkRestriction networkRestriction;
    private final Point startLocation;

    /* renamed from: com.mapbox.common.TileRegionLoadOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean acceptExpired;
        private Integer averageBytesPerSecond;
        private List<TilesetDescriptor> descriptors;
        private Value extraOptions;
        private Geometry geometry;
        private Value metadata;
        private NetworkRestriction networkRestriction;
        private Point startLocation;

        public Builder() {
            this.acceptExpired = false;
            this.networkRestriction = NetworkRestriction.NONE;
        }

        public Builder acceptExpired(boolean r12) {
            this.acceptExpired = r12;
            return this;
        }

        public Builder averageBytesPerSecond(Integer r12) {
            this.averageBytesPerSecond = r12;
            return this;
        }

        public TileRegionLoadOptions build() {
            if (this.networkRestriction == null) goto L7;
            return new TileRegionLoadOptions(this.geometry, this.descriptors, this.metadata, this.acceptExpired, this.networkRestriction, this.startLocation, this.averageBytesPerSecond, this.extraOptions, null);
        L7:
            throw new NullPointerException("networkRestriction shouldn't be null");
        }

        public Builder descriptors(List<TilesetDescriptor> r12) {
            this.descriptors = r12;
            return this;
        }

        public Builder extraOptions(Value r12) {
            this.extraOptions = r12;
            return this;
        }

        public Builder geometry(Geometry r12) {
            this.geometry = r12;
            return this;
        }

        public Builder metadata(Value r12) {
            this.metadata = r12;
            return this;
        }

        public Builder networkRestriction(NetworkRestriction r12) {
            this.networkRestriction = r12;
            return this;
        }

        public Builder startLocation(Point r12) {
            this.startLocation = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public /* synthetic */ TileRegionLoadOptions(Geometry r12, List r22, Value r32, boolean r42, NetworkRestriction r52, Point r6, Integer r7, Value r8, AnonymousClass1 r9) {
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
        if (TileRegionLoadOptions.class != r52.getClass()) goto L35;
        TileRegionLoadOptions r53 = (TileRegionLoadOptions) r52;
        if (Objects.equals(this.geometry, r53.geometry) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.descriptors, r53.descriptors) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.metadata, r53.metadata) == true) goto L20;
        return false;
    L20:
        if (this.acceptExpired == r53.acceptExpired) goto L23;
        return false;
    L23:
        if (Objects.equals(this.networkRestriction, r53.networkRestriction) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.startLocation, r53.startLocation) == true) goto L29;
        return false;
    L29:
        if (Objects.equals(this.averageBytesPerSecond, r53.averageBytesPerSecond) == true) goto L32;
        return false;
    L32:
        if (Objects.equals(this.extraOptions, r53.extraOptions) == true) goto L34;
        return false;
    L34:
        return true;
    }

    public boolean getAcceptExpired() {
        return this.acceptExpired;
    }

    public Integer getAverageBytesPerSecond() {
        return this.averageBytesPerSecond;
    }

    public List<TilesetDescriptor> getDescriptors() {
        return this.descriptors;
    }

    public Value getExtraOptions() {
        return this.extraOptions;
    }

    public Geometry getGeometry() {
        return this.geometry;
    }

    public Value getMetadata() {
        return this.metadata;
    }

    public NetworkRestriction getNetworkRestriction() {
        return this.networkRestriction;
    }

    public Point getStartLocation() {
        return this.startLocation;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.geometry, this.descriptors, this.metadata, Boolean.valueOf(this.acceptExpired), this.networkRestriction, this.startLocation, this.averageBytesPerSecond, this.extraOptions});
    }

    public Builder toBuilder() {
        return new Builder().geometry(this.geometry).descriptors(this.descriptors).metadata(this.metadata).acceptExpired(this.acceptExpired).networkRestriction(this.networkRestriction).startLocation(this.startLocation).averageBytesPerSecond(this.averageBytesPerSecond).extraOptions(this.extraOptions);
    }

    public String toString() {
        return "[geometry: " + RecordUtils.fieldToString(this.geometry) + ", descriptors: " + RecordUtils.fieldToString(this.descriptors) + ", metadata: " + RecordUtils.fieldToString(this.metadata) + ", acceptExpired: " + RecordUtils.fieldToString(Boolean.valueOf(this.acceptExpired)) + ", networkRestriction: " + RecordUtils.fieldToString(this.networkRestriction) + ", startLocation: " + RecordUtils.fieldToString(this.startLocation) + ", averageBytesPerSecond: " + RecordUtils.fieldToString(this.averageBytesPerSecond) + ", extraOptions: " + RecordUtils.fieldToString(this.extraOptions) + "]";
    }

    private TileRegionLoadOptions(Geometry r12, List<TilesetDescriptor> r22, Value r32, boolean r42, NetworkRestriction r52, Point r6, Integer r7, Value r8) {
        this.geometry = r12;
        this.descriptors = r22;
        this.metadata = r32;
        this.acceptExpired = r42;
        this.networkRestriction = r52;
        this.startLocation = r6;
        this.averageBytesPerSecond = r7;
        this.extraOptions = r8;
    }

    private TileRegionLoadOptions(Geometry r12, List<TilesetDescriptor> r22, Value r32, Point r42, Integer r52, Value r6) {
        this.geometry = r12;
        this.descriptors = r22;
        this.metadata = r32;
        this.startLocation = r42;
        this.averageBytesPerSecond = r52;
        this.extraOptions = r6;
        this.acceptExpired = false;
        this.networkRestriction = NetworkRestriction.NONE;
    }
}
