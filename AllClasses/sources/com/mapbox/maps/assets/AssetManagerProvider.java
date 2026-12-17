package com.mapbox.maps.assets;

import android.content.res.AssetManager;

/* loaded from: classes.dex */
public class AssetManagerProvider {
    private long peer;

    public AssetManagerProvider() {
        this.peer = 0;
    }

    public native void finalize();

    public native void initialize(AssetManager r12);
}
