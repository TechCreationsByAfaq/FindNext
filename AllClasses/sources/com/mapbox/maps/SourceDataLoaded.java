package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SourceDataLoaded implements Serializable {
    private final String dataId;
    private final Boolean loaded;
    private final String sourceId;
    private final CanonicalTileID tileId;
    private final EventTimeInterval timeInterval;
    private final SourceDataLoadedType type;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public SourceDataLoaded(String r12, SourceDataLoadedType r22, Boolean r32, CanonicalTileID r42, String r52, EventTimeInterval r6) {
        this.sourceId = r12;
        this.type = r22;
        this.loaded = r32;
        this.tileId = r42;
        this.dataId = r52;
        this.timeInterval = r6;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L29:
        return false;
    L8:
        if (SourceDataLoaded.class != r52.getClass()) goto L29;
        SourceDataLoaded r53 = (SourceDataLoaded) r52;
        if (Objects.equals(this.sourceId, r53.sourceId) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.type, r53.type) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.loaded, r53.loaded) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.tileId, r53.tileId) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.dataId, r53.dataId) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.timeInterval, r53.timeInterval) == true) goto L28;
        return false;
    L28:
        return true;
    }

    public String getDataId() {
        return this.dataId;
    }

    public Boolean getLoaded() {
        return this.loaded;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public CanonicalTileID getTileId() {
        return this.tileId;
    }

    public EventTimeInterval getTimeInterval() {
        return this.timeInterval;
    }

    public SourceDataLoadedType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.sourceId, this.type, this.loaded, this.tileId, this.dataId, this.timeInterval});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[sourceId: ");
        r.z(this.sourceId, r02, ", type: ");
        r02.append(RecordUtils.fieldToString(this.type));
        r02.append(", loaded: ");
        r02.append(RecordUtils.fieldToString(this.loaded));
        r02.append(", tileId: ");
        r02.append(RecordUtils.fieldToString(this.tileId));
        r02.append(", dataId: ");
        r.z(this.dataId, r02, ", timeInterval: ");
        r02.append(RecordUtils.fieldToString(this.timeInterval));
        r02.append("]");
        return r02.toString();
    }
}
