package androidx.datastore.preferences.protobuf;

import K.C0272m;

/* renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0669j {

    /* renamed from: a, reason: collision with root package name */
    public int f9256a;

    /* renamed from: b, reason: collision with root package name */
    public C0272m f9257b;

    public abstract void a(int r12);

    public abstract int b();

    public abstract boolean c();

    public abstract void d(int r12);

    public abstract int e(int r12);

    public abstract boolean f();

    public abstract C0666g g();

    public abstract double h();

    public abstract int i();

    public abstract int j();

    public abstract long k();

    public abstract float l();

    public abstract int m();

    public abstract long n();

    public abstract int o();

    public abstract long p();

    public abstract int q();

    public abstract long r();

    public abstract String s();

    public abstract String t();

    public abstract int u();

    public abstract int v();

    public abstract long w();

    public abstract boolean x(int r12);

    public final void y() {
    L2:
        int r02 = u();
        if (r02 == 0) goto L4;
        int r12 = this.f9256a;
        if (r12 >= 100) goto L11;
        this.f9256a = r12 + 1;
        this.f9256a--;
        if (x(r02) == true) goto L2;
        return;
    L11:
        throw new C0684z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
