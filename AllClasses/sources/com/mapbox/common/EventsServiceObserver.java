package com.mapbox.common;

import com.mapbox.bindgen.Value;

/* loaded from: classes.dex */
public interface EventsServiceObserver {
    void didEncounterError(EventsServiceError r12, Value r22);

    void didSendEvents(Value r12);
}
