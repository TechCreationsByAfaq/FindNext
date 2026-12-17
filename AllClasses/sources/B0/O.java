package B0;

import d4.AbstractC0984a;

/* loaded from: classes.dex */
public abstract class O {

    /* renamed from: a, reason: collision with root package name */
    public int f423a;

    /* renamed from: b, reason: collision with root package name */
    public int f424b;

    /* renamed from: c, reason: collision with root package name */
    public long f425c;

    /* renamed from: d, reason: collision with root package name */
    public long f426d;

    /* renamed from: e, reason: collision with root package name */
    public long f427e;

    public O() {
        this.f425c = I2.b.g(0, 0);
        this.f426d = Q.f431a;
        this.f427e = 0;
    }

    public abstract int V(C0062l r12);

    public int X() {
        return (int) (this.f425c & 4294967295L);
    }

    public int Y() {
        return (int) (this.f425c >> 32);
    }

    public final void Z() {
        this.f423a = AbstractC0984a.w((int) (this.f425c >> 32), Y0.a.j(this.f426d), Y0.a.h(this.f426d));
        int r02 = AbstractC0984a.w((int) (this.f425c & 4294967295L), Y0.a.i(this.f426d), Y0.a.g(this.f426d));
        this.f424b = r02;
        int r12 = this.f423a;
        long r52 = this.f425c;
        this.f427e = D5.b.a((r12 - ((int) (r52 >> 32))) / 2, (r02 - ((int) (r52 & 4294967295L))) / 2);
    }

    public abstract void a0(long r12, float r32, B5.c r42);

    public final void b0(long r32) {
        if (Y0.j.a(this.f425c, r32) == true) goto L6;
        this.f425c = r32;
        Z();
        return;
    }

    public final void d0(long r32) {
        if (Y0.a.b(this.f426d, r32) == true) goto L6;
        this.f426d = r32;
        Z();
        return;
    }

    public /* synthetic */ Object j() {
        return null;
    }
}
