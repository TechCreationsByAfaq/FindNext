package com.mapbox.maps;

/* loaded from: classes.dex */
interface InteractionHandler {
    boolean handleBegin(QueriedFeature r12, InteractionContext r22);

    void handleChange(InteractionContext r12);

    void handleEnd(InteractionContext r12);
}
