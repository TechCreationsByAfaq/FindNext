package B3;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: B3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0085j implements ComponentCallbacks2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f630a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f631b;

    public /* synthetic */ ComponentCallbacks2C0085j(Object r12, int r22) {
        this.f630a = r22;
        this.f631b = r12;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration r22) {
        switch(this.f630a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r22, "newConfig");
        return;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        switch(this.f630a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((MapView) this.f631b).onLowMemory();
        return;
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r32) {
        switch(this.f630a) {
            case 0: goto L12;
            default: goto L5;
        };
    L5:
        if (r32 != 10) goto L7;
    L9:
        MapboxLogger.logW("MapboxLifecyclePlugin", "onTrimMemory with level " + r32 + " is received, reduceMemoryUse will be called.");
        ((MapView) this.f631b).onLowMemory();
        return;
    L7:
        if (r32 == 15) goto L9;
        return;
    L12:
        if (r32 != 20) goto L16;
        ((AtomicBoolean) this.f631b).set(true);
        return;
    }

    private final void b() {
    }

    private final void a(Configuration r12) {
    }
}
