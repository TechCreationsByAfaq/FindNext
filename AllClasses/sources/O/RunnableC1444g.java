package o;

import android.view.View;

/* renamed from: o.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1444g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final C1440e f13792a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1448i f13793b;

    public RunnableC1444g(C1448i r12, C1440e r22) {
        this.f13793b = r12;
        this.f13792a = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1448i r02 = this.f13793b;
        n.l r12 = r02.f13822c;
        if (r12 == null) goto L7;
        n.j r22 = r12.f13524e;
        if (r22 == null) goto L7;
        r22.p(r12);
    L7:
        View r13 = (View) r02.f13827m;
        if (r13 != null) goto L10;
    L19:
        r02.f13840z = null;
        return;
    L10:
        if (r13.getWindowToken() == null) goto L19;
        C1440e r14 = this.f13792a;
        if (r14.b() == false) goto L15;
    L18:
        r02.f13838x = r14;
        goto L19
    L15:
        if (r14.f13588e == null) goto L19;
        r14.d(0, 0, false, false);
        goto L18
    }
}
