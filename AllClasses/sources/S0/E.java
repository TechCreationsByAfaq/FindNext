package S0;

import B0.InterfaceC0066p;
import D0.AbstractC0124f;
import D0.AbstractC0132n;
import S.C0461b0;
import S.C0467e0;
import android.view.inputmethod.BaseInputConnection;
import b0.C0714b;
import b0.InterfaceC0725m;
import e0.AbstractC1005p;
import j0.AbstractC1215d;
import j0.C1219h;
import java.util.HashMap;
import k0.C1246f;
import o5.C1514n;
import r.C1585C;
import r0.C1621I;
import u.AbstractC1751d;
import u.f0;
import u4.AbstractC1780b;
import v.C1790A;
import v.M;
import w4.C1848a;

/* loaded from: classes.dex */
public final class E extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6635a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6636b;

    public /* synthetic */ E(Object r12, int r22) {
        this.f6635a = r22;
        this.f6636b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f6635a) {
            case 0: goto L177;
            case 1: goto L168;
            case 2: goto L162;
            case 3: goto L115;
            case 4: goto L102;
            case 5: goto L97;
            case 6: goto L96;
            case 7: goto L94;
            case 8: goto L89;
            case 9: goto L87;
            case 10: goto L10;
            case 11: goto L9;
            case 12: goto L7;
            default: goto L4;
        };
    L4:
        HashMap r02 = new HashMap();
        ((x4.c) this.f6636b).getClass();
        r02.put("type", new C1848a("type", "geojson"));
        return r02;
    L10:
        M r03 = (M) this.f6636b;
        AbstractC1005p r22 = r03.f11168a;
        U.d r42 = null;
    L11:
        C1219h r52 = C1219h.f12640f;
        boolean r9 = false;
        int r92 = 0;
        if (r22 == null) goto L40;
        if ((r22 instanceof j0.r) == true) goto L15;
        if ((r22.f11170c & 1024) == 0) goto L39;
        if ((r22 instanceof AbstractC0132n) == false) goto L39;
        AbstractC1005p r53 = ((AbstractC0132n) r22).f1296t;
    L25:
        if (r53 == null) goto L37;
        if ((r53.f11170c & 1024) == 0) goto L36;
        r92 = r92 + 1;
        if (r92 != 1) goto L31;
        r22 = r53;
        goto L36
    L31:
        if (r42 != null) goto L33;
        r42 = new U.d(new AbstractC1005p[16]);
    L33:
        if (r22 == null) goto L35;
        r42.b(r22);
        r22 = null;
    L35:
        r42.b(r53);
    L36:
        r53 = r53.f11173f;
        goto L25
    L37:
        if (r92 == 1) goto L11;
    L39:
        r22 = AbstractC0124f.f(r42);
        goto L11
    L15:
        j0.r r23 = (j0.r) r22;
        if (r23.u0().f12642a == false) goto L19;
        boolean r04 = AbstractC1215d.B(r23);
    L18:
        r9 = r04;
    L84:
        return Boolean.valueOf(r9);
    L19:
        r04 = AbstractC1215d.i(r23, 7, r52);
        goto L18
    L40:
        AbstractC1005p r05 = r03.f11168a;
        if (r05.f11180r == false) goto L86;
        U.d r24 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r43 = r05.f11173f;
        if (r43 != null) goto L45;
        AbstractC0124f.b(r24, r05);
    L47:
        if (r24.m() == false) goto L84;
        AbstractC1005p r06 = (AbstractC1005p) r24.o(r24.f6956c - 1);
        if ((r06.f11171d & 1024) == 0) goto L50;
    L51:
        if (r06 == null) goto L47;
        if ((r06.f11170c & 1024) != 0) goto L54;
        r06 = r06.f11173f;
        goto L51
    L54:
        U.d r44 = null;
    L55:
        if (r06 == null) goto L47;
        if ((r06 instanceof j0.r) == true) goto L58;
        if ((r06.f11170c & 1024) == 0) goto L81;
        if ((r06 instanceof AbstractC0132n) == false) goto L81;
        AbstractC1005p r10 = ((AbstractC0132n) r06).f1296t;
        int r11 = 0;
    L67:
        if (r10 == null) goto L79;
        if ((r10.f11170c & 1024) == 0) goto L78;
        r11 = r11 + 1;
        if (r11 != 1) goto L73;
        r06 = r10;
        goto L78
    L73:
        if (r44 != null) goto L75;
        r44 = new U.d(new AbstractC1005p[16]);
    L75:
        if (r06 == null) goto L77;
        r44.b(r06);
        r06 = null;
    L77:
        r44.b(r10);
    L78:
        r10 = r10.f11173f;
        goto L67
    L79:
        if (r11 == 1) goto L55;
    L81:
        r06 = AbstractC0124f.f(r44);
        goto L55
    L58:
        j0.r r07 = (j0.r) r06;
        if (r07.u0().f12642a == false) goto L61;
        r04 = AbstractC1215d.B(r07);
        goto L18
    L61:
        r04 = AbstractC1215d.i(r07, 7, r52);
        goto L18
    L50:
        AbstractC0124f.b(r24, r06);
        goto L47
    L45:
        r24.b(r43);
        goto L47
    L86:
        throw new IllegalStateException("visitChildren called on an unattached node");
    L87:
        ((C1790A) this.f6636b).f15899z.invoke();
        return Boolean.TRUE;
    L89:
        HashMap r08 = new HashMap();
        AbstractC1780b r32 = (AbstractC1780b) this.f6636b;
        r08.put("id", new C1848a("id", r32.b()));
        r08.put("type", new C1848a("type", r32.c()));
        String r25 = r32.f15876a;
        if (r25 == null) goto L92;
        r08.put("source", new C1848a("source", r25));
    L92:
        return r08;
    L97:
        C1621I r09 = (C1621I) this.f6636b;
        int r26 = r09.f15126k;
        C0461b0 r010 = r09.f15124h;
        if (r26 != r010.f()) goto L101;
        r010.g(r010.f() + 1);
    L101:
        return C1514n.f14137a;
    L102:
        c1.s r011 = (c1.s) this.f6636b;
        InterfaceC0066p r27 = c1.s.g(r011);
        if (r27 != null) goto L105;
    L107:
        r27 = null;
    L108:
        if (r27 != null) goto L110;
    L112:
        boolean r012 = false;
    L114:
        return Boolean.valueOf(r012);
    L110:
        if (r011.m2getPopupContentSizebOM6tXw() == null) goto L112;
        r012 = true;
        goto L114
    L105:
        if (r27.E() == false) goto L107;
    L115:
        c0.v r28 = (c0.v) this.f6636b;
        U.d r33 = r28.f9726f;
        monitor-enter(r33);
    L153:
        th = move-exception;
        throw th;
    L118:
        if (r28.f9723c == true) goto L155;
        r28.f9723c = true;     // Catch: Throwable -> L153
        U.d r013 = r28.f9726f;     // Catch: Throwable -> L148
        int r54 = r013.f6956c;     // Catch: Throwable -> L148
        if (r54 <= 0) goto L150;
        Object[] r014 = r013.f6954a;     // Catch: Throwable -> L148
        int r6 = 0;
    L123:
        c0.u r7 = (c0.u) r014[r6];     // Catch: Throwable -> L148
        C1585C r8 = r7.g;     // Catch: Throwable -> L148
        Object[] r93 = r8.f14997b;     // Catch: Throwable -> L148
        long[] r102 = r8.f14996a;     // Catch: Throwable -> L148
        int r112 = r102.length - 2;
        if (r112 < 0) goto L141;
        int r12 = 0;
    L126:
        long r13 = r102[r12];     // Catch: Throwable -> L148
        int r16 = r54;
        if (((((~r13) << 7) & r13) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L138;
        int r55 = 8;
        int r45 = 8 - ((~(r12 - r112)) >>> 31);     // Catch: Throwable -> L148
        int r15 = 0;
    L129:
        if (r15 >= r45) goto L135;
        if ((r13 & 255) >= 128) goto L133;
        Object[] r18 = r014;
        r7.f9711a.invoke(r93[(r12 << 3) + r15]);     // Catch: Throwable -> L148
        int r015 = 8;
    L134:
        r13 = r13 >> r015;     // Catch: Throwable -> L148
        r15 = r15 + 1;     // Catch: Throwable -> L148
        r55 = r015;
        r014 = r18;
        goto L129
    L133:
        r18 = r014;
        r015 = r55;
        goto L134
    L135:
        Object[] r182 = r014;
        if (r45 != r55) goto L142;
    L139:
        if (r12 == r112) goto L142;
        r12 = r12 + 1;     // Catch: Throwable -> L148
        r54 = r16;
        r014 = r182;
    L142:
        r8.b();     // Catch: Throwable -> L148
        r6 = r6 + 1;
        int r016 = r16;
        if (r6 >= r016) goto L150;
        r54 = r016;
        r014 = r182;
        goto L123
    L138:
        r182 = r014;
        goto L139
    L141:
        r182 = r014;
        r16 = r54;
    L150:
        r28.f9723c = false;     // Catch: Throwable -> L153
        goto L155
    L148:
        th = move-exception;
        r28.f9723c = false;     // Catch: Throwable -> L153
        throw th;     // Catch: Throwable -> L153
    L155:
        monitor-exit(r33);
        if (c0.v.a((c0.v) this.f6636b) == true) goto L115;
        return C1514n.f14137a;
    L162:
        C0714b r017 = (C0714b) this.f6636b;
        InterfaceC0725m r29 = r017.f9435a;
        Object r34 = r017.f9438d;
        if (r34 == null) goto L167;
        return r29.f(r017, r34);
    L167:
        throw new IllegalArgumentException("Value should be initialized");
    L168:
        W0.b r018 = (W0.b) this.f6636b;
        if (((C1246f) r018.f7171c.getValue()).f12886a == 9205357640488583168L) goto L173;
        C0467e0 r210 = r018.f7171c;
        if (C1246f.e(((C1246f) r210.getValue()).f12886a) == true) goto L173;
        return r018.f7169a.b(((C1246f) r210.getValue()).f12886a);
    L173:
        return null;
    L7:
        return ((w0.g) this.f6636b).u0();
    L9:
        return ((w0.d) this.f6636b).f16323c;
    L94:
        return Long.valueOf(((f0) this.f6636b).b());
    L96:
        return Float.valueOf(AbstractC1751d.k(((L5.D) this.f6636b).d()));
    L177:
        return new BaseInputConnection(((F) this.f6636b).f6637a, false);
    }
}
