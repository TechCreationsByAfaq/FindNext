package G;

import B0.InterfaceC0066p;
import k0.C1243c;
import k0.C1244d;

/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final M0.G f2685a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0066p f2686b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC0066p f2687c;

    public y0(M0.G r12, InterfaceC0066p r22) {
        this.f2685a = r12;
        this.f2686b = null;
        this.f2687c = r22;
    }

    public final long a(long r52) {
        InterfaceC0066p r02 = this.f2686b;
        C1244d r12 = C1244d.f12874e;
        if (r02 != null) goto L5;
    L14:
        float r03 = C1243c.d(r52);
        float r22 = r12.f12875a;
        if (r03 < r22) goto L21;
        float r04 = C1243c.d(r52);
        r22 = r12.f12877c;
        if (r04 > r22) goto L21;
        r22 = C1243c.d(r52);
    L21:
        float r05 = C1243c.e(r52);
        float r32 = r12.f12876b;
        if (r05 < r32) goto L29;
        float r06 = C1243c.e(r52);
        r32 = r12.f12878d;
        if (r06 > r32) goto L29;
        r32 = C1243c.e(r52);
    L29:
        return I2.b.j(r22, r32);
    L5:
        if (r02.E() == false) goto L10;
        InterfaceC0066p r23 = this.f2687c;
        if (r23 == null) goto L9;
        C1244d r07 = r23.m(r02, true);
    L11:
        if (r07 == null) goto L14;
        r12 = r07;
        goto L14
    L9:
        r07 = null;
        goto L11
    L10:
        r07 = r12;
        goto L11
    }

    public final int b(long r12, boolean r32) {
        if (r32 == false) goto L4;
        r12 = a(r12);
    L4:
        long r13 = d(r12);
        return this.f2685a.f3703b.e(r13);
    }

    public final boolean c(long r52) {
        long r53 = d(a(r52));
        float r02 = C1243c.e(r53);
        M0.G r12 = this.f2685a;
        int r03 = r12.f3703b.c(r02);
        if (C1243c.d(r53) >= r12.f(r03)) goto L5;
    L7:
        return false;
    L5:
        if (C1243c.d(r53) > r12.g(r03)) goto L7;
        return true;
    }

    public final long d(long r52) {
        InterfaceC0066p r02 = this.f2686b;
        if (r02 == null) goto L19;
        InterfaceC0066p r22 = null;
        if (r02.E() == true) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L21;
        InterfaceC0066p r12 = this.f2687c;
        if (r12 != null) goto L13;
        return r52;
    L13:
        if (r12.E() == false) goto L15;
        r22 = r12;
    L15:
        if (r22 != null) goto L18;
        return r52;
    L18:
        return r02.d(r22, r52);
    L21:
        return r52;
    L19:
        return r52;
    }

    public final long e(long r52) {
        InterfaceC0066p r02 = this.f2686b;
        if (r02 == null) goto L19;
        InterfaceC0066p r22 = null;
        if (r02.E() == true) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L21;
        InterfaceC0066p r12 = this.f2687c;
        if (r12 != null) goto L13;
        return r52;
    L13:
        if (r12.E() == false) goto L15;
        r22 = r12;
    L15:
        if (r22 != null) goto L18;
        return r52;
    L18:
        return r22.d(r02, r52);
    L21:
        return r52;
    L19:
        return r52;
    }
}
