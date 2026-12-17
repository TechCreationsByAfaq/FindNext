package i4;

import S0.r;

/* renamed from: i4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1209a {
    public static final C1209a g = null;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f12612a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f12613b;

    /* renamed from: c, reason: collision with root package name */
    public final C1210b f12614c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12615d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12616e;

    /* renamed from: f, reason: collision with root package name */
    public final int f12617f;

    static {
        new C1209a(4201, 4096, 1);
        new C1209a(1033, 1024, 1);
        new C1209a(67, 64, 1);
        new C1209a(19, 16, 1);
        g = new C1209a(285, 256, 0);
        new C1209a(301, 256, 1);
    }

    public C1209a(int r52, int r6, int r7) {
        this.f12616e = r52;
        this.f12615d = r6;
        this.f12617f = r7;
        this.f12612a = new int[r6];
        this.f12613b = new int[r6];
        int r22 = 1;
        int r12 = 0;
    L3:
        if (r12 >= r6) goto L8;
        this.f12612a[r12] = r22;
        r22 = r22 * 2;
        if (r22 < r6) goto L7;
        r22 = (r22 ^ r52) & (r6 - 1);
    L7:
        r12 = r12 + 1;
        goto L3
    L8:
        int r53 = 0;
    L10:
        if (r53 >= (r6 - 1)) goto L12;
        this.f12613b[this.f12612a[r53]] = r53;
        r53 = r53 + 1;
        goto L10
    L12:
        this.f12614c = new C1210b(this, new int[]{0});
    }

    public final int a(int r22, int r32) {
        if (r22 == 0) goto L7;
        if (r32 == 0) goto L9;
        int[] r02 = this.f12613b;
        return this.f12612a[(r02[r22] + r02[r32]) % (this.f12615d - 1)];
    L9:
        return 0;
    L7:
        return 0;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("GF(0x");
        r02.append(Integer.toHexString(this.f12616e));
        r02.append(',');
        return r.t(r02, this.f12615d, ')');
    }
}
