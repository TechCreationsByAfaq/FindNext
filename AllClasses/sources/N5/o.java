package N5;

import A.AbstractC0028w;
import L5.N0;
import kotlin.jvm.internal.y;
import o5.C1514n;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public final class o extends c {

    /* renamed from: p, reason: collision with root package name */
    public final a f4342p;

    public o(int r22, a r32) {
        super(r22);
        this.f4342p = r32;
        if (r32 == a.f4295a) goto L10;
        if (r22 < 1) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(AbstractC0028w.o("Buffered channel capacity must be at least 1, but ", r22, " was specified").toString());
    L10:
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + y.a(c.class).b() + " instead").toString());
    }

    public final Object F(Object r19, boolean r20) {
        a r02 = a.f4297c;
        C1514n r9 = C1514n.f14137a;
        if (this.f4342p != r02) goto L9;
        Object r03 = super.g(r19);
        if ((r03 instanceof i) == false) goto L64;
        if ((r03 instanceof h) == true) goto L64;
        return r9;
    L64:
        return r03;
    L9:
        I1.i r10 = e.f4316d;
        k r04 = (k) c.f4306f.get(this);
    L10:
        long r12 = c.f4302b.getAndIncrement(this);
        long r11 = r12 & 1152921504606846975L;
        boolean r13 = t(r12, false);
        int r14 = e.f4314b;
        long r6 = r14;
        long r15 = r11 / r6;
        int r152 = (int) (r11 % r6);
        if (r04.f5997c == r15) goto L17;
        k r16 = c.b(this, r15, r04);
        if (r16 == null) goto L14;
        k r42 = r16;
    L18:
        k r202 = r42;
        int r05 = c.f(this, r42, r152, r19, r11, r10, r13);
        if (r05 == 0) goto L49;
        if (r05 == 1) goto L69;
        if (r05 == 2) goto L39;
        if (r05 == 3) goto L38;
        if (r05 == 4) goto L34;
        if (r05 != 5) goto L32;
        r202.b();
    L32:
        r04 = r202;
        goto L10
    L34:
        if (r11 >= c.f4303c.get(this)) goto L66;
        r202.b();
    L66:
        return new h(q());
    L38:
        throw new IllegalStateException("unexpected");
    L39:
        if (r13 == false) goto L42;
        r202.i();
        return new h(q());
    L42:
        if ((r10 instanceof N0) == false) goto L44;
        N0 r102 = (N0) r10;
    L45:
        if (r102 == null) goto L47;
        k r06 = r202;
        r102.a(r06, r14 + r152);
    L48:
        l((r06.f5997c * r6) + r152);
        return r9;
    L47:
        r06 = r202;
        goto L48
    L44:
        r102 = null;
        goto L45
    L69:
        return r9;
    L49:
        r202.b();
        return r9;
    L14:
        if (r13 == false) goto L10;
        return new h(q());
    L17:
        r42 = r04;
        goto L18
    }

    @Override // N5.c, N5.u
    public final Object g(Object r22) {
        return F(r22, false);
    }

    @Override // N5.c, N5.u
    public final Object i(Object r12, InterfaceC1690d r22) {
        if ((F(r12, true) instanceof h) == true) goto L7;
        return C1514n.f14137a;
    L7:
        throw q();
    }

    @Override // N5.c
    public final boolean v() {
        a r02 = a.f4296b;
        if (this.f4342p != r02) goto L5;
        return true;
    L5:
        return false;
    }
}
