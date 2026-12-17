package N5;

import C.y;
import L5.C0309n;
import L5.F;
import L5.N0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s5.AbstractC1693g;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class b implements N0 {

    /* renamed from: a, reason: collision with root package name */
    public Object f4299a;

    /* renamed from: b, reason: collision with root package name */
    public C0309n f4300b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f4301c;

    public b(c r12) {
        this.f4301c = r12;
        this.f4299a = e.f4326p;
    }

    @Override // L5.N0
    public final void a(Q5.r r22, int r32) {
        C0309n r02 = this.f4300b;
        if (r02 == null) goto L6;
        r02.a(r22, r32);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [N5.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [L5.n] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final Object b(AbstractC1783c r18) {
        Object r02 = this.f4299a;
        boolean r8 = true;
        if (r02 != e.f4326p) goto L5;
    L7:
        AtomicReferenceFieldUpdater r03 = c.f4307l;
        c r9 = this.f4301c;
        k r04 = (k) r03.get(r9);
    L8:
        r9.getClass();
        if (r9.t(c.f4302b.get(r9), true) == true) goto L10;
        long r10 = c.f4303c.getAndIncrement(r9);
        long r12 = e.f4314b;
        long r32 = r10 / r12;
        int r122 = (int) (r10 % r12);
        if (r04.f5997c == r32) goto L21;
        k r13 = r9.n(r32, r04);
        if (r13 == null) goto L8;
        r04 = r13;
    L21:
        Object r14 = r9.C(r04, r122, r10, null);
        y r132 = e.f4323m;
        if (r14 == r132) goto L87;
        y r142 = e.f4325o;
        if (r14 != r142) goto L29;
        if (r10 >= r9.r()) goto L8;
        r04.b();
        goto L8
    L29:
        if (r14 != e.f4324n) goto L83;
        c r15 = this.f4301c;
        C0309n r6 = F.p(AbstractC1693g.H(r18));
        this.f4300b = r6;     // Catch: Throwable -> L79
        k r22 = r04;
        Object r16 = r15.C(r22, r122, r10, this);     // Catch: Throwable -> L43
        if (r16 != r132) goto L91;
        a(r04, r122);     // Catch: Throwable -> L43
    L36:
        C0309n r23 = r6;
    L77:
        Object r05 = r23.r();
        EnumC1740a r17 = EnumC1740a.f15587a;
        return r05;
    L91:
        if (r16 == r142) goto L41;
        r23 = r6;
        r04.b();     // Catch: Throwable -> L71
        this.f4299a = r16;     // Catch: Throwable -> L71
        this.f4300b = null;     // Catch: Throwable -> L71
        Boolean r06 = Boolean.TRUE;     // Catch: Throwable -> L71
    L70:
        r23.j(r06, null);     // Catch: Throwable -> L71
        goto L77
    L41:
        if (r10 >= r15.r()) goto L45;
        r04.b();     // Catch: Throwable -> L43
    L45:
        k r07 = (k) c.f4307l.get(r15);     // Catch: Throwable -> L43
    L47:
        if (r15.t(c.f4302b.get(r15), true) == true) goto L48;
        long r102 = c.f4303c.getAndIncrement(r15);     // Catch: Throwable -> L43
        long r19 = e.f4314b;     // Catch: Throwable -> L43
        long r33 = r102 / r19;     // Catch: Throwable -> L43
        int r133 = (int) (r102 % r19);     // Catch: Throwable -> L43
        if (r07.f5997c == r33) goto L58;
        k r110 = r15.n(r33, r07);     // Catch: Throwable -> L43
        if (r110 == null) goto L47;
        r07 = r110;
    L58:
        Object r111 = r15.C(r07, r133, r102, this);     // Catch: Throwable -> L43
        if (r111 == e.f4323m) goto L60;
        if (r111 != e.f4325o) goto L67;
        if (r102 >= r15.r()) goto L47;
        r07.b();     // Catch: Throwable -> L43
        goto L47
    L67:
        if (r111 == e.f4324n) goto L74;
        r07.b();     // Catch: Throwable -> L43
        this.f4299a = r111;     // Catch: Throwable -> L43
        this.f4300b = null;     // Catch: Throwable -> L43
        r06 = Boolean.TRUE;     // Catch: Throwable -> L43
        r23 = r6;
        goto L70
    L74:
        throw new IllegalStateException("unexpected");     // Catch: Throwable -> L71
    L60:
        a(r07, r133);     // Catch: Throwable -> L43
        goto L36
    L48:
        C0309n r08 = this.f4300b;     // Catch: Throwable -> L43
        kotlin.jvm.internal.l.d(r08);     // Catch: Throwable -> L43
        this.f4300b = null;     // Catch: Throwable -> L43
        this.f4299a = e.f4322l;     // Catch: Throwable -> L43
        Throwable r112 = r9.o();     // Catch: Throwable -> L43
        if (r112 != null) goto L51;
        r08.resumeWith(Boolean.FALSE);     // Catch: Throwable -> L43
        goto L36
    L51:
        r08.resumeWith(K2.h.s(r112));     // Catch: Throwable -> L43
    L71:
        th = th;
        ?? r24 = r22;
    L81:
        r24.A();
        throw th;
    L43:
        th = th;
        r24 = r6;
    L79:
        th = th;
        r24 = r6;
        goto L81
    L83:
        r04.b();
        this.f4299a = r14;
    L85:
        return Boolean.valueOf(r8);
    L87:
        throw new IllegalStateException("unreachable");
    L10:
        this.f4299a = e.f4322l;
        Throwable r09 = r9.o();
        if (r09 != null) goto L13;
        r8 = false;
        goto L85
    L13:
        int r113 = Q5.s.f5998a;
        throw r09;
    L5:
        if (r02 == e.f4322l) goto L7;
        goto L7
    }

    public final Object c() {
        Object r02 = this.f4299a;
        y r12 = e.f4326p;
        if (r02 == r12) goto L10;
        this.f4299a = r12;
        if (r02 == e.f4322l) goto L7;
        return r02;
    L7:
        Throwable r03 = this.f4301c.p();
        int r13 = Q5.s.f5998a;
        throw r03;
    L10:
        throw new IllegalStateException("`hasNext()` has not been invoked");
    }
}
