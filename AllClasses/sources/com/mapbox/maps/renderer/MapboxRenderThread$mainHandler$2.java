package com.mapbox.maps.renderer;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class MapboxRenderThread$mainHandler$2 extends m implements B5.a {
    public static final MapboxRenderThread$mainHandler$2 INSTANCE = null;

    static {
        INSTANCE = new MapboxRenderThread$mainHandler$2();
    }

    public MapboxRenderThread$mainHandler$2() {
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final Handler invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
