package z3;

import T3.F;
import T3.H;
import T3.s0;
import T3.t0;
import c3.C0803o;
import com.google.protobuf.A0;
import com.google.protobuf.z0;
import v.AbstractC1817x;

/* loaded from: classes.dex */
public final class n implements p {

    /* renamed from: a, reason: collision with root package name */
    public static final n f17158a = null;

    static {
        f17158a = new n();
    }

    @Override // z3.p
    public final t0 a(t0 r12) {
        return null;
    }

    @Override // z3.p
    public final t0 c(t0 r7, C0803o r8) {
        s0 r02 = t0.T();
        r02.m("server_timestamp");
        t0 r03 = (t0) r02.b();
        s0 r12 = t0.T();
        z0 r22 = A0.A();
        long r32 = r8.f9858a;
        r22.f();
        A0.v((A0) r22.f10708b, r32);
        r22.f();
        A0.w((A0) r22.f10708b, r8.f9859b);
        r12.f();
        t0.v((t0) r12.f10708b, (A0) r22.b());
        t0 r82 = (t0) r12.b();
        F r13 = H.B();
        r13.h(r03, "__type__");
        r13.h(r82, "__local_write_time__");
        if (AbstractC1817x.g(r7) == false) goto L5;
        r7 = AbstractC1817x.f(r7);
    L5:
        if (r7 == null) goto L7;
        r13.h(r7, "__previous_value__");
    L7:
        s0 r72 = t0.T();
        r72.j(r13);
        return (t0) r72.b();
    }

    @Override // z3.p
    public final t0 b(t0 r12, t0 r22) {
        return r22;
    }
}
