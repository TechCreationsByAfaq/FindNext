package com.mapbox.maps.module.telemetry;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class MapBaseEvent {

    @SerializedName("created")
    private final String created;

    @SerializedName("event")
    private final String event;

    public MapBaseEvent(PhoneState r22) {
        l.g(r22, "phoneState");
        this.event = getEventName();
        this.created = r22.getCreated();
    }

    public final String getCreated() {
        return this.created;
    }

    public final String getEvent() {
        return this.event;
    }

    public abstract String getEventName();
}
