package c5;

import d4.AbstractC0984a;
import e5.C1056l;
import e5.C1075r1;
import e5.I0;
import e5.P0;
import e5.R1;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f9928a;

    /* renamed from: b, reason: collision with root package name */
    public final C1075r1 f9929b;

    /* renamed from: c, reason: collision with root package name */
    public final q0 f9930c;

    /* renamed from: d, reason: collision with root package name */
    public final R1 f9931d;

    /* renamed from: e, reason: collision with root package name */
    public final P0 f9932e;

    /* renamed from: f, reason: collision with root package name */
    public final C1056l f9933f;
    public final I0 g;

    public b0(Integer r12, C1075r1 r22, q0 r32, R1 r42, P0 r52, C1056l r6, I0 r7) {
        this.f9928a = r12.intValue();
        v0.c.t(r22, "proxyDetector not set");
        this.f9929b = r22;
        this.f9930c = r32;
        this.f9931d = r42;
        this.f9932e = r52;
        this.f9933f = r6;
        this.g = r7;
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.d("defaultPort", String.valueOf(this.f9928a));
        r02.a(this.f9929b, "proxyDetector");
        r02.a(this.f9930c, "syncContext");
        r02.a(this.f9931d, "serviceConfigParser");
        r02.a(this.f9932e, "scheduledExecutorService");
        r02.a(this.f9933f, "channelLogger");
        r02.a(this.g, "executor");
        r02.a(null, "overrideAuthority");
        return r02.toString();
    }
}
