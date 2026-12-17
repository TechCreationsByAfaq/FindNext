package a2;

import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0028w;
import A.C0011e;
import A.C0029x;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import P.AbstractC0428q0;
import S.C0461b0;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.FillElement;
import b0.C0719g;
import com.mapbox.geojson.Point;
import d.C0966h;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.List;
import o5.C1514n;

/* loaded from: classes.dex */
public final class J implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7824a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7825b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7826c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7829f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f7830l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f7831m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f7832n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f7833o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f7834p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f7835q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f7836r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f7837s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7838t;

    public J(S.X r22, Context r32, C0966h r42, C0966h r52, C0966h r6, List r7, C0461b0 r8, Q5.c r9, SharedPreferences r10, S.X r11, S.X r12, S.X r13, S.X r14, S.X r15) {
        this.f7824a = 1;
        this.f7825b = r22;
        this.f7826c = r32;
        this.f7827d = r42;
        this.f7828e = r52;
        this.f7829f = r6;
        this.f7830l = r7;
        this.f7831m = r8;
        this.f7832n = r9;
        this.f7833o = r10;
        this.f7834p = r11;
        this.f7835q = r12;
        this.f7836r = r13;
        this.f7837s = r14;
        this.f7838t = r15;
    }

    @Override // B5.f
    public final Object invoke(Object r31, Object r32, Object r33) {
        switch(this.f7824a) {
            case 0: goto L51;
            default: goto L4;
        };
    L4:
        C0488p r8 = (C0488p) r32;
        int r22 = ((Number) r33).intValue();
        kotlin.jvm.internal.l.g((C0029x) r31, "$this$CardBox");
        if ((r22 & 17) == 16) goto L7;
    L10:
        P.r1.b("Add your current location", null, X0.f8100b, 0, R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r8, 196998, 0, 131034);
        S.X r12 = (S.X) this.f7825b;
        String r23 = (String) r12.getValue();
        FillElement r24 = androidx.compose.foundation.layout.c.f8990a;
        S.X r25 = (S.X) this.f7834p;
        boolean r52 = !K2.h.b(r25);
        r8.T(769806);
        boolean r34 = r8.f(r12);
        Object r6 = r8.I();
        Object r15 = C0480l.f6456a;
        if (r34 == true) goto L13;
        if (r6 == r15) goto L13;
    L14:
        r8.p(false);
        AbstractC0428q0.a(r23, (B5.c) r6, r24, r52, null, AbstractC0629t.f8595a, null, null, null, null, null, null, true, 0, 0, null, null, r8, 1573248, 12582912, 0, 8257456);
        C0011e r35 = AbstractC0014h.g(6);
        C0461b0 r13 = (C0461b0) this.f7831m;
        A.M.a(null, r35, null, 0, 0, null, a0.f.b(1248182308, new E1(r13, 0), r8), r8, 1572912, 61);
        r8.T(785592);
        S.X r152 = (S.X) this.f7835q;
        boolean r26 = ((Boolean) r152.getValue()).booleanValue();
        Object r11 = (Context) this.f7826c;
        if (r26 == true) goto L22;
        X0.a("Place alerts need precise location and access granted all the time so they can work when the app is closed.", null, r8, 6, 2);
        r8.T(791768);
        boolean r27 = r8.h(r11);
        Object r36 = (C0966h) this.f7827d;
        boolean r28 = r27 | r8.h(r36);
        Object r42 = (C0966h) this.f7828e;
        boolean r29 = r28 | r8.h(r42);
        Object r53 = r8.I();
        if (r29 == true) goto L19;
        if (r53 == r15) goto L19;
    L20:
        r8.p(false);
        Object r282 = r11;
        Object r312 = r13;
        Object r132 = r15;
        P.E0.g((B5.a) r53, r24, false, null, null, null, null, AbstractC0629t.f8596b, r8, 805306416, 508);
    L23:
        r8.p(false);
        r8.T(814511);
        if (((Boolean) ((S.X) this.f7836r).getValue()).booleanValue() == true) goto L30;
        r8.T(816592);
        Object r112 = r282;
        boolean r210 = r8.h(r112);
        Object r37 = (C0966h) this.f7829f;
        boolean r211 = r210 | r8.h(r37);
        Object r43 = r8.I();
        if (r211 == true) goto L28;
        if (r43 == r132) goto L28;
    L29:
        r8.p(false);
        Object r292 = r112;
        Object r272 = r132;
        boolean r133 = false;
        P.E0.g((B5.a) r43, r24, false, null, null, null, null, AbstractC0629t.f8597c, r8, 805306416, 508);
    L31:
        r8.p(r133);
        if (((Boolean) r152.getValue()).booleanValue() == true) goto L34;
    L42:
        boolean r54 = r133;
    L43:
        r8.T(843416);
        boolean r14 = r8.f(r12) | r8.f(r312);
        final Q5.c r212 = (Q5.c) this.f7832n;
        boolean r16 = ((r14 | r8.h(r212)) | r8.h(r292)) | r8.h((SharedPreferences) this.f7833o);
        Object r38 = r8.I();
        if (r16 == false) goto L46;
    L47:
        final SharedPreferences r20 = (SharedPreferences) this.f7833o;
        final S.X r162 = (S.X) this.f7837s;
        final S.X r17 = (S.X) this.f7825b;
        final C0461b0 r18 = (C0461b0) this.f7831m;
        final Context r19 = (Context) this.f7826c;
        final S.X r222 = (S.X) this.f7834p;
        final S.X r232 = (S.X) this.f7838t;
        r38 = new B1(r162, r17, r18, r19, r20, r212, r222, r232);
        r8.c0(r38);
    L48:
        r8.p(r133);
        X0.f("Save place", r24, null, r54, (B5.a) r38, r8, 54, 4);
    L50:
        return C1514n.f14137a;
    L46:
        if (r38 != r272) goto L48;
    L34:
        if (((Boolean) r25.getValue()).booleanValue() == true) goto L42;
        if (K5.f.t0((String) r12.getValue()) == true) goto L42;
        if (((Point) ((S.X) this.f7837s).getValue()) == null) goto L42;
        if (((List) this.f7830l).size() >= 20) goto L42;
        r54 = true;
    L28:
        r43 = new C0603m0(5, r112, r37);
        r8.c0(r43);
        goto L29
    L30:
        r272 = r132;
        r292 = r282;
        r133 = false;
    L19:
        r53 = new E0(r11, r36, r42, 3);
        r8.c0(r53);
        goto L20
    L22:
        r282 = r11;
        r312 = r13;
        r132 = r15;
    L13:
        r6 = new L(r12, 8);
        r8.c0(r6);
        goto L14
    L7:
        if (r8.z() == false) goto L10;
        r8.N();
        goto L50
    L51:
        C0029x r110 = (C0029x) r31;
        C0488p r213 = (C0488p) r32;
        int r39 = ((Number) r33).intValue();
        kotlin.jvm.internal.l.g(r110, "$this$AppWindow");
        if ((r39 & 6) != 0) goto L59;
        if (r213.f(r110) == false) goto L56;
        int r44 = 4;
    L57:
        r39 = r39 | r44;
        goto L59
    L56:
        r44 = 2;
    L59:
        if ((r39 & 19) == 18) goto L61;
    L64:
        InterfaceC1006q r111 = androidx.compose.foundation.layout.c.o(AbstractC0028w.y(r110, C1003n.f11167a, 1.0f), 0.0f, 680, 1).e(androidx.compose.foundation.layout.c.f8990a);
        B0.F r310 = AbstractC0019m.e(C0991b.f11140a, false);
        int r45 = r213.f6496P;
        InterfaceC0473h0 r62 = r213.m();
        InterfaceC1006q r113 = AbstractC0990a.d(r213, r111);
        InterfaceC0129k.g.getClass();
        C0127i r7 = C0128j.f1283b;
        r213.W();
        if (r213.f6495O == false) goto L67;
        r213.l(r7);
    L68:
        C0464d.T(C0128j.f1287f, r213, r310);
        C0464d.T(C0128j.f1286e, r213, r62);
        C0126h r311 = C0128j.g;
        if (r213.f6495O == false) goto L71;
    L72:
        f5.f.w(r45, r213, r45, r311);
    L73:
        C0464d.T(C0128j.f1285d, r213, r113);
        d3 r72 = (d3) this.f7826c;
        c3 r182 = (c3) this.f7827d;
        if (r72 == null) goto L77;
        String r114 = r72.name();
        if (r114 == null) goto L77;
    L78:
        ((C0719g) this.f7825b).a(r114, a0.f.b(-172914565, new I(r72, (String) this.f7828e, (B5.c) this.f7831m, (C0622r0) this.f7835q, (B5.a) this.f7836r, (C0602m) this.f7837s, (C0575f0) this.f7838t, (String) this.f7829f, (B5.c) this.f7832n, (B5.c) this.f7833o, (B5.c) this.f7834p, r182, (String) this.f7830l), r213), r213, 48);
        r213.p(true);
    L80:
        return C1514n.f14137a;
    L77:
        r114 = r182.name();
        goto L78
    L71:
        if (kotlin.jvm.internal.l.c(r213.I(), Integer.valueOf(r45)) == true) goto L73;
    L67:
        r213.f0();
        goto L68
    L61:
        if (r213.z() == false) goto L64;
        r213.N();
        goto L80
    }

    public J(C0719g r22, d3 r32, c3 r42, String r52, B5.c r6, C0622r0 r7, B5.a r8, C0602m r9, C0575f0 r10, String r11, B5.c r12, B5.c r13, B5.c r14, String r15) {
        this.f7824a = 0;
        this.f7825b = r22;
        this.f7826c = r32;
        this.f7827d = r42;
        this.f7828e = r52;
        this.f7831m = r6;
        this.f7835q = r7;
        this.f7836r = r8;
        this.f7837s = r9;
        this.f7838t = r10;
        this.f7829f = r11;
        this.f7832n = r12;
        this.f7833o = r13;
        this.f7834p = r14;
        this.f7830l = r15;
    }
}
