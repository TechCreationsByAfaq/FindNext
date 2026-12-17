package h5;

import java.util.Arrays;

/* renamed from: h5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1147d {

    /* renamed from: a, reason: collision with root package name */
    public final Y5.g f12269a;

    /* renamed from: b, reason: collision with root package name */
    public C1145b[] f12270b;

    /* renamed from: c, reason: collision with root package name */
    public int f12271c;

    /* renamed from: d, reason: collision with root package name */
    public int f12272d;

    /* renamed from: e, reason: collision with root package name */
    public int f12273e;

    public C1147d(Y5.g r22) {
        this.f12270b = new C1145b[8];
        this.f12272d = 7;
        this.f12269a = r22;
    }

    public final void a(C1145b r8) {
        int r02 = r8.f12261c;
        if (r02 <= 4096) goto L6;
        Arrays.fill(this.f12270b, null);
        this.f12272d = this.f12270b.length - 1;
        this.f12271c = 0;
        this.f12273e = 0;
        return;
    L6:
        int r32 = (this.f12273e + r02) - 4096;
        if (r32 <= 0) goto L14;
        int r22 = this.f12270b.length - 1;
        int r42 = 0;
    L9:
        int r52 = this.f12272d;
        if (r22 < r52) goto L13;
        if (r32 <= 0) goto L13;
        int r53 = this.f12270b[r22].f12261c;
        r32 = r32 - r53;
        this.f12273e -= r53;
        this.f12271c--;
        r42 = r42 + 1;
        r22 = r22 - 1;
    L13:
        C1145b[] r23 = this.f12270b;
        int r54 = r52 + 1;
        System.arraycopy(r23, r54, r23, r54 + r42, this.f12271c);
        this.f12272d += r42;
    L14:
        int r24 = this.f12271c + 1;
        C1145b[] r33 = this.f12270b;
        if (r24 <= r33.length) goto L17;
        C1145b[] r25 = new C1145b[r33.length * 2];
        System.arraycopy(r33, 0, r25, r33.length, r33.length);
        this.f12272d = this.f12270b.length - 1;
        this.f12270b = r25;
    L17:
        int r12 = this.f12272d;
        this.f12272d = r12 - 1;
        this.f12270b[r12] = r8;
        this.f12271c++;
        this.f12273e += r02;
    }

    public final void b(Y5.j r42) {
        c(r42.c(), 127, 0);
        this.f12269a.E(r42);
    }

    public final void c(int r22, int r32, int r42) {
        Y5.g r02 = this.f12269a;
        if (r22 >= r32) goto L6;
        r02.H(r22 | r42);
        return;
    L6:
        r02.H(r42 | r32);
        int r23 = r22 - r32;
    L8:
        if (r23 < 128) goto L10;
        r02.H(128 | (r23 & 127));
        r23 = r23 >>> 7;
        goto L8
    L10:
        r02.H(r23);
    }
}
