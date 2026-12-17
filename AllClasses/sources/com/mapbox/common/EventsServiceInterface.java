package com.mapbox.common;

/* loaded from: classes.dex */
public interface EventsServiceInterface {
    void flush(FlushOperationResultCallback r12);

    void registerObserver(EventsServiceObserver r12);

    void sendCrashEvent(CrashEvent r12, EventsServiceResponseCallback r22);

    void sendEvent(Event r12, EventsServiceResponseCallback r22);

    void sendTurnstileEvent(TurnstileEvent r12, EventsServiceResponseCallback r22);

    void unregisterObserver(EventsServiceObserver r12);
}
