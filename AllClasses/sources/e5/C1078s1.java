package e5;

import java.io.InputStream;

/* renamed from: e5.s1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1078s1 extends InputStream implements c5.G {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC1032d f11811a;

    @Override // java.io.InputStream
    public final int available() {
        return this.f11811a.n();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11811a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int r12) {
        this.f11811a.c();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f11811a.d();
    }

    @Override // java.io.InputStream
    public final int read() {
        AbstractC1032d r02 = this.f11811a;
        if (r02.n() != 0) goto L7;
        return -1;
    L7:
        return r02.m();
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.f11811a.o();
    }

    @Override // java.io.InputStream
    public final long skip(long r42) {
        AbstractC1032d r02 = this.f11811a;
        int r43 = (int) Math.min(r02.n(), r42);
        r02.p(r43);
        return r43;
    }

    @Override // java.io.InputStream
    public final int read(byte[] r32, int r42, int r52) {
        AbstractC1032d r02 = this.f11811a;
        if (r02.n() != 0) goto L6;
        return -1;
    L6:
        int r53 = Math.min(r02.n(), r52);
        r02.k(r32, r42, r53);
        return r53;
    }
}
