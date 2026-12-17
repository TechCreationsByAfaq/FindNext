package a2;

import A.AbstractC0005b;
import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.C0010d0;
import A.C0011e;
import A.C0027v;
import C.C0102d;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import L5.C0319x;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.C0500w;
import S.InterfaceC0473h0;
import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.neartrack.familygps.R;
import d.C0966h;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0998i;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import l0.C1292u;
import m5.C1380c;
import o5.C1512l;
import p5.AbstractC1546l;
import u.AbstractC1742A;
import u.AbstractC1751d;
import v.AbstractC1817x;

/* loaded from: classes.dex */
public abstract class W2 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f8096a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final u.l0 f8097b = null;

    static {
        f8096a = AbstractC1546l.e0(new C0622r0[]{new C0622r0("en", "English", "English", "Choose your language", "Continue"), new C0622r0("ur", "Urdu", "اردو", "اپنی زبان منتخب کریں", "جاری رکھیں"), new C0622r0("ar", "Arabic", "العربية", "اختر لغتك", "متابعة"), new C0622r0("hi", "Hindi", "हिन्दी", "अपनी भाषा चुनें", "जारी रखें"), new C0622r0("bn", "Bengali", "বাংলা", "আপনার ভাষা বেছে নিন", "চালিয়ে যান"), new C0622r0("es", "Spanish", "Español", "Elige tu idioma", "Continuar"), new C0622r0("fr", "French", "Français", "Choisissez votre langue", "Continuer"), new C0622r0("de", "German", "Deutsch", "Wähle deine Sprache", "Weiter"), new C0622r0("pt", "Portuguese", "Português", "Escolha seu idioma", "Continuar"), new C0622r0("tr", "Turkish", "Türkçe", "Dilinizi seçin", "Devam et"), new C0622r0("id", "Indonesian", "Bahasa Indonesia", "Pilih bahasa Anda", "Lanjutkan"), new C0622r0("ms", "Malay", "Bahasa Melayu", "Pilih bahasa anda", "Teruskan"), new C0622r0("zh", "Chinese (Simplified)", "简体中文", "选择你的语言", "继续"), new C0622r0("ja", "Japanese", "日本語", "言語を選択", "続ける"), new C0622r0("ko", "Korean", "한국어", "언어를 선택하세요", "계속")});
        f8097b = AbstractC1751d.o(330, 2, AbstractC1742A.f15597a);
    }

    public static final void a(final int r9, C0488p r10, final int r11) {
        r10.U(-1504536678);
        if (r10.d(r9) == false) goto L5;
        int r02 = 4;
    L7:
        if (((r02 | r11) & 19) == 18) goto L9;
    L12:
        float r03 = 8;
        C0011e r22 = AbstractC0014h.g(r03);
        C1003n r32 = C1003n.f11167a;
        A.n0 r23 = A.l0.b(r22, C0991b.f11149o, r10, 6);
        int r42 = r10.f6496P;
        InterfaceC0473h0 r52 = r10.m();
        InterfaceC1006q r6 = AbstractC0990a.d(r10, r32);
        InterfaceC0129k.g.getClass();
        C0127i r7 = C0128j.f1283b;
        r10.W();
        if (r10.f6495O == false) goto L15;
        r10.l(r7);
    L16:
        C0464d.T(C0128j.f1287f, r10, r23);
        C0464d.T(C0128j.f1286e, r10, r52);
        C0126h r24 = C0128j.g;
        if (r10.f6495O == false) goto L19;
    L20:
        f5.f.w(r42, r10, r42, r24);
    L21:
        C0464d.T(C0128j.f1285d, r10, r6);
        r10.T(-1971197187);
        int r43 = 0;
    L23:
        if (r43 >= 3) goto L38;
        if (r43 == r9) goto L26;
        float r53 = r03;
    L32:
        InterfaceC1006q r54 = androidx.compose.foundation.layout.c.j(r32, r53, r03);
        if (r43 != r9) goto L36;
        long r62 = 4280315868L;
    L37:
        AbstractC0019m.a(androidx.compose.foundation.a.b(r54, l0.M.d(r62), F.e.f2236a), r10, 0);
        r43 = r43 + 1;
        goto L23
    L36:
        r62 = 4292207089L;
        goto L37
    L26:
        if (r9 != 1) goto L29;
        int r55 = 34;
    L28:
        r53 = r55;
        goto L32
    L29:
        if (r9 != 2) goto L31;
        r55 = 30;
        goto L28
    L31:
        r55 = 28;
        goto L28
    L38:
        r10.p(false);
        r10.p(true);
    L39:
        C0481l0 r102 = r10.s();
        if (r102 == null) goto L44;
        r102.f6460d = new H2(r9, r11);
        return;
    L44:
        return;
    L19:
        if (kotlin.jvm.internal.l.c(r10.I(), Integer.valueOf(r42)) == true) goto L21;
    L15:
        r10.f0();
        goto L16
    L9:
        if (r10.z() == false) goto L12;
        r10.N();
        goto L39
    L5:
        r02 = 2;
        goto L7
    }

    public static final void b(final String r16, final boolean r17, final B5.c r18, final B5.a r19, final B5.a r20, C0488p r21, final int r22) {
        kotlin.jvm.internal.l.g(r16, "code");
        kotlin.jvm.internal.l.g(r18, "onSelect");
        kotlin.jvm.internal.l.g(r19, "onBack");
        kotlin.jvm.internal.l.g(r20, "onSave");
        r21.U(-662920748);
        if (r21.f(r16) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r22 | r02;
        if (r21.g(r17) == false) goto L9;
        int r12 = 32;
    L10:
        int r04 = r03 | r12;
        if (r21.h(r18) == false) goto L13;
        int r13 = 256;
    L14:
        int r05 = r04 | r13;
        if (r21.h(r19) == false) goto L17;
        int r14 = 2048;
    L18:
        int r06 = r05 | r14;
        if (r21.h(r20) == false) goto L21;
        int r15 = 16384;
    L23:
        if (((r06 | r15) & 9363) == 9362) goto L25;
    L28:
        Iterator r07 = f8096a.iterator();
    L30:
        if (r07.hasNext() == false) goto L39;
        C0622r0 r110 = (C0622r0) r07.next();
        if (r110.f8532a.equals(r16) == false) goto L30;
        AbstractC0005b.a(AbstractC0005b.j(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.f8992c, X0.f8102d, l0.M.f12997a)), C0991b.f11144e, a0.f.b(-1662622658, new L2(r110, r20, r17, r19, r16, r18), r21), r21, 3120, 4);
    L34:
        C0481l0 r11 = r21.s();
        if (r11 == null) goto L43;
        r11.f6460d = new J2(r16, r17, r18, r19, r20, r22);
        return;
    L43:
        return;
    L39:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    L25:
        if (r21.z() == false) goto L28;
        r21.N();
        goto L34
    L21:
        r15 = 8192;
        goto L23
    L17:
        r14 = 1024;
        goto L18
    L13:
        r13 = 128;
        goto L14
    L9:
        r12 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final void c(C0102d r16, B5.a r17, C0488p r18, int r19) {
        kotlin.jvm.internal.l.g(r16, "pagerState");
        kotlin.jvm.internal.l.g(r17, "onFinish");
        r18.U(-458078657);
        if (r18.f(r16) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r19 | r02;
        if (r18.h(r17) == false) goto L9;
        int r12 = 32;
    L10:
        int r04 = r03 | r12;
        if ((r04 & 19) == 18) goto L13;
    L16:
        Object r13 = r18.I();
        if (r13 != C0480l.f6456a) goto L19;
        C0500w r22 = new C0500w(C0464d.A(r18));
        r18.c0(r22);
        r13 = r22;
    L19:
        Q5.c r14 = ((C0500w) r13).f6594a;
        int r15 = r19;
        AbstractC0984a.b(r16, androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.f8992c, C1292u.f13067c, l0.M.f12997a), null, null, 0.0f, null, null, false, null, null, a0.f.b(66721761, new O2(r17, r16, r14), r18), r18, (r04 & 14) | 48);
    L20:
        C0481l0 r05 = r18.s();
        if (r05 == null) goto L24;
        r05.f6460d = new C0562c(r16, r15, 4, r17);
        return;
    L24:
        return;
    L13:
        if (r18.z() == false) goto L16;
        r18.N();
        r15 = r19;
        goto L20
    L9:
        r12 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final void d(int r18, B5.a r19, B5.a r20, C0488p r21, int r22) {
        int r02 = 0;
        r21.U(-243910715);
        if ((r22 & 6) == 0) goto L5;
        int r12 = r22;
    L11:
        if ((r22 & 48) != 0) goto L18;
        if (r21.h(r19) == false) goto L15;
        int r32 = 32;
    L16:
        r12 = r12 | r32;
        goto L18
    L15:
        r32 = 16;
    L18:
        if ((r22 & 384) != 0) goto L25;
        if (r21.h(r20) == false) goto L22;
        int r33 = 256;
    L23:
        r12 = r12 | r33;
        goto L25
    L22:
        r33 = 128;
    L25:
        if ((r12 & 147) != 146) goto L31;
        if (r21.z() == false) goto L31;
        r21.N();
    L41:
        C0481l0 r03 = r21.s();
        if (r03 == null) goto L45;
        r03.f6460d = new K0(r18, r19, r20, r22);
        return;
    L45:
        return;
    L31:
        if (r18 == 0) goto L35;
        if (r18 == 1) goto L34;
        C1512l r34 = new C1512l(Integer.valueOf(R.drawable.onboard_circle), "Your family circle", "Everyone stays in control. Stop sharing\nwhenever you want.");
    L36:
        int r42 = ((Number) r34.f14133a).intValue();
        String r52 = (String) r34.f14134b;
        String r6 = (String) r34.f14135c;
        if (r18 != 2) goto L39;
        boolean r8 = true;
    L40:
        long r15 = l0.M.d(4283457661L);
        FillElement r13 = androidx.compose.foundation.layout.c.f8992c;
        WeakHashMap r23 = A.y0.f222v;
        C0010d0 r35 = new C0010d0(A.T.f(r21).f231k);
        C0.g r24 = A.B0.f6a;
        AbstractC0005b.a(AbstractC0990a.b(r13, new A.A0(r35, r02)), null, a0.f.b(-492280677, new S2(r42, r19, r15, r52, r6, r18, r8, r20), r21), r21, 3072, 6);
        goto L41
    L39:
        r8 = false;
        goto L40
    L34:
        r34 = new C1512l(Integer.valueOf(R.drawable.onboard_tracker), "Find My Lost Phone", "Add family to your circle and locate a\nlost phone from their device.");
        goto L36
    L35:
        r34 = new C1512l(Integer.valueOf(R.drawable.onboard_map), "See where your family is", "Home, school and office: everyone live\non one clear map.");
        goto L36
    L5:
        if (r21.d(r18) == false) goto L7;
        int r14 = 4;
    L8:
        r12 = r14 | r22;
        goto L11
    L7:
        r14 = 2;
        goto L8
    }

    public static final void e(final N1 r27, final String r28, final float r29, final B5.a r30, C0488p r31, final int r32) {
        r31.U(1648095719);
        if (r31.f(r27) == false) goto L5;
        int r42 = 4;
    L6:
        int r43 = r32 | r42;
        if (r31.f(r28) == false) goto L9;
        int r52 = 32;
    L10:
        int r44 = r43 | r52;
        if (r31.c(r29) == false) goto L13;
        int r53 = 256;
    L14:
        int r45 = r44 | r53;
        if (r31.h(r30) == false) goto L17;
        int r54 = 2048;
    L18:
        int r46 = r45 | r54;
        if ((r46 & 1171) == 1170) goto L21;
    L24:
        C1003n r12 = C1003n.f11167a;
        InterfaceC1006q r55 = androidx.compose.foundation.a.b(AbstractC0984a.n(androidx.compose.foundation.layout.c.d(androidx.compose.foundation.layout.c.f8990a, r29), X0.g), l0.M.d(4292799479L), l0.M.f12997a);
        C0998i r13 = C0991b.f11144e;
        B0.F r6 = AbstractC0019m.e(r13, false);
        int r7 = r31.f6496P;
        InterfaceC0473h0 r8 = r31.m();
        InterfaceC1006q r56 = AbstractC0990a.d(r31, r55);
        InterfaceC0129k.g.getClass();
        C0127i r10 = C0128j.f1283b;
        r31.W();
        if (r31.f6495O == false) goto L27;
        r31.l(r10);
    L28:
        C0126h r9 = C0128j.f1287f;
        C0464d.T(r9, r31, r6);
        C0126h r62 = C0128j.f1286e;
        C0464d.T(r62, r31, r8);
        C0126h r82 = C0128j.g;
        if (r31.f6495O == false) goto L31;
    L32:
        f5.f.w(r7, r31, r7, r82);
    L33:
        C0126h r11 = C0128j.f1285d;
        C0464d.T(r11, r31, r56);
        androidx.compose.foundation.layout.a r57 = androidx.compose.foundation.layout.a.f8989a;
        h(r57.b(), r31, 0);
        r31.T(-1005608604);
        if (r28 == null) goto L36;
        AbstractC0623r1.e(r28, r57.b(), r31, (r46 >> 3) & 14);
    L36:
        r31.p(false);
        InterfaceC1006q r58 = androidx.compose.foundation.a.d(androidx.compose.foundation.layout.b.f(9), false, "Change photo or pin color", new K0.g(0), r30, 1);
        C0027v r63 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11153s, r31, 48);
        int r72 = r31.f6496P;
        InterfaceC0473h0 r83 = r31.m();
        InterfaceC1006q r59 = AbstractC0990a.d(r31, r58);
        r31.W();
        if (r31.f6495O == false) goto L39;
        r31.l(r10);
    L40:
        C0464d.T(r9, r31, r63);
        C0464d.T(r62, r31, r83);
        if (r31.f6495O == false) goto L43;
    L44:
        C0126h r64 = r82;
        f5.f.w(r72, r31, r72, r64);
    L47:
        C0464d.T(r11, r31, r59);
        InterfaceC1006q r510 = androidx.compose.foundation.layout.c.i(r12, 72);
        long r73 = C1292u.b(0.22f, r27.a());
        F.d r122 = F.e.f2236a;
        InterfaceC1006q r511 = androidx.compose.foundation.a.b(r510, r73, r122);
        B0.F r74 = AbstractC0019m.e(r13, false);
        int r84 = r31.f6496P;
        InterfaceC0473h0 r92 = r31.m();
        InterfaceC1006q r512 = AbstractC0990a.d(r31, r511);
        r31.W();
        if (r31.f6495O == false) goto L50;
        r31.l(r10);
    L51:
        C0464d.T(r9, r31, r74);
        C0464d.T(r62, r31, r92);
        if (r31.f6495O == false) goto L54;
    L55:
        f5.f.w(r84, r31, r84, r64);
    L56:
        C0464d.T(r11, r31, r512);
        I2.b.a(r27.b(), r27.a(), 40, r27.f7919d, r31, 384);
        r31.p(true);
        String r47 = K5.f.C0(r27.f7916a).toString();
        if (r47.length() != 0) goto L59;
        r47 = "You";
    L59:
        P.r1.b(r47, androidx.compose.foundation.layout.b.i(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.n(androidx.compose.foundation.layout.b.f(-10), 100, 180), X0.f8100b, r122), 12, 5), C1292u.f13067c, K2.h.B(12), R0.k.f6248f, 0, new X0.i(3), K2.h.B(16), 2, false, 1, 0, null, r31, 200064, 3126, 119248);
        r31.p(true);
        r31.p(true);
    L60:
        C0481l0 r65 = r31.s();
        if (r65 == null) goto L64;
        r65.f6460d = new K2(r27, r28, r29, r30, r32);
        return;
    L64:
        return;
    L54:
        if (kotlin.jvm.internal.l.c(r31.I(), Integer.valueOf(r84)) == true) goto L56;
    L50:
        r31.f0();
        goto L51
    L43:
        if (kotlin.jvm.internal.l.c(r31.I(), Integer.valueOf(r72)) == false) goto L44;
        r64 = r82;
        goto L47
    L39:
        r31.f0();
        goto L40
    L31:
        if (kotlin.jvm.internal.l.c(r31.I(), Integer.valueOf(r7)) == true) goto L33;
    L27:
        r31.f0();
        goto L28
    L21:
        if (r31.z() == false) goto L24;
        r31.N();
        goto L60
    L17:
        r54 = 1024;
        goto L18
    L13:
        r53 = 128;
        goto L14
    L9:
        r52 = 16;
        goto L10
    L5:
        r42 = 2;
        goto L6
    }

    public static final void f(final N1 r37, final boolean r38, final String r39, final B5.c r40, final B5.c r41, final B5.c r42, final B5.c r43, final B5.a r44, C0488p r45, final int r46) {
        kotlin.jvm.internal.l.g(r40, "onName");
        kotlin.jvm.internal.l.g(r41, "onRole");
        kotlin.jvm.internal.l.g(r42, "onColor");
        kotlin.jvm.internal.l.g(r43, "onPhoto");
        kotlin.jvm.internal.l.g(r44, "onSave");
        r45.U(-1741278621);
        if (r45.f(r37) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r46 | r02;
        if (r45.g(r38) == false) goto L9;
        int r12 = 32;
    L10:
        int r04 = r03 | r12;
        if (r45.f(r39) == false) goto L13;
        int r13 = 256;
    L14:
        int r05 = r04 | r13;
        if (r45.h(r40) == false) goto L17;
        int r14 = 2048;
    L18:
        int r06 = r05 | r14;
        if (r45.h(r41) == false) goto L21;
        int r15 = 16384;
    L22:
        int r07 = r06 | r15;
        if (r45.h(r42) == false) goto L25;
        int r16 = 131072;
    L26:
        int r08 = r07 | r16;
        if (r45.h(r43) == false) goto L29;
        int r17 = 1048576;
    L30:
        int r09 = r08 | r17;
        if (r45.h(r44) == false) goto L33;
        int r18 = 8388608;
    L34:
        int r010 = r09 | r18;
        if ((4793491 & r010) == 4793490) goto L37;
    L40:
        Object r19 = (Context) r45.k(AndroidCompositionLocals_androidKt.f9091b);
        M1.v r32 = new M1.v(1);
        r45.T(-1232576422);
        boolean r47 = r45.h(r19);
        if ((r010 & 3670016) != 1048576) goto L43;
        boolean r011 = true;
    L44:
        boolean r012 = r011 | r47;
        Object r22 = r45.I();
        Object r48 = C0480l.f6456a;
        if (r012 == true) goto L47;
        if (r22 == r48) goto L47;
    L48:
        r45.p(false);
        C0966h r33 = T3.A.G(r32, (B5.c) r22, r45, 0);
        Object[] r013 = new Object[0];
        r45.T(-1232567988);
        Object r110 = r45.I();
        if (r110 != r48) goto L51;
        r110 = new G0(15);
        r45.c0(r110);
    L51:
        r45.p(false);
        S.X r52 = (S.X) T3.A.H(r013, null, (B5.a) r110, r45, 3072, 6);
        Object[] r014 = new Object[0];
        r45.T(-1232565844);
        Object r111 = r45.I();
        if (r111 != r48) goto L54;
        r111 = new G0(16);
        r45.c0(r111);
    L54:
        r45.p(false);
        S.X r162 = (S.X) T3.A.H(r014, null, (B5.a) r111, r45, 3072, 6);
        List r192 = AbstractC1546l.e0(new String[]{"Mom", "Dad", "Son", "Daughter", "Grandparent", "Other"});
        M0.J r322 = new M0.J(X0.f8100b, K2.h.B(17), R0.k.f6248f, 0, 0, 0, 16777208);
        InterfaceC1006q r015 = AbstractC0984a.n(androidx.compose.foundation.layout.c.e(androidx.compose.foundation.layout.c.f8990a, 78, Float.NaN), F.e.a(16));
        long r112 = C1292u.f13067c;
        D3.f r34 = l0.M.f12997a;
        AbstractC0005b.a(AbstractC0990a.b(AbstractC0005b.j(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.f8992c, l0.M.d(4294047741L), r34)), new A.Q(3, 3)), C0991b.f11141b, a0.f.b(2018524601, new C0624r2(r38, r37, r39, r52, androidx.compose.foundation.a.b(r015, r112, r34), r40, r322, r44, r162, r192, r41), r45), r45, 3120, 4);
        if (((Boolean) r52.getValue()).booleanValue() == false) goto L62;
        r45.T(-1232452824);
        boolean r113 = r45.f(r52);
        Object r23 = r45.I();
        if (r113 == true) goto L59;
        if (r23 == r48) goto L59;
    L60:
        r45.p(false);
        P.E0.a((B5.a) r23, a0.f.b(735196662, new U1(r52, 1), r45), null, null, AbstractC0641w.f8646b, a0.f.b(2007143697, new S(r33, r37, r42, 1), r45), null, 0, 0, 0, 0, 0.0f, null, r45, 1769520, 16284);
    L59:
        r23 = new A0(r52, 10);
        r45.c0(r23);
    L62:
        C0481l0 r10 = r45.s();
        if (r10 == null) goto L66;
        r10.f6460d = new I2(r37, r38, r39, r40, r41, r42, r43, r44, r46);
        return;
    L66:
        return;
    L47:
        r22 = new D3.m(8, r19, r43);
        r45.c0(r22);
        goto L48
    L43:
        r011 = false;
        goto L44
    L37:
        if (r45.z() == false) goto L40;
        r45.N();
        goto L62
    L33:
        r18 = 4194304;
        goto L34
    L29:
        r17 = 524288;
        goto L30
    L25:
        r16 = 65536;
        goto L26
    L21:
        r15 = 8192;
        goto L22
    L17:
        r14 = 1024;
        goto L18
    L13:
        r13 = 128;
        goto L14
    L9:
        r12 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final void g(int r9, C0488p r10) {
        r10.U(1898753877);
        if (r9 == 0) goto L5;
    L8:
        AbstractC0005b.a(AbstractC0005b.j(androidx.compose.foundation.a.a(androidx.compose.foundation.layout.c.f8992c, C1380c.j(AbstractC1546l.e0(new C1292u[]{new C1292u(I0.a.f2927a.a((Context) r10.k(AndroidCompositionLocals_androidKt.f9091b), R.color.splash_background)), new C1292u(X0.f8102d)}), 0.0f, 14))), null, a0.f.b(952810303, new O(AbstractC1751d.f(AbstractC1751d.m(0, r10), 1.0f, AbstractC1751d.l(AbstractC1751d.o(850, 2, AbstractC1742A.f15599c)), r10, 29112, 0), 4), r10), r10, 3072, 6);
    L9:
        C0481l0 r102 = r10.s();
        if (r102 == null) goto L13;
        r102.f6460d = new C0319x(r9);
        return;
    L13:
        return;
    L5:
        if (r10.z() == false) goto L8;
        r10.N();
        goto L9
    }

    public static final void h(InterfaceC1006q r32, C0488p r42, int r52) {
        kotlin.jvm.internal.l.g(r32, "modifier");
        r42.U(-1807953868);
        if (r42.f(r32) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r52;
        if ((r03 & 3) == 2) goto L9;
    L12:
        r42.T(-2110658315);
        Object r12 = r42.I();
        if (r12 != C0480l.f6456a) goto L15;
        r12 = new J5.o(4);
        r42.c0(r12);
    L15:
        r42.p(false);
        AbstractC1817x.a(r32, (B5.c) r12, r42, (r03 & 14) | 48);
    L16:
        C0481l0 r43 = r42.s();
        if (r43 == null) goto L20;
        r43.f6460d = new K5.n(r32, r52, 5);
        return;
    L20:
        return;
    L9:
        if (r42.z() == false) goto L12;
        r42.N();
        goto L16
    L5:
        r02 = 2;
        goto L6
    }
}
