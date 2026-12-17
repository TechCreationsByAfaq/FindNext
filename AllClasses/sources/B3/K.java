package B3;

import T3.x0;
import T3.z0;
import c5.i0;
import c5.j0;
import com.google.protobuf.C0909j;
import java.util.ArrayDeque;
import java.util.HashSet;
import m3.AbstractC1368c;
import t3.EnumC1726n;
import x3.C1944e;
import y3.C1969h;

/* loaded from: classes.dex */
public final class K implements N {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f549a;

    public K(L r12) {
        this.f549a = r12;
    }

    @Override // B3.N
    public final void a() {
        X r02 = (X) this.f549a.f557i;
        D5.b.B(r02.c(), "Writing handshake requires an opened stream", new Object[0]);
        D5.b.B(!r02.f596s, "Handshake already completed", new Object[0]);
        x0 r12 = z0.z();
        String r22 = r02.f595r.f544c;
        r12.f();
        z0.v((z0) r12.f10708b, r22);
        r02.i((z0) r12.b());
    }

    @Override // B3.N
    public final void b(j0 r10) {
        L r22 = this.f549a;
        r22.getClass();
        if (r10.e() == false) goto L5;
        D5.b.B(!r22.j(), "Write stream was stopped gracefully while still needed.", new Object[0]);
    L5:
        boolean r32 = r10.e();
        X r42 = (X) r22.f557i;
        if (r32 == true) goto L23;
        ArrayDeque r33 = (ArrayDeque) r22.f558k;
        if (r33.isEmpty() == true) goto L23;
        boolean r52 = r42.f596s;
        i0 r6 = r10.f9995a;
        if (r52 == false) goto L19;
        D5.b.B(!r10.e(), "Handling write error with status OK.", new Object[0]);
        HashSet r53 = r.f652d;
        if (r.a((EnumC1726n) EnumC1726n.f15567r.get(r6.f9980a, EnumC1726n.f15558d)) == false) goto L23;
        if (r6.equals(i0.f9972r) == true) goto L23;
        z3.i r34 = (z3.i) r33.poll();
        r42.b();
        int r35 = r34.f17146a;
        v3.z r54 = ((v3.x) ((x2.i) r22.f552c).f16851b).b();
        r54.a("handleRejectedWrite");
        C1944e r62 = r54.f16264a;
        AbstractC1368c r63 = (AbstractC1368c) r62.f16896a.h("Reject batch", new u3.c(r62, r35));
        if (r63.isEmpty() == true) goto L18;
        v3.z.e(r10, "Write failed at %s", new Object[]{((C1969h) r63.i()).f17072a});
    L18:
        r54.f(r35, r10);
        r54.j(r35);
        r54.b(r63, null);
        r22.c();
        goto L23
    L19:
        D5.b.B(!r10.e(), "Handling write error with status OK.", new Object[0]);
        HashSet r36 = r.f652d;
        if (r.a((EnumC1726n) EnumC1726n.f15567r.get(r6.f9980a, EnumC1726n.f15558d)) == false) goto L23;
        I2.b.z(1, "RemoteStore", "RemoteStore error before completed handshake; resetting stream token %s: %s", new Object[]{C3.v.h(r42.f597t), r10});
        C0909j r102 = X.f594u;
        r102.getClass();
        r42.f597t = r102;
        C1944e r12 = (C1944e) r22.f553d;
        r12.f16896a.i("Set stream token", new RunnableC0081f(24, r12, r102));
    L23:
        if (r22.j() == false) goto L26;
        D5.b.B(r22.j(), "startWriteStream() called when shouldStartWriteStream() is false.", new Object[0]);
        r42.g();
        return;
    }
}
