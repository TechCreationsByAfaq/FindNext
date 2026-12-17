package a2;

import A.AbstractC0014h;
import A.AbstractC0025t;
import A.AbstractC0028w;
import A.C0024s;
import A.C0027v;
import A.C0029x;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0488p;
import S.InterfaceC0473h0;
import androidx.compose.foundation.layout.FillElement;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.C1292u;
import o5.C1514n;
import v.AbstractC1816w;

/* renamed from: a2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0578g implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f8293a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8294b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.c f8295c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0.a f8296d;

    public C0578g(c3 r12, boolean r22, B5.c r32, a0.a r42) {
        this.f8293a = r12;
        this.f8294b = r22;
        this.f8295c = r32;
        this.f8296d = r42;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // B5.f
    public final Object invoke(Object r33, Object r34, Object r35) {
        C0024s r12 = (C0024s) r33;
        C0488p r15 = (C0488p) r34;
        int r22 = ((Number) r35).intValue();
        kotlin.jvm.internal.l.g(r12, "$this$BoxWithConstraints");
        if ((r22 & 6) != 0) goto L10;
        if (r15.f(r12) == false) goto L7;
        int r32 = 4;
    L8:
        r22 = r22 | r32;
        goto L10
    L7:
        r32 = 2;
    L10:
        if ((r22 & 19) != 18) goto L16;
        if (r15.z() == false) goto L16;
        r15.N();
    L63:
        return C1514n.f14137a;
    L16:
        if (Float.compare(r12.b(), 600) >= 0) goto L18;
    L20:
        boolean r13 = false;
    L21:
        c3 r122 = this.f8293a;
        if (r122 != null) goto L24;
    L26:
        boolean r16 = false;
    L27:
        C1003n r23 = C1003n.f11167a;
        FillElement r36 = androidx.compose.foundation.layout.c.f8992c;
        A.n0 r42 = A.l0.b(AbstractC0014h.f131a, C0991b.f11150p, r15, 48);
        int r52 = r15.f6496P;
        InterfaceC0473h0 r6 = r15.m();
        InterfaceC1006q r37 = AbstractC0990a.d(r15, r36);
        InterfaceC0129k.g.getClass();
        C0127i r10 = C0128j.f1283b;
        r15.W();
        if (r15.f6495O == false) goto L30;
        r15.l(r10);
    L31:
        C0126h r9 = C0128j.f1287f;
        C0464d.T(r9, r15, r42);
        C0126h r8 = C0128j.f1286e;
        C0464d.T(r8, r15, r6);
        C0126h r62 = C0128j.g;
        if (r15.f6495O == false) goto L34;
    L35:
        f5.f.w(r52, r15, r52, r62);
    L36:
        C0126h r7 = C0128j.f1285d;
        C0464d.T(r7, r15, r37);
        r15.T(-1182232726);
        B5.c r43 = this.f8295c;
        if (r16 == false) goto L40;
        if (r13 == false) goto L40;
        B5.c r25 = r43;
        C0126h r26 = r62;
        C0126h r27 = r7;
        C0126h r28 = r8;
        C0126h r29 = r9;
        C0127i r30 = r10;
        boolean r342 = r13;
        c3 r31 = r122;
        ?? r14 = 0;
        P.j1.a(androidx.compose.foundation.layout.c.m(androidx.compose.foundation.layout.b.h(r23, 8), 62), F.e.a(30), C1292u.f13067c, 0, 0.0f, 0.0f, AbstractC1816w.a(1, G2.f7774d), a0.f.b(-58409607, new C0574f(0, r122, r43), r15), r15, 14156166, 56);
    L41:
        r15.p(r14);
        InterfaceC1006q r24 = ((D0.V) AbstractC0028w.x(1.0f)).e(androidx.compose.foundation.layout.c.f8991b);
        C0027v r38 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11153s, r15, 48);
        int r44 = r15.f6496P;
        InterfaceC0473h0 r53 = r15.m();
        InterfaceC1006q r210 = AbstractC0990a.d(r15, r24);
        r15.W();
        if (r15.f6495O == false) goto L45;
        r15.l(r30);
    L46:
        C0464d.T(r29, r15, r38);
        C0464d.T(r28, r15, r53);
        if (r15.f6495O == true) goto L52;
        if (kotlin.jvm.internal.l.c(r15.I(), Integer.valueOf(r44)) == false) goto L52;
    L53:
        C0464d.T(r27, r15, r210);
        this.f8296d.invoke(C0029x.f217a, r15, 6);
        r15.T(321954438);
        if (r16 == false) goto L61;
        if (r342 == true) goto L61;
        c3 r211 = r31;
        if (r211 == null) goto L60;
        AbstractC0590j.b(r211, r25, r15, r14);
        goto L61
    L60:
        throw new IllegalArgumentException("Required value was null.");
    L61:
        r15.p(r14);
        r15.p(true);
        r15.p(true);
    L52:
        f5.f.w(r44, r15, r44, r26);
        goto L53
    L45:
        r15.f0();
    L40:
        r342 = r13;
        r25 = r43;
        r26 = r62;
        r27 = r7;
        r28 = r8;
        r29 = r9;
        r30 = r10;
        r31 = r122;
        r14 = 0;
        goto L41
    L34:
        if (kotlin.jvm.internal.l.c(r15.I(), Integer.valueOf(r52)) == true) goto L36;
    L30:
        r15.f0();
        goto L31
    L24:
        if (this.f8294b == true) goto L26;
        r16 = true;
        goto L27
    L18:
        if (Float.compare(r12.b(), r12.a()) <= 0) goto L20;
        r13 = true;
        goto L21
    }
}
