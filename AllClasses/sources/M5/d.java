package M5;

import B3.RunnableC0081f;
import D3.m;
import L5.A;
import L5.AbstractC0321z;
import L5.C0309n;
import L5.I0;
import L5.InterfaceC0302j0;
import L5.K;
import L5.P;
import L5.S;
import L5.z0;
import Q5.n;
import S0.r;
import android.os.Handler;
import android.os.Looper;
import d4.AbstractC0984a;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.l;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class d extends AbstractC0321z implements K {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f4065a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4066b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4067c;

    /* renamed from: d, reason: collision with root package name */
    public final d f4068d;

    public d(Handler r22, String r32, boolean r42) {
        this.f4065a = r22;
        this.f4066b = r32;
        this.f4067c = r42;
        if (r42 == false) goto L5;
        d r43 = this;
    L6:
        this.f4068d = r43;
        return;
    L5:
        r43 = new d(r22, r32, true);
        goto L6
    }

    @Override // L5.K
    public final void c(long r42, C0309n r6) {
        RunnableC0081f r02 = new RunnableC0081f(7, r6, this);
        long r43 = AbstractC0984a.t(r42, 4611686018427387903L);
        if (this.f4065a.postDelayed(r02, r43) == false) goto L5;
        r6.u(new m(1, this, r02));
        return;
    L5:
        e(r6.f3620e, r02);
    }

    @Override // L5.K
    public final S d(long r32, final I0 r52, InterfaceC1696j r6) {
        long r33 = AbstractC0984a.t(r32, 4611686018427387903L);
        if (this.f4065a.postDelayed(r52, r33) == true) goto L5;
        e(r6, r52);
        return z0.f3654a;
    L5:
        return new c(this, r52);
    }

    @Override // L5.AbstractC0321z
    public final void dispatch(InterfaceC1696j r22, Runnable r32) {
        if (this.f4065a.post(r32) == true) goto L6;
        e(r22, r32);
        return;
    }

    public final void e(InterfaceC1696j r42, Runnable r52) {
        CancellationException r02 = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        InterfaceC0302j0 r12 = (InterfaceC0302j0) r42.get(A.f3530b);
        if (r12 == null) goto L5;
        r12.cancel(r02);
    L5:
        S5.e r03 = P.f3565a;
        S5.d.f6792a.dispatch(r42, r52);
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof d) == false) goto L9;
        d r33 = (d) r32;
        if (r33.f4065a != this.f4065a) goto L9;
        if (r33.f4067c != this.f4067c) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        int r02 = System.identityHashCode(this.f4065a);
        if (this.f4067c == false) goto L5;
        int r12 = 1231;
    L7:
        return r02 ^ r12;
    L5:
        r12 = 1237;
        goto L7
    }

    @Override // L5.AbstractC0321z
    public final boolean isDispatchNeeded(InterfaceC1696j r22) {
        if (this.f4067c == true) goto L5;
    L8:
        return true;
    L5:
        if (l.c(Looper.myLooper(), this.f4065a.getLooper()) == false) goto L8;
        return false;
    }

    @Override // L5.AbstractC0321z
    public AbstractC0321z limitedParallelism(int r12, String r22) {
        Q5.a.a(r12);
        if (r22 == null) goto L6;
        return new n(this, r22);
    L6:
        return this;
    }

    @Override // L5.AbstractC0321z
    public final String toString() {
        S5.e r02 = P.f3565a;
        d r03 = Q5.m.f5990a;
        if (this != r03) goto L20;
        String r04 = "Dispatchers.Main";
    L12:
        if (r04 != null) goto L22;
        String r05 = this.f4066b;
        if (r05 != null) goto L17;
        r05 = this.f4065a.toString();
    L17:
        if (this.f4067c == true) goto L19;
        return r05;
    L19:
        return r.q(r05, ".immediate");
    L22:
        return r04;
    L20:
        d r06 = r03.f4068d;     // Catch: UnsupportedOperationException -> L8
    L9:
        if (this != r06) goto L11;
        r04 = "Dispatchers.Main.immediate";
        goto L12
    L11:
        r04 = null;
    L8:
        r06 = null;
        goto L9
    }

    public d(Handler r32) {
        this(r32, null, false);
    }
}
