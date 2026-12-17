package r0;

import java.util.List;
import l0.AbstractC1288p;
import l0.M;

/* renamed from: r0.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1622J extends AbstractC1620H {

    /* renamed from: a, reason: collision with root package name */
    public final String f15127a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f15128b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15129c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC1288p f15130d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15131e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC1288p f15132f;

    /* renamed from: l, reason: collision with root package name */
    public final float f15133l;

    /* renamed from: m, reason: collision with root package name */
    public final float f15134m;

    /* renamed from: n, reason: collision with root package name */
    public final int f15135n;

    /* renamed from: o, reason: collision with root package name */
    public final int f15136o;

    /* renamed from: p, reason: collision with root package name */
    public final float f15137p;

    /* renamed from: q, reason: collision with root package name */
    public final float f15138q;

    /* renamed from: r, reason: collision with root package name */
    public final float f15139r;

    /* renamed from: s, reason: collision with root package name */
    public final float f15140s;

    public C1622J(String r12, List r22, int r32, AbstractC1288p r42, float r52, AbstractC1288p r6, float r7, float r8, int r9, int r10, float r11, float r122, float r13, float r14) {
        this.f15127a = r12;
        this.f15128b = r22;
        this.f15129c = r32;
        this.f15130d = r42;
        this.f15131e = r52;
        this.f15132f = r6;
        this.f15133l = r7;
        this.f15134m = r8;
        this.f15135n = r9;
        this.f15136o = r10;
        this.f15137p = r11;
        this.f15138q = r122;
        this.f15139r = r13;
        this.f15140s = r14;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L45:
        return false;
    L8:
        if (C1622J.class != r52.getClass()) goto L45;
        C1622J r53 = (C1622J) r52;
        if (this.f15127a.equals(r53.f15127a) == true) goto L14;
        return false;
    L14:
        if (kotlin.jvm.internal.l.c(this.f15130d, r53.f15130d) == true) goto L17;
        return false;
    L17:
        if (this.f15131e != r53.f15131e) goto L45;
        if (kotlin.jvm.internal.l.c(this.f15132f, r53.f15132f) == true) goto L22;
        return false;
    L22:
        if (this.f15133l != r53.f15133l) goto L45;
        if (this.f15134m != r53.f15134m) goto L45;
        if (M.r(this.f15135n, r53.f15135n) == true) goto L29;
        return false;
    L29:
        if (M.s(this.f15136o, r53.f15136o) == true) goto L32;
        return false;
    L32:
        if (this.f15137p != r53.f15137p) goto L45;
        if (this.f15138q != r53.f15138q) goto L45;
        if (this.f15139r != r53.f15139r) goto L45;
        if (this.f15140s != r53.f15140s) goto L45;
        if (this.f15129c != r53.f15129c) goto L45;
        if (kotlin.jvm.internal.l.c(this.f15128b, r53.f15128b) == true) goto L44;
        return false;
    L44:
        return true;
    }

    public final int hashCode() {
        int r22 = (this.f15128b.hashCode() + (this.f15127a.hashCode() * 31)) * 31;
        int r02 = 0;
        AbstractC1288p r32 = this.f15130d;
        if (r32 == null) goto L5;
        int r33 = r32.hashCode();
    L6:
        int r23 = f5.f.o(this.f15131e, (r22 + r33) * 31, 31);
        AbstractC1288p r34 = this.f15132f;
        if (r34 == null) goto L10;
        r02 = r34.hashCode();
    L10:
        return f5.f.o(this.f15140s, f5.f.o(this.f15139r, f5.f.o(this.f15138q, f5.f.o(this.f15137p, (((f5.f.o(this.f15134m, f5.f.o(this.f15133l, (r23 + r02) * 31, 31), 31) + this.f15135n) * 31) + this.f15136o) * 31, 31), 31), 31), 31) + this.f15129c;
    L5:
        r33 = 0;
        goto L6
    }
}
