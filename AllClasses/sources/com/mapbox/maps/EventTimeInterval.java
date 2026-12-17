package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* loaded from: classes.dex */
public class EventTimeInterval implements Serializable {
    private final Date begin;
    private final Date end;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public EventTimeInterval(Date r12, Date r22) {
        this.begin = r12;
        this.end = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L17;
        EventTimeInterval r53 = (EventTimeInterval) r52;
        if (Objects.equals(this.begin, r53.begin) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.end, r53.end) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public Date getBegin() {
        return this.begin;
    }

    public Date getEnd() {
        return this.end;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.begin, this.end});
    }

    public String toString() {
        return "[begin: " + RecordUtils.fieldToString(this.begin) + ", end: " + RecordUtils.fieldToString(this.end) + "]";
    }
}
