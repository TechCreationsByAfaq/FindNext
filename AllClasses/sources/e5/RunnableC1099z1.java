package e5;

import B3.C0092q;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Future;

/* renamed from: e5.z1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1099z1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Collection f11863a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L1 f11864b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Future f11865c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Future f11866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ G0 f11867e;

    public RunnableC1099z1(G0 r12, Collection r22, L1 r32, Future r42, Future r52) {
        this.f11867e = r12;
        this.f11863a = r22;
        this.f11864b = r32;
        this.f11865c = r42;
        this.f11866d = r52;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator r02 = this.f11863a.iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        L1 r12 = (L1) r02.next();
        if (r12 == this.f11864b) goto L4;
        r12.f11334a.i(G0.f11253G);
        goto L4
    L8:
        Future r03 = this.f11865c;
        if (r03 == null) goto L11;
        r03.cancel(false);
    L11:
        Future r04 = this.f11866d;
        if (r04 == null) goto L14;
        r04.cancel(false);
    L14:
        G0 r05 = this.f11867e;
        C0092q r13 = ((R0) r05.f11258D.f11133a).f11414I;
        Object r22 = r13.f649c;
        monitor-enter(r22);
        ((HashSet) r13.f648b).remove(r05);     // Catch: Throwable -> L19
        if (((HashSet) r13.f648b).isEmpty() == false) goto L21;
        c5.j0 r06 = (c5.j0) r13.f650d;     // Catch: Throwable -> L19
        r13.f648b = new HashSet();     // Catch: Throwable -> L19
    L22:
        monitor-exit(r22);     // Catch: Throwable -> L19
        if (r06 == null) goto L35;
        ((R0) r13.f651e).f11413H.f(r06);
        return;
    L35:
        return;
    L21:
        r06 = null;
    L19:
        th = move-exception;
        throw th;
    }
}
