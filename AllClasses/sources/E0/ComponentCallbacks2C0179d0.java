package E0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* renamed from: E0.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0179d0 implements ComponentCallbacks2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I0.e f2031a;

    public ComponentCallbacks2C0179d0(I0.e r12) {
        this.f2031a = r12;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration r22) {
        I0.e r23 = this.f2031a;
        monitor-enter(r23);
        r23.f2933a.a();     // Catch: Throwable -> L7
        monitor-exit(r23);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        I0.e r02 = this.f2031a;
        monitor-enter(r02);
        r02.f2933a.a();     // Catch: Throwable -> L7
        monitor-exit(r02);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r22) {
        I0.e r23 = this.f2031a;
        monitor-enter(r23);
        r23.f2933a.a();     // Catch: Throwable -> L7
        monitor-exit(r23);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
