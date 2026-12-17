package com.mapbox.maps;

/* loaded from: classes.dex */
public interface MapboxLifecycleObserver {

    public static final class DefaultImpls {
        public static void onResume(MapboxLifecycleObserver r02) {
        }
    }

    void onDestroy();

    void onLowMemory();

    void onResume();

    void onStart();

    void onStop();
}
