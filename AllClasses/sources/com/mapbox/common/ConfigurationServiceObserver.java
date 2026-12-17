package com.mapbox.common;

/* loaded from: classes.dex */
public interface ConfigurationServiceObserver {
    void didEncounterError(ConfigurationServiceError r12);

    void didStartUpdate();

    void didUpdate(ConfigurationOptions r12);
}
