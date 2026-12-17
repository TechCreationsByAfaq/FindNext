package a2;

import C.C0102d;
import S.C0480l;
import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class O2 implements B5.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B5.a f7930a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0102d f7931b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q5.c f7932c;

    public O2(B5.a r12, C0102d r22, Q5.c r32) {
        this.f7930a = r12;
        this.f7931b = r22;
        this.f7932c = r32;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B5.g
    public final Object a(Object r6, Comparable r7, Object r8, Object r9) {
        final int r72 = ((Number) r7).intValue();
        C0488p r82 = (C0488p) r8;
        int r92 = ((Number) r9).intValue();
        kotlin.jvm.internal.l.g((C.F) r6, "$this$HorizontalPager");
        r82.T(1611609178);
        final C0102d r62 = this.f7931b;
        boolean r02 = r82.f(r62);
        if (((r92 & 112) ^ 48) <= 32) goto L7;
        if (r82.d(r72) == false) goto L7;
    L8:
        boolean r12 = true;
    L10:
        boolean r03 = r02 | r12;
        final B5.a r13 = this.f7930a;
        boolean r04 = r03 | r82.f(r13);
        final Q5.c r32 = this.f7932c;
        boolean r05 = r04 | r82.h(r32);
        Object r42 = r82.I();
        if (r05 == false) goto L13;
    L14:
        r42 = new M2(r62, r72, r13, r32);
        r82.c0(r42);
    L15:
        r82.p(false);
        W2.d(r72, r13, (B5.a) r42, r82, (r92 >> 3) & 14);
        return C1514n.f14137a;
    L13:
        if (r42 != C0480l.f6456a) goto L15;
    L7:
        if ((r92 & 48) == 32) goto L8;
        r12 = false;
        goto L10
    }
}
