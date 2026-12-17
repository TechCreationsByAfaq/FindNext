package E0;

import B0.InterfaceC0066p;
import D0.AbstractC0124f;
import D0.InterfaceC0131m;
import a.AbstractC0552a;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import e0.AbstractC1005p;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k0.AbstractC1241a;
import k0.C1242b;
import k0.C1244d;
import k0.C1245e;
import k0.C1246f;
import l0.C1281i;
import o5.InterfaceC1503c;
import r.AbstractC1601j;
import r.C1609r;

/* loaded from: classes.dex */
public abstract class Y implements h1 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class[] f1963a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C1244d f1964b = null;

    static {
        f1963a = new Class[]{Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
        f1964b = new C1244d(0.0f, 0.0f, 10.0f, 10.0f);
    }

    public static final String A(int r12) {
        if (K0.g.a(r12, 0) == false) goto L6;
        return "android.widget.Button";
    L6:
        if (K0.g.a(r12, 1) == false) goto L9;
        return "android.widget.CheckBox";
    L9:
        if (K0.g.a(r12, 3) == false) goto L12;
        return "android.widget.RadioButton";
    L12:
        if (K0.g.a(r12, 5) == false) goto L15;
        return "android.widget.ImageView";
    L15:
        if (K0.g.a(r12, 6) == false) goto L17;
        return "android.widget.Spinner";
    L17:
        return null;
    }

    public static void B(View r11) {
    L25:
        l1.f2074y = true;
        return;
    L4:
        if (l1.f2073x == true) goto L18;
        l1.f2073x = true;     // Catch: Throwable -> L25
        if (Build.VERSION.SDK_INT >= 28) goto L9;
        l1.f2071v = View.class.getDeclaredMethod("updateDisplayListIfDirty", new Class[0]);     // Catch: Throwable -> L25
        l1.f2072w = View.class.getDeclaredField("mRecreateDisplayList");     // Catch: Throwable -> L25
    L10:
        Method r02 = l1.f2071v;     // Catch: Throwable -> L25
        if (r02 == null) goto L14;
        r02.setAccessible(true);     // Catch: Throwable -> L25
    L14:
        Field r03 = l1.f2072w;     // Catch: Throwable -> L25
        if (r03 == null) goto L18;
        r03.setAccessible(true);     // Catch: Throwable -> L25
        goto L18
    L9:
        l1.f2071v = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", new Class[]{String.class, new Class[0].getClass()}).invoke(View.class, new Object[]{"updateDisplayListIfDirty", new Class[0]});     // Catch: Throwable -> L25
        l1.f2072w = (Field) Class.class.getDeclaredMethod("getDeclaredField", new Class[]{String.class}).invoke(View.class, new Object[]{"mRecreateDisplayList"});     // Catch: Throwable -> L25
    L18:
        Field r04 = l1.f2072w;     // Catch: Throwable -> L25
        if (r04 == null) goto L21;
        r04.setBoolean(r11, true);     // Catch: Throwable -> L25
    L21:
        Method r05 = l1.f2071v;     // Catch: Throwable -> L25
        if (r05 == null) goto L29;
        r05.invoke(r11, new Object[0]);     // Catch: Throwable -> L25
        return;
    }

    public static final boolean j(K0.o r12) {
        K0.j r13 = r12.i();
        K0.u r02 = K0.r.f3409i;
        return !r13.f3366a.containsKey(r02);
    }

    public static final boolean k(K0.o r12) {
        if (r12.f3376c.f1080x != Y0.k.f7361b) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean l(Object r52) {
        if ((r52 instanceof c0.o) == false) goto L18;
        c0.o r53 = (c0.o) r52;
        if (r53.a() != S.Q.f6393c) goto L7;
    L12:
        Object r54 = r53.getValue();
        if (r54 != null) goto L16;
        return true;
    L16:
        return l(r54);
    L7:
        if (r53.a() == S.Q.f6396f) goto L12;
        if (r53.a() == S.Q.f6394d) goto L12;
        return false;
    L18:
        if ((r52 instanceof InterfaceC1503c) == true) goto L20;
    L22:
        Class[] r02 = f1963a;
        int r32 = 0;
    L24:
        if (r32 >= 7) goto L29;
        if (r02[r32].isInstance(r52) == true) goto L27;
        r32 = r32 + 1;
        goto L24
    L27:
        return true;
    L29:
        return false;
    L20:
        if ((r52 instanceof Serializable) == false) goto L22;
        return false;
    }

    public static final int m(float r22) {
        if (r22 < 0.0f) goto L6;
        double r02 = Math.ceil(r22);
    L8:
        return ((int) r02) * (-1);
    L6:
        r02 = Math.floor(r22);
        goto L8
    }

    public static final float n(float[] r32, int r42, float[] r52, int r6) {
        int r43 = r42 * 4;
        float r12 = r32[r43] * r52[r6];
        float r22 = (r32[r43 + 1] * r52[4 + r6]) + r12;
        float r02 = (r32[r43 + 2] * r52[8 + r6]) + r22;
        return (r32[r43 + 3] * r52[12 + r6]) + r02;
    }

    public static final C1609r o(K0.p r6) {
        K0.o r62 = r6.a();
        C1609r r02 = AbstractC1601j.f15031a;
        C1609r r03 = new C1609r();
        D0.F r12 = r62.f3376c;
        if (r12.F() == true) goto L5;
    L8:
        return r03;
    L5:
        if (r12.E() == false) goto L8;
        C1244d r13 = r62.e();
        p(new Region(Math.round(r13.f12875a), Math.round(r13.f12876b), Math.round(r13.f12877c), Math.round(r13.f12878d)), r62, r03, r62, new Region());
        goto L8
    }

    public static final void p(Region r17, K0.o r18, C1609r r19, K0.o r20, Region r21) {
        boolean r52 = r20.f3376c.F();
        D0.F r8 = r20.f3376c;
        if (r52 == true) goto L5;
    L8:
        boolean r53 = true;
    L9:
        boolean r9 = r17.isEmpty();
        int r10 = r18.g;
        int r11 = r20.g;
        if (r9 == false) goto L12;
        if (r11 == r10) goto L12;
        return;
    L12:
        if (r53 == true) goto L14;
    L16:
        K0.j r54 = r20.f3377d;
        boolean r92 = r54.f3367b;
        InterfaceC0131m r12 = r20.f3374a;
        if (r92 == false) goto L21;
        InterfaceC0131m r82 = AbstractC0552a.L(r8);
        if (r82 == null) goto L21;
        r12 = r82;
    L21:
        AbstractC1005p r83 = ((AbstractC1005p) r12).f11168a;
        Object r55 = r54.f3366a.get(K0.i.f3343b);
        if (r55 != null) goto L24;
        r55 = null;
    L24:
        if (r55 == null) goto L26;
        boolean r56 = true;
    L27:
        boolean r93 = r83.f11168a.f11180r;
        C1244d r122 = C1244d.f12874e;
        if (r93 == true) goto L31;
    L46:
        int r57 = Math.round(r122.f12875a);
        int r7 = Math.round(r122.f12876b);
        int r84 = Math.round(r122.f12877c);
        int r94 = Math.round(r122.f12878d);
        r21.set(r57, r7, r84, r94);
        if (r11 != r10) goto L50;
        r11 = -1;
    L50:
        if (r21.op(r17, Region.Op.INTERSECT) == false) goto L58;
        r19.i(r11, new C0180d1(r20, r21.getBounds()));
        List r102 = K0.o.h(r20, 4);
        int r112 = r102.size() - 1;
    L52:
        if ((-1) >= r112) goto L55;
        p(r17, r18, r19, (K0.o) r102.get(r112), r21);
        r112 = r112 - 1;
        goto L52
    L55:
        if (s(r20) == false) goto L75;
        r17.op(r57, r7, r84, r94, Region.Op.DIFFERENCE);
        return;
    L75:
        return;
    L58:
        if (r20.f3378e == false) goto L68;
        K0.o r02 = r20.j();
        if (r02 == null) goto L66;
        D0.F r13 = r02.f3376c;
        if (r13 == null) goto L66;
        if (r13.F() != true) goto L66;
        C1244d r03 = r02.e();
    L67:
        r19.i(r11, new C0180d1(r20, new Rect(Math.round(r03.f12875a), Math.round(r03.f12876b), Math.round(r03.f12877c), Math.round(r03.f12878d))));
        return;
    L66:
        r03 = f1964b;
        goto L67
    L68:
        if (r11 != (-1)) goto L78;
        r19.i(r11, new C0180d1(r20, r21.getBounds()));
        return;
    L78:
        return;
    L31:
        if (r56 == true) goto L33;
        D0.d0 r58 = AbstractC0124f.t(r83, 8);
        r122 = B0.W.g(r58).m(r58, true);
        goto L46
    L33:
        D0.d0 r59 = AbstractC0124f.t(r83, 8);
        if (r59.D0().f11180r == false) goto L46;
        InterfaceC0066p r85 = B0.W.g(r59);
        C1242b r95 = r59.f1236D;
        if (r95 != null) goto L39;
        r95 = new C1242b();
        r95.f12869a = 0.0f;
        r95.f12870b = 0.0f;
        r95.f12871c = 0.0f;
        r95.f12872d = 0.0f;
        r59.f1236D = r95;
    L39:
        long r132 = r59.t0(r59.C0());
        r95.f12869a = -C1246f.d(r132);
        r95.f12870b = -C1246f.b(r132);
        r95.f12871c = C1246f.d(r132) + r59.Y();
        r95.f12872d = C1246f.b(r132) + r59.X();
    L40:
        if (r59 == r85) goto L45;
        r59.R0(r95, false, true);
        if (r95.b() == true) goto L46;
        r59 = r59.f1244s;
        kotlin.jvm.internal.l.d(r59);
        goto L40
    L45:
        r122 = new C1244d(r95.f12869a, r95.f12870b, r95.f12871c, r95.f12872d);
        goto L46
    L26:
        r56 = false;
        goto L27
    L14:
        if (r20.f3378e == true) goto L16;
        return;
    L5:
        if (r8.E() == false) goto L8;
        r53 = false;
        goto L9
    }

    public static final M0.G q(K0.j r22) {
        ArrayList r02 = new ArrayList();
        Object r23 = r22.f3366a.get(K0.i.f3342a);
        if (r23 != null) goto L5;
        r23 = null;
    L5:
        K0.a r24 = (K0.a) r23;
        if (r24 == null) goto L13;
        B5.c r25 = (B5.c) r24.f3331b;
        if (r25 != null) goto L10;
        return null;
    L10:
        if (((Boolean) r25.invoke(r02)).booleanValue() == true) goto L12;
        return null;
    L12:
        return (M0.G) r02.get(0);
    L13:
        return null;
    }

    public static final boolean r(float[] r44, float[] r45) {
        float r12 = r44[0];
        float r32 = r44[1];
        float r52 = r44[2];
        float r7 = r44[3];
        float r9 = r44[4];
        float r11 = r44[5];
        float r13 = r44[6];
        float r15 = r44[7];
        float r14 = r44[8];
        float r122 = r44[9];
        float r19 = r44[10];
        float r21 = r44[11];
        float r10 = r44[12];
        float r24 = r44[13];
        float r26 = r44[14];
        float r28 = r44[15];
        float r29 = (r12 * r11) - (r32 * r9);
        float r30 = (r12 * r13) - (r52 * r9);
        float r31 = (r12 * r15) - (r7 * r9);
        float r322 = (r32 * r13) - (r52 * r11);
        float r33 = (r32 * r15) - (r7 * r11);
        float r34 = (r52 * r15) - (r7 * r13);
        float r35 = (r14 * r24) - (r122 * r10);
        float r36 = (r14 * r26) - (r19 * r10);
        float r37 = (r14 * r28) - (r21 * r10);
        float r38 = (r122 * r26) - (r19 * r24);
        float r39 = (r122 * r28) - (r21 * r24);
        float r40 = (r19 * r28) - (r21 * r26);
        float r41 = (r29 * r40) - (r30 * r39);
        float r42 = (r31 * r38) + r41;
        float r412 = ((r322 * r37) + r42) - (r33 * r36);
        float r422 = (r34 * r35) + r412;
        if (r422 != 0.0f) goto L5;
        return false;
    L5:
        float r413 = 1.0f / r422;
        float r423 = (r11 * r40) - (r13 * r39);
        r45[0] = ((r15 * r38) + r423) * r413;
        float r424 = r52 * r39;
        r45[1] = ((r424 + ((-r32) * r40)) - (r7 * r38)) * r413;
        float r02 = (r24 * r34) - (r26 * r33);
        r45[2] = ((r28 * r322) + r02) * r413;
        float r43 = r19 * r33;
        r45[3] = ((r43 + ((-r122) * r34)) - (r21 * r322)) * r413;
        float r03 = -r9;
        float r6 = r13 * r37;
        r45[4] = ((r6 + (r03 * r40)) - (r15 * r36)) * r413;
        float r402 = (r40 * r12) - (r52 * r37);
        r45[5] = ((r7 * r36) + r402) * r413;
        float r46 = -r10;
        float r8 = r26 * r31;
        r45[6] = ((r8 + (r46 * r34)) - (r28 * r30)) * r413;
        float r342 = (r34 * r14) - (r19 * r31);
        r45[7] = ((r21 * r30) + r342) * r413;
        float r152 = r15 * r35;
        r45[8] = (r152 + ((r9 * r39) - (r11 * r37))) * r413;
        float r372 = r37 * r32;
        r45[9] = ((r372 + ((-r12) * r39)) - (r7 * r35)) * r413;
        float r282 = r28 * r29;
        r45[10] = (r282 + ((r10 * r33) - (r24 * r31))) * r413;
        float r312 = r31 * r122;
        r45[11] = ((r312 + ((-r14) * r33)) - (r21 * r29)) * r413;
        float r112 = r11 * r36;
        r45[12] = ((r112 + (r03 * r38)) - (r13 * r35)) * r413;
        float r53 = r52 * r35;
        r45[13] = (r53 + ((r12 * r38) - (r32 * r36))) * r413;
        float r242 = r24 * r30;
        r45[14] = ((r242 + (r46 * r322)) - (r26 * r29)) * r413;
        float r192 = r19 * r29;
        r45[15] = (r192 + ((r14 * r322) - (r122 * r30))) * r413;
        return true;
    }

    public static final boolean s(K0.o r12) {
        if (v(r12) == false) goto L17;
        K0.j r13 = r12.f3377d;
        if (r13.f3367b == true) goto L16;
        Set r14 = r13.f3366a.keySet();
        if ((r14 instanceof Collection) == true) goto L9;
    L11:
        Iterator r15 = r14.iterator();
    L13:
        if (r15.hasNext() == false) goto L17;
        if (((K0.u) r15.next()).f3430c == false) goto L13;
    L9:
        if (r14.isEmpty() == false) goto L11;
    L16:
        return true;
    L17:
        return false;
    }

    public static final boolean t(l0.K r16, float r17, float r18) {
        if ((r16 instanceof l0.I) == false) goto L14;
        C1244d r02 = ((l0.I) r16).f12994a;
        if (r02.f12875a <= r17) goto L7;
        return false;
    L7:
        if (r17 < r02.f12877c) goto L9;
        return false;
    L9:
        if (r02.f12876b <= r18) goto L11;
        return false;
    L11:
        if (r18 >= r02.f12878d) goto L63;
    L12:
        return true;
    L63:
        return false;
    L14:
        if ((r16 instanceof l0.J) == false) goto L55;
        C1245e r03 = ((l0.J) r16).f12995a;
        float r32 = r03.f12879a;
        if (r17 < r32) goto L65;
        float r6 = r03.f12881c;
        if (r17 >= r6) goto L66;
        float r7 = r03.f12880b;
        if (r18 < r7) goto L67;
        float r8 = r03.f12882d;
        if (r18 >= r8) goto L70;
        long r9 = r03.f12883e;
        float r42 = AbstractC1241a.b(r9);
        long r11 = r03.f12884f;
        if ((AbstractC1241a.b(r11) + r42) > r03.b()) goto L53;
        long r13 = r03.f12885h;
        float r43 = AbstractC1241a.b(r13);
        long r52 = r03.g;
        if ((AbstractC1241a.b(r52) + r43) > r03.b()) goto L53;
        float r44 = AbstractC1241a.c(r9);
        if ((AbstractC1241a.c(r13) + r44) > r03.a()) goto L53;
        float r45 = AbstractC1241a.c(r11);
        if ((AbstractC1241a.c(r52) + r45) > r03.a()) goto L53;
        float r46 = AbstractC1241a.b(r9) + r32;
        float r92 = AbstractC1241a.c(r9) + r7;
        float r10 = r6 - AbstractC1241a.b(r11);
        float r72 = r7 + AbstractC1241a.c(r11);
        float r112 = r6 - AbstractC1241a.b(r52);
        float r53 = r8 - AbstractC1241a.c(r52);
        float r62 = r8 - AbstractC1241a.c(r13);
        float r82 = AbstractC1241a.b(r13) + r32;
        if (r17 >= r46) goto L39;
        if (r18 >= r92) goto L39;
        boolean r04 = w(r17, r18, r03.f12883e, r46, r92);
    L68:
        return r04;
    L39:
        if (r17 >= r82) goto L44;
        if (r18 <= r62) goto L44;
        r04 = w(r17, r18, r03.f12885h, r82, r62);
    L44:
        if (r17 <= r10) goto L49;
        if (r18 >= r72) goto L49;
        r04 = w(r17, r18, r03.f12884f, r10, r72);
    L49:
        if (r17 <= r112) goto L12;
        if (r18 <= r53) goto L12;
        r04 = w(r17, r18, r03.g, r112, r53);
    L53:
        C1281i r33 = l0.M.h();
        f5.f.c(r33, r03);
        return u(r33, r17, r18);
    L70:
        return false;
    L67:
        return false;
    L66:
        return false;
    L65:
        return false;
    L55:
        if ((r16 instanceof l0.H) == false) goto L59;
        return u(((l0.H) r16).f12993a, r17, r18);
    L59:
        throw new I0.f();
    }

    public static final boolean u(l0.L r42, float r52, float r6) {
        C1244d r02 = new C1244d(r52 - 0.005f, r6 - 0.005f, r52 + 0.005f, r6 + 0.005f);
        C1281i r53 = l0.M.h();
        f5.f.b(r53, r02);
        C1281i r62 = l0.M.h();
        r62.b(r42, r53, 1);
        boolean r43 = r62.f13051a.isEmpty();
        r62.c();
        r53.c();
        return !r43;
    }

    public static final boolean v(K0.o r22) {
        D0.d0 r02 = r22.c();
        if (r02 == null) goto L5;
        boolean r03 = r02.K0();
    L6:
        if (r03 == false) goto L8;
        return false;
    L8:
        if (r22.f3377d.f3366a.containsKey(K0.r.f3412m) == true) goto L12;
        return true;
    L12:
        return false;
    L5:
        r03 = false;
        goto L6
    }

    public static final boolean w(float r02, float r12, long r22, float r42, float r52) {
        float r03 = r02 - r42;
        float r13 = r12 - r52;
        float r43 = AbstractC1241a.b(r22);
        float r23 = AbstractC1241a.c(r22);
        float r14 = (r13 * r13) / (r23 * r23);
        if ((r14 + ((r03 * r03) / (r43 * r43))) > 1.0f) goto L5;
        return true;
    L5:
        return false;
    }

    public static final void x(float[] r21, float[] r22) {
        float r32 = n(r22, 0, r21, 0);
        float r52 = n(r22, 0, r21, 1);
        float r7 = n(r22, 0, r21, 2);
        float r9 = n(r22, 0, r21, 3);
        float r10 = n(r22, 1, r21, 0);
        float r11 = n(r22, 1, r21, 1);
        float r12 = n(r22, 1, r21, 2);
        float r13 = n(r22, 1, r21, 3);
        float r14 = n(r22, 2, r21, 0);
        float r15 = n(r22, 2, r21, 1);
        float r16 = n(r22, 2, r21, 2);
        float r17 = n(r22, 2, r21, 3);
        float r18 = n(r22, 3, r21, 0);
        float r19 = n(r22, 3, r21, 1);
        float r20 = n(r22, 3, r21, 2);
        float r110 = n(r22, 3, r21, 3);
        r21[0] = r32;
        r21[1] = r52;
        r21[2] = r7;
        r21[3] = r9;
        r21[4] = r10;
        r21[5] = r11;
        r21[6] = r12;
        r21[7] = r13;
        r21[8] = r14;
        r21[9] = r15;
        r21[10] = r16;
        r21[11] = r17;
        r21[12] = r18;
        r21[13] = r19;
        r21[14] = r20;
        r21[15] = r110;
    }

    public static final b1.i y(C0212s0 r32, int r42) {
        Iterator<T> r33 = r32.getLayoutNodeToHolder().entrySet().iterator();
    L4:
        if (r33.hasNext() == false) goto L8;
        Object r02 = r33.next();
        if (((D0.F) ((Map.Entry) r02).getKey()).f1063b != r42) goto L4;
    L9:
        Map.Entry r03 = (Map.Entry) r02;
        if (r03 != null) goto L12;
        return null;
    L12:
        return (b1.i) r03.getValue();
    L8:
        r02 = null;
        goto L9
    }

    public static final String z(Object r42) {
        if (r42.getClass().isAnonymousClass() == false) goto L5;
        String r12 = r42.getClass().getName();
    L7:
        return r12 + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(r42))}, 1));
    L5:
        r12 = r42.getClass().getSimpleName();
        goto L7
    }
}
