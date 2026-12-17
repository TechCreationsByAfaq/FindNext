package w;

import A.C0023q;
import G.C0240l;
import G.u0;
import S.C0481l0;
import S.C0488p;
import c0.q;

/* renamed from: w.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1839g {

    /* renamed from: a, reason: collision with root package name */
    public final q f16293a;

    public C1839g() {
        this.f16293a = new q();
    }

    public static void b(C1839g r12, C0240l r22, boolean r32, B5.a r42) {
        r12.getClass();
        a0.a r23 = new a0.a(262103052, new u0(r22, r32, r42), true);
        r12.f16293a.add(r23);
    }

    public final void a(C1833a r7, C0488p r8, int r9) {
        r8.U(1320309496);
        if (r8.f(r7) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r9;
        if (r8.f(this) == false) goto L9;
        int r12 = 32;
    L10:
        int r04 = r03 | r12;
        if ((r04 & 19) == 18) goto L13;
    L16:
        q r13 = this.f16293a;
        int r22 = r13.size();
        int r32 = 0;
    L17:
        if (r32 >= r22) goto L19;
        ((B5.f) r13.get(r32)).invoke(r7, r8, Integer.valueOf(r04 & 14));
        r32 = r32 + 1;
    L19:
        C0481l0 r82 = r8.s();
        if (r82 == null) goto L24;
        r82.f6460d = new C0023q(this, r7, r9);
        return;
    L24:
        return;
    L13:
        if (r8.z() == false) goto L16;
        r8.N();
        goto L19
    L9:
        r12 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }
}
