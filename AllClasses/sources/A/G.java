package A;

import r.C1599h;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public int f22a;

    /* renamed from: b, reason: collision with root package name */
    public long f23b;

    /* renamed from: c, reason: collision with root package name */
    public int f24c;

    /* renamed from: d, reason: collision with root package name */
    public Object f25d;

    public G(O r12, long r22, int r42, int r52) {
        this.f25d = r12;
        this.f23b = r22;
        this.f22a = r42;
        this.f24c = r52;
    }

    public E a(F r7, boolean r8, int r9, int r10, int r11, int r12) {
        if (r7.f21b == true) goto L5;
        return null;
    L5:
        O r72 = (O) this.f25d;
        r72.getClass();
        int r22 = AbstractC1756i.e(2);
        boolean r32 = true;
        if (r22 == 0) goto L23;
        if (r22 == 1) goto L23;
        if (r22 != 2) goto L10;
    L14:
        if (r8 == false) goto L17;
        B0.E r82 = r72.f47a;
        C1599h r102 = r72.f51e;
        B0.O r73 = r72.f48b;
    L22:
        if (r82 == null) goto L23;
        kotlin.jvm.internal.l.d(r102);
        E r13 = new E(r82, r73, r102.f15029a);
    L25:
        if (r13 != null) goto L27;
        return null;
    L27:
        if (r9 < 0) goto L34;
        if (r12 != 0) goto L30;
    L35:
        r13.f19d = r32;
        return r13;
    L30:
        if ((r11 - ((int) (r13.f18c >> 32))) < 0) goto L34;
        if (r12 < Integer.MAX_VALUE) goto L35;
    L34:
        r32 = false;
        goto L35
    L17:
        if (r9 < (-1)) goto L20;
        if (r10 < 0) goto L20;
        r82 = r72.f49c;
    L21:
        r102 = r72.f52f;
        r73 = r72.f50d;
    L20:
        r82 = null;
        goto L21
    L10:
        if (r22 == 3) goto L14;
        throw new I0.f();
    L23:
        r13 = null;
        goto L25
    }

    public F b(boolean r17, int r18, long r19, C1599h r21, int r22, int r23, int r24, boolean r25, boolean r26) {
        int r7 = r23 + r24;
        if (r21 == null) goto L5;
        O r42 = (O) this.f25d;
        r42.getClass();
        if (r22 >= Integer.MAX_VALUE) goto L12;
        int r6 = (int) (r19 & 4294967295L);
        long r13 = r21.f15029a;
        if ((r6 - ((int) (r13 & 4294967295L))) < 0) goto L12;
        int r52 = this.f22a;
        int r62 = this.f24c;
        long r12 = this.f23b;
        if (r18 != 0) goto L17;
        int r212 = r52;
        long r72 = 4294967295L;
        O r9 = r42;
        long r43 = r12;
        int r14 = r22;
    L27:
        int r73 = (int) (r13 & r72);
        int r8 = Math.max(r24, r73) + r23;
        if (r26 == false) goto L30;
        C1599h r92 = null;
    L31:
        if (r92 == null) goto L43;
        if ((r18 + 1) < Integer.MAX_VALUE) goto L36;
    L37:
        if (r26 == true) goto L39;
        boolean r02 = b(false, 0, C1599h.a(Y0.a.h(r43), (((int) (r19 & 4294967295L)) - r62) - Math.max(r24, r73)), r92, r14 + 1, r8, 0, true, true).f21b;
        return new F(r02, r02);
    L39:
        return new F(true, true);
    L36:
        if ((((((int) (r19 >> 32)) - ((int) (r13 >> 32))) - r212) - ((int) (r92.f15029a >> 32))) < 0) goto L37;
    L43:
        return new F(false, false);
    L30:
        r92 = r9.a(r14, r8, r17);
        goto L31
    L17:
        if (r18 < Integer.MAX_VALUE) goto L19;
        r212 = r52;
    L21:
        if (r25 == false) goto L25;
        return new F(true, true);
    L25:
        return new F(true, b(r17, 0, C1599h.a(Y0.a.h(r12), (((int) (r19 & 4294967295L)) - r62) - r24), new C1599h(C1599h.a(((int) (r13 >> 32)) - r212, (int) (4294967295L & r13))), r22 + 1, r7, 0, true, false).f21b);
    L19:
        r9 = r42;
        r212 = r52;
        if ((((int) (r19 >> 32)) - ((int) (r13 >> 32))) < 0) goto L21;
        r43 = r12;
        r14 = r22;
        r72 = 4294967295L;
    L12:
        return new F(true, true);
    L5:
        return new F(true, true);
    }
}
