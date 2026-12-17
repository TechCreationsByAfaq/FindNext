package com.mapbox.common.geofencing;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
public final class GeofencingFactory {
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
            GeofencingFactory.access$cleanNativePeer(r12);
        }

        public final GeofencingService getOrCreate() {
            return GeofencingFactory.getOrCreate();
        }

        public final void reset() {
            GeofencingFactory.reset();
        }

        public final void setUserDefined(GeofencingService r12) {
            GeofencingFactory.setUserDefined(r12);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        BaseMapboxInitializer.Companion.init(MapboxSDKCommonInitializerImpl.class);
    }

    public GeofencingFactory(long r12) {
        setPeer(r12);
    }

    public static /* synthetic */ void a(long r02) {
        setPeer$lambda$0(r02);
    }

    public static final /* synthetic */ void access$cleanNativePeer(long r02) {
        cleanNativePeer(r02);
    }

    private static final native void cleanNativePeer(long r02);

    public static final native GeofencingService getOrCreate();

    public static final native void reset();

    private static final void setPeer$lambda$0(long r12) {
        Companion.access$cleanNativePeer(Companion, r12);
    }

    public static final native void setUserDefined(GeofencingService r02);

    public final void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new a(9, r32));
    }
}
