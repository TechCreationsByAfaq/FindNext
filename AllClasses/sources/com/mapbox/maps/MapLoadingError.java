package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MapLoadingError implements Serializable {
    private final String message;
    private final String sourceId;
    private final CanonicalTileID tileId;
    private final Date timestamp;
    private final MapLoadingErrorType type;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public MapLoadingError(MapLoadingErrorType r12, String r22, String r32, CanonicalTileID r42, Date r52) {
        this.type = r12;
        this.message = r22;
        this.sourceId = r32;
        this.tileId = r42;
        this.timestamp = r52;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L26:
        return false;
    L8:
        if (MapLoadingError.class != r52.getClass()) goto L26;
        MapLoadingError r53 = (MapLoadingError) r52;
        if (Objects.equals(this.type, r53.type) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.message, r53.message) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.sourceId, r53.sourceId) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.tileId, r53.tileId) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.timestamp, r53.timestamp) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public String getMessage() {
        return this.message;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public CanonicalTileID getTileId() {
        return this.tileId;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public MapLoadingErrorType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.type, this.message, this.sourceId, this.tileId, this.timestamp});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[type: ");
        r02.append(RecordUtils.fieldToString(this.type));
        r02.append(", message: ");
        r.z(this.message, r02, ", sourceId: ");
        r.z(this.sourceId, r02, ", tileId: ");
        r02.append(RecordUtils.fieldToString(this.tileId));
        r02.append(", timestamp: ");
        r02.append(RecordUtils.fieldToString(this.timestamp));
        r02.append("]");
        return r02.toString();
    }
}
