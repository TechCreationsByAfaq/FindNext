package com.google.protobuf;

import K.C0272m;

/* renamed from: com.google.protobuf.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0919o {

    /* renamed from: a, reason: collision with root package name */
    public int f10852a;

    /* renamed from: b, reason: collision with root package name */
    public int f10853b;

    /* renamed from: c, reason: collision with root package name */
    public C0272m f10854c;

    public AbstractC0919o() {
        this.f10853b = 100;
    }

    public static int b(int r12) {
        int r02 = r12 >>> 1;
        return (-(r12 & 1)) ^ r02;
    }

    public static long c(long r42) {
        long r02 = r42 >>> 1;
        return (-(r42 & 1)) ^ r02;
    }

    public static C0913l f(byte[] r12, int r22, int r32, boolean r42) {
        C0913l r02 = new C0913l(r12, r22, r32, r42);
        r02.h(r32);     // Catch: M -> L5
        return r02;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public abstract boolean A(int r12);

    public final void B() {
    L2:
        int r02 = x();
        if (r02 == 0) goto L4;
        int r12 = this.f10852a;
        if (r12 >= this.f10853b) goto L11;
        this.f10852a = r12 + 1;
        this.f10852a--;
        if (A(r02) == true) goto L2;
        return;
    L11:
        throw new M("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public abstract void a(int r12);

    public abstract int d();

    public abstract boolean e();

    public abstract void g(int r12);

    public abstract int h(int r12);

    public abstract boolean i();

    public abstract C0909j j();

    public abstract double k();

    public abstract int l();

    public abstract int m();

    public abstract long n();

    public abstract float o();

    public abstract int p();

    public abstract long q();

    public abstract int r();

    public abstract long s();

    public abstract int t();

    public abstract long u();

    public abstract String v();

    public abstract String w();

    public abstract int x();

    public abstract int y();

    public abstract long z();
}
