package s5;

import A.AbstractC0028w;
import A.e0;
import A.x0;
import B.H;
import B.K;
import B.u;
import B0.E;
import B0.InterfaceC0066p;
import B3.C0098x;
import C.A;
import C.C0112n;
import D4.m;
import E0.C0173b0;
import E0.i1;
import G.C0228a0;
import G.f0;
import G.y0;
import K.C0275p;
import K.C0277s;
import K.C0278t;
import K.C0281w;
import K.O;
import M0.G;
import M0.I;
import M0.n;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.P0;
import S0.B;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import androidx.lifecycle.InterfaceC0703t;
import e0.C0997h;
import e0.InterfaceC0992c;
import j0.C1219h;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import k0.C1243c;
import k0.C1244d;
import k3.r;
import l0.C1292u;
import l0.U;
import o.Q0;
import o.s1;
import o.u1;
import o5.C1514n;
import p5.AbstractC1545k;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import r1.W;
import t5.C1741b;
import t5.EnumC1740a;
import u5.AbstractC1781a;
import u5.AbstractC1783c;
import x.AbstractC1851B;
import x.EnumC1865P;
import x0.AbstractC1925n;
import x0.C1918g;
import x0.C1927p;
import x0.EnumC1919h;
import x0.y;

/* renamed from: s5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1693g implements W {

    /* renamed from: a, reason: collision with root package name */
    public static C1628f f15464a;

    /* renamed from: b, reason: collision with root package name */
    public static C1628f f15465b;

    /* renamed from: c, reason: collision with root package name */
    public static C1628f f15466c;

    /* renamed from: d, reason: collision with root package name */
    public static C1628f f15467d;

    /* renamed from: e, reason: collision with root package name */
    public static C1628f f15468e;

    public static int A(double r42, double r6) {
        if (r42 >= r6) goto L6;
        return -1;
    L6:
        if (r42 <= r6) goto L9;
        return 1;
    L9:
        if (r42 != r6) goto L12;
        return 0;
    L12:
        if (Double.isNaN(r6) == true) goto L15;
        return -1;
    L15:
        if (Double.isNaN(r42) == true) goto L17;
        return 1;
    L17:
        return 0;
    }

    public static final C0112n B(u r13, int r14, long r15, A r17, long r18, EnumC1865P r20, InterfaceC0992c r21, C0997h r22, Y0.k r23, boolean r24, int r25) {
        Object r6 = r17.d(r14);
        HashMap r26 = r13.f382d;
        List r32 = (List) r26.get(Integer.valueOf(r14));
        if (r32 != null) goto L10;
        A r33 = r13.f381c;
        Object r42 = r33.d(r14);
        r33.getClass();
        B5.e r34 = r13.f379a.a(r14, r42);
        List r02 = r13.f380b.H(r42, r34);
        int r35 = r02.size();
        ArrayList r43 = new ArrayList(r35);
        int r52 = 0;
    L6:
        if (r52 >= r35) goto L8;
        r43.add(((E) r02.get(r52)).a(r15));
        r52 = r52 + 1;
        goto L6
    L8:
        r26.put(Integer.valueOf(r14), r43);
        r32 = r43;
    L10:
        return new C0112n(r14, r25, r32, r18, r6, r20, r21, r22, r23, r24);
    }

    public static Drawable C(Context r12, int r22) {
        return Q0.d().f(r12, r22);
    }

    public static final int D(n r42, long r52, i1 r7) {
        if (r7 == null) goto L4;
        float r72 = r7.f();
    L5:
        int r02 = r42.c(C1243c.e(r52));
        if (C1243c.e(r52) >= (r42.d(r02) - r72)) goto L8;
    L16:
        return -1;
    L8:
        if (C1243c.e(r52) > (r42.b(r02) + r72)) goto L16;
        if (C1243c.d(r52) < (-r72)) goto L16;
        if (C1243c.d(r52) > (r42.f3764d + r72)) goto L16;
        return r02;
    L4:
        r72 = 0.0f;
        goto L5
    }

    public static final long E(G.W r42, C1244d r52, int r6) {
        y0 r02 = r42.d();
        if (r02 == null) goto L5;
        n r03 = r02.f2685a.f3703b;
    L6:
        InterfaceC0066p r43 = r42.c();
        C0098x r12 = M0.E.f3693b;
        if (r03 == null) goto L12;
        if (r43 == null) goto L12;
        return r03.f(r52.h(r43.A(0)), r6, r12);
    L12:
        return I.f3712b;
    L5:
        r03 = null;
        goto L6
    }

    public static final C1628f G() {
        C1628f r02 = f15466c;
        if (r02 == null) goto L5;
        return r02;
    L5:
        C1627e r03 = new C1627e("Outlined.VerifiedUser", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r12 = AbstractC1619G.f15121a;
        U r13 = new U(C1292u.f13066b);
        P0 r22 = new P0(4);
        r22.j(12.0f, 1.0f);
        r22.h(3.0f, 5.0f);
        r22.n(6.0f);
        r22.e(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        r22.e(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        r22.h(21.0f, 5.0f);
        r22.i(-9.0f, -4.0f);
        r22.c();
        r22.j(19.0f, 11.0f);
        r22.e(0.0f, 4.52f, -2.98f, 8.69f, -7.0f, 9.93f);
        r22.e(-4.02f, -1.24f, -7.0f, -5.41f, -7.0f, -9.93f);
        r22.h(5.0f, 6.3f);
        r22.i(7.0f, -3.11f);
        r22.i(7.0f, 3.11f);
        r22.h(19.0f, 11.0f);
        r22.c();
        r22.j(7.41f, 11.59f);
        r22.h(6.0f, 13.0f);
        r22.i(4.0f, 4.0f);
        r22.i(8.0f, -8.0f);
        r22.i(-1.41f, -1.42f);
        r22.h(10.0f, 14.17f);
        r22.c();
        C1627e.a(r03, r22.f6391b, r13);
        C1628f r04 = r03.b();
        f15466c = r04;
        return r04;
    }

    public static InterfaceC1690d H(InterfaceC1690d r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        if ((r12 instanceof AbstractC1783c) == false) goto L5;
        AbstractC1783c r02 = (AbstractC1783c) r12;
    L6:
        if (r02 == null) goto L12;
        InterfaceC1690d r03 = r02.intercepted();
        if (r03 != null) goto L11;
        return r12;
    L11:
        return r03;
    L12:
        return r12;
    L5:
        r02 = null;
        goto L6
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    public static final boolean I(C1918g r52) {
        ?? r53 = r52.f16734a;
        int r02 = r53.size();
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L8;
        if (AbstractC1925n.e(((C1927p) r53.get(r22)).f16755i, 2) == false) goto L12;
        r22 = r22 + 1;
        goto L3
    L12:
        return false;
    L8:
        return true;
    }

    public static final boolean J(int r12) {
        int r13 = Character.getType(r12);
        if (r13 != 23) goto L5;
    L18:
        return true;
    L5:
        if (r13 == 20) goto L18;
        if (r13 == 22) goto L18;
        if (r13 == 30) goto L18;
        if (r13 == 29) goto L18;
        if (r13 == 24) goto L18;
        if (r13 == 21) goto L18;
        return false;
    }

    public static boolean K(char r12) {
        if (Character.isWhitespace(r12) == false) goto L5;
    L8:
        return true;
    L5:
        if (Character.isSpaceChar(r12) == true) goto L8;
        return false;
    }

    public static final boolean L(int r12) {
        if (Character.isWhitespace(r12) == false) goto L5;
    L8:
        return true;
    L5:
        if (r12 == 160) goto L8;
        return false;
    }

    public static final boolean M(int r22) {
        if (L(r22) == false) goto L12;
        int r02 = Character.getType(r22);
        if (r02 == 14) goto L12;
        if (r02 == 13) goto L12;
        if (r22 == 10) goto L12;
        return true;
    L12:
        return false;
    }

    public static void P(View r22, CharSequence r32) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        s1.a(r22, r32);
        return;
    L5:
        u1 r02 = u1.f13930p;
        if (r02 == null) goto L11;
        if (r02.f13932a != r22) goto L11;
        u1.b(null);
    L11:
        if (TextUtils.isEmpty(r32) == false) goto L18;
        u1 r33 = u1.f13931q;
        if (r33 != null) goto L15;
    L17:
        r22.setOnLongClickListener(null);
        r22.setLongClickable(false);
        r22.setOnHoverListener(null);
        return;
    L15:
        if (r33.f13932a != r22) goto L17;
        r33.a();
        goto L17
    L18:
        new u1(r22, r32);
    }

    public static final ExtractedText S(B r42) {
        ExtractedText r02 = new ExtractedText();
        String r12 = r42.f6625a.f3739a;
        r02.text = r12;
        r02.startOffset = 0;
        r02.partialEndOffset = r12.length();
        r02.partialStartOffset = -1;
        long r13 = r42.f6626b;
        r02.selectionStart = I.e(r13);
        r02.selectionEnd = I.d(r13);
        r02.flags = !K5.f.m0(r42.f6625a.f3739a, '\n') ? 1 : 0;
        return r02;
    }

    public static Object T(B5.e r22, Object r32, InterfaceC1690d r42) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        InterfaceC1696j r02 = r42.getContext();
        if (r02 != C1697k.f15469a) goto L5;
        Object r03 = new t5.d(r42);
    L6:
        kotlin.jvm.internal.A.d(2, r22);
        return r22.invoke(r32, r03);
    L5:
        r03 = new t5.e(r42, r02);
        goto L6
    }

    public static final I4.c d(B5.c r12) {
        I4.b r02 = new I4.b();
        r02.f3006a = true;
        r02.f3007b = Color.parseColor("#FF1E8CAB");
        r02.f3008c = 8388691;
        r02.f3009d = 92.0f;
        r02.f3010e = 4.0f;
        r02.f3011f = 4.0f;
        r02.g = 4.0f;
        r02.f3012h = true;
        r12.invoke(r02);
        return new I4.c(r02.f3006a, r02.f3007b, r02.f3008c, r02.f3009d, r02.f3010e, r02.f3011f, r02.g, r02.f3012h);
    }

    public static final long e(float r42, float r52) {
        long r02 = Float.floatToRawIntBits(r42);
        return (Float.floatToRawIntBits(r52) & 4294967295L) | (r02 << 32);
    }

    public static final void f(Context r9, InterfaceC0703t r10, B5.c r11, C0488p r12, int r13) {
        r12.U(1220373486);
        if (r12.h(r9) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = (r02 | r13) | 16;
        if (r12.h(r11) == false) goto L9;
        int r14 = 256;
    L10:
        int r04 = r03 | r14;
        if ((r04 & 147) == 146) goto L13;
    L17:
        r12.P();
        if ((r13 & 1) != 0) goto L20;
    L24:
        r10 = (InterfaceC0703t) r12.k(O1.f.f4471a);
    L23:
        int r05 = r04 & (-113);
        r12.q();
        r12.O(null, 1469998571, 0, null);
        boolean r15 = r12.f(r9) | r12.f(r10);
        Object r22 = r12.I();
        if (r15 == false) goto L28;
    L29:
        r22 = new O1.d(r10.h());
        r12.c0(r22);
    L30:
        r12.p(false);
        g(r10, (O1.d) r22, r11, r12, r05 & 896);
    L16:
        InterfaceC0703t r52 = r10;
        C0481l0 r102 = r12.s();
        if (r102 == null) goto L35;
        r102.f6460d = new C0173b0(r9, r52, r11, r13, 3);
        return;
    L35:
        return;
    L28:
        if (r22 != C0480l.f6456a) goto L30;
    L20:
        if (r12.x() == true) goto L24;
        r12.N();
        goto L23
    L13:
        if (r12.z() == false) goto L17;
        r12.N();
        goto L16
    L9:
        r14 = 128;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final void g(InterfaceC0703t r7, O1.d r8, B5.c r9, C0488p r10, int r11) {
        r10.U(912823238);
        if ((r11 & 6) == 0) goto L5;
        int r02 = r11;
    L11:
        if ((r11 & 48) != 0) goto L18;
        if (r10.h(r8) == false) goto L15;
        int r12 = 32;
    L16:
        r02 = r02 | r12;
        goto L18
    L15:
        r12 = 16;
    L18:
        if ((r11 & 384) != 0) goto L25;
        if (r10.h(r9) == false) goto L22;
        int r13 = 256;
    L23:
        r02 = r02 | r13;
        goto L25
    L22:
        r13 = 128;
    L25:
        if ((r02 & 147) == 146) goto L27;
    L30:
        r10.O(null, 657406551, 0, null);
        boolean r14 = r10.h(r8);
        if ((r02 & 896) != 256) goto L33;
        boolean r03 = true;
    L34:
        boolean r04 = (r03 | r14) | r10.h(r7);
        Object r15 = r10.I();
        if (r04 == false) goto L37;
    L38:
        r15 = new e0(r7, r8, r9, 6);
        r10.c0(r15);
    L39:
        r10.p(false);
        C0464d.d(r7, r8, (B5.c) r15, r10);
    L40:
        C0481l0 r102 = r10.s();
        if (r102 == null) goto L44;
        r102.f6460d = new H(r7, r8, r9, r11, 3);
        return;
    L44:
        return;
    L37:
        if (r15 != C0480l.f6456a) goto L39;
    L33:
        r03 = false;
        goto L34
    L27:
        if (r10.z() == false) goto L30;
        r10.N();
        goto L40
    L5:
        if (r10.h(r7) == false) goto L7;
        int r05 = 4;
    L8:
        r02 = r05 | r11;
        goto L11
    L7:
        r05 = 2;
        goto L8
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    public static final Object h(y r7, AbstractC1781a r8) {
        if ((r8 instanceof C0277s) == false) goto L7;
        C0277s r02 = (C0277s) r8;
        int r12 = r02.f3301c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f3301c = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f3300b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f3301c;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        r7 = r02.f3299a;
        K2.h.R(r82);
    L18:
        C1918g r83 = (C1918g) r82;
        ?? r23 = r83.f16734a;
        int r42 = r23.size();
        int r52 = 0;
    L19:
        if (r52 >= r42) goto L25;
        if (AbstractC1925n.a((C1927p) r23.get(r52)) == false) goto L15;
        r52 = r52 + 1;
    L15:
        EnumC1919h r84 = EnumC1919h.f16739b;
        r02.f3299a = r7;
        r02.f3301c = 1;
        r82 = r7.a(r84, r02);
        if (r82 != r13) goto L18;
        return r13;
    L25:
        return r83;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r82);
    L7:
        r02 = new C0277s(r8);
        goto L8
    }

    public static final long i(G.W r22, C1244d r32, C1244d r42, int r52) {
        long r02 = E(r22, r32, r52);
        if (I.b(r02) == true) goto L10;
        long r23 = E(r22, r42, r52);
        if (I.b(r23) == true) goto L11;
        int r43 = (int) (r02 >> 32);
        int r24 = (int) (r23 & 4294967295L);
        return I2.b.p(Math.min(r43, r43), Math.max(r24, r24));
    L11:
        return I.f3712b;
    L10:
        return I.f3712b;
    }

    public static final boolean j(G r42, int r52) {
        int r02 = r42.e(r52);
        if (r52 == r42.h(r02)) goto L11;
        if (r52 == r42.d(r02, false)) goto L11;
        if (r42.a(r52) != r42.a(r52 - 1)) goto L14;
        return false;
    L14:
        return true;
    L11:
        if (r42.i(r52) != r42.a(r52)) goto L14;
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.util.List] */
    public static final Object k(y r16, L3.c r17, K r18, C1918g r19, AbstractC1781a r20) {
        y r02 = r16;
        L3.c r7 = r17;
        int r8 = 0;
        if ((r20 instanceof C0278t) == false) goto L8;
        C0278t r42 = (C0278t) r20;
        int r52 = r42.f3305d;
        if ((r52 & Integer.MIN_VALUE) == 0) goto L8;
        r42.f3305d = r52 - Integer.MIN_VALUE;
    L7:
        C0278t r10 = r42;
        Object r32 = r10.f3304c;
        EnumC1740a r11 = EnumC1740a.f15587a;
        int r43 = r10.f3305d;
        if (r43 == 0) goto L25;
        if (r43 == 1) goto L16;
        if (r43 != 2) goto L15;
        L3.c r03 = r10.f3303b;
        y r12 = r10.f3302a;
        K2.h.R(r32);
        r7 = r03;
        r02 = r12;
    L66:
        if (((Boolean) r32).booleanValue() == false) goto L73;
        ?? r04 = r02.f16790e.f16710w.f16734a;
        int r13 = r04.size();
    L68:
        if (r8 >= r13) goto L73;
        C1927p r22 = (C1927p) r04.get(r8);
        if (AbstractC1925n.b(r22) == false) goto L72;
        r22.a();
    L72:
        r8 = r8 + 1;
    L73:
        r7.getClass();
    L75:
        return C1514n.f14137a;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        L3.c r05 = r10.f3303b;
        y r14 = r10.f3302a;
        K2.h.R(r32);
        if (((Boolean) r32).booleanValue() == false) goto L24;
        ?? r15 = r14.f16790e.f16710w.f16734a;
        int r23 = r15.size();
    L19:
        if (r8 >= r23) goto L24;
        C1927p r33 = (C1927p) r15.get(r8);
        if (AbstractC1925n.b(r33) == false) goto L23;
        r33.a();
    L23:
        r8 = r8 + 1;
    L24:
        r05.getClass();
        goto L75
    L25:
        K2.h.R(r32);
        C1927p r34 = (C1927p) r18.f296d;
        C1927p r44 = (C1927p) r19.f16734a.get(0);
        if (r34 == null) goto L37;
        long r53 = r44.f16749b - r34.f16749b;
        i1 r132 = (i1) r18.f295c;
        if (r53 >= r132.b()) goto L37;
        float r54 = AbstractC1851B.f16381a;
        if (AbstractC1925n.e(r34.f16755i, 2) == false) goto L32;
        float r55 = r132.d() * AbstractC1851B.f16381a;
    L34:
        if (C1243c.c(C1243c.h(r34.f16750c, r44.f16750c)) >= r55) goto L36;
        int r56 = 1;
        r18.f294b++;
    L39:
        r18.f296d = r44;
        r8 = 0;
        C1927p r9 = (C1927p) r19.f16734a.get(0);
        int r110 = r18.f294b;
        if (r110 == r56) goto L45;
        if (r110 == 2) goto L44;
        C0098x r111 = C0275p.f3290f;
    L43:
        C0098x r133 = r111;
        long r112 = r9.f16750c;
        O r35 = (O) r7.f3528b;
        if (r35.h() == true) goto L49;
    L60:
        boolean r57 = false;
    L61:
        if (r57 == false) goto L75;
        x0 r113 = new x0(15, r7, r133);
        r10.f3302a = r02;
        r10.f3303b = r7;
        r10.f3305d = 2;
        r32 = AbstractC1851B.c(r02, r9.f16748a, r113, r10);
        if (r32 != r11) goto L66;
        return r11;
    L49:
        if (r35.j().f6625a.f3739a.length() == 0) goto L60;
        G.W r45 = r35.f3204d;
        if (r45 == null) goto L60;
        if (r45.d() == null) goto L60;
        j0.n r46 = r35.f3208i;
        if (r46 == null) goto L59;
        r46.a(C1219h.f12639e);
    L59:
        r35.f3210l = r112;
        r35.f3215q = -1;
        r35.f(true);
        r17.u(r35.j(), r35.f3210l, true, r133);
        r57 = true;
        goto L61
    L44:
        r111 = C0275p.f3289e;
        goto L43
    L45:
        r111 = C0275p.f3288d;
        goto L43
    L36:
        r56 = 1;
    L38:
        r18.f294b = r56;
        goto L39
    L32:
        r55 = r132.d();
    L37:
        r56 = 1;
    L8:
        r42 = new C0278t(r20);
        goto L7
    }

    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    public static final Object l(y r11, f0 r12, C1918g r13, AbstractC1781a r14) {
        int r02 = 1;
        if ((r14 instanceof C0281w) == false) goto L7;
        C0281w r15 = (C0281w) r14;
        int r22 = r15.f3319e;
        if ((r22 & Integer.MIN_VALUE) == 0) goto L7;
        r15.f3319e = r22 - Integer.MIN_VALUE;
    L8:
        Object r142 = r15.f3318d;
        EnumC1740a r23 = EnumC1740a.f15587a;
        int r32 = r15.f3319e;
        int r42 = 0;
        if (r32 == 0) goto L22;
        if (r32 == 1) goto L19;
        if (r32 != 2) goto L18;
        r12 = r15.f3316b;
        r11 = r15.f3315a;
        K2.h.R(r142);     // Catch: CancellationException -> L15
    L41:
        if (((Boolean) r142).booleanValue() == false) goto L49;
        ?? r112 = r11.f16790e.f16710w.f16734a;     // Catch: CancellationException -> L15
        int r132 = r112.size();     // Catch: CancellationException -> L15
    L43:
        if (r42 >= r132) goto L48;
        C1927p r143 = (C1927p) r112.get(r42);     // Catch: CancellationException -> L15
        if (AbstractC1925n.b(r143) == false) goto L47;
        r143.a();     // Catch: CancellationException -> L15
    L47:
        r42 = r42 + 1;     // Catch: CancellationException -> L15
        goto L43
    L48:
        r12.onStop();     // Catch: CancellationException -> L15
    L51:
        return C1514n.f14137a;
    L49:
        r12.onCancel();     // Catch: CancellationException -> L15
        goto L51
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        C1927p r113 = r15.f3317c;
        r12 = r15.f3316b;
        y r133 = r15.f3315a;
        K2.h.R(r142);     // Catch: CancellationException -> L15
        C1927p r134 = r113;
        r11 = r133;
    L26:
        C1927p r144 = (C1927p) r142;     // Catch: CancellationException -> L15
        if (r144 == null) goto L51;
        long r6 = r144.f16750c;     // Catch: CancellationException -> L15
        i1 r33 = r11.d();     // Catch: CancellationException -> L15
        int r8 = r134.f16755i;     // Catch: CancellationException -> L15
        float r9 = AbstractC1851B.f16381a;     // Catch: CancellationException -> L15
        if (AbstractC1925n.e(r8, 2) == false) goto L31;
        float r34 = r33.d() * AbstractC1851B.f16381a;     // Catch: CancellationException -> L15
    L33:
        if (C1243c.c(C1243c.h(r134.f16750c, r6)) >= r34) goto L35;
        boolean r135 = true;
    L36:
        if (r135 == false) goto L51;
        r12.b(r6);     // Catch: CancellationException -> L15
        long r136 = r144.f16748a;     // Catch: CancellationException -> L15
        C0228a0 r35 = new C0228a0(r12, r02);     // Catch: CancellationException -> L15
        r15.f3315a = r11;     // Catch: CancellationException -> L15
        r15.f3316b = r12;     // Catch: CancellationException -> L15
        r15.f3317c = null;     // Catch: CancellationException -> L15
        r15.f3319e = 2;     // Catch: CancellationException -> L15
        r142 = AbstractC1851B.c(r11, r136, r35, r15);     // Catch: CancellationException -> L15
        if (r142 != r23) goto L41;
        return r23;
    L35:
        r135 = false;
        goto L36
    L31:
        r34 = r33.d();     // Catch: CancellationException -> L15
        goto L33
    L22:
        K2.h.R(r142);
        r134 = (C1927p) AbstractC1545k.u0(r13.f16734a);     // Catch: CancellationException -> L15
        long r62 = r134.f16748a;     // Catch: CancellationException -> L15
        r15.f3315a = r11;     // Catch: CancellationException -> L15
        r15.f3316b = r12;     // Catch: CancellationException -> L15
        r15.f3317c = r134;     // Catch: CancellationException -> L15
        r15.f3319e = 1;     // Catch: CancellationException -> L15
        r142 = AbstractC1851B.b(r11, r62, r15);     // Catch: CancellationException -> L15
        if (r142 != r23) goto L26;
        return r23;
    L15:
        e = move-exception;
        r12.onCancel();
        throw e;
    L7:
        r15 = new C0281w(r14);
        goto L8
    }

    public static final void n(int r32, int r42) {
        if (r32 < 0) goto L6;
        if (r32 >= r42) goto L6;
        return;
    L6:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r32, r42, ", size: "));
    }

    public static final void o(int r32, int r42) {
        if (r32 < 0) goto L6;
        if (r32 > r42) goto L6;
        return;
    L6:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r32, r42, ", size: "));
    }

    public static void p(int r52) {
        if (2 <= r52) goto L5;
    L7:
        StringBuilder r53 = f5.f.u("radix ", r52, " was not in valid range ");
        r53.append(new H5.g(2, 36, 1));
        throw new IllegalArgumentException(r53.toString());
    L5:
        if (r52 >= 37) goto L7;
    }

    public static final void q(int r32, int r42, int r52) {
        if (r32 < 0) goto L10;
        if (r42 > r52) goto L10;
        if (r32 > r42) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(AbstractC0028w.n("fromIndex: ", r32, r42, " > toIndex: "));
    L10:
        throw new IndexOutOfBoundsException("fromIndex: " + r32 + ", toIndex: " + r42 + ", size: " + r52);
    }

    public static final void r(int r32, int r42) {
        if (r32 > r42) goto L5;
        return;
    L5:
        throw new IndexOutOfBoundsException("toIndex (" + r32 + ") is greater than size (" + r42 + ").");
    }

    public static a6.a s(byte[] r12, int r22, int r32) {
        return new a6.a(ByteBuffer.wrap(r12, r22, r32).slice());
    }

    public static E4.e t(D4.a r02, D4.n r12, B5.c r22) {
        ((m) r02).getClass();
        return new E4.e(r12, r22);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC1690d u(B5.e r22, InterfaceC1690d r32, InterfaceC1690d r42) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        if ((r22 instanceof AbstractC1781a) == true) goto L10;
        InterfaceC1696j r02 = r42.getContext();
        if (r02 != C1697k.f15469a) goto L9;
        return new C1741b(r22, r42, r32);
    L9:
        return new t5.c(r42, r02, r22, r32);
    L10:
        return ((AbstractC1781a) r22).create(r32, r42);
    }

    public static void w(ArrayList r11) {
        HashMap r02 = new HashMap(r11.size());
        Iterator r12 = r11.iterator();
    L3:
        int r32 = 0;
        if (r12.hasNext() == false) goto L22;
        k3.b r22 = (k3.b) r12.next();
        k3.g r52 = new k3.g(r22);
        Iterator r6 = r22.f12922b.iterator();
    L7:
        if (r6.hasNext() == false) goto L3;
        r r7 = (r) r6.next();
        if (r22.f12925e != 0) goto L11;
        boolean r9 = true;
    L12:
        k3.h r8 = new k3.h(r7, !r9);
        if (r02.containsKey(r8) == true) goto L15;
        r02.put(r8, new HashSet());
    L15:
        Set r82 = (Set) r02.get(r8);
        if (r82.isEmpty() == true) goto L21;
        if (r9 == false) goto L21;
        throw new IllegalArgumentException("Multiple components provide " + r7 + ".");
    L21:
        r82.add(r52);
        goto L7
    L11:
        r9 = false;
        goto L12
    L22:
        Iterator r13 = r02.values().iterator();
    L24:
        if (r13.hasNext() == false) goto L44;
        Iterator r23 = ((Set) r13.next()).iterator();
    L27:
        if (r23.hasNext() == false) goto L24;
        k3.g r53 = (k3.g) r23.next();
        Iterator r62 = r53.f12936a.f12923c.iterator();
    L30:
        if (r62.hasNext() == false) goto L27;
        k3.i r72 = (k3.i) r62.next();
        if (r72.f12943c != 0) goto L30;
        if (r72.f12942b != 2) goto L36;
        boolean r92 = true;
    L37:
        Set r73 = (Set) r02.get(new k3.h(r72.f12941a, r92));
        if (r73 == null) goto L30;
        Iterator r74 = r73.iterator();
    L42:
        if (r74.hasNext() == false) goto L30;
        k3.g r83 = (k3.g) r74.next();
        r53.f12937b.add(r83);
        r83.f12938c.add(r53);
        goto L42
    L36:
        r92 = false;
        goto L37
    L44:
        HashSet r14 = new HashSet();
        Iterator r03 = r02.values().iterator();
    L46:
        if (r03.hasNext() == false) goto L48;
        r14.addAll((Set) r03.next());
        goto L46
    L48:
        HashSet r04 = new HashSet();
        Iterator r24 = r14.iterator();
    L50:
        if (r24.hasNext() == false) goto L55;
        k3.g r42 = (k3.g) r24.next();
        if (r42.f12938c.isEmpty() == false) goto L50;
        r04.add(r42);
    L55:
        if (r04.isEmpty() == true) goto L63;
        k3.g r25 = (k3.g) r04.iterator().next();
        r04.remove(r25);
        r32 = r32 + 1;
        Iterator r43 = r25.f12937b.iterator();
    L58:
        if (r43.hasNext() == false) goto L55;
        k3.g r54 = (k3.g) r43.next();
        r54.f12938c.remove(r25);
        if (r54.f12938c.isEmpty() == false) goto L58;
        r04.add(r54);
        goto L58
    L63:
        if (r32 != r11.size()) goto L65;
        return;
    L65:
        ArrayList r112 = new ArrayList();
        Iterator r05 = r14.iterator();
    L67:
        if (r05.hasNext() == false) goto L74;
        k3.g r15 = (k3.g) r05.next();
        if (r15.f12938c.isEmpty() == true) goto L67;
        if (r15.f12937b.isEmpty() == true) goto L67;
        r112.add(r15.f12936a);
        goto L67
    L74:
        throw new k3.j("Dependency cycle detected: " + Arrays.toString(r112.toArray()));
    }

    public static boolean x(Object r02, Object r12) {
        if (r02 == r12) goto L8;
        if (r02 != null) goto L5;
    L7:
        return false;
    L5:
        if (r02.equals(r12) == false) goto L7;
    L8:
        return true;
    }

    public static final boolean y(char r22, char r32, boolean r42) {
        if (r22 != r32) goto L6;
        return true;
    L6:
        if (r42 == true) goto L8;
        return false;
    L8:
        char r23 = Character.toUpperCase(r22);
        char r33 = Character.toUpperCase(r32);
        if (r23 != r33) goto L11;
        return true;
    L11:
        if (Character.toLowerCase(r23) != Character.toLowerCase(r33)) goto L14;
        return true;
    L14:
        return false;
    }

    public static final int z(int r12, A r22, Object r32) {
        if (r32 != null) goto L4;
    L14:
        return r12;
    L4:
        if (r22.c() == 0) goto L14;
        if (r12 < r22.c()) goto L9;
    L11:
        int r23 = r22.b(r32);
        if (r23 == (-1)) goto L14;
        return r23;
    L9:
        if (r32.equals(r22.d(r12)) == false) goto L11;
        return r12;
    }

    public x2.i F(Context r12, Object r22) {
        return null;
    }

    public abstract Object N(Intent r12, int r22);

    public abstract void Q();

    public abstract void R();

    public boolean m() {
        return false;
    }

    public abstract Intent v(Context r12, Object r22);

    public void O() {
    }

    @Override // r1.W
    public void b() {
    }

    @Override // r1.W
    public void c() {
    }
}
