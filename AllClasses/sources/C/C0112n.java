package C;

import e0.C0997h;
import e0.InterfaceC0992c;
import java.util.List;
import x.EnumC1865P;

/* renamed from: C.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0112n {

    /* renamed from: a, reason: collision with root package name */
    public final int f834a;

    /* renamed from: b, reason: collision with root package name */
    public final List f835b;

    /* renamed from: c, reason: collision with root package name */
    public final long f836c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f837d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0992c f838e;

    /* renamed from: f, reason: collision with root package name */
    public final C0997h f839f;
    public final Y0.k g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f840h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f841i;
    public final int j;

    /* renamed from: k, reason: collision with root package name */
    public final int[] f842k;

    /* renamed from: l, reason: collision with root package name */
    public int f843l;

    /* renamed from: m, reason: collision with root package name */
    public int f844m;

    public C0112n(int r12, int r22, List r32, long r42, Object r6, EnumC1865P r7, InterfaceC0992c r8, C0997h r9, Y0.k r10, boolean r11) {
        this.f834a = r12;
        this.f835b = r32;
        this.f836c = r42;
        this.f837d = r6;
        this.f838e = r8;
        this.f839f = r9;
        this.g = r10;
        this.f840h = r11;
        int r23 = 0;
        if (r7 != EnumC1865P.f16471a) goto L5;
        boolean r13 = true;
    L6:
        this.f841i = r13;
        int r14 = r32.size();
        int r43 = 0;
    L7:
        if (r23 >= r14) goto L13;
        B0.O r52 = (B0.O) r32.get(r23);
        if (this.f841i == true) goto L11;
        int r53 = r52.f424b;
    L12:
        r43 = Math.max(r43, r53);
        r23 = r23 + 1;
        goto L7
    L11:
        r53 = r52.f423a;
        goto L12
    L13:
        this.j = r43;
        this.f842k = new int[this.f835b.size() * 2];
        this.f844m = Integer.MIN_VALUE;
        return;
    L5:
        r13 = false;
        goto L6
    }

    public final void a(int r7) {
        this.f843l += r7;
        int[] r02 = this.f842k;
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L13;
        boolean r32 = this.f841i;
        if (r32 == true) goto L7;
    L8:
        if (r32 == true) goto L12;
        if ((r22 % 2) != 0) goto L12;
    L11:
        r02[r22] = r02[r22] + r7;
    L12:
        r22 = r22 + 1;
        goto L3
    L7:
        if ((r22 % 2) == 1) goto L11;
    }

    public final void b(int r11, int r12, int r13) {
        this.f843l = r11;
        boolean r02 = this.f841i;
        if (r02 == false) goto L5;
        int r14 = r13;
    L6:
        this.f844m = r14;
        List r15 = this.f835b;
        int r22 = r15.size();
        int r32 = 0;
    L7:
        if (r32 >= r22) goto L22;
        B0.O r42 = (B0.O) r15.get(r32);
        int r52 = r32 * 2;
        int[] r6 = this.f842k;
        if (r02 == false) goto L16;
        InterfaceC0992c r7 = this.f838e;
        if (r7 == null) goto L15;
        r6[r52] = r7.a(r42.f423a, r12, this.g);
        r6[r52 + 1] = r11;
        int r43 = r42.f424b;
    L13:
        r11 = r11 + r43;
        r32 = r32 + 1;
        goto L7
    L15:
        throw new IllegalArgumentException("null horizontalAlignment");
    L16:
        r6[r52] = r11;
        int r53 = r52 + 1;
        C0997h r72 = this.f839f;
        if (r72 == null) goto L21;
        r6[r53] = r72.a(r42.f424b, r13);
        r43 = r42.f423a;
        goto L13
    L21:
        throw new IllegalArgumentException("null verticalAlignment");
    L22:
        return;
    L5:
        r14 = r12;
        goto L6
    }
}
