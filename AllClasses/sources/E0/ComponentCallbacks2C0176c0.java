package E0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;

/* renamed from: E0.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0176c0 implements ComponentCallbacks2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Configuration f2024a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I0.d f2025b;

    public ComponentCallbacks2C0176c0(Configuration r12, I0.d r22) {
        this.f2024a = r12;
        this.f2025b = r22;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration r52) {
        Configuration r02 = this.f2024a;
        int r12 = r02.updateFrom(r52);
        Iterator r22 = this.f2025b.f2932a.entrySet().iterator();
    L4:
        if (r22.hasNext() == false) goto L10;
        I0.b r32 = (I0.b) ((WeakReference) ((Map.Entry) r22.next()).getValue()).get();
        if (r32 == null) goto L9;
        if (Configuration.needNewResources(r12, r32.f2929b) == false) goto L4;
    L9:
        r22.remove();
        goto L4
    L10:
        r02.setTo(r52);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f2025b.f2932a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r12) {
        this.f2025b.f2932a.clear();
    }
}
