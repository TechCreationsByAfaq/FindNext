package I;

import B3.RunnableC0079d;
import G.W;
import K.O;
import L5.D0;
import M0.I;
import android.os.CancellationSignal;
import m1.C1360h;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements CancellationSignal.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2897a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2898b;

    public /* synthetic */ r(Object r12, int r22) {
        this.f2897a = r22;
        this.f2898b = r12;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        switch(this.f2897a) {
            case 0: goto L22;
            case 1: goto L20;
            default: goto L4;
        };
    L4:
        C1360h r02 = (C1360h) this.f2898b;
        monitor-enter(r02);
    L10:
        th = move-exception;
        throw th;
    L7:
        if (r02.f13404e == false) goto L12;
        monitor-exit(r02);     // Catch: Throwable -> L10
        return;
    L12:
        r02.f13404e = true;     // Catch: Throwable -> L10
        monitor-exit(r02);     // Catch: Throwable -> L10
        r02.f13403d = null;
        r02.f13400a.removeUpdates(r02);
        RunnableC0079d r22 = r02.f13405f;
        if (r22 == null) goto L35;
        r02.f13402c.removeCallbacks(r22);
        r02.f13405f = null;
        return;
    L35:
        return;
    L20:
        ((D0) this.f2898b).cancel(null);
        return;
    L22:
        O r03 = (O) this.f2898b;
        if (r03 == null) goto L36;
        W r12 = r03.f3204d;
        if (r12 == null) goto L28;
        r12.e(I.f3712b);
    L28:
        W r04 = r03.f3204d;
        if (r04 == null) goto L37;
        r04.f(I.f3712b);
        return;
    L37:
        return;
    }
}
