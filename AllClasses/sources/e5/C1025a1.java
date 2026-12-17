package e5;

import c5.AbstractC0819g;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: e5.a1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1025a1 extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    public final int f11570a;

    /* renamed from: b, reason: collision with root package name */
    public final c2 f11571b;

    /* renamed from: c, reason: collision with root package name */
    public long f11572c;

    /* renamed from: d, reason: collision with root package name */
    public long f11573d;

    /* renamed from: e, reason: collision with root package name */
    public long f11574e;

    public C1025a1(InputStream r32, int r42, c2 r52) {
        super(r32);
        this.f11574e = -1;
        this.f11570a = r42;
        this.f11571b = r52;
    }

    public final void b() {
        long r02 = this.f11573d;
        long r22 = this.f11572c;
        if (r02 <= r22) goto L10;
        long r03 = r02 - r22;
        AbstractC0819g[] r23 = this.f11571b.f11625a;
        int r32 = r23.length;
        int r42 = 0;
    L5:
        if (r42 >= r32) goto L7;
        r23[r42].f(r03);
        r42 = r42 + 1;
        goto L5
    L7:
        this.f11572c = this.f11573d;
        return;
    }

    public final void c() {
        long r02 = this.f11573d;
        int r22 = this.f11570a;
        if (r02 > r22) goto L6;
        return;
    L6:
        throw new c5.l0(c5.j0.f9989k.g("Decompressed gRPC message exceeds maximum size " + r22));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int r32) {
        monitor-enter(this);
        ((FilterInputStream) this).in.mark(r32);     // Catch: Throwable -> L6
        this.f11574e = this.f11573d;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int r02 = ((FilterInputStream) this).in.read();
        if (r02 == (-1)) goto L5;
        this.f11573d++;
    L5:
        c();
        b();
        return r02;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (((FilterInputStream) this).in.markSupported() == false) goto L15;
        if (this.f11574e == (-1)) goto L13;
        ((FilterInputStream) this).in.reset();     // Catch: Throwable -> L10
        this.f11573d = this.f11574e;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L13:
        throw new IOException("Mark not set");     // Catch: Throwable -> L10
    L15:
        throw new IOException("Mark not supported");     // Catch: Throwable -> L10
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long r32) {
        long r33 = ((FilterInputStream) this).in.skip(r32);
        this.f11573d += r33;
        c();
        b();
        return r33;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] r32, int r42, int r52) {
        int r33 = ((FilterInputStream) this).in.read(r32, r42, r52);
        if (r33 == (-1)) goto L5;
        this.f11573d += r33;
    L5:
        c();
        b();
        return r33;
    }
}
