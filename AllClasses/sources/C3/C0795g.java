package c3;

import B3.G;
import L5.F;
import S0.r;
import g3.InterfaceC1129a;
import g3.InterfaceC1130b;
import g3.InterfaceC1131c;
import java.util.concurrent.Executor;

/* renamed from: c3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0795g implements k3.d {

    /* renamed from: b, reason: collision with root package name */
    public static final C0795g f9845b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0795g f9846c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0795g f9847d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0795g f9848e = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9849a;

    static {
        f9845b = new C0795g(0);
        f9846c = new C0795g(1);
        f9847d = new C0795g(2);
        f9848e = new C0795g(3);
    }

    public /* synthetic */ C0795g(int r12) {
        this.f9849a = r12;
    }

    public static final void a(int r22, long r32) {
        if (r22 < 0) goto L13;
        if (r22 >= 1000000000) goto L13;
        if ((-62135596800L) > r32) goto L11;
        if (r32 >= 253402300800L) goto L11;
        return;
    L11:
        throw new IllegalArgumentException(r.p("Timestamp seconds out of range: ", r32).toString());
    L13:
        throw new IllegalArgumentException(f5.f.q(r22, "Timestamp nanoseconds out of range: ").toString());
    }

    @Override // k3.d
    public Object e(G r42) {
        switch(this.f9849a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        Object r43 = r42.g(new k3.r(g3.d.class, Executor.class));
        kotlin.jvm.internal.l.f(r43, "get(...)");
        return F.l((Executor) r43);
    L6:
        Object r44 = r42.g(new k3.r(InterfaceC1130b.class, Executor.class));
        kotlin.jvm.internal.l.f(r44, "get(...)");
        return F.l((Executor) r44);
    L8:
        Object r45 = r42.g(new k3.r(InterfaceC1131c.class, Executor.class));
        kotlin.jvm.internal.l.f(r45, "get(...)");
        return F.l((Executor) r45);
    L10:
        Object r46 = r42.g(new k3.r(InterfaceC1129a.class, Executor.class));
        kotlin.jvm.internal.l.f(r46, "get(...)");
        return F.l((Executor) r46);
    }
}
