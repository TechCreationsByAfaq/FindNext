package a2;

import A.AbstractC0005b;
import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.C0024s;
import A.C0027v;
import A.C0029x;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import android.text.format.DateUtils;
import com.mapbox.geojson.Point;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0998i;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.Arrays;
import java.util.Locale;
import o5.C1514n;
import v.AbstractC1817x;

/* loaded from: classes.dex */
public final class O implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7923a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7924b;

    public /* synthetic */ O(Object r12, int r22) {
        this.f7923a = r22;
        this.f7924b = r12;
    }

    @Override // B5.f
    public final Object invoke(Object r54, Object r55, Object r56) {
        C1514n r7 = C1514n.f14137a;
        Object r8 = this.f7924b;
        switch(this.f7923a) {
            case 0: goto L74;
            case 1: goto L66;
            case 2: goto L58;
            case 3: goto L45;
            default: goto L4;
        };
    L4:
        C0024s r22 = (C0024s) r54;
        C0488p r32 = (C0488p) r55;
        int r42 = ((Number) r56).intValue();
        kotlin.jvm.internal.l.g(r22, "$this$BoxWithConstraints");
        if ((6 & r42) != 0) goto L12;
        if (r32.f(r22) == false) goto L9;
        int r12 = 4;
    L10:
        r42 = r42 | r12;
        goto L12
    L9:
        r12 = 2;
    L12:
        if ((r42 & 19) == 18) goto L14;
    L17:
        Comparable r43 = new Y0.e(r22.b() * 0.78f);
        Comparable[] r13 = {new Y0.e(r22.a() * 0.44f), new Y0.e(320), AbstractC0984a.r(new Y0.e(r22.a() - 116), new Y0.e(0))};
        int r23 = r13.length;
        int r10 = 0;
    L18:
        if (r10 >= r23) goto L20;
        r43 = K2.h.I(r43, r13[r10]);
        r10 = r10 + 1;
        goto L18
    L20:
        Y0.e r44 = (Y0.e) r43;
        C1003n r14 = C1003n.f11167a;
        C0998i r24 = C0991b.f11144e;
        androidx.compose.foundation.layout.a r15 = androidx.compose.foundation.layout.a.f8989a;
        InterfaceC1006q r25 = w3.b.e(r15.a(r14, r24), w3.b.d(r32));
        C0027v r102 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11153s, r32, 48);
        int r11 = r32.f6496P;
        InterfaceC0473h0 r122 = r32.m();
        InterfaceC1006q r26 = AbstractC0990a.d(r32, r25);
        InterfaceC0129k.g.getClass();
        C0127i r132 = C0128j.f1283b;
        r32.W();
        if (r32.f6495O == false) goto L23;
        r32.l(r132);
    L24:
        C0126h r142 = C0128j.f1287f;
        C0464d.T(r142, r32, r102);
        C0126h r103 = C0128j.f1286e;
        C0464d.T(r103, r32, r122);
        C0126h r123 = C0128j.g;
        if (r32.f6495O == false) goto L27;
    L28:
        f5.f.w(r11, r32, r11, r123);
    L29:
        C0126h r52 = C0128j.f1285d;
        C0464d.T(r52, r32, r26);
        InterfaceC1006q r27 = androidx.compose.foundation.layout.c.i(r14, r44.f7350a);
        B0.F r45 = AbstractC0019m.e(C0991b.f11140a, false);
        int r9 = r32.f6496P;
        InterfaceC0473h0 r112 = r32.m();
        InterfaceC1006q r28 = AbstractC0990a.d(r32, r27);
        r32.W();
        if (r32.f6495O == false) goto L32;
        r32.l(r132);
    L33:
        C0464d.T(r142, r32, r45);
        C0464d.T(r103, r32, r112);
        if (r32.f6495O == false) goto L36;
    L37:
        f5.f.w(r9, r32, r9, r123);
    L38:
        C0464d.T(r52, r32, r28);
        v.U.a(I2.b.N(R.drawable.splash_art, r32), null, r15.b(), null, null, 0.0f, r32, 48, 120);
        InterfaceC1006q r29 = r15.b();
        r32.T(1801595618);
        u.G r82 = (u.G) r8;
        boolean r46 = r32.f(r82);
        Object r53 = r32.I();
        if (r46 == false) goto L41;
    L42:
        r53 = new D3.k(r82, 2);
        r32.c0(r53);
    L43:
        r32.p(false);
        AbstractC1817x.a(r29, (B5.c) r53, r32, 0);
        r32.p(true);
        AbstractC0005b.b(r32, androidx.compose.foundation.layout.c.d(r14, 28));
        P.r1.b("FindNext", null, X0.f8100b, K2.h.B(36), R0.k.f6249l, 0, null, 0, 0, false, 0, 0, null, r32, 200070, 0, 131026);
        P.r1.b("Family, always close", null, X0.f8101c, K2.h.B(15), R0.k.f6247e, 0, null, 0, 0, false, 0, 0, null, r32, 200070, 0, 131026);
        r32.p(true);
    L44:
        return r7;
    L41:
        if (r53 != C0480l.f6456a) goto L43;
    L36:
        if (kotlin.jvm.internal.l.c(r32.I(), Integer.valueOf(r9)) == true) goto L38;
    L32:
        r32.f0();
        goto L33
    L27:
        if (kotlin.jvm.internal.l.c(r32.I(), Integer.valueOf(r11)) == true) goto L29;
    L23:
        r32.f0();
        goto L24
    L14:
        if (r32.z() == false) goto L17;
        r32.N();
        goto L44
    L45:
        C0488p r262 = (C0488p) r55;
        int r210 = ((Number) r56).intValue();
        kotlin.jvm.internal.l.g((A.o0) r54, "$this$TextButton");
        if ((r210 & 17) != 16) goto L52;
        if (r262.z() == false) goto L52;
        r262.N();
    L57:
        return r7;
    L52:
        if (((N1) r8).f7919d != null) goto L55;
        String r16 = "Add photo";
    L56:
        P.r1.b(r16, null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r262, 0, 0, 131070);
        goto L57
    L55:
        r16 = "Change photo";
        goto L56
    L58:
        C0488p r57 = (C0488p) r55;
        int r6 = ((Number) r56).intValue();
        kotlin.jvm.internal.l.g((C0029x) r54, "$this$CardBox");
        if ((r6 & 17) == 16) goto L61;
    L64:
        C0647x1 r83 = (C0647x1) r8;
        P.r1.b(r83.f8664a, null, X0.f8100b, 0, R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r57, 196992, 0, 131034);
        X0.a(DateUtils.getRelativeTimeSpanString(r83.f8665b).toString(), null, r57, 0, 2);
    L65:
        return r7;
    L61:
        if (r57.z() == false) goto L64;
        r57.N();
        goto L65
    L66:
        C0488p r58 = (C0488p) r55;
        int r62 = ((Number) r56).intValue();
        kotlin.jvm.internal.l.g((C0029x) r54, "$this$CardBox");
        if ((r62 & 17) == 16) goto L69;
    L72:
        P.r1.b("Last shared location", null, X0.f8100b, 0, R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r58, 196998, 0, 131034);
        C0571e0 r84 = (C0571e0) r8;
        r84.getClass();
        X0.a(f5.f.r("Updated ", DateUtils.getRelativeTimeSpanString(r84.f8253d, System.currentTimeMillis(), 60000).toString()), null, r58, 0, 2);
        Locale r17 = Locale.US;
        Point r63 = r84.f8252c;
        X0.a(String.format(r17, "%.5f, %.5f", Arrays.copyOf(new Object[]{Double.valueOf(r63.latitude()), Double.valueOf(r63.longitude())}, 2)), null, r58, 0, 2);
    L73:
        return r7;
    L69:
        if (r58.z() == false) goto L72;
        r58.N();
        goto L73
    L74:
        C0488p r64 = (C0488p) r55;
        int r92 = ((Number) r56).intValue();
        kotlin.jvm.internal.l.g((C0029x) r54, "$this$CardBox");
        if ((r92 & 17) == 16) goto L77;
    L80:
        InterfaceC1006q r33 = androidx.compose.foundation.layout.b.j(androidx.compose.foundation.layout.c.f8990a, 0.0f, 8, 1);
        A.n0 r47 = A.l0.b(AbstractC0014h.f135e, C0991b.f11149o, r64, 6);
        int r59 = r64.f6496P;
        InterfaceC0473h0 r93 = r64.m();
        InterfaceC1006q r34 = AbstractC0990a.d(r64, r33);
        InterfaceC0129k.g.getClass();
        C0127i r104 = C0128j.f1283b;
        r64.W();
        if (r64.f6495O == false) goto L83;
        r64.l(r104);
    L84:
        C0464d.T(C0128j.f1287f, r64, r47);
        C0464d.T(C0128j.f1286e, r64, r93);
        C0126h r48 = C0128j.g;
        if (r64.f6495O == false) goto L87;
    L88:
        f5.f.w(r59, r64, r59, r48);
    L89:
        C0464d.T(C0128j.f1285d, r64, r34);
        X0.a("Coordinates", null, r64, 6, 2);
        String r85 = (String) r8;
        if (r85 != null) goto L92;
        String r322 = "Unavailable";
    L93:
        P.r1.b(r322, null, 0, K2.h.B(12), R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r64, 199680, 0, 131030);
        r64.p(true);
    L94:
        return r7;
    L92:
        r322 = r85;
        goto L93
    L87:
        if (kotlin.jvm.internal.l.c(r64.I(), Integer.valueOf(r59)) == true) goto L89;
    L83:
        r64.f0();
        goto L84
    L77:
        if (r64.z() == false) goto L80;
        r64.N();
        goto L94
    }
}
