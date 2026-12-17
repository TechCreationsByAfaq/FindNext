package e5;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;

/* renamed from: e5.t1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1081t1 extends AbstractC1032d {

    /* renamed from: a, reason: collision with root package name */
    public int f11812a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11813b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f11814c;

    /* renamed from: d, reason: collision with root package name */
    public int f11815d;

    public C1081t1(byte[] r52, int r6, int r7) {
        this.f11815d = -1;
        boolean r02 = false;
        if (r6 < 0) goto L5;
        boolean r22 = true;
    L6:
        v0.c.p("offset must be >= 0", r22);
        if (r7 < 0) goto L9;
        boolean r23 = true;
    L10:
        v0.c.p("length must be >= 0", r23);
        int r72 = r7 + r6;
        if (r72 > r52.length) goto L13;
        r02 = true;
    L13:
        v0.c.p("offset + length exceeds array boundary", r02);
        this.f11814c = r52;
        this.f11812a = r6;
        this.f11813b = r72;
        return;
    L9:
        r23 = false;
        goto L10
    L5:
        r22 = false;
        goto L6
    }

    @Override // e5.AbstractC1032d
    public final void c() {
        this.f11815d = this.f11812a;
    }

    @Override // e5.AbstractC1032d
    public final AbstractC1032d e(int r42) {
        b(r42);
        int r02 = this.f11812a;
        this.f11812a = r02 + r42;
        return new C1081t1(this.f11814c, r02, r42);
    }

    @Override // e5.AbstractC1032d
    public final void f(OutputStream r32, int r42) {
        b(r42);
        r32.write(this.f11814c, this.f11812a, r42);
        this.f11812a += r42;
    }

    @Override // e5.AbstractC1032d
    public final void h(ByteBuffer r42) {
        v0.c.t(r42, "dest");
        int r02 = r42.remaining();
        b(r02);
        r42.put(this.f11814c, this.f11812a, r02);
        this.f11812a += r02;
    }

    @Override // e5.AbstractC1032d
    public final void k(byte[] r32, int r42, int r52) {
        System.arraycopy(this.f11814c, this.f11812a, r32, r42, r52);
        this.f11812a += r52;
    }

    @Override // e5.AbstractC1032d
    public final int m() {
        b(1);
        int r02 = this.f11812a;
        this.f11812a = r02 + 1;
        return this.f11814c[r02] & 255;
    }

    @Override // e5.AbstractC1032d
    public final int n() {
        return this.f11813b - this.f11812a;
    }

    @Override // e5.AbstractC1032d
    public final void o() {
        int r02 = this.f11815d;
        if (r02 == (-1)) goto L7;
        this.f11812a = r02;
        return;
    L7:
        throw new InvalidMarkException();
    }

    @Override // e5.AbstractC1032d
    public final void p(int r22) {
        b(r22);
        this.f11812a += r22;
    }
}
