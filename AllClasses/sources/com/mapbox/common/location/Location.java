package com.mapbox.common.location;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class Location implements Serializable {
    private Double altitude;
    private Double bearing;
    private Double bearingAccuracy;
    private final Value extra;
    private Long floor;
    private Double horizontalAccuracy;
    private final double latitude;
    private final double longitude;
    private Long monotonicTimestamp;
    private String source;
    private Double speed;
    private Double speedAccuracy;
    private final long timestamp;
    private Double verticalAccuracy;

    /* renamed from: com.mapbox.common.location.Location$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Double altitude;
        private Double bearing;
        private Double bearingAccuracy;
        private Value extra;
        private Long floor;
        private Double horizontalAccuracy;
        private double latitude;
        private double longitude;
        private Long monotonicTimestamp;
        private String source;
        private Double speed;
        private Double speedAccuracy;
        private long timestamp;
        private Double verticalAccuracy;

        public Builder() {
        }

        public Builder altitude(Double r12) {
            this.altitude = r12;
            return this;
        }

        public Builder bearing(Double r12) {
            this.bearing = r12;
            return this;
        }

        public Builder bearingAccuracy(Double r12) {
            this.bearingAccuracy = r12;
            return this;
        }

        public Location build() {
            return new Location(this.latitude, this.longitude, this.timestamp, this.monotonicTimestamp, this.altitude, this.horizontalAccuracy, this.verticalAccuracy, this.speed, this.speedAccuracy, this.bearing, this.bearingAccuracy, this.floor, this.source, this.extra, null);
        }

        public Builder extra(Value r12) {
            this.extra = r12;
            return this;
        }

        public Builder floor(Long r12) {
            this.floor = r12;
            return this;
        }

        public Builder horizontalAccuracy(Double r12) {
            this.horizontalAccuracy = r12;
            return this;
        }

        public Builder latitude(double r12) {
            this.latitude = r12;
            return this;
        }

        public Builder longitude(double r12) {
            this.longitude = r12;
            return this;
        }

        public Builder monotonicTimestamp(Long r12) {
            this.monotonicTimestamp = r12;
            return this;
        }

        public Builder source(String r12) {
            this.source = r12;
            return this;
        }

        public Builder speed(Double r12) {
            this.speed = r12;
            return this;
        }

        public Builder speedAccuracy(Double r12) {
            this.speedAccuracy = r12;
            return this;
        }

        public Builder timestamp(long r12) {
            this.timestamp = r12;
            return this;
        }

        public Builder verticalAccuracy(Double r12) {
            this.verticalAccuracy = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public /* synthetic */ Location(double r12, double r32, long r52, Long r7, Double r8, Double r9, Double r10, Double r11, Double r122, Double r13, Double r14, Long r15, String r16, Value r17, AnonymousClass1 r18) {
        this(r12, r32, r52, r7, r8, r9, r10, r11, r122, r13, r14, r15, r16, r17);
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L53:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L53;
        Location r72 = (Location) r7;
        if (PartialEq.compare(this.latitude, r72.latitude) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.longitude, r72.longitude) == true) goto L17;
        return false;
    L17:
        if (this.timestamp == r72.timestamp) goto L20;
        return false;
    L20:
        if (Objects.equals(this.monotonicTimestamp, r72.monotonicTimestamp) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.altitude, r72.altitude) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.horizontalAccuracy, r72.horizontalAccuracy) == true) goto L29;
        return false;
    L29:
        if (Objects.equals(this.verticalAccuracy, r72.verticalAccuracy) == true) goto L32;
        return false;
    L32:
        if (Objects.equals(this.speed, r72.speed) == true) goto L35;
        return false;
    L35:
        if (Objects.equals(this.speedAccuracy, r72.speedAccuracy) == true) goto L38;
        return false;
    L38:
        if (Objects.equals(this.bearing, r72.bearing) == true) goto L41;
        return false;
    L41:
        if (Objects.equals(this.bearingAccuracy, r72.bearingAccuracy) == true) goto L44;
        return false;
    L44:
        if (Objects.equals(this.floor, r72.floor) == true) goto L47;
        return false;
    L47:
        if (Objects.equals(this.source, r72.source) == true) goto L50;
        return false;
    L50:
        if (Objects.equals(this.extra, r72.extra) == true) goto L52;
        return false;
    L52:
        return true;
    }

    public Double getAltitude() {
        return this.altitude;
    }

    public Double getBearing() {
        return this.bearing;
    }

    public Double getBearingAccuracy() {
        return this.bearingAccuracy;
    }

    public Value getExtra() {
        return this.extra;
    }

    public Long getFloor() {
        return this.floor;
    }

    public Double getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public Long getMonotonicTimestamp() {
        return this.monotonicTimestamp;
    }

    public String getSource() {
        return this.source;
    }

    public Double getSpeed() {
        return this.speed;
    }

    public Double getSpeedAccuracy() {
        return this.speedAccuracy;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public Double getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.latitude), Double.valueOf(this.longitude), Long.valueOf(this.timestamp), this.monotonicTimestamp, this.altitude, this.horizontalAccuracy, this.verticalAccuracy, this.speed, this.speedAccuracy, this.bearing, this.bearingAccuracy, this.floor, this.source, this.extra});
    }

    public void setAltitude(Double r12) {
        this.altitude = r12;
    }

    public void setBearing(Double r12) {
        this.bearing = r12;
    }

    public void setBearingAccuracy(Double r12) {
        this.bearingAccuracy = r12;
    }

    public void setFloor(Long r12) {
        this.floor = r12;
    }

    public void setHorizontalAccuracy(Double r12) {
        this.horizontalAccuracy = r12;
    }

    public void setMonotonicTimestamp(Long r12) {
        this.monotonicTimestamp = r12;
    }

    public void setSource(String r12) {
        this.source = r12;
    }

    public void setSpeed(Double r12) {
        this.speed = r12;
    }

    public void setSpeedAccuracy(Double r12) {
        this.speedAccuracy = r12;
    }

    public void setVerticalAccuracy(Double r12) {
        this.verticalAccuracy = r12;
    }

    public Builder toBuilder() {
        return new Builder().latitude(this.latitude).longitude(this.longitude).timestamp(this.timestamp).monotonicTimestamp(this.monotonicTimestamp).altitude(this.altitude).horizontalAccuracy(this.horizontalAccuracy).verticalAccuracy(this.verticalAccuracy).speed(this.speed).speedAccuracy(this.speedAccuracy).bearing(this.bearing).bearingAccuracy(this.bearingAccuracy).floor(this.floor).source(this.source).extra(this.extra);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[latitude: ");
        r.x(this.latitude, r02, ", longitude: ");
        r.x(this.longitude, r02, ", timestamp: ");
        r.y(this.timestamp, r02, ", monotonicTimestamp: ");
        r02.append(RecordUtils.fieldToString(this.monotonicTimestamp));
        r02.append(", altitude: ");
        r02.append(RecordUtils.fieldToString(this.altitude));
        r02.append(", horizontalAccuracy: ");
        r02.append(RecordUtils.fieldToString(this.horizontalAccuracy));
        r02.append(", verticalAccuracy: ");
        r02.append(RecordUtils.fieldToString(this.verticalAccuracy));
        r02.append(", speed: ");
        r02.append(RecordUtils.fieldToString(this.speed));
        r02.append(", speedAccuracy: ");
        r02.append(RecordUtils.fieldToString(this.speedAccuracy));
        r02.append(", bearing: ");
        r02.append(RecordUtils.fieldToString(this.bearing));
        r02.append(", bearingAccuracy: ");
        r02.append(RecordUtils.fieldToString(this.bearingAccuracy));
        r02.append(", floor: ");
        r02.append(RecordUtils.fieldToString(this.floor));
        r02.append(", source: ");
        r.z(this.source, r02, ", extra: ");
        r02.append(RecordUtils.fieldToString(this.extra));
        r02.append("]");
        return r02.toString();
    }

    private Location(double r42, double r6, long r8, Long r10, Double r11, Double r12, Double r13, Double r14, Double r15, Double r16, Double r17, Long r18, String r19, Value r20) {
        this.latitude = r42;
        this.longitude = r6;
        this.timestamp = r8;
        this.monotonicTimestamp = r10;
        this.altitude = r11;
        this.horizontalAccuracy = r12;
        this.verticalAccuracy = r13;
        this.speed = r14;
        this.speedAccuracy = r15;
        this.bearing = r16;
        this.bearingAccuracy = r17;
        this.floor = r18;
        this.source = r19;
        this.extra = r20;
    }
}
