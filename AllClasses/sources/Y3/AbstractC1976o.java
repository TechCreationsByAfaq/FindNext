package y3;

import C3.v;
import S0.r;
import T3.C0521b;
import T3.F;
import T3.H;
import T3.InterfaceC0523c;
import T3.s0;
import T3.t0;
import com.google.protobuf.A0;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0909j;
import com.google.protobuf.z0;
import f4.C1112a;
import f4.C1113b;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import s5.AbstractC1693g;
import u.AbstractC1756i;
import v.AbstractC1817x;

/* renamed from: y3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1976o {

    /* renamed from: a, reason: collision with root package name */
    public static final t0 f17090a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final t0 f17091b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final t0 f17092c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final t0 f17093d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final t0 f17094e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final t0 f17095f = null;
    public static final t0 g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final t0 f17096h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final t0 f17097i = null;
    public static final t0 j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final t0 f17098k = null;

    /* renamed from: l, reason: collision with root package name */
    public static final t0 f17099l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final t0 f17100m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final t0 f17101n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final t0 f17102o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final t0 f17103p = null;

    static {
        s0 r02 = t0.T();
        r02.i(Double.NaN);
        f17090a = (t0) r02.b();
        s0 r03 = t0.T();
        r03.f();
        t0.C((t0) r03.f10708b);
        t0 r04 = (t0) r03.b();
        f17091b = r04;
        f17092c = r04;
        s0 r05 = t0.T();
        r05.m("__max__");
        t0 r06 = (t0) r05.b();
        f17093d = r06;
        s0 r32 = t0.T();
        F r42 = H.B();
        r42.h(r06, "__type__");
        r32.j(r42);
        f17094e = (t0) r32.b();
        s0 r07 = t0.T();
        r07.m("__vector__");
        t0 r08 = (t0) r07.b();
        f17095f = r08;
        s0 r33 = t0.T();
        F r43 = H.B();
        r43.h(r08, "__type__");
        s0 r09 = t0.T();
        r09.h(C0521b.B());
        r43.h((t0) r09.b(), "value");
        r33.j(r43);
        g = (t0) r33.b();
        s0 r010 = t0.T();
        r010.f();
        t0.D((t0) r010.f10708b, false);
        f17096h = (t0) r010.b();
        s0 r011 = t0.T();
        r011.i(Double.NaN);
        f17097i = (t0) r011.b();
        s0 r012 = t0.T();
        z0 r12 = A0.A();
        r12.f();
        A0.v((A0) r12.f10708b, Long.MIN_VALUE);
        r012.f();
        t0.v((t0) r012.f10708b, (A0) r12.b());
        j = (t0) r012.b();
        s0 r013 = t0.T();
        r013.m("");
        f17098k = (t0) r013.b();
        s0 r014 = t0.T();
        C0909j r13 = AbstractC0911k.f10824b;
        r014.f();
        t0.x((t0) r014.f10708b, r13);
        f17099l = (t0) r014.b();
        C1969h r015 = C1969h.b();
        s0 r14 = t0.T();
        String r016 = "projects//databases//documents/" + r015.f17072a.c();
        r14.f();
        t0.y((t0) r14.f10708b, r016);
        f17100m = (t0) r14.b();
        s0 r017 = t0.T();
        C1112a r15 = C1113b.A();
        r15.f();
        C1113b.v((C1113b) r15.f10708b, -90.0d);
        r15.f();
        C1113b.w((C1113b) r15.f10708b, -180.0d);
        r017.f();
        t0.z((t0) r017.f10708b, (C1113b) r15.b());
        f17101n = (t0) r017.b();
        s0 r018 = t0.T();
        C0521b r16 = C0521b.y();
        r018.f();
        t0.A(r16, (t0) r018.f10708b);
        f17102o = (t0) r018.b();
        s0 r019 = t0.T();
        r019.l(H.w());
        f17103p = (t0) r019.b();
    }

    public static void a(StringBuilder r8, t0 r9) {
        boolean r22 = true;
        int r42 = 0;
        switch(AbstractC1756i.e(r9.R())) {
            case 0: goto L31;
            case 1: goto L30;
            case 2: goto L29;
            case 3: goto L28;
            case 4: goto L27;
            case 5: goto L26;
            case 6: goto L25;
            case 7: goto L24;
            case 8: goto L23;
            case 9: goto L15;
            case 10: goto L6;
            default: goto L4;
        };
    L4:
        D5.b.r("Invalid value type: ".concat(r.A(r9.R())), new Object[0]);
        throw null;
    L6:
        H r92 = r9.N();
        ArrayList r02 = new ArrayList(r92.y().keySet());
        Collections.sort(r02);
        r8.append("{");
        Iterator r03 = r02.iterator();
    L8:
        if (r03.hasNext() == false) goto L14;
        String r12 = (String) r03.next();
        if (r22 == true) goto L12;
        r8.append(",");
    L13:
        r8.append(r12);
        r8.append(":");
        a(r8, r92.A(r12));
        goto L8
    L12:
        r22 = false;
        goto L13
    L14:
        r8.append("}");
        return;
    L15:
        C0521b r93 = r9.G();
        r8.append("[");
    L17:
        if (r42 >= r93.A()) goto L22;
        a(r8, r93.z(r42));
        if (r42 == (r93.A() - 1)) goto L21;
        r8.append(",");
    L21:
        r42 = r42 + 1;
        goto L17
    L22:
        r8.append("]");
        return;
    L23:
        C1113b r94 = r9.L();
        r8.append("geo(" + r94.y() + "," + r94.z() + ")");
        return;
    L24:
        D5.b.B(i(r9), "Value should be a ReferenceValue", new Object[0]);
        r8.append(C1969h.c(r9.O()));
        return;
    L25:
        r8.append(v.h(r9.I()));
        return;
    L26:
        r8.append(r9.P());
        return;
    L27:
        A0 r95 = r9.Q();
        r8.append("time(" + r95.z() + "," + r95.y() + ")");
        return;
    L28:
        r8.append(r9.K());
        return;
    L29:
        r8.append(r9.M());
        return;
    L30:
        r8.append(r9.H());
        return;
    L31:
        r8.append("null");
    }

    public static int b(t0 r9, t0 r10) {
        int r02 = 0;
        int r22 = k(r9);
        int r32 = k(r10);
        if (r22 == r32) goto L7;
        return Integer.compare(r22, r32);
    L7:
        if (r22 != Integer.MAX_VALUE) goto L9;
        return 0;
    L9:
        switch(r22) {
            case 0: goto L108;
            case 1: goto L83;
            case 2: goto L65;
            case 3: goto L59;
            case 4: goto L54;
            case 5: goto L53;
            case 6: goto L51;
            case 7: goto L42;
            case 8: goto L38;
            case 9: goto L37;
            case 10: goto L31;
            case 11: goto L12;
            default: goto L10;
        };
    L10:
        D5.b.r(f5.f.q(r22, "Invalid value type: "), new Object[0]);
        throw null;
    L12:
        H r92 = r9.N();
        H r102 = r10.N();
        Iterator r93 = new TreeMap(r92.y()).entrySet().iterator();
        Iterator r103 = new TreeMap(r102.y()).entrySet().iterator();
    L14:
        if (r93.hasNext() == false) goto L23;
        if (r103.hasNext() == false) goto L23;
        Map.Entry r23 = (Map.Entry) r93.next();
        Map.Entry r33 = (Map.Entry) r103.next();
        int r52 = v.e((String) r23.getKey(), (String) r33.getKey());
        if (r52 != 0) goto L97;
        int r53 = b((t0) r23.getValue(), (t0) r33.getValue());
        if (r53 == 0) goto L14;
        return r53;
    L97:
        return r52;
    L23:
        boolean r94 = r93.hasNext();
        boolean r104 = r103.hasNext();
        SecureRandom r24 = v.f960a;
        if (r94 == r104) goto L30;
        if (r94 == false) goto L28;
        r02 = 1;
        goto L30
    L28:
        r02 = -1;
    L30:
        return r02;
    L31:
        H r95 = r9.N();
        H r105 = r10.N();
        Map r96 = r95.y();
        Map r106 = r105.y();
        C0521b r97 = ((t0) r96.get("value")).G();
        C0521b r107 = ((t0) r106.get("value")).G();
        int r03 = Integer.compare(r97.A(), r107.A());
        if (r03 == 0) goto L35;
        return r03;
    L35:
        return c(r97, r107);
    L38:
        C1113b r98 = r9.L();
        C1113b r108 = r10.L();
        double r04 = r98.y();
        double r25 = r108.y();
        SecureRandom r42 = v.f960a;
        int r05 = AbstractC1693g.A(r04, r25);
        if (r05 == 0) goto L41;
        return r05;
    L41:
        return AbstractC1693g.A(r98.z(), r108.z());
    L42:
        String r99 = r9.O();
        String r109 = r10.O();
        String[] r910 = r99.split("/", -1);
        String[] r1010 = r109.split("/", -1);
        int r26 = Math.min(r910.length, r1010.length);
    L43:
        if (r02 >= r26) goto L49;
        int r34 = r910[r02].compareTo(r1010[r02]);
        if (r34 != 0) goto L101;
        r02 = r02 + 1;
        goto L43
    L101:
        return r34;
    L49:
        return Integer.compare(r910.length, r1010.length);
    L54:
        A0 r911 = AbstractC1817x.e(r9);
        A0 r1011 = AbstractC1817x.e(r10);
        int r06 = Long.compare(r911.z(), r1011.z());
        if (r06 == 0) goto L58;
        return r06;
    L58:
        return Integer.compare(r911.y(), r1011.y());
    L59:
        A0 r912 = r9.Q();
        A0 r1012 = r10.Q();
        int r07 = Long.compare(r912.z(), r1012.z());
        if (r07 == 0) goto L63;
        return r07;
    L63:
        return Integer.compare(r912.y(), r1012.y());
    L83:
        boolean r913 = r9.H();
        boolean r1013 = r10.H();
        SecureRandom r27 = v.f960a;
        if (r913 == r1013) goto L110;
        if (r913 == false) goto L89;
        return 1;
    L89:
        return -1;
    L110:
        return 0;
    L108:
        return 0;
    L37:
        return c(r9.G(), r10.G());
    L51:
        return v.c(r9.I(), r10.I());
    L53:
        return v.e(r9.P(), r10.P());
    L65:
        if (r9.R() != 4) goto L73;
        double r7 = r9.K();
        if (r10.R() != 4) goto L70;
        double r914 = r10.K();
        SecureRandom r08 = v.f960a;
        return AbstractC1693g.A(r7, r914);
    L70:
        if (r10.R() == 3) goto L105;
    L81:
        D5.b.r("Unexpected values: %s vs %s", new Object[]{r9, r10});
        throw null;
    L105:
        return v.d(r7, r10.M());
    L73:
        if (r9.R() != 3) goto L81;
        long r72 = r9.M();
        if (r10.R() != 3) goto L78;
        return Long.compare(r72, r10.M());
    L78:
        if (r10.R() != 4) goto L81;
        return v.d(r10.K(), r72) * (-1);
    }

    public static int c(C0521b r42, C0521b r52) {
        int r02 = Math.min(r42.A(), r52.A());
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L9;
        int r22 = b(r42.z(r12), r52.z(r12));
        if (r22 != 0) goto L6;
        r12 = r12 + 1;
        goto L3
    L6:
        return r22;
    L9:
        return Integer.compare(r42.A(), r52.A());
    }

    public static boolean d(InterfaceC0523c r12, t0 r22) {
        Iterator r13 = r12.a().iterator();
    L4:
        if (r13.hasNext() == false) goto L9;
        if (e((t0) r13.next(), r22) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public static boolean e(t0 r52, t0 r6) {
        boolean r02 = true;
        if (r52 != r6) goto L6;
        return true;
    L6:
        if (r52 == null) goto L59;
        if (r6 == null) goto L71;
        int r22 = k(r52);
        if (r22 == k(r6)) goto L13;
        return false;
    L13:
        if (r22 == 2) goto L44;
        if (r22 == 4) goto L42;
        if (r22 == Integer.MAX_VALUE) goto L40;
        switch(r22) {
            case 9: goto L30;
            case 10: goto L20;
            case 11: goto L20;
            default: goto L19;
        };
    L20:
        H r53 = r52.N();
        H r62 = r6.N();
        if (r53.x() != r62.x()) goto L29;
        Iterator r54 = r53.y().entrySet().iterator();
    L25:
        if (r54.hasNext() == false) goto L65;
        Map.Entry r23 = (Map.Entry) r54.next();
        if (e((t0) r23.getValue(), (t0) r62.y().get(r23.getKey())) == true) goto L25;
    L65:
        return true;
    L29:
        return false;
    L30:
        C0521b r55 = r52.G();
        C0521b r63 = r6.G();
        if (r55.A() != r63.A()) goto L66;
        int r24 = 0;
    L35:
        if (r24 >= r55.A()) goto L67;
        if (e(r55.z(r24), r63.z(r24)) == false) goto L66;
        r24 = r24 + 1;
        goto L35
    L67:
        return true;
    L66:
        return false;
    L19:
        return r52.equals(r6);
    L40:
        return true;
    L42:
        return AbstractC1817x.e(r52).equals(AbstractC1817x.e(r6));
    L44:
        if (r52.R() != 3) goto L53;
        if (r6.R() != 3) goto L53;
        if (r52.M() == r6.M()) goto L68;
    L50:
        r02 = false;
    L68:
        return r02;
    L53:
        if (r52.R() == 4) goto L55;
        return false;
    L55:
        if (r6.R() == 4) goto L57;
        return false;
    L57:
        if (Double.doubleToLongBits(r52.K()) != Double.doubleToLongBits(r6.K())) goto L50;
    L71:
        return false;
    L59:
        return false;
    }

    public static boolean f(t0 r12) {
        if (r12 != null) goto L4;
    L6:
        return false;
    L4:
        if (r12.R() != 10) goto L6;
        return true;
    }

    public static boolean g(t0 r12) {
        if (r12 != null) goto L4;
    L6:
        return false;
    L4:
        if (r12.R() != 4) goto L6;
        return true;
    }

    public static boolean h(t0 r12) {
        if (r12 != null) goto L4;
    L6:
        return false;
    L4:
        if (r12.R() != 3) goto L6;
        return true;
    }

    public static boolean i(t0 r12) {
        if (r12 != null) goto L4;
    L6:
        return false;
    L4:
        if (r12.R() != 8) goto L6;
        return true;
    }

    public static boolean j(t0 r12) {
        Object r13 = r12.N().y().get("__type__");
        return f17095f.equals(r13);
    }

    public static int k(t0 r32) {
        switch(AbstractC1756i.e(r32.R())) {
            case 0: goto L35;
            case 1: goto L33;
            case 2: goto L32;
            case 3: goto L32;
            case 4: goto L30;
            case 5: goto L28;
            case 6: goto L26;
            case 7: goto L24;
            case 8: goto L22;
            case 9: goto L20;
            case 10: goto L7;
            default: goto L4;
        };
    L4:
        D5.b.r("Invalid value type: ".concat(r.A(r32.R())), new Object[0]);
        throw null;
    L20:
        return 9;
    L22:
        return 8;
    L24:
        return 7;
    L26:
        return 6;
    L28:
        return 5;
    L30:
        return 3;
    L32:
        return 2;
    L33:
        return 1;
    L35:
        return 0;
    L7:
        if (AbstractC1817x.g(r32) == false) goto L10;
        return 4;
    L10:
        Object r02 = r32.N().y().get("__type__");
        if (f17093d.equals(r02) == false) goto L15;
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L15:
        if (j(r32) == false) goto L18;
        return 10;
    L18:
        return 11;
    }
}
