package androidx.lifecycle;

import B3.RunnableC0079d;
import android.os.Handler;

/* loaded from: classes.dex */
public final class F implements InterfaceC0703t {

    /* renamed from: n, reason: collision with root package name */
    public static final F f9317n = null;

    /* renamed from: a, reason: collision with root package name */
    public int f9318a;

    /* renamed from: b, reason: collision with root package name */
    public int f9319b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9320c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9321d;

    /* renamed from: e, reason: collision with root package name */
    public Handler f9322e;

    /* renamed from: f, reason: collision with root package name */
    public final C0705v f9323f;

    /* renamed from: l, reason: collision with root package name */
    public final RunnableC0079d f9324l;

    /* renamed from: m, reason: collision with root package name */
    public final C2.f f9325m;

    static {
        f9317n = new F();
    }

    public F() {
        this.f9320c = true;
        this.f9321d = true;
        this.f9323f = new C0705v(this);
        this.f9324l = new RunnableC0079d(this, 13);
        this.f9325m = new C2.f(this, 9);
    }

    public final void c() {
        int r02 = this.f9319b + 1;
        this.f9319b = r02;
        if (r02 == 1) goto L5;
        return;
    L5:
        if (this.f9320c == false) goto L7;
        this.f9323f.d(EnumC0698n.ON_RESUME);
        this.f9320c = false;
        return;
    L7:
        Handler r03 = this.f9322e;
        kotlin.jvm.internal.l.d(r03);
        r03.removeCallbacks(this.f9324l);
    }

    @Override // androidx.lifecycle.InterfaceC0703t
    public final C0705v h() {
        return this.f9323f;
    }
}
