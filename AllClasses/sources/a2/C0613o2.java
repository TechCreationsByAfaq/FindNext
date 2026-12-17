package a2;

import A.AbstractC0019m;
import A.AbstractC0028w;
import A.C0029x;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import android.content.Context;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.C1292u;
import o5.C1514n;

/* renamed from: a2.o2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0613o2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q5.c f8485a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8486b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f8487c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P1 f8489e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P1 f8490f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ B5.c f8491l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.X f8492m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ S.X f8493n;

    public C0613o2(Q5.c r12, Context r22, S.X r32, S.X r42, P1 r52, P1 r6, B5.c r7, S.X r8, S.X r9) {
        this.f8485a = r12;
        this.f8486b = r22;
        this.f8487c = r32;
        this.f8488d = r42;
        this.f8489e = r52;
        this.f8490f = r6;
        this.f8491l = r7;
        this.f8492m = r8;
        this.f8493n = r9;
    }

    @Override // B5.f
    public final Object invoke(Object r22, Object r23, Object r24) {
        C0029x r12 = (C0029x) r22;
        C0488p r11 = (C0488p) r23;
        int r25 = ((Number) r24).intValue();
        kotlin.jvm.internal.l.g(r12, "$this$PageFrame");
        if ((r25 & 6) != 0) goto L10;
        if (r11.f(r12) == false) goto L7;
        int r32 = 4;
    L8:
        r25 = r25 | r32;
        goto L10
    L7:
        r32 = 2;
    L10:
        if ((r25 & 19) == 18) goto L12;
    L15:
        C1003n r26 = C1003n.f11167a;
        InterfaceC1006q r13 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.e(AbstractC0028w.y(r12, androidx.compose.foundation.layout.c.f8990a, 1.0f), 220, Float.NaN), X0.f8100b, X0.g);
        B0.F r33 = AbstractC0019m.e(C0991b.f11144e, false);
        int r42 = r11.f6496P;
        InterfaceC0473h0 r52 = r11.m();
        InterfaceC1006q r14 = AbstractC0990a.d(r11, r13);
        InterfaceC0129k.g.getClass();
        C0127i r6 = C0128j.f1283b;
        r11.W();
        if (r11.f6495O == false) goto L18;
        r11.l(r6);
    L19:
        C0464d.T(C0128j.f1287f, r11, r33);
        C0464d.T(C0128j.f1286e, r11, r52);
        C0126h r34 = C0128j.g;
        if (r11.f6495O == false) goto L22;
    L23:
        f5.f.w(r42, r11, r42, r34);
    L24:
        C0464d.T(C0128j.f1285d, r11, r14);
        P.Z.a(T3.A.C(), null, androidx.compose.foundation.layout.c.i(r26, 146), C1292u.f13067c, r11, 3504, 0);
        r11.p(true);
        boolean r53 = !T3.A.g(this.f8492m);
        r11.T(49420324);
        Q5.c r15 = this.f8485a;
        boolean r27 = (r11.h(r15) | r11.h(this.f8486b)) | r11.f(this.f8487c);
        S.X r10 = this.f8488d;
        boolean r28 = r27 | r11.f(r10);
        Object r35 = r11.I();
        S.Q r9 = C0480l.f6456a;
        if (r28 == true) goto L27;
        if (r35 == r9) goto L27;
    L28:
        r11.p(false);
        G2.a("Open camera", null, false, r53, null, (B5.a) ((I5.e) r35), r11, 6, 22);
        r11.T(49423044);
        P1 r29 = this.f8489e;
        boolean r36 = r11.f(r29) | r11.f(r10);
        P1 r43 = this.f8490f;
        boolean r37 = (r36 | r11.f(r43)) | r11.f(this.f8491l);
        Object r54 = r11.I();
        if (r37 == true) goto L31;
        if (r54 == r9) goto L31;
    L32:
        r11.p(false);
        G2.a("Enter Code Instead", null, true, false, null, (B5.a) ((I5.e) r54), r11, 390, 26);
    L34:
        return C1514n.f14137a;
    L31:
        r54 = new C0557a2(r29, this.f8492m, this.f8493n, r43, this.f8491l, r10, 13);
        r11.c0(r54);
    L27:
        r35 = new C0557a2(this.f8486b, this.f8493n, this.f8487c, r10, r15, this.f8492m);
        r11.c0(r35);
        goto L28
    L22:
        if (kotlin.jvm.internal.l.c(r11.I(), Integer.valueOf(r42)) == true) goto L24;
    L18:
        r11.f0();
        goto L19
    L12:
        if (r11.z() == false) goto L15;
        r11.N();
        goto L34
    }
}
