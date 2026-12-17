package com.mapbox.maps.module.telemetry;

import android.os.Bundle;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class PerformanceEvent extends MapBaseEvent {
    public static final Companion Companion = null;
    private static final String PERFORMANCE_TRACE = "mobile.performance_trace";

    @SerializedName("attributes")
    private final List<PerformanceAttribute<String>> attributes;

    @SerializedName("counters")
    private final List<PerformanceAttribute<Double>> counters;

    @SerializedName("metadata")
    private final JsonObject metadata;

    @SerializedName("sessionId")
    private final String sessionId;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    public static final class PerformanceAttribute<T> {
        private final String name;
        private final T value;

        public PerformanceAttribute(String r12, T r22) {
            this.name = r12;
            this.value = r22;
        }

        public boolean equals(Object r42) {
            if (this != r42) goto L6;
            return true;
        L6:
            if (r42 != null) goto L8;
            return false;
        L8:
            if (PerformanceAttribute.class.equals(r42.getClass()) == false) goto L16;
            PerformanceAttribute r43 = (PerformanceAttribute) r42;
            if (l.c(this.name, r43.name) == true) goto L14;
            return false;
        L14:
            return l.c(this.value, r43.value);
        L16:
            return false;
        }

        public int hashCode() {
            String r02 = this.name;
            int r12 = 0;
            if (r02 == null) goto L5;
            int r03 = r02.hashCode();
        L6:
            int r04 = r03 * 31;
            T r22 = this.value;
            if (r22 == null) goto L10;
            r12 = r22.hashCode();
        L10:
            return r04 + r12;
        L5:
            r03 = 0;
            goto L6
        }
    }

    static {
        Companion = new Companion(null);
    }

    public PerformanceEvent(PhoneState r22, String r32, Bundle r42) {
        l.g(r22, "phoneState");
        l.g(r42, "bundle");
        super(r22);
        this.sessionId = r32;
        this.attributes = initList(r42.getString("attributes"), new AnonymousClass1());
        this.counters = initList(r42.getString("counters"), new AnonymousClass2());
        this.metadata = initMetaData(r42.getString("metadata"));
    }

    private final <T> ArrayList<PerformanceAttribute<T>> initList(String r22, TypeToken<?> r32) {
        if (r22 == null) goto L8;
        if (r22.length() == 0) goto L8;
        Object r23 = new Gson().fromJson(r22, r32.getType());
        l.f(r23, "Gson().fromJson(fromString, typeToken.type)");
        return (ArrayList) r23;
    L8:
        return new ArrayList();
    }

    private final JsonObject initMetaData(String r32) {
        if (r32 == null) goto L6;
        Object r33 = new Gson().fromJson(r32, JsonObject.class);
        l.f(r33, "{\n      Gson()\n        .…Object::class.java)\n    }");
        return (JsonObject) r33;
    L6:
        return new JsonObject();
    }

    public boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L8;
        return false;
    L8:
        if (PerformanceEvent.class.equals(r42.getClass()) == false) goto L28;
        PerformanceEvent r43 = (PerformanceEvent) r42;
        if (l.c(getEvent(), r43.getEvent()) == true) goto L14;
        return false;
    L14:
        if (l.c(getCreated(), r43.getCreated()) == true) goto L17;
        return false;
    L17:
        if (l.c(this.sessionId, r43.sessionId) == true) goto L20;
        return false;
    L20:
        if (l.c(this.attributes, r43.attributes) == true) goto L23;
        return false;
    L23:
        if (l.c(this.counters, r43.counters) == true) goto L26;
        return false;
    L26:
        return l.c(this.metadata, r43.metadata);
    L28:
        return false;
    }

    public final List<PerformanceAttribute<String>> getAttributes() {
        return this.attributes;
    }

    public final List<PerformanceAttribute<Double>> getCounters() {
        return this.counters;
    }

    @Override // com.mapbox.maps.module.telemetry.MapBaseEvent
    public String getEventName() {
        return PERFORMANCE_TRACE;
    }

    public final JsonObject getMetadata() {
        return this.metadata;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        String r02 = this.sessionId;
        int r12 = 0;
        if (r02 == null) goto L5;
        int r03 = r02.hashCode();
    L6:
        int r04 = (getCreated().hashCode() + ((getEvent().hashCode() + (r03 * 31)) * 31)) * 31;
        List<PerformanceAttribute<String>> r22 = this.attributes;
        if (r22 == null) goto L9;
        int r23 = r22.hashCode();
    L10:
        int r05 = (r04 + r23) * 31;
        List<PerformanceAttribute<Double>> r24 = this.counters;
        if (r24 == null) goto L13;
        int r25 = r24.hashCode();
    L14:
        int r06 = (r05 + r25) * 31;
        JsonObject r26 = this.metadata;
        if (r26 == null) goto L18;
        r12 = r26.hashCode();
    L18:
        return r06 + r12;
    L13:
        r25 = 0;
        goto L14
    L9:
        r23 = 0;
        goto L10
    L5:
        r03 = 0;
        goto L6
    }

    public String toString() {
        return "PerformanceEvent{sessionId='" + this.sessionId + "', attributes=" + this.attributes + ", counters=" + this.counters + ", metadata=" + this.metadata + '}';
    }
}
