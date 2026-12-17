package E0;

import L5.AbstractC0321z;
import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import o5.C1511k;
import p5.C1543i;
import s5.InterfaceC1696j;

/* renamed from: E0.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0199l0 extends AbstractC0321z {

    /* renamed from: p, reason: collision with root package name */
    public static final C1511k f2058p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final C0195j0 f2059q = null;

    /* renamed from: a, reason: collision with root package name */
    public final Choreographer f2060a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f2061b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2062c;

    /* renamed from: d, reason: collision with root package name */
    public final C1543i f2063d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f2064e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f2065f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f2066l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2067m;

    /* renamed from: n, reason: collision with root package name */
    public final ChoreographerFrameCallbackC0197k0 f2068n;

    /* renamed from: o, reason: collision with root package name */
    public final C0203n0 f2069o;

    static {
        f2058p = I2.b.L(Z.f1981m);
        f2059q = new C0195j0(0);
    }

    public C0199l0(Choreographer r12, Handler r22) {
        this.f2060a = r12;
        this.f2061b = r22;
        this.f2062c = new Object();
        this.f2063d = new C1543i();
        this.f2064e = new ArrayList();
        this.f2065f = new ArrayList();
        this.f2068n = new ChoreographerFrameCallbackC0197k0(this);
        this.f2069o = new C0203n0(r12, this);
    }

    public static final void e(C0199l0 r22) {
    L2:
        Runnable r02 = r22.f();
    L3:
        if (r02 == null) goto L5;
        r02.run();
        r02 = r22.f();
        goto L3
    L5:
        Object r03 = r22.f2062c;
        monitor-enter(r03);
        if (r22.f2063d.isEmpty() == false) goto L13;
        boolean r12 = false;
        r22.f2066l = false;     // Catch: Throwable -> L11
    L14:
        monitor-exit(r03);
        if (r12 == true) goto L2;
        return;
    L13:
        r12 = true;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // L5.AbstractC0321z
    public final void dispatch(InterfaceC1696j r32, Runnable r42) {
        Object r33 = this.f2062c;
        monitor-enter(r33);
        this.f2063d.addLast(r42);     // Catch: Throwable -> L10
        if (this.f2066l == true) goto L12;
        this.f2066l = true;     // Catch: Throwable -> L10
        this.f2061b.post(this.f2068n);     // Catch: Throwable -> L10
        if (this.f2067m == true) goto L12;
        this.f2067m = true;     // Catch: Throwable -> L10
        this.f2060a.postFrameCallback(this.f2068n);     // Catch: Throwable -> L10
    L12:
        monitor-exit(r33);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final Runnable f() {
        Object r02 = this.f2062c;
        monitor-enter(r02);
        C1543i r12 = this.f2063d;     // Catch: Throwable -> L11
        if (r12.isEmpty() == false) goto L7;
        Object r13 = null;
    L8:
        Runnable r14 = (Runnable) r13;     // Catch: Throwable -> L11
        monitor-exit(r02);
        return r14;
    L7:
        r13 = r12.removeFirst();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
