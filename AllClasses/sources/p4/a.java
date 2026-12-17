package P4;

import B3.ComponentCallbacks2C0085j;
import android.view.View;
import androidx.lifecycle.C;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0698n;
import androidx.lifecycle.InterfaceC0702s;
import androidx.lifecycle.InterfaceC0703t;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;

/* loaded from: classes.dex */
public final class a implements InterfaceC0702s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MapView f5590a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f5591b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MapView f5592c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacks2C0085j f5593d;

    public a(MapView r12, d r22, MapView r32, ComponentCallbacks2C0085j r42) {
        this.f5590a = r12;
        this.f5591b = r22;
        this.f5592c = r32;
        this.f5593d = r42;
    }

    @C(EnumC0698n.ON_DESTROY)
    public final void onDestroy() {
        MapboxLogger.logI("MapboxLifecyclePlugin", "onDestroy is called, MapboxLifecycleObserver will be notified.");
        this.f5590a.onDestroy();
        d r02 = this.f5591b;
        r02.f5597b.f(this);
        InterfaceC0703t r12 = r02.f5599d;
        if (r12 == null) goto L7;
        C0705v r13 = r12.h();
        if (r13 == null) goto L7;
        r13.f(r02.f5600e);
    L7:
        View r14 = (View) r02.f5596a.get();
        if (r14 == null) goto L10;
        r14.removeOnAttachStateChangeListener(r02.f5601f);
    L10:
        this.f5592c.getContext().unregisterComponentCallbacks(this.f5593d);
    }

    @C(EnumC0698n.ON_RESUME)
    public final void onResume() {
        MapboxLogger.logI("MapboxLifecyclePlugin", "onResume is called, MapboxLifecycleObserver will be notified.");
        this.f5590a.onResume();
    }

    @C(EnumC0698n.ON_START)
    public final void onStart() {
        MapboxLogger.logI("MapboxLifecyclePlugin", "onStart is called, MapboxLifecycleObserver will be notified.");
        this.f5590a.onStart();
    }

    @C(EnumC0698n.ON_STOP)
    public final void onStop() {
        MapboxLogger.logI("MapboxLifecyclePlugin", "onStop is called, MapboxLifecycleObserver will be notified.");
        this.f5590a.onStop();
    }
}
