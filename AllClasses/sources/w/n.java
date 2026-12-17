package w;

import A.AbstractC0014h;
import A.AbstractC0025t;
import A.C0011e;
import A.C0023q;
import A.C0027v;
import A.C0029x;
import A.T;
import A.l0;
import A.n0;
import A.x0;
import B.H;
import D0.C0126h;
import D0.C0128j;
import D0.InterfaceC0129k;
import M0.J;
import P.C0407g;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.w;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0997h;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.C1292u;
import l0.D;
import l0.M;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final w f16313a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C1833a f16314b = null;

    static {
        f16313a = new w(14);
        long r32 = C1292u.f13067c;
        long r7 = C1292u.f13066b;
        f16314b = new C1833a(r32, r7, r7, C1292u.b(0.38f, r7), C1292u.b(0.38f, r7));
    }

    public static final void a(C1833a r11, a0.a r12, C0488p r13, int r14) {
        InterfaceC1006q r02 = C1003n.f11167a;
        r13.U(-921259293);
        if (r13.f(r11) == false) goto L5;
        int r15 = 4;
    L6:
        int r16 = r15 | r14;
        if (r13.f(r02) == false) goto L9;
        int r22 = 32;
    L11:
        if (((r16 | r22) & 147) == 146) goto L13;
    L16:
        float r17 = AbstractC1840h.f16297d;
        F.d r42 = F.e.a(AbstractC1840h.f16298e);
        float r32 = 0;
        if (Float.compare(r17, r32) <= 0) goto L19;
        boolean r52 = true;
    L20:
        long r8 = D.f12987a;
        if (Float.compare(r17, r32) > 0) goto L23;
        if (r52 == true) goto L23;
    L24:
        InterfaceC1006q r03 = w3.b.e(androidx.compose.foundation.layout.b.j(androidx.compose.foundation.layout.b.l(androidx.compose.foundation.a.b(r02, r11.f16277a, M.f12997a)), 0.0f, AbstractC1840h.f16301i, 1), w3.b.d(r13));
        C0027v r18 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11152r, r13, 0);
        int r23 = r13.f6496P;
        InterfaceC0473h0 r33 = r13.m();
        InterfaceC1006q r04 = AbstractC0990a.d(r13, r03);
        InterfaceC0129k.g.getClass();
        B5.a r43 = C0128j.f1283b;
        r13.W();
        if (r13.f6495O == false) goto L27;
        r13.l(r43);
    L28:
        C0464d.T(C0128j.f1287f, r13, r18);
        C0464d.T(C0128j.f1286e, r13, r33);
        C0126h r19 = C0128j.g;
        if (r13.f6495O == false) goto L31;
    L32:
        f5.f.w(r23, r13, r23, r19);
    L33:
        C0464d.T(C0128j.f1285d, r13, r04);
        r12.invoke(C0029x.f217a, r13, 54);
        r13.p(true);
    L34:
        C0481l0 r132 = r13.s();
        if (r132 == null) goto L38;
        r132.f6460d = new C0023q(r11, r12, r14, 14);
        return;
    L38:
        return;
    L31:
        if (kotlin.jvm.internal.l.c(r13.I(), Integer.valueOf(r23)) == true) goto L33;
    L27:
        r13.f0();
    L23:
        r02 = new ShadowGraphicsLayerElement(r42, r52, r8, r8);
        goto L24
    L19:
        r52 = false;
        goto L20
    L13:
        if (r13.z() == false) goto L16;
        r13.N();
        goto L34
    L9:
        r22 = 16;
        goto L11
    L5:
        r15 = 2;
        goto L6
    }

    public static final void b(String r30, boolean r31, C1833a r32, B5.a r33, C0488p r34, int r35) {
        C1003n r02 = C1003n.f11167a;
        r34.U(791018367);
        if ((r35 & 6) == 0) goto L5;
        int r12 = r35;
    L11:
        if ((r35 & 48) != 0) goto L18;
        if (r34.g(r31) == false) goto L15;
        int r22 = 32;
    L16:
        r12 = r12 | r22;
        goto L18
    L15:
        r22 = 16;
    L18:
        if ((r35 & 384) != 0) goto L25;
        if (r34.f(r32) == false) goto L22;
        int r23 = 256;
    L23:
        r12 = r12 | r23;
        goto L25
    L22:
        r23 = 128;
    L25:
        if ((r35 & 3072) != 0) goto L32;
        if (r34.f(r02) == false) goto L29;
        int r24 = 2048;
    L30:
        r12 = r12 | r24;
        goto L32
    L29:
        r24 = 1024;
    L32:
        if ((r35 & 24576) != 0) goto L39;
        if (r34.h(null) == false) goto L36;
        int r25 = 16384;
    L37:
        r12 = r12 | r25;
        goto L39
    L36:
        r25 = 8192;
    L39:
        if ((196608 & r35) == 0) goto L41;
    L45:
        int r10 = r12;
        if ((74899 & r10) == 74898) goto L48;
    L51:
        C0997h r11 = AbstractC1840h.f16299f;
        T r13 = AbstractC0014h.f131a;
        float r122 = AbstractC1840h.f16300h;
        C0011e r52 = AbstractC0014h.g(r122);
        if ((r10 & 112) != 32) goto L54;
        boolean r14 = true;
    L56:
        if ((458752 & r10) != 131072) goto L58;
        boolean r36 = true;
    L59:
        boolean r15 = r14 | r36;
        Object r37 = r34.I();
        if (r15 == false) goto L62;
    L63:
        r37 = new D4.k(r33, r31);
        r34.c0(r37);
    L64:
        InterfaceC1006q r03 = androidx.compose.foundation.a.d(r02, r31, r30, null, (B5.a) r37, 4).e(androidx.compose.foundation.layout.c.f8990a);
        float r16 = AbstractC1840h.f16294a;
        float r26 = AbstractC1840h.f16295b;
        float r38 = AbstractC1840h.f16296c;
        InterfaceC1006q r04 = androidx.compose.foundation.layout.b.j(androidx.compose.foundation.layout.c.k(r03, r16, r38, r26, r38), r122, 0.0f, 2);
        n0 r17 = l0.b(r52, r11, r34, 54);
        int r27 = r34.f6496P;
        InterfaceC0473h0 r39 = r34.m();
        InterfaceC1006q r05 = AbstractC0990a.d(r34, r04);
        InterfaceC0129k.g.getClass();
        B5.a r42 = C0128j.f1283b;
        r34.W();
        if (r34.f6495O == false) goto L67;
        r34.l(r42);
    L68:
        C0464d.T(C0128j.f1287f, r34, r17);
        C0464d.T(C0128j.f1286e, r34, r39);
        C0126h r18 = C0128j.g;
        if (r34.f6495O == false) goto L71;
    L72:
        f5.f.w(r27, r34, r27, r18);
    L73:
        C0464d.T(C0128j.f1285d, r34, r05);
        r34.T(554568909);
        r34.p(false);
        if (r31 == false) goto L77;
        long r06 = r32.f16278b;
    L78:
        J r112 = new J(r06, AbstractC1840h.j, AbstractC1840h.f16302k, AbstractC1840h.f16304m, AbstractC1840h.g, AbstractC1840h.f16303l, 16613240);
        if (1.0f <= 0.0d) goto L86;
        G.T.a(r30, new LayoutWeightElement(AbstractC0984a.s(1.0f, Float.MAX_VALUE), true), r112, 0, false, 1, 0, r34, (r10 & 14) | 1572864, 440);
        r34.p(true);
    L81:
        C0481l0 r9 = r34.s();
        if (r9 == null) goto L87;
        r9.f6460d = new m(r30, r31, r32, r33, r35);
        return;
    L87:
        return;
    L86:
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    L77:
        r06 = r32.f16280d;
        goto L78
    L71:
        if (kotlin.jvm.internal.l.c(r34.I(), Integer.valueOf(r27)) == true) goto L73;
    L67:
        r34.f0();
        goto L68
    L62:
        if (r37 != C0480l.f6456a) goto L64;
    L58:
        r36 = false;
        goto L59
    L54:
        r14 = false;
        goto L56
    L48:
        if (r34.z() == false) goto L51;
        r34.N();
        goto L81
    L41:
        if (r34.h(r33) == false) goto L43;
        int r28 = 131072;
    L44:
        r12 = r12 | r28;
        goto L45
    L43:
        r28 = 65536;
        goto L44
    L5:
        if (r34.f(r30) == false) goto L7;
        int r19 = 4;
    L8:
        r12 = r19 | r35;
        goto L11
    L7:
        r19 = 2;
        goto L8
    }

    public static final void c(C1838f r24, B5.a r25, x0 r26, C0488p r27, int r28) {
        Object r02 = C1003n.f11167a;
        r27.U(712057293);
        if ((r28 & 6) == 0) goto L5;
        int r12 = r28;
    L11:
        if ((r28 & 48) != 0) goto L18;
        if (r27.h(r25) == false) goto L15;
        int r22 = 32;
    L16:
        r12 = r12 | r22;
        goto L18
    L15:
        r22 = 16;
    L18:
        if ((r28 & 384) != 0) goto L25;
        if (r27.f(r02) == false) goto L22;
        int r03 = 256;
    L23:
        r12 = r12 | r03;
        goto L25
    L22:
        r03 = 128;
    L25:
        if ((r28 & 3072) != 0) goto L32;
        if (r27.h(r26) == false) goto L29;
        int r04 = 2048;
    L30:
        r12 = r12 | r04;
        goto L32
    L29:
        r04 = 1024;
    L32:
        if ((r12 & 1171) == 1170) goto L34;
    L37:
        Context r05 = (Context) r27.k(AndroidCompositionLocals_androidKt.f9091b);
        Object r23 = (Configuration) r27.k(AndroidCompositionLocals_androidKt.f9090a);
        boolean r29 = r27.f(r23) | r27.f(r05);
        Object r32 = r27.I();
        if (r29 == false) goto L40;
    L41:
        C1833a r210 = f16314b;
        long r33 = r210.f16277a;
        TypedArray r52 = r05.obtainStyledAttributes(R.style.Widget.PopupMenu, new int[]{R.attr.colorBackground});
        int r11 = M.D(r33);
        int r13 = r52.getColor(0, r11);
        r52.recycle();
        if (r13 != r11) goto L44;
    L43:
        long r14 = r33;
        TypedArray r06 = r05.obtainStyledAttributes(R.style.TextAppearance.Widget.PopupMenu.Large, new int[]{R.attr.textColorPrimary});
        ColorStateList r34 = r06.getColorStateList(0);
        r06.recycle();
        long r42 = r210.f16278b;
        int r07 = M.D(r42);
        Integer r112 = null;
        if (r34 == null) goto L48;
        Integer r122 = Integer.valueOf(r34.getColorForState(new int[]{R.attr.state_enabled}, r07));
    L49:
        if (r122 != null) goto L51;
    L54:
        long r18 = r42;
        long r43 = r210.f16280d;
        int r08 = M.D(r43);
        if (r34 == null) goto L57;
        r112 = Integer.valueOf(r34.getColorForState(new int[]{-16842910}, r08));
    L57:
        if (r112 != null) goto L59;
    L62:
        long r222 = r43;
    L63:
        r32 = new C1833a(r14, r18, r18, r222, r222);
        r27.c0(r32);
    L64:
        d(r24, r25, (C1833a) r32, r26, r27, (r12 & 1022) | ((r12 << 3) & 57344));
    L65:
        C0481l0 r6 = r27.s();
        if (r6 == null) goto L69;
        r6.f6460d = new H(r24, r25, r26, r28, 8);
        return;
    L69:
        return;
    L59:
        if (r112.intValue() == r08) goto L62;
        r222 = M.c(r112.intValue());
        goto L63
    L51:
        if (r122.intValue() == r07) goto L54;
        r42 = M.c(r122.intValue());
        goto L54
    L48:
        r122 = null;
        goto L49
    L44:
        r33 = M.c(r13);
        goto L43
    L40:
        if (r32 != C0480l.f6456a) goto L64;
    L34:
        if (r27.z() == false) goto L37;
        r27.N();
        goto L65
    L5:
        if (r27.f(r24) == false) goto L7;
        int r15 = 4;
    L8:
        r12 = r15 | r28;
        goto L11
    L7:
        r15 = 2;
        goto L8
    }

    public static final void d(C1838f r9, B5.a r10, C1833a r11, x0 r12, C0488p r13, int r14) {
        C1003n r02 = C1003n.f11167a;
        r13.U(1447189339);
        if ((r14 & 6) == 0) goto L5;
        int r15 = r14;
    L11:
        if ((r14 & 48) != 0) goto L18;
        if (r13.h(r10) == false) goto L15;
        int r22 = 32;
    L16:
        r15 = r15 | r22;
        goto L18
    L15:
        r22 = 16;
    L18:
        if ((r14 & 384) != 0) goto L25;
        if (r13.f(r02) == false) goto L22;
        int r03 = 256;
    L23:
        r15 = r15 | r03;
        goto L25
    L22:
        r03 = 128;
    L25:
        if ((r14 & 3072) != 0) goto L32;
        if (r13.f(r11) == false) goto L29;
        int r04 = 2048;
    L30:
        r15 = r15 | r04;
        goto L32
    L29:
        r04 = 1024;
    L32:
        if ((r14 & 24576) != 0) goto L39;
        if (r13.h(r12) == false) goto L36;
        int r05 = 16384;
    L37:
        r15 = r15 | r05;
        goto L39
    L36:
        r05 = 8192;
    L39:
        if ((r15 & 9363) == 9362) goto L41;
    L44:
        c1.j.a(r9, r10, f16313a, a0.f.b(795909757, new C0023q(15, r11, r12), r13), r13, ((r15 & 14) | 3456) | (r15 & 112), 0);
    L45:
        C0481l0 r132 = r13.s();
        if (r132 == null) goto L49;
        r132.f6460d = new C0407g(r9, r10, r11, r12, r14, 3);
        return;
    L49:
        return;
    L41:
        if (r13.z() == false) goto L44;
        r13.N();
        goto L45
    L5:
        if (r13.f(r9) == false) goto L7;
        int r16 = 4;
    L8:
        r15 = r16 | r14;
        goto L11
    L7:
        r16 = 2;
        goto L8
    }
}
