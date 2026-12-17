package j3;

import L5.C0;
import android.app.Application;
import android.content.Context;
import android.os.HandlerThread;
import c3.C0794f;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0844d;
import com.google.android.gms.common.api.internal.H;
import com.google.android.gms.internal.p002firebaseauthapi.zze;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public volatile int f12767a;

    /* renamed from: b, reason: collision with root package name */
    public final h f12768b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f12769c;

    public q(C0794f r7) {
        r7.a();
        Context r02 = r7.f9837a;
        h r12 = new h();
        A2.a r42 = h.f12752f;
        r42.e("Initializing TokenRefresher", new Object[0]);
        HandlerThread r32 = new HandlerThread("TokenRefresher", 10);
        r32.start();
        r12.f12756d = new zze(r32.getLooper());
        r7.a();
        r12.f12757e = new C0(r12, r7.f9838b);
        r12.f12755c = 300000;
        this.f12769c = false;
        this.f12767a = 0;
        this.f12768b = r12;
        ComponentCallbacks2C0844d.b((Application) r02.getApplicationContext());
        ComponentCallbacks2C0844d.f10241e.a(new H(this));
    }
}
