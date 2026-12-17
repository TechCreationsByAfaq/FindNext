package com.mapbox.common.geofencing;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
final class GeofencingUtilsUserConsentResponseCallbackNative implements GeofencingUtilsUserConsentResponseCallback {
    public static final Companion Companion = null;
    private long peer;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public static final /* synthetic */ void access$cleanNativePeer(Companion r02, long r12) {
            r02.cleanNativePeer(r12);
        }

        private final void cleanNativePeer(long r12) {
            GeofencingUtilsUserConsentResponseCallbackNative.access$cleanNativePeer(r12);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    private GeofencingUtilsUserConsentResponseCallbackNative(long r32) {
        this.peer = r32;
        CleanerService.register(this, new a(4, r32));
    }

    private static final void _init_$lambda$0(long r12) {
        Companion.access$cleanNativePeer(Companion, r12);
    }

    public static /* synthetic */ void a(long r02) {
        _init_$lambda$0(r02);
    }

    public static final /* synthetic */ void access$cleanNativePeer(long r02) {
        cleanNativePeer(r02);
    }

    private static final native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.geofencing.GeofencingUtilsUserConsentResponseCallback
    public native void run(Expected<GeofencingError, None> r12);
}
