package B3;

import T3.A0;
import T3.w0;
import T3.x0;
import T3.z0;
import c5.a0;
import com.google.protobuf.AbstractC0891a;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0909j;
import com.google.protobuf.C0930u;
import j5.AbstractC1235c;
import j5.C1234b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import m3.AbstractC1368c;
import x3.C1944e;
import y3.AbstractC1968g;
import y3.C1975n;

/* loaded from: classes.dex */
public final class X extends AbstractC0082g {

    /* renamed from: u, reason: collision with root package name */
    public static final C0909j f594u = null;

    /* renamed from: r, reason: collision with root package name */
    public final H f595r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f596s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC0911k f597t;

    static {
        f594u = AbstractC0911k.f10824b;
    }

    public X(A r10, C3.g r11, H r12, K r13) {
        C.G r02 = T3.A.f6875c;
        if (r02 == null) goto L5;
    L12:
        C.G r42 = r02;
        super(r10, r42, r11, C3.f.f918d, C3.f.f917c, r13);
        this.f596s = false;
        this.f597t = f594u;
        this.f595r = r12;
        return;
    L5:
        monitor-enter(T3.A.class);
        r02 = T3.A.f6875c;     // Catch: Throwable -> L9
        if (r02 != null) goto L11;
        a0 r32 = a0.f9924c;     // Catch: Throwable -> L9
        String r43 = C.G.b("google.firestore.v1.Firestore", "Write");     // Catch: Throwable -> L9
        z0 r03 = z0.y();     // Catch: Throwable -> L9
        C0930u r22 = AbstractC1235c.f12807a;     // Catch: Throwable -> L9
        r02 = new C.G(r32, r43, new C1234b(r03), new C1234b(A0.w()), true);     // Catch: Throwable -> L9
        T3.A.f6875c = r02;     // Catch: Throwable -> L9
    L11:
        monitor-exit(T3.A.class);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // B3.AbstractC0082g
    public final void e(AbstractC0891a r6) {
        this.f597t = ((A0) r6).x();
        this.f596s = true;
        L r62 = ((K) this.f627l).f549a;
        X r02 = (X) r62.f557i;
        AbstractC0911k r12 = r02.f597t;
        C1944e r22 = (C1944e) r62.f553d;
        RunnableC0081f r32 = new RunnableC0081f(24, r22, r12);
        r22.f16896a.i("Set stream token", r32);
        Iterator r63 = ((ArrayDeque) r62.f558k).iterator();
    L4:
        if (r63.hasNext() == false) goto L6;
        r02.j(((z3.i) r63.next()).f17149d);
        goto L4
    }

    @Override // B3.AbstractC0082g
    public final void f(AbstractC0891a r12) {
        int r02 = 0;
        A0 r122 = (A0) r12;
        this.f597t = r122.x();
        this.f626k.f953f = 0;
        com.google.protobuf.A0 r22 = r122.v();
        this.f595r.getClass();
        C1975n r6 = H.f(r22);
        int r23 = r122.z();
        ArrayList r7 = new ArrayList(r23);
        int r32 = 0;
    L3:
        if (r32 >= r23) goto L5;
        r7.add(H.d(r122.y(r32), r6));
        r32 = r32 + 1;
        goto L3
    L5:
        L r123 = ((K) this.f627l).f549a;
        z3.i r52 = (z3.i) ((ArrayDeque) r123.f558k).poll();
        AbstractC0911k r8 = ((X) r123.f557i).f597t;
        if (r52.f17149d.size() != r7.size()) goto L8;
        boolean r24 = true;
    L9:
        ArrayList r33 = r52.f17149d;
        D5.b.B(r24, "Mutations sent %d must equal results received %d", new Object[]{Integer.valueOf(r33.size()), Integer.valueOf(r7.size())});
        AbstractC1368c r9 = AbstractC1968g.f17069a;
    L11:
        if (r02 >= r33.size()) goto L13;
        r9 = r9.k(((z3.h) r33.get(r02)).f17143a, ((z3.j) r7.get(r02)).f17150a);
        r02 = r02 + 1;
        goto L11
    L13:
        G r03 = new G(r52, r6, r7, r8, r9, 8);
        v3.z r13 = ((v3.x) ((x2.i) r123.f552c).f16851b).b();
        r13.a("handleSuccessfulWrite");
        z3.i r25 = (z3.i) r03.f537b;
        r13.f(r25.f17146a, null);
        r13.j(r25.f17146a);
        C1944e r26 = r13.f16264a;
        r13.b((AbstractC1368c) r26.f16896a.h("Acknowledge batch", new D(10, r26, r03)), null);
        r123.c();
        return;
    L8:
        r24 = false;
        goto L9
    }

    @Override // B3.AbstractC0082g
    public final void g() {
        this.f596s = false;
        super.g();
    }

    @Override // B3.AbstractC0082g
    public final void h() {
        if (this.f596s == false) goto L6;
        j(Collections.emptyList());
        return;
    }

    public final void j(List r52) {
        D5.b.B(c(), "Writing mutations requires an opened stream", new Object[0]);
        D5.b.B(this.f596s, "Handshake must be complete before writing mutations", new Object[0]);
        x0 r02 = z0.z();
        Iterator r53 = r52.iterator();
    L4:
        if (r53.hasNext() == false) goto L6;
        z3.h r12 = (z3.h) r53.next();
        w0 r13 = this.f595r.j(r12);
        r02.f();
        z0.x((z0) r02.f10708b, r13);
        goto L4
    L6:
        AbstractC0911k r54 = this.f597t;
        r02.f();
        z0.w((z0) r02.f10708b, r54);
        i((z0) r02.b());
    }
}
