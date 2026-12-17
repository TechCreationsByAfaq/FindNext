package com.mapbox.common;

import android.content.Context;
import android.content.Intent;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapboxSDKCommonInitializerImpl implements W1.b {
    private LifecycleService lifecycleService;
    private final MapboxSDKCommonInitializerImpl$lifecycleServiceConnection$1 lifecycleServiceConnection;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.mapbox.common.MapboxSDKCommonInitializerImpl$lifecycleServiceConnection$1] */
    public MapboxSDKCommonInitializerImpl() {
        this.lifecycleServiceConnection = new MapboxSDKCommonInitializerImpl$lifecycleServiceConnection$1(this);
    }

    public static final /* synthetic */ void access$setLifecycleService$p(MapboxSDKCommonInitializerImpl r02, LifecycleService r12) {
        r02.lifecycleService = r12;
    }

    private final void initTileStoreServiceIfAvailable(Context r7) {
        Class<?> r32 = Class.forName("com.mapbox.common.tilestore.TileStoreServiceInitializer");     // Catch: Throwable -> L5
    L6:
        if (r32 == null) goto L13;
        Method r33 = r32.getDeclaredMethod("init", new Class[]{Context.class});
        if (r33 == null) goto L14;
        r33.invoke(null, new Object[]{r7});
        return;
    L14:
        return;
    L13:
        return;
    L5:
        r32 = null;
        goto L6
    }

    @Override // W1.b
    public /* bridge */ /* synthetic */ Object create(Context r12) {
        return create(r12);
    }

    @Override // W1.b
    public List<Class<? extends W1.b>> dependencies() {
        return v0.c.W(CoreInitializer.class);
    }

    @Override // W1.b
    public MapboxSDKCommon create(Context r42) {
        l.g(r42, "context");
        initTileStoreServiceIfAvailable(r42);
        r42.bindService(new Intent(r42, LifecycleService.class), this.lifecycleServiceConnection, 1);
        return MapboxSDKCommon.INSTANCE;
    }
}
