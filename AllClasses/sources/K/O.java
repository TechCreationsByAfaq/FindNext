package K;

import B0.InterfaceC0066p;
import B3.C0098x;
import E0.C0189g1;
import E0.C0190h;
import E0.C0191h0;
import E0.InterfaceC0186f1;
import E0.InterfaceC0222x0;
import G.C0253z;
import G.y0;
import G.z0;
import M0.C0322a;
import M0.C0324c;
import M0.C0325d;
import M0.C0327f;
import S.C0464d;
import S.C0467e0;
import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import android.view.ActionMode;
import d4.AbstractC0984a;
import j0.C1219h;
import java.util.ArrayList;
import java.util.List;
import k0.C1243c;
import k0.C1244d;
import l0.C1292u;
import p5.AbstractC1546l;
import t0.C1708b;
import t0.InterfaceC1707a;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final z0 f3201a;

    /* renamed from: b, reason: collision with root package name */
    public S0.v f3202b;

    /* renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.m f3203c;

    /* renamed from: d, reason: collision with root package name */
    public G.W f3204d;

    /* renamed from: e, reason: collision with root package name */
    public final C0467e0 f3205e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC0222x0 f3206f;
    public InterfaceC0186f1 g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC1707a f3207h;

    /* renamed from: i, reason: collision with root package name */
    public j0.n f3208i;
    public final C0467e0 j;

    /* renamed from: k, reason: collision with root package name */
    public final C0467e0 f3209k;

    /* renamed from: l, reason: collision with root package name */
    public long f3210l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f3211m;

    /* renamed from: n, reason: collision with root package name */
    public long f3212n;

    /* renamed from: o, reason: collision with root package name */
    public final C0467e0 f3213o;

    /* renamed from: p, reason: collision with root package name */
    public final C0467e0 f3214p;

    /* renamed from: q, reason: collision with root package name */
    public int f3215q;

    /* renamed from: r, reason: collision with root package name */
    public S0.B f3216r;

    /* renamed from: s, reason: collision with root package name */
    public K f3217s;

    /* renamed from: t, reason: collision with root package name */
    public final M f3218t;

    /* renamed from: u, reason: collision with root package name */
    public final L3.c f3219u;

    public O(z0 r7) {
        this.f3201a = r7;
        this.f3202b = G.T.f2376c;
        this.f3203c = B.f3162d;
        S0.B r72 = new S0.B(null, 0, 7);
        S.Q r42 = S.Q.f6396f;
        this.f3205e = C0464d.M(r72, r42);
        Boolean r73 = Boolean.TRUE;
        this.j = C0464d.M(r73, r42);
        this.f3209k = C0464d.M(r73, r42);
        this.f3210l = 0;
        this.f3212n = 0;
        this.f3213o = C0464d.M(null, r42);
        this.f3214p = C0464d.M(null, r42);
        this.f3215q = -1;
        this.f3216r = new S0.B(null, 0, 7);
        this.f3218t = new M(this, 1);
        this.f3219u = new L3.c(this, 5);
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [B5.c, kotlin.jvm.internal.m] */
    public static final long a(O r23, S0.B r24, long r25, boolean r27, boolean r28, C0098x r29, boolean r30) {
        G.W r6 = r23.f3204d;
        if (r6 == null) goto L178;
        y0 r62 = r6.d();
        if (r62 == null) goto L178;
        S0.v r7 = r23.f3202b;
        long r8 = r24.f6626b;
        int r10 = M0.I.f3713c;
        int r72 = r7.b((int) (r8 >> 32));
        S0.v r82 = r23.f3202b;
        long r11 = r24.f6626b;
        long r32 = I2.b.p(r72, r82.b((int) (r11 & 4294967295L)));
        int r73 = r62.b(r25, false);
        if (r28 == true) goto L10;
        if (r27 == true) goto L10;
        y0 r16 = r62;
        int r52 = (int) (r32 >> 32);
    L13:
        if (r28 == false) goto L17;
        if (r27 == true) goto L17;
        int r83 = (int) (r32 & 4294967295L);
    L18:
        K r9 = r23.f3217s;
        int r63 = -1;
        if (r27 == true) goto L25;
        if (r9 == null) goto L25;
        int r15 = r23.f3215q;
        if (r15 == (-1)) goto L25;
        r63 = r15;
    L25:
        M0.G r13 = r16.f2685a;
        if (r27 == false) goto L28;
        int r22 = r63;
        K r21 = r9;
        long r19 = r11;
        C0274o r92 = null;
        int r12 = r52;
    L29:
        int r53 = r12;
        K r152 = new K(r28, r92, new C0272m(r53, r83, r22, r13));
        if (r92 == null) goto L40;
        if (r21 == null) goto L40;
        K r14 = r21;
        if (r28 != r14.f3186b) goto L40;
        C0272m r17 = (C0272m) r14.f3188d;
        if (r53 != r17.f3276b) goto L40;
        if (r83 != r17.f3277c) goto L40;
        return r19;
    L40:
        r23.f3217s = r152;
        r23.f3215q = r73;
        switch(r29.f676a) {
            case 4: goto L110;
            case 5: goto L109;
            case 6: goto L108;
            default: goto L42;
        };
    L42:
        C0274o r18 = (C0274o) r152.f3187c;
        if (r18 != null) goto L45;
        r18 = AbstractC0984a.d(r152, C0275p.f3287c);
    L115:
        long r110 = I2.b.p(r23.f3202b.a(r18.f3283a.f3281b), r23.f3202b.a(r18.f3284b.f3281b));
        long r33 = r19;
        if (M0.I.a(r110, r33) == false) goto L119;
        return r33;
    L119:
        if (M0.I.f(r110) != M0.I.f(r33)) goto L121;
    L123:
        boolean r54 = false;
    L125:
        if (M0.I.b(r110) == true) goto L127;
    L129:
        S0.B r42 = r24;
        boolean r34 = false;
    L130:
        C0327f r43 = r42.f6625a;
        if (r30 == true) goto L133;
    L139:
        r23.f3203c.invoke(c(r43, r110));
        if (r30 == true) goto L142;
        r23.p(!M0.I.b(r110));
    L142:
        G.W r35 = r23.f3204d;
        if (r35 == null) goto L146;
        r35.f2395q.setValue(Boolean.valueOf(r30));
    L146:
        G.W r36 = r23.f3204d;
        if (r36 != null) goto L150;
    L156:
        G.W r37 = r23.f3204d;
        if (r37 != null) goto L160;
        boolean r44 = false;
    L167:
        G.W r38 = r23.f3204d;
        if (r38 == null) goto L181;
        if (M0.I.b(r110) == true) goto L173;
    L175:
        r38.f2393o.setValue(Boolean.valueOf(r44));
        goto L181
    L173:
        if (K2.h.F(r23, true) == false) goto L175;
        r44 = true;
    L181:
        return r110;
    L160:
        if (M0.I.b(r110) == true) goto L164;
        r44 = false;
        if (K2.h.F(r23, false) == false) goto L165;
        boolean r55 = true;
    L166:
        r37.f2392n.setValue(Boolean.valueOf(r55));
    L165:
        r55 = r44;
        goto L166
    L164:
        r44 = false;
        goto L165
    L150:
        if (M0.I.b(r110) == false) goto L152;
    L154:
        boolean r45 = false;
    L155:
        r36.f2391m.setValue(Boolean.valueOf(r45));
        goto L156
    L152:
        if (K2.h.F(r23, true) == false) goto L154;
        r45 = true;
        goto L155
    L133:
        if (r43.f3739a.length() <= 0) goto L139;
        if (r54 == true) goto L139;
        if (r34 == true) goto L139;
        InterfaceC1707a r39 = r23.f3207h;
        if (r39 == null) goto L139;
        ((C1708b) r39).a();
        goto L139
    L127:
        if (M0.I.b(r33) == false) goto L129;
        r42 = r24;
        r34 = true;
        goto L130
    L121:
        if (M0.I.a(I2.b.p((int) (4294967295L & r110), (int) (r110 >> 32)), r33) == false) goto L123;
        r54 = true;
        goto L125
    L45:
        C0272m r26 = (C0272m) r152.f3188d;
        boolean r310 = r152.f3186b;
        C0273n r46 = r18.f3284b;
        C0273n r56 = r18.f3283a;
        if (r310 == false) goto L48;
        C0273n r210 = AbstractC0984a.f(r152, r26, r56);
        C0273n r311 = r46;
        r46 = r56;
        r56 = r210;
    L50:
        if (kotlin.jvm.internal.l.c(r210, r46) == true) goto L115;
        if (r152.i() == 1) goto L60;
        K r111 = r152;
        if (r111.i() == 3) goto L57;
    L59:
        boolean r211 = false;
    L62:
        C0274o r47 = new C0274o(r56, r311, r211);
        C0273n r212 = r47.f3284b;
        C0273n r312 = r47.f3283a;
        C0272m r57 = (C0272m) r111.f3188d;
        if (r312.f3282c == r212.f3282c) goto L65;
        boolean r64 = r47.f3285c;
        if (r64 == false) goto L70;
        C0273n r74 = r312;
    L72:
        if (r74.f3281b != 0) goto L79;
        if (r64 == false) goto L76;
        C0273n r65 = r212;
    L78:
        if (((M0.G) r57.f3279e).f3702a.f3694a.f3739a.length() != r65.f3281b) goto L79;
    L80:
        String r66 = ((M0.G) r57.f3279e).f3702a.f3694a.f3739a;
        C0274o r75 = (C0274o) r111.f3187c;
        if (r75 == null) goto L79;
        if (r66.length() == 0) goto L79;
        String r67 = ((M0.G) r57.f3279e).f3702a.f3694a.f3739a;
        int r84 = r67.length();
        boolean r112 = r111.f3186b;
        int r113 = r57.f3276b;
        if (r113 != 0) goto L92;
        int r68 = G.T.m(0, r67);
        if (r112 == false) goto L90;
        r18 = C0274o.a(r47, AbstractC0984a.l(r312, r57, r68), null, true, 2);
        goto L115
    L90:
        r18 = C0274o.a(r47, null, AbstractC0984a.l(r212, r57, r68), false, 1);
        goto L115
    L92:
        if (r113 != r84) goto L98;
        int r69 = G.T.p(r84, r67);
        if (r112 == false) goto L96;
        r18 = C0274o.a(r47, AbstractC0984a.l(r312, r57, r69), null, false, 2);
        goto L115
    L96:
        r18 = C0274o.a(r47, null, AbstractC0984a.l(r212, r57, r69), true, 1);
        goto L115
    L98:
        if (r75.f3285c != true) goto L100;
        boolean r76 = true;
    L102:
        if ((r112 ^ r76) == false) goto L104;
        int r610 = G.T.p(r113, r67);
    L105:
        if (r112 == false) goto L107;
        r18 = C0274o.a(r47, AbstractC0984a.l(r312, r57, r610), null, r76, 2);
        goto L115
    L107:
        r18 = C0274o.a(r47, null, AbstractC0984a.l(r212, r57, r610), r76, 1);
        goto L115
    L104:
        r610 = G.T.m(r113, r67);
        goto L105
    L100:
        r76 = false;
        goto L102
    L76:
        r65 = r312;
    L79:
        r18 = r47;
        goto L115
    L70:
        r74 = r212;
        goto L72
    L65:
        if (r312.f3281b != r212.f3281b) goto L79;
    L57:
        if (r56.f3281b <= r311.f3281b) goto L59;
    L61:
        r211 = true;
        goto L62
    L60:
        r111 = r152;
        goto L61
    L48:
        r210 = AbstractC0984a.f(r152, r26, r46);
        r311 = r210;
        goto L50
    L108:
        r18 = AbstractC0984a.d(r152, C0275p.f3286b);
        goto L115
    L109:
        r18 = AbstractC0984a.d(r152, C0275p.f3287c);
        goto L115
    L110:
        C0272m r313 = (C0272m) r152.f3188d;
        C0273n r48 = r313.a(r313.f3276b);
        C0273n r314 = r313.a(r313.f3277c);
        if (r152.i() != 1) goto L113;
        boolean r114 = true;
    L114:
        r18 = new C0274o(r48, r314, r114);
        goto L115
    L113:
        r114 = false;
        goto L114
    L28:
        r19 = r11;
        int r115 = (int) (r32 >> 32);
        r21 = r9;
        int r93 = (int) (r32 & 4294967295L);
        r12 = r52;
        r22 = r63;
        r92 = new C0274o(new C0273n(v0.c.T(r13, r115), r115, 1), new C0273n(v0.c.T(r13, r93), r93, 1), M0.I.f(r32));
    L17:
        r83 = r73;
    L10:
        r16 = r62;
        r52 = r73;
    L178:
        return M0.I.f3712b;
    }

    public static S0.B c(C0327f r22, long r32) {
        return new S0.B(r22, r32, null);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [B5.c, kotlin.jvm.internal.m] */
    public final void b(boolean r42) {
        if (M0.I.b(j().f6626b) == false) goto L5;
        return;
    L5:
        InterfaceC0222x0 r02 = this.f3206f;
        if (r02 == null) goto L8;
        C0190h r03 = (C0190h) r02;
        r03.a(v0.c.Q(j()));
    L8:
        if (r42 == true) goto L10;
        return;
    L10:
        int r43 = M0.I.d(j().f6626b);
        S0.B r44 = c(j().f6625a, I2.b.p(r43, r43));
        this.f3203c.invoke(r44);
        n(G.M.f2360a);
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [B5.c, kotlin.jvm.internal.m] */
    public final void d() {
        if (M0.I.b(j().f6626b) == false) goto L5;
        return;
    L5:
        InterfaceC0222x0 r02 = this.f3206f;
        if (r02 == null) goto L8;
        C0190h r03 = (C0190h) r02;
        r03.a(v0.c.Q(j()));
    L8:
        C0327f r04 = v0.c.S(j(), j().f6625a.f3739a.length());
        C0327f r12 = v0.c.R(j(), j().f6625a.f3739a.length());
        C0324c r22 = new C0324c(r04);
        r22.b(r12);
        C0327f r05 = r22.c();
        int r13 = M0.I.e(j().f6626b);
        S0.B r06 = c(r05, I2.b.p(r13, r13));
        this.f3203c.invoke(r06);
        n(G.M.f2360a);
        this.f3201a.f2694e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [B5.c, kotlin.jvm.internal.m] */
    public final void e(C1243c r7) {
        if (M0.I.b(j().f6626b) == true) goto L13;
        G.W r02 = this.f3204d;
        if (r02 == null) goto L7;
        y0 r03 = r02.d();
    L8:
        if (r7 == null) goto L11;
        if (r03 == null) goto L11;
        int r04 = this.f3202b.a(r03.b(r7.f12873a, true));
    L12:
        this.f3203c.invoke(S0.B.a(j(), null, I2.b.p(r04, r04), 5));
    L11:
        r04 = M0.I.d(j().f6626b);
        goto L12
    L7:
        r03 = null;
    L13:
        if (r7 != null) goto L15;
    L17:
        G.M r72 = G.M.f2360a;
    L18:
        n(r72);
        p(false);
        return;
    L15:
        if (j().f6625a.f3739a.length() <= 0) goto L17;
        r72 = G.M.f2362c;
        goto L18
    }

    public final void f(boolean r32) {
        G.W r02 = this.f3204d;
        if (r02 != null) goto L5;
    L9:
        this.f3216r = j();
        p(r32);
        n(G.M.f2361b);
        return;
    L5:
        if (r02.b() == true) goto L9;
        j0.n r03 = this.f3208i;
        if (r03 == null) goto L9;
        r03.a(C1219h.f12639e);
        goto L9
    }

    public final C1243c g() {
        return (C1243c) this.f3214p.getValue();
    }

    public final boolean h() {
        return ((Boolean) this.f3209k.getValue()).booleanValue();
    }

    public final long i(boolean r13) {
        boolean r02 = true;
        G.W r12 = this.f3204d;
        if (r12 == null) goto L44;
        y0 r14 = r12.d();
        if (r14 == null) goto L45;
        M0.G r15 = r14.f2685a;
        G.W r42 = this.f3204d;
        if (r42 == null) goto L9;
        C0327f r43 = r42.f2381a.f2459a;
    L10:
        if (r43 != null) goto L13;
        return 9205357640488583168L;
    L13:
        if (kotlin.jvm.internal.l.c(r43.f3739a, r15.f3702a.f3694a.f3739a) == true) goto L15;
        return 9205357640488583168L;
    L15:
        S0.B r7 = j();
        if (r13 == false) goto L19;
        long r72 = r7.f6626b;
        int r9 = M0.I.f3713c;
        long r73 = r72 >> 32;
    L20:
        int r74 = this.f3202b.b((int) r73);
        boolean r8 = M0.I.f(j().f6626b);
        int r92 = r15.e(r74);
        M0.n r10 = r15.f3703b;
        if (r92 < r10.f3766f) goto L24;
        return 9205357640488583168L;
    L24:
        if (r13 == false) goto L26;
        if (r8 == true) goto L26;
    L28:
        int r132 = r74;
    L31:
        if (r15.a(r132) == r15.i(r74)) goto L34;
        r02 = false;
    L34:
        r10.i(r74);
        int r133 = ((C0327f) r10.f3761a.f537b).f3739a.length();
        ArrayList r32 = r10.f3767h;
        if (r74 != r133) goto L37;
        int r134 = AbstractC1546l.d0(r32);
    L38:
        M0.p r135 = (M0.p) r32.get(r134);
        C0322a r33 = r135.f3770a;
        int r136 = r135.b(r74);
        N0.y r34 = r33.f3724d;
        if (r02 == false) goto L41;
        float r137 = r34.h(r136, false);
    L42:
        long r03 = r15.f3704c;
        return I2.b.j(AbstractC0984a.v(r137, 0.0f, (int) (r03 >> 32)), AbstractC0984a.v(r10.b(r92), 0.0f, (int) (r03 & 4294967295L)));
    L41:
        r137 = r34.i(r136, false);
        goto L42
    L37:
        r134 = v0.c.H(r74, r32);
    L26:
        if (r13 == true) goto L29;
        if (r8 == true) goto L28;
    L29:
        r132 = Math.max(r74 - 1, 0);
        goto L31
    L19:
        long r75 = r7.f6626b;
        int r93 = M0.I.f3713c;
        r73 = r75 & 4294967295L;
        goto L20
    L9:
        r43 = null;
        goto L10
    L45:
        return 9205357640488583168L;
    L44:
        return 9205357640488583168L;
    }

    public final S0.B j() {
        return (S0.B) this.f3205e.getValue();
    }

    public final void k() {
        InterfaceC0186f1 r02 = this.g;
        if (r02 == null) goto L5;
        int r12 = ((C0191h0) r02).f2051d;
    L7:
        if (r12 != 1) goto L14;
        if (r02 == null) goto L15;
        C0191h0 r03 = (C0191h0) r02;
        r03.f2051d = 2;
        ActionMode r13 = r03.f2049b;
        if (r13 == null) goto L12;
        r13.finish();
    L12:
        r03.f2049b = null;
        return;
    L15:
        return;
    L14:
        return;
    L5:
        r12 = 0;
        goto L7
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [B5.c, kotlin.jvm.internal.m] */
    public final void l() {
        int r12 = 0;
        byte r22 = 2;
        byte r32 = 1;
        InterfaceC0222x0 r42 = this.f3206f;
        if (r42 == null) goto L178;
        ClipData r43 = ((C0190h) r42).f2047a.getPrimaryClip();
        C0327f r52 = null;
        if (r43 != null) goto L7;
    L149:
        r52 = null;
    L150:
        if (r52 == null) goto L179;
        C0324c r23 = new C0324c(v0.c.S(j(), j().f6625a.f3739a.length()));
        r23.b(r52);
        C0327f r13 = r23.c();
        C0327f r24 = v0.c.R(j(), j().f6625a.f3739a.length());
        C0324c r33 = new C0324c(r13);
        r33.b(r24);
        C0327f r14 = r33.c();
        int r34 = r52.f3739a.length() + M0.I.e(j().f6626b);
        this.f3203c.invoke(c(r14, I2.b.p(r34, r34)));
        n(G.M.f2360a);
        this.f3201a.f2694e = true;
        return;
    L179:
        return;
    L7:
        if (r43.getItemCount() <= 0) goto L149;
        ClipData.Item r44 = r43.getItemAt(0);
        if (r44 == null) goto L11;
        CharSequence r45 = r44.getText();
    L12:
        if (r45 == null) goto L150;
        if ((r45 instanceof Spanned) == true) goto L17;
        r52 = new C0327f(6, r45.toString(), null);
        goto L150
    L17:
        Spanned r6 = (Spanned) r45;
        Annotation[] r8 = (Annotation[]) r6.getSpans(0, r45.length(), Annotation.class);
        ArrayList r9 = new ArrayList();
        kotlin.jvm.internal.l.g(r8, "<this>");
        int r10 = r8.length - 1;
        if (r10 < 0) goto L148;
        int r122 = 0;
    L20:
        Annotation r132 = r8[r122];
        if (kotlin.jvm.internal.l.c(r132.getKey(), "androidx.compose.text.SpanStyle") == true) goto L23;
        int r142 = r12;
    L146:
        if (r122 == r10) goto L148;
        r122 = r122 + 1;
        r32 = 1;
        r12 = r142;
        r22 = 2;
        goto L20
    L23:
        int r143 = r6.getSpanStart(r132);
        int r15 = r6.getSpanEnd(r132);
        String r133 = r132.getValue();
        Parcel r53 = Parcel.obtain();
        byte[] r134 = Base64.decode(r133, r12);
        r53.unmarshall(r134, r12, r134.length);
        r53.setDataPosition(r12);
        long r21 = C1292u.g;
        long r35 = r21;
        long r232 = Y0.m.f7365c;
        long r30 = r232;
        R0.k r25 = null;
        R0.i r26 = null;
        R0.j r27 = null;
        String r29 = null;
        X0.a r322 = null;
        X0.o r332 = null;
        X0.j r37 = null;
        l0.Q r38 = null;
    L25:
        if (r53.dataAvail() <= r32) goto L31;
        byte r7 = r53.readByte();
        if (r7 == r32) goto L29;
        int r40 = r143;
        if (r7 == r22) goto L35;
        int r28 = 3;
        if (r7 == 3) goto L53;
        if (r7 != 4) goto L65;
        r32 = 1;
        if (r53.dataAvail() < 1) goto L49;
        byte r16 = r53.readByte();
        if (r16 != 0) goto L61;
    L60:
        int r17 = 0;
    L63:
        r26 = new R0.i(r17);
        r143 = r40;
        r12 = 0;
        r22 = 2;
        goto L25
    L61:
        if (r16 != 1) goto L60;
        r17 = 1;
    L49:
        r142 = 0;
    L145:
        r9.add(new C0325d(new M0.B(r21, r232, r25, r26, r27, null, r29, r30, r322, r332, null, r35, r37, r38, 49152), r40, r15));
        goto L146
    L65:
        if (r7 != 5) goto L80;
        if (r53.dataAvail() < 1) goto L49;
        byte r18 = r53.readByte();
        if (r18 != 0) goto L71;
    L70:
        r28 = 0;
    L78:
        r27 = new R0.j(r28);
    L47:
        r143 = r40;
        r12 = 0;
    L48:
        r22 = 2;
        r32 = 1;
        goto L25
    L71:
        if (r18 != 1) goto L73;
        r28 = 1;
        goto L78
    L73:
        if (r18 == 3) goto L78;
        if (r18 != 2) goto L70;
        r28 = 2;
        goto L78
    L80:
        if (r7 != 6) goto L83;
        r29 = r53.readString();
        goto L47
    L83:
        if (r7 != 7) goto L99;
        if (r53.dataAvail() < 5) goto L49;
        byte r19 = r53.readByte();
        if (r19 != 1) goto L90;
        long r210 = 4294967296L;
    L94:
        if (Y0.n.a(r210, 0) == false) goto L97;
        long r110 = Y0.m.f7365c;
    L96:
        r30 = r110;
        goto L47
    L97:
        r110 = K2.h.K(r53.readFloat(), r210);
        goto L96
    L90:
        if (r19 != 2) goto L92;
        r210 = 8589934592L;
        goto L94
    L92:
        r210 = 0;
        goto L94
    L99:
        if (r7 != 8) goto L104;
        if (r53.dataAvail() < 4) goto L49;
        r322 = new X0.a(r53.readFloat());
        goto L47
    L104:
        if (r7 != 9) goto L109;
        if (r53.dataAvail() < 8) goto L49;
        r332 = new X0.o(r53.readFloat(), r53.readFloat());
        goto L47
    L109:
        if (r7 != 10) goto L114;
        if (r53.dataAvail() < 8) goto L49;
        r35 = r53.readLong();
        int r111 = C1292u.f13071h;
        goto L47
    L114:
        if (r7 == 11) goto L116;
        r142 = 0;
        if (r7 == 12) goto L143;
    L139:
        r12 = r142;
        r143 = r40;
        goto L48
    L143:
        if (r53.dataAvail() < 20) goto L145;
        long r432 = r53.readLong();
        int r112 = C1292u.f13071h;
        r38 = new l0.Q(r432, I2.b.j(r53.readFloat(), r53.readFloat()), r53.readFloat());
        goto L139
    L116:
        if (r53.dataAvail() < 4) goto L49;
        int r113 = r53.readInt();
        if ((r113 & 2) == 0) goto L121;
        boolean r211 = true;
    L123:
        if ((r113 & 1) == 0) goto L125;
        boolean r114 = true;
    L126:
        X0.j r36 = X0.j.f7275d;
        X0.j r72 = X0.j.f7274c;
        if (r211 == false) goto L133;
        if (r114 == false) goto L133;
        r142 = 0;
        List r115 = AbstractC1546l.e0(new X0.j[]{r36, r72});
        Integer r212 = 0;
        int r39 = r115.size();
        int r73 = 0;
    L130:
        if (r73 >= r39) goto L132;
        r212 = Integer.valueOf(r212.intValue() | ((X0.j) r115.get(r73)).f7276a);
        r73 = r73 + 1;
        goto L130
    L132:
        r37 = new X0.j(r212.intValue());
    L133:
        r142 = 0;
        if (r211 == false) goto L136;
        r37 = r36;
        goto L139
    L136:
        if (r114 == false) goto L138;
        r37 = r72;
        goto L139
    L138:
        r37 = X0.j.f7273b;
        goto L139
    L125:
        r114 = false;
        goto L126
    L121:
        r211 = false;
        goto L123
    L53:
        if (r53.dataAvail() < 4) goto L49;
        r25 = new R0.k(r53.readInt());
        goto L47
    L35:
        if (r53.dataAvail() < 5) goto L49;
        byte r116 = r53.readByte();
        if (r116 != r32) goto L39;
        long r213 = 4294967296L;
    L43:
        if (Y0.n.a(r213, 0) == false) goto L46;
        long r117 = Y0.m.f7365c;
    L45:
        r232 = r117;
        goto L47
    L46:
        r117 = K2.h.K(r53.readFloat(), r213);
        goto L45
    L39:
        if (r116 != r22) goto L41;
        r213 = 8589934592L;
        goto L43
    L41:
        r213 = 0;
        goto L43
    L29:
        if (r53.dataAvail() < 8) goto L31;
        r21 = r53.readLong();
        int r74 = C1292u.f13071h;
    L31:
        r40 = r143;
        r142 = r12;
    L148:
        r52 = new C0327f(4, r45.toString(), r9);
        goto L150
    L11:
        r45 = null;
        goto L12
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [B5.c, kotlin.jvm.internal.m] */
    public final void m() {
        S0.B r02 = c(j().f6625a, I2.b.p(0, j().f6625a.f3739a.length()));
        this.f3203c.invoke(r02);
        this.f3216r = S0.B.a(this.f3216r, null, r02.f6626b, 5);
        f(true);
    }

    public final void n(G.M r32) {
        G.W r02 = this.f3204d;
        if (r02 != null) goto L5;
        return;
    L5:
        if (r02.a() != r32) goto L7;
        r02 = null;
    L7:
        if (r02 == null) goto L11;
        r02.f2389k.setValue(r32);
        return;
    }

    public final void o() {
        if (h() == false) goto L79;
        G.W r12 = this.f3204d;
        if (r12 != null) goto L7;
    L9:
        G.W r22 = null;
        if (M0.I.b(j().f6626b) == true) goto L12;
        C0253z r13 = new C0253z(this, 4);
    L13:
        boolean r32 = M0.I.b(j().f6626b);
        C0467e0 r42 = this.j;
        if (r32 == false) goto L16;
    L18:
        C0253z r33 = null;
    L20:
        if (((Boolean) r42.getValue()).booleanValue() == false) goto L29;
        InterfaceC0222x0 r43 = this.f3206f;
        if (r43 == null) goto L29;
        ClipDescription r44 = ((C0190h) r43).f2047a.getPrimaryClipDescription();
        if (r44 == null) goto L26;
        boolean r45 = r44.hasMimeType("text/*");
    L27:
        if (r45 != true) goto L29;
        C0253z r46 = new C0253z(this, 6);
    L31:
        if (M0.I.c(j().f6626b) == j().f6625a.f3739a.length()) goto L33;
        C0253z r7 = new C0253z(this, 7);
    L34:
        InterfaceC0186f1 r8 = this.g;
        if (r8 == null) goto L80;
        G.W r9 = this.f3204d;
        if (r9 != null) goto L39;
    L73:
        C0253z r92 = r7;
        C1244d r10 = C1244d.f12874e;
    L74:
        C0191h0 r82 = (C0191h0) r8;
        B3.E r23 = r82.f2050c;
        r23.f525b = r10;
        r23.f526c = r13;
        r23.f528e = r33;
        r23.f527d = r46;
        r23.f529f = r92;
        ActionMode r14 = r82.f2049b;
        if (r14 != null) goto L77;
        r82.f2051d = 1;
        r82.f2049b = C0189g1.f2046a.b(r82.f2048a, new G0.a(r23), 1);
        return;
    L77:
        r14.invalidate();
        return;
    L39:
        if (r9.f2394p == true) goto L41;
        r22 = r9;
    L41:
        if (r22 == null) goto L73;
        int r93 = this.f3202b.b((int) (j().f6626b >> 32));
        int r102 = this.f3202b.b((int) (j().f6626b & 4294967295L));
        G.W r11 = this.f3204d;
        long r122 = 0;
        if (r11 == null) goto L47;
        InterfaceC0066p r112 = r11.c();
        if (r112 == null) goto L47;
        long r142 = r112.P(i(true));
    L48:
        G.W r113 = this.f3204d;
        if (r113 == null) goto L53;
        InterfaceC0066p r114 = r113.c();
        if (r114 == null) goto L53;
        r122 = r114.P(i(false));
    L53:
        G.W r52 = this.f3204d;
        float r115 = 0.0f;
        if (r52 == null) goto L62;
        InterfaceC0066p r53 = r52.c();
        if (r53 == null) goto L62;
        y0 r6 = r22.d();
        if (r6 == null) goto L60;
        float r62 = r6.f2685a.c(r93).f12876b;
        r92 = r7;
    L61:
        float r54 = C1243c.e(r53.P(I2.b.j(0.0f, r62)));
    L63:
        G.W r63 = this.f3204d;
        if (r63 == null) goto L72;
        InterfaceC0066p r64 = r63.c();
        if (r64 == null) goto L72;
        y0 r72 = r22.d();
        if (r72 == null) goto L70;
        float r73 = r72.f2685a.c(r102).f12876b;
    L71:
        r115 = C1243c.e(r64.P(I2.b.j(0.0f, r73)));
        goto L72
    L70:
        r73 = 0.0f;
    L72:
        float r65 = Math.min(C1243c.d(r142), C1243c.d(r122));
        float r74 = Math.max(C1243c.d(r142), C1243c.d(r122));
        r10 = new C1244d(r65, Math.min(r54, r115), r74, (r22.f2381a.g.b() * 25) + Math.max(C1243c.e(r142), C1243c.e(r122)));
        goto L74
    L60:
        r92 = r7;
        r62 = 0.0f;
    L62:
        r92 = r7;
        r54 = 0.0f;
    L47:
        r142 = 0;
        goto L48
    L80:
        return;
    L33:
        r7 = null;
        goto L34
    L26:
        r45 = false;
    L29:
        r46 = null;
        goto L31
    L16:
        if (((Boolean) r42.getValue()).booleanValue() == false) goto L18;
        r33 = new C0253z(this, 5);
        goto L20
    L12:
        r13 = null;
        goto L13
    L7:
        if (((Boolean) r12.f2395q.getValue()).booleanValue() == true) goto L9;
        return;
    }

    public final void p(boolean r32) {
        G.W r02 = this.f3204d;
        if (r02 == null) goto L6;
        Boolean r12 = Boolean.valueOf(r32);
        r02.f2390l.setValue(r12);
    L6:
        if (r32 == false) goto L8;
        o();
        return;
    L8:
        k();
    }
}
