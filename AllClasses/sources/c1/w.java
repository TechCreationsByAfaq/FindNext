package c1;

import S.C0501x;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final int f9810a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9811b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9812c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9813d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9814e;

    public w(int r22) {
        if ((r22 & 1) == 0) goto L5;
        boolean r23 = false;
    L6:
        this(1, r23, true);
        return;
    L5:
        r23 = true;
        goto L6
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof w) == true) goto L8;
        return false;
    L8:
        w r53 = (w) r52;
        int r12 = r53.f9810a;
        if (this.f9810a == r12) goto L12;
        return false;
    L12:
        if (this.f9811b == r53.f9811b) goto L15;
        return false;
    L15:
        if (this.f9812c == r53.f9812c) goto L18;
        return false;
    L18:
        if (this.f9813d == r53.f9813d) goto L21;
        return false;
    L21:
        if (this.f9814e == r53.f9814e) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f9810a * 31;
        int r32 = 1231;
        if (this.f9811b == false) goto L5;
        int r12 = 1231;
    L6:
        int r03 = (r02 + r12) * 31;
        if (this.f9812c == false) goto L9;
        int r13 = 1231;
    L10:
        int r04 = (r03 + r13) * 31;
        if (this.f9813d == false) goto L13;
        int r14 = 1231;
    L14:
        int r05 = (r04 + r14) * 31;
        if (this.f9814e == true) goto L19;
        r32 = 1237;
    L19:
        return ((r05 + r32) * 31) + 1237;
    L13:
        r14 = 1237;
        goto L14
    L9:
        r13 = 1237;
        goto L10
    L5:
        r12 = 1237;
        goto L6
    }

    public w(int r22, boolean r32, boolean r42) {
        C0501x r02 = j.f9771a;
        if (r32 == true) goto L5;
        int r33 = 262152;
    L7:
        if (r22 != 2) goto L9;
        r33 = r33 | 8192;
    L9:
        if (r42 == true) goto L12;
        r33 = r33 | 512;
    L12:
        if (r22 != 1) goto L14;
        boolean r23 = true;
    L15:
        this.f9810a = r33;
        this.f9811b = r23;
        this.f9812c = true;
        this.f9813d = true;
        this.f9814e = true;
        return;
    L14:
        r23 = false;
        goto L15
    L5:
        r33 = 262144;
        goto L7
    }
}
