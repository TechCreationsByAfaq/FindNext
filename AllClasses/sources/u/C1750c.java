package u;

import S.C0464d;
import S.C0467e0;
import d4.AbstractC0984a;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* renamed from: u.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1750c {

    /* renamed from: a, reason: collision with root package name */
    public final m0 f15696a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f15697b;

    /* renamed from: c, reason: collision with root package name */
    public final C1760m f15698c;

    /* renamed from: d, reason: collision with root package name */
    public final C0467e0 f15699d;

    /* renamed from: e, reason: collision with root package name */
    public final C0467e0 f15700e;

    /* renamed from: f, reason: collision with root package name */
    public final Q f15701f;
    public final r g;

    /* renamed from: h, reason: collision with root package name */
    public final r f15702h;

    /* renamed from: i, reason: collision with root package name */
    public final r f15703i;
    public final r j;

    public C1750c(Object r42, m0 r52, Object r6) {
        this.f15696a = r52;
        this.f15697b = r6;
        C1760m r02 = new C1760m(r52, r42, null, 60);
        this.f15698c = r02;
        Boolean r53 = Boolean.FALSE;
        S.Q r12 = S.Q.f6396f;
        this.f15699d = C0464d.M(r53, r12);
        this.f15700e = C0464d.M(r42, r12);
        this.f15701f = new Q();
        new U(r6);
        r r43 = r02.f15791c;
        boolean r54 = r43 instanceof C1761n;
        if (r54 == false) goto L6;
        r r62 = AbstractC1751d.f15721e;
    L12:
        this.g = r62;
        if (r54 == false) goto L16;
        r r44 = AbstractC1751d.f15717a;
    L22:
        this.f15702h = r44;
        this.f15703i = r62;
        this.j = r44;
        return;
    L16:
        if ((r43 instanceof C1762o) == false) goto L19;
        r44 = AbstractC1751d.f15718b;
        goto L22
    L19:
        if ((r43 instanceof C1763p) == false) goto L21;
        r44 = AbstractC1751d.f15719c;
        goto L22
    L21:
        r44 = AbstractC1751d.f15720d;
        goto L22
    L6:
        if ((r43 instanceof C1762o) == false) goto L9;
        r62 = AbstractC1751d.f15722f;
        goto L12
    L9:
        if ((r43 instanceof C1763p) == false) goto L11;
        r62 = AbstractC1751d.g;
        goto L12
    L11:
        r62 = AbstractC1751d.f15723h;
        goto L12
    }

    public static final Object a(C1750c r8, Object r9) {
        r r02 = r8.g;
        r r12 = r8.f15703i;
        boolean r03 = kotlin.jvm.internal.l.c(r12, r02);
        r r22 = r8.j;
        if (r03 == true) goto L5;
    L7:
        m0 r82 = r8.f15696a;
        r r04 = (r) r82.f15795a.invoke(r9);
        int r32 = r04.b();
        int r42 = 0;
        boolean r52 = false;
    L8:
        if (r42 >= r32) goto L15;
        if (r04.a(r42) >= r12.a(r42)) goto L12;
    L13:
        r04.e(r42, AbstractC0984a.v(r04.a(r42), r12.a(r42), r22.a(r42)));
        r52 = true;
    L14:
        r42 = r42 + 1;
        goto L8
    L12:
        if (r04.a(r42) <= r22.a(r42)) goto L14;
    L15:
        if (r52 == true) goto L17;
        return r9;
    L17:
        return r82.f15796b.invoke(r04);
    L5:
        if (kotlin.jvm.internal.l.c(r22, r8.f15702h) == false) goto L7;
        return r9;
    }

    public static Object b(C1750c r11, Object r12, InterfaceC1759l r13, InterfaceC1690d r14) {
        Object r42 = r11.f15696a.f15796b.invoke(r11.f15698c.f15791c);
        Object r8 = r11.c();
        m0 r7 = r11.f15696a;
        C1748a r122 = new C1748a(r11, r42, new a0(r13, r7, r8, r12, (r) r7.f15795a.invoke(r42)), r11.f15698c.f15792d, null);
        Q r112 = r11.f15701f;
        r112.getClass();
        return L5.F.h(new P(r112, r122, null), r14);
    }

    public final Object c() {
        return this.f15698c.f15790b.getValue();
    }

    public final Object d(Object r42, InterfaceC1690d r52) {
        C1749b r02 = new C1749b(this, r42, null);
        Q r43 = this.f15701f;
        r43.getClass();
        Object r44 = L5.F.h(new P(r43, r02, null), r52);
        if (r44 != EnumC1740a.f15587a) goto L6;
        return r44;
    L6:
        return C1514n.f14137a;
    }

    public /* synthetic */ C1750c(Object r12, m0 r22, Object r32, int r42) {
        if ((r42 & 4) == 0) goto L5;
        r32 = null;
    L5:
        this(r12, r22, r32);
    }
}
