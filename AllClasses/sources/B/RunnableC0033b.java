package B;

import S.InterfaceC0496t0;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;

/* renamed from: B.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0033b implements Q, InterfaceC0496t0, Runnable, Choreographer.FrameCallback {

    /* renamed from: l, reason: collision with root package name */
    public static long f326l;

    /* renamed from: a, reason: collision with root package name */
    public final View f327a;

    /* renamed from: b, reason: collision with root package name */
    public final U.d f328b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f329c;

    /* renamed from: d, reason: collision with root package name */
    public final Choreographer f330d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f331e;

    /* renamed from: f, reason: collision with root package name */
    public long f332f;

    public RunnableC0033b(View r52) {
        this.f327a = r52;
        this.f328b = new U.d(new N[16]);
        this.f330d = Choreographer.getInstance();
        if (f326l != 0) goto L13;
        Display r02 = r52.getDisplay();
        if (r52.isInEditMode() == true) goto L10;
        if (r02 == null) goto L10;
        float r53 = r02.getRefreshRate();
        if (r53 < 30.0f) goto L10;
    L11:
        f326l = (long) (1000000000 / r53);
        return;
    L10:
        r53 = 60.0f;
        goto L11
    }

    @Override // S.InterfaceC0496t0
    public final void a() {
        this.f331e = true;
    }

    @Override // S.InterfaceC0496t0
    public final void c() {
        this.f331e = false;
        this.f327a.removeCallbacks(this);
        this.f330d.removeFrameCallback(this);
    }

    @Override // B.Q
    public final void d(N r22) {
        this.f328b.b(r22);
        if (this.f329c == true) goto L6;
        this.f329c = true;
        this.f327a.post(this);
        return;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r22) {
        if (this.f331e == false) goto L6;
        this.f332f = r22;
        this.f327a.post(this);
        return;
    }

    @Override // java.lang.Runnable
    public final void run() {
        U.d r02 = this.f328b;
        if (r02.l() == false) goto L5;
    L25:
        this.f329c = false;
        return;
    L5:
        if (this.f329c == false) goto L25;
        if (this.f331e == false) goto L25;
        if (this.f327a.getWindowVisibility() != 0) goto L25;
        long r32 = this.f332f + f326l;
        C0032a r12 = new C0032a();
        r12.f325a = r32;
        boolean r33 = false;
    L13:
        if (r02.m() == false) goto L21;
        if (r33 == true) goto L21;
        if (r12.a() <= 0) goto L19;
        if (((N) r02.f6954a[0]).b(r12) == true) goto L19;
        r02.o(0);
    L19:
        r33 = true;
    L21:
        if (r33 == false) goto L23;
        this.f330d.postFrameCallback(this);
        return;
    L23:
        this.f329c = false;
    }

    @Override // S.InterfaceC0496t0
    public final void b() {
    }
}
