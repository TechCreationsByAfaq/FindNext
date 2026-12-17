package u;

import A.C0016j;
import S.C0464d;
import S.C0467e0;
import S.C0480l;
import S.C0481l0;
import S.C0488p;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final U.d f15624a;

    /* renamed from: b, reason: collision with root package name */
    public final C0467e0 f15625b;

    /* renamed from: c, reason: collision with root package name */
    public long f15626c;

    /* renamed from: d, reason: collision with root package name */
    public final C0467e0 f15627d;

    public J() {
        this.f15624a = new U.d(new G[16]);
        Boolean r02 = Boolean.FALSE;
        S.Q r12 = S.Q.f6396f;
        this.f15625b = C0464d.M(r02, r12);
        this.f15626c = Long.MIN_VALUE;
        this.f15627d = C0464d.M(Boolean.TRUE, r12);
    }

    public final void a(int r7, C0488p r8) {
        r8.U(-318043801);
        if (r8.h(this) == false) goto L5;
        int r02 = 4;
    L7:
        if (((r02 | r7) & 3) == 2) goto L9;
    L12:
        Object r03 = r8.I();
        S.Q r12 = C0480l.f6456a;
        if (r03 != r12) goto L15;
        r03 = C0464d.M(null, S.Q.f6396f);
        r8.c0(r03);
    L15:
        S.X r04 = (S.X) r03;
        if (((Boolean) this.f15627d.getValue()).booleanValue() == false) goto L18;
    L21:
        r8.T(1719915818);
        boolean r32 = r8.h(this);
        Object r52 = r8.I();
        if (r32 == true) goto L24;
        if (r52 == r12) goto L24;
    L25:
        C0464d.f((B5.e) r52, r8, this);
        r8.p(false);
    L26:
        C0481l0 r82 = r8.s();
        if (r82 == null) goto L30;
        r82.f6460d = new C0016j(this, r7, 18);
        return;
    L30:
        return;
    L24:
        r52 = new I(r04, this, null);
        r8.c0(r52);
        goto L25
    L18:
        if (((Boolean) this.f15625b.getValue()).booleanValue() == true) goto L21;
        r8.T(1721436120);
        r8.p(false);
        goto L26
    L9:
        if (r8.z() == false) goto L12;
        r8.N();
        goto L26
    L5:
        r02 = 2;
        goto L7
    }
}
