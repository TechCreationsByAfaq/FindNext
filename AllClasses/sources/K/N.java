package K;

import B3.C0098x;
import G.f0;
import G.y0;
import k0.C1243c;

/* loaded from: classes.dex */
public final class N implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O f3199a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3200b;

    public N(O r12, boolean r22) {
        this.f3199a = r12;
        this.f3200b = r22;
    }

    @Override // G.f0
    public final void a() {
        O r02 = this.f3199a;
        r02.f3213o.setValue(null);
        r02.f3214p.setValue(null);
        r02.p(true);
    }

    @Override // G.f0
    public final void c() {
        boolean r02 = this.f3200b;
        if (r02 == false) goto L5;
        G.L r12 = G.L.f2357b;
    L6:
        O r22 = this.f3199a;
        r22.f3213o.setValue(r12);
        long r03 = r22.i(r02);
        float r32 = A.f3157a;
        long r04 = I2.b.j(C1243c.d(r03), C1243c.e(r03) - 1.0f);
        G.W r33 = r22.f3204d;
        if (r33 == null) goto L17;
        y0 r34 = r33.d();
        if (r34 == null) goto L18;
        long r05 = r34.e(r04);
        r22.f3210l = r05;
        C1243c r35 = new C1243c(r05);
        r22.f3214p.setValue(r35);
        r22.f3212n = 0;
        r22.f3215q = -1;
        G.W r06 = r22.f3204d;
        if (r06 == null) goto L15;
        Boolean r13 = Boolean.TRUE;
        r06.f2395q.setValue(r13);
    L15:
        r22.p(false);
        return;
    L18:
        return;
    L17:
        return;
    L5:
        r12 = G.L.f2358c;
        goto L6
    }

    @Override // G.f0
    public final void d(long r10) {
        O r8 = this.f3199a;
        long r102 = C1243c.i(r8.f3212n, r10);
        r8.f3212n = r102;
        C1243c r02 = new C1243c(C1243c.i(r8.f3210l, r102));
        r8.f3214p.setValue(r02);
        S0.B r12 = r8.j();
        C1243c r103 = r8.g();
        kotlin.jvm.internal.l.d(r103);
        C0098x r6 = C0275p.g;
        boolean r52 = this.f3200b;
        O.a(r8, r12, r103.f12873a, false, r52, r6, true);
        r8.p(false);
    }

    @Override // G.f0
    public final void onStop() {
        O r02 = this.f3199a;
        r02.f3213o.setValue(null);
        r02.f3214p.setValue(null);
        r02.p(true);
    }

    @Override // G.f0
    public final void onCancel() {
    }

    @Override // G.f0
    public final void b(long r12) {
    }
}
