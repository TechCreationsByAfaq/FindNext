package com.mapbox.common.experimental;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
public final class MapboxSupport {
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
            MapboxSupport.access$cleanNativePeer(r12);
        }

        public final Expected<String, DataRef> getSupportPackageData() {
            return MapboxSupport.getSupportPackageData();
        }

        public final Expected<String, None> saveSupportPackageToFile(String r12) {
            return MapboxSupport.saveSupportPackageToFile(r12);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        BaseMapboxInitializer.Companion.init(MapboxSDKCommonInitializerImpl.class);
    }

    public MapboxSupport(long r12) {
        setPeer(r12);
    }

    public static /* synthetic */ void a(long r02) {
        setPeer$lambda$0(r02);
    }

    public static final /* synthetic */ void access$cleanNativePeer(long r02) {
        cleanNativePeer(r02);
    }

    private static final native void cleanNativePeer(long r02);

    public static final native Expected<String, DataRef> getSupportPackageData();

    public static final native Expected<String, None> saveSupportPackageToFile(String r02);

    private static final void setPeer$lambda$0(long r12) {
        Companion.access$cleanNativePeer(Companion, r12);
    }

    public final void setPeer(final long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new a(r32));
    }
}
