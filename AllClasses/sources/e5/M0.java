package e5;

import B3.C0092q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class M0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11340a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0 f11341b;

    public /* synthetic */ M0(O0 r12, int r22) {
        this.f11340a = r22;
        this.f11341b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11340a) {
            case 0: goto L28;
            case 1: goto L7;
            default: goto L4;
        };
    L4:
        this.f11341b.g.C();
        return;
    L28:
        O0 r02 = this.f11341b;
        if (r02.g.f11410E != null) goto L39;
        AtomicReference r12 = r02.f11376d;
        if (r12.get() != R0.f11404m0) goto L33;
        r12.set(null);
    L33:
        r02.g.f11414I.H(R0.f11401j0);
        return;
    L39:
        return;
    L7:
        if (this.f11341b.f11376d.get() != R0.f11404m0) goto L9;
        this.f11341b.f11376d.set(null);
    L9:
        LinkedHashSet r03 = this.f11341b.g.f11410E;
        if (r03 == null) goto L15;
        Iterator r04 = r03.iterator();
    L13:
        if (r04.hasNext() == false) goto L15;
        ((N0) r04.next()).a("Channel is forcefully shutdown", null);
    L15:
        C0092q r05 = this.f11341b.g.f11414I;
        c5.j0 r13 = R0.f11400i0;
        r05.H(r13);
        Object r22 = r05.f649c;
        monitor-enter(r22);
        ArrayList r32 = new ArrayList((HashSet) r05.f648b);     // Catch: Throwable -> L25
        monitor-exit(r22);     // Catch: Throwable -> L25
        Iterator r23 = r32.iterator();
    L21:
        if (r23.hasNext() == false) goto L23;
        ((InterfaceC1079t) r23.next()).i(r13);
        goto L21
    L23:
        ((R0) r05.f651e).f11413H.a(r13);
        return;
    L25:
        th = move-exception;
        throw th;
    }
}
