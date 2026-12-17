package A;

import M0.C0322a;
import android.graphics.Matrix;
import android.graphics.Path;
import k0.C1243c;
import l0.C1281i;
import o5.C1514n;

/* loaded from: classes.dex */
public final class X extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f85b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f86c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87d;

    public X(int r22, B0.O r32, int r42) {
        this.f84a = 2;
        this.f86c = r22;
        this.f85b = r32;
        this.f87d = r42;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r6) {
        switch(this.f84a) {
            case 0: goto L24;
            case 1: goto L22;
            case 2: goto L20;
            case 3: goto L18;
            default: goto L4;
        };
    L4:
        M0.p r62 = (M0.p) r6;
        C0322a r02 = r62.f3770a;
        int r12 = r62.b(this.f86c);
        int r22 = r62.b(this.f87d);
        CharSequence r32 = r02.f3725e;
        if (r12 < 0) goto L17;
        if (r12 > r22) goto L17;
        if (r22 > r32.length()) goto L17;
        Path r33 = new Path();
        N0.y r03 = r02.f3724d;
        r03.f4111e.getSelectionPath(r12, r22, r33);
        int r04 = r03.g;
        if (r04 != 0) goto L12;
    L14:
        long r05 = I2.b.j(0.0f, r62.f3775f);
        Matrix r63 = new Matrix();
        r63.setTranslate(C1243c.d(r05), C1243c.e(r05));
        r33.transform(r63);
        C1281i r64 = (C1281i) this.f85b;
        r64.f13051a.addPath(r33, C1243c.d(0), C1243c.e(0));
        return C1514n.f14137a;
    L12:
        if (r33.isEmpty() == true) goto L14;
        r33.offset(0.0f, r04);
    L17:
        throw new IllegalArgumentException(("start(" + r12 + ") or end(" + r22 + ") is out of range [0.." + r32.length() + "], or start > end!").toString());
    L18:
        B0.N.g((B0.N) r6, (B0.O) this.f85b, this.f86c, this.f87d);
        return C1514n.f14137a;
    L20:
        B0.O r06 = (B0.O) this.f85b;
        int r13 = r06.f423a;
        int r14 = D5.b.M((this.f86c - r13) / 2.0f);
        int r34 = r06.f424b;
        B0.N.d((B0.N) r6, r06, r14, D5.b.M((this.f87d - r34) / 2.0f));
        return C1514n.f14137a;
    L22:
        B0.N.d((B0.N) r6, (B0.O) this.f85b, -this.f86c, -this.f87d);
        return C1514n.f14137a;
    L24:
        B0.N.d((B0.N) r6, (B0.O) this.f85b, this.f86c, this.f87d);
        return C1514n.f14137a;
    }

    public /* synthetic */ X(Object r12, int r22, int r32, int r42) {
        this.f84a = r42;
        this.f85b = r12;
        this.f86c = r22;
        this.f87d = r32;
        super(1);
    }
}
