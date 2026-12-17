package B3;

import T3.B0;
import T3.C0519a;
import T3.C0520a0;
import T3.C0521b;
import T3.C0522b0;
import T3.C0532l;
import T3.C0533m;
import T3.C0534n;
import T3.C0536p;
import T3.C0538s;
import T3.C0539t;
import T3.C0541v;
import T3.C0543x;
import T3.EnumC0542w;
import T3.Z;
import T3.d0;
import T3.e0;
import T3.f0;
import T3.g0;
import T3.k0;
import T3.l0;
import T3.t0;
import T3.u0;
import T3.w0;
import c3.C0803o;
import com.google.protobuf.A0;
import com.google.protobuf.z0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import u.AbstractC1756i;
import v3.C1824A;
import v3.C1827c;
import v3.C1828d;
import y3.AbstractC1976o;
import y3.C1967f;
import y3.C1969h;
import y3.C1971j;
import y3.C1973l;
import y3.C1974m;
import y3.C1975n;
import z3.C1989a;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f542a;

    /* renamed from: b, reason: collision with root package name */
    public final C1967f f543b;

    /* renamed from: c, reason: collision with root package name */
    public final String f544c;

    public H(C1967f r22, String r32) {
        this.f542a = 1;
        this.f543b = r22;
        this.f544c = r32;
    }

    public static v3.k a(Z r8) {
        int r12 = 1;
        int r22 = r8.B().ordinal();
        if (r22 == 0) goto L38;
        v3.i r52 = v3.i.f16200e;
        v3.i r6 = v3.i.f16199d;
        if (r22 == 1) goto L23;
        if (r22 != 2) goto L21;
        f0 r82 = r8.C();
        C1971j r23 = C1971j.k(r82.y().x());
        int r7 = r82.z().ordinal();
        if (r7 == 1) goto L20;
        if (r7 == 2) goto L53;
        if (r7 == 3) goto L52;
        if (r7 == 4) goto L51;
        D5.b.r("Unrecognized UnaryFilter.operator %d", new Object[]{r82.z()});
        throw null;
    L51:
        return v3.j.e(r23, r52, AbstractC1976o.f17091b);
    L52:
        return v3.j.e(r23, r52, AbstractC1976o.f17090a);
    L53:
        return v3.j.e(r23, r6, AbstractC1976o.f17091b);
    L20:
        return v3.j.e(r23, r6, AbstractC1976o.f17090a);
    L21:
        D5.b.r("Unrecognized Filter.filterType %d", new Object[]{r8.B()});
        throw null;
    L23:
        T3.U r83 = r8.A();
        C1971j r24 = C1971j.k(r83.z().x());
        T3.T r32 = r83.A();
        switch(r32.ordinal()) {
            case 1: goto L35;
            case 2: goto L34;
            case 3: goto L33;
            case 4: goto L32;
            case 5: goto L31;
            case 6: goto L37;
            case 7: goto L30;
            case 8: goto L29;
            case 9: goto L28;
            case 10: goto L27;
            default: goto L25;
        };
    L25:
        D5.b.r("Unhandled FieldFilter.operator %d", new Object[]{r32});
        throw null;
    L27:
        r52 = v3.i.f16206p;
        goto L37
    L28:
        r52 = v3.i.f16204n;
        goto L37
    L29:
        r52 = v3.i.f16205o;
        goto L37
    L30:
        r52 = v3.i.f16203m;
        goto L37
    L31:
        r52 = r6;
        goto L37
    L32:
        r52 = v3.i.f16202l;
        goto L37
    L33:
        r52 = v3.i.f16201f;
        goto L37
    L34:
        r52 = v3.i.f16198c;
        goto L37
    L35:
        r52 = v3.i.f16197b;
    L37:
        return v3.j.e(r24, r52, r83.B());
    L38:
        T3.P r84 = r8.y();
        ArrayList r25 = new ArrayList();
        Iterator r53 = r84.y().iterator();
    L40:
        if (r53.hasNext() == false) goto L42;
        r25.add(a((Z) r53.next()));
        goto L40
    L42:
        int r85 = r84.z().ordinal();
        if (r85 == 1) goto L49;
        if (r85 != 2) goto L46;
        r12 = 2;
        goto L49
    L46:
        D5.b.r("Only AND and OR composite filter types are supported.", new Object[0]);
        throw null;
    L49:
        return new C1828d(r12, r25);
    }

    public static z3.j d(B0 r42, C1975n r52) {
        C1975n r02 = f(r42.x());
        if (C1975n.f17088b.equals(r02) == true) goto L6;
        r52 = r02;
    L6:
        int r03 = r42.w();
        ArrayList r12 = new ArrayList(r03);
        int r22 = 0;
    L7:
        if (r22 >= r03) goto L10;
        r12.add(r42.v(r22));
        r22 = r22 + 1;
        goto L7
    L10:
        return new z3.j(r52, r12);
    }

    public static C1974m e(String r42) {
        C1974m r43 = C1974m.k(r42);
        if (r43.f17066a.size() >= 4) goto L5;
    L9:
        boolean r22 = false;
    L10:
        D5.b.B(r22, "Tried to deserialize invalid key %s", new Object[]{r43});
        return r43;
    L5:
        if (r43.g(0).equals("projects") == false) goto L9;
        if (r43.g(2).equals("databases") == false) goto L9;
        r22 = true;
        goto L10
    }

    public static C1975n f(A0 r42) {
        if (r42.z() == 0) goto L5;
    L8:
        long r22 = r42.z();
        return new C1975n(new C0803o(r42.y(), r22));
    L5:
        if (r42.y() != 0) goto L8;
        return C1975n.f17088b;
    }

    public static T3.W g(C1971j r22) {
        T3.V r02 = T3.W.y();
        String r23 = r22.c();
        r02.f();
        T3.W.v((T3.W) r02.f10708b, r23);
        return (T3.W) r02.b();
    }

    public static Z h(v3.k r9) {
        if ((r9 instanceof v3.j) == false) goto L40;
        v3.j r92 = (v3.j) r9;
        v3.i r12 = r92.f16209a;
        v3.i r42 = v3.i.f16199d;
        C1971j r52 = r92.f16211c;
        t0 r93 = r92.f16210b;
        if (r12 != r42) goto L7;
    L8:
        d0 r6 = f0.A();
        T3.W r7 = g(r52);
        r6.f();
        f0.w((f0) r6.f10708b, r7);
        t0 r72 = AbstractC1976o.f17090a;
        if (r93 != null) goto L11;
    L16:
        if (r93 != null) goto L18;
    L23:
        T3.S r43 = T3.U.C();
        T3.W r53 = g(r52);
        r43.f();
        T3.U.v((T3.U) r43.f10708b, r53);
        switch(r12.ordinal()) {
            case 0: goto L36;
            case 1: goto L35;
            case 2: goto L34;
            case 3: goto L33;
            case 4: goto L32;
            case 5: goto L31;
            case 6: goto L30;
            case 7: goto L29;
            case 8: goto L28;
            case 9: goto L27;
            default: goto L25;
        };
    L25:
        D5.b.r("Unknown operator %d", new Object[]{r12});
        throw null;
    L27:
        T3.T r02 = T3.T.f6903q;
    L37:
        r43.f();
        T3.U.w((T3.U) r43.f10708b, r02);
        r43.f();
        T3.U.x((T3.U) r43.f10708b, r93);
        T3.X r94 = Z.D();
        r94.f();
        Z.v((Z) r94.f10708b, (T3.U) r43.b());
        return (Z) r94.b();
    L28:
        r02 = T3.T.f6901o;
        goto L37
    L29:
        r02 = T3.T.f6902p;
        goto L37
    L30:
        r02 = T3.T.f6900n;
        goto L37
    L31:
        r02 = T3.T.f6897f;
        goto L37
    L32:
        r02 = T3.T.f6896e;
        goto L37
    L33:
        r02 = T3.T.f6899m;
        goto L37
    L34:
        r02 = T3.T.f6898l;
        goto L37
    L35:
        r02 = T3.T.f6895d;
        goto L37
    L36:
        r02 = T3.T.f6894c;
        goto L37
    L18:
        if (r93.R() != 1) goto L23;
        if (r12 != r42) goto L21;
        e0 r95 = e0.f6914d;
    L22:
        r6.f();
        f0.v((f0) r6.f10708b, r95);
        T3.X r96 = Z.D();
        r96.f();
        Z.w((Z) r96.f10708b, (f0) r6.b());
        return (Z) r96.b();
    L21:
        r95 = e0.f6916f;
        goto L22
    L11:
        if (Double.isNaN(r93.K()) == false) goto L16;
        if (r12 != r42) goto L14;
        e0 r97 = e0.f6913c;
    L15:
        r6.f();
        f0.v((f0) r6.f10708b, r97);
        T3.X r98 = Z.D();
        r98.f();
        Z.w((Z) r98.f10708b, (f0) r6.b());
        return (Z) r98.b();
    L14:
        r97 = e0.f6915e;
        goto L15
    L7:
        if (r12 != v3.i.f16200e) goto L23;
    L40:
        if ((r9 instanceof C1828d) == false) goto L57;
        C1828d r99 = (C1828d) r9;
        ArrayList r13 = new ArrayList(Collections.unmodifiableList(r99.f16182a).size());
        Iterator r44 = Collections.unmodifiableList(r99.f16182a).iterator();
    L43:
        if (r44.hasNext() == false) goto L46;
        r13.add(h((v3.k) r44.next()));
        goto L43
    L46:
        if (r13.size() == 1) goto L62;
        T3.N r45 = T3.P.A();
        int r910 = AbstractC1756i.e(r99.f16183b);
        if (r910 == 0) goto L54;
        if (r910 != 1) goto L52;
        T3.O r911 = T3.O.f6883d;
    L55:
        r45.f();
        T3.P.v((T3.P) r45.f10708b, r911);
        r45.f();
        T3.P.w((T3.P) r45.f10708b, r13);
        T3.X r912 = Z.D();
        r912.f();
        Z.x((Z) r912.f10708b, (T3.P) r45.b());
        return (Z) r912.b();
    L52:
        D5.b.r("Unrecognized composite filter type.", new Object[0]);
        throw null;
    L54:
        r911 = T3.O.f6882c;
        goto L55
    L62:
        return (Z) r13.get(0);
    L57:
        D5.b.r("Unrecognized filter type %s", new Object[]{r9.toString()});
        throw null;
    }

    public static String l(C1967f r12, C1974m r22) {
        return ((C1974m) ((C1974m) n(r12).a("documents")).b(r22)).c();
    }

    public static A0 m(C0803o r42) {
        z0 r02 = A0.A();
        long r12 = r42.f9858a;
        r02.f();
        A0.v((A0) r02.f10708b, r12);
        r02.f();
        A0.w((A0) r02.f10708b, r42.f9859b);
        return (A0) r02.b();
    }

    public static C1974m n(C1967f r32) {
        String r12 = r32.f17068b;
        List r33 = Arrays.asList(new String[]{"projects", r32.f17067a, "databases", r12});
        C1974m r02 = C1974m.f17087b;
        if (r33.isEmpty() == false) goto L6;
        return C1974m.f17087b;
    L6:
        return new C1974m(r33);
    }

    public static C1974m o(C1974m r42) {
        if (r42.f17066a.size() > 4) goto L5;
    L7:
        boolean r22 = false;
    L8:
        D5.b.B(r22, "Tried to deserialize invalid key %s", new Object[]{r42});
        return (C1974m) r42.i();
    L5:
        if (r42.g(4).equals("documents") == false) goto L7;
        r22 = true;
        goto L8
    }

    public C1969h b(String r6) {
        C1974m r62 = e(r6);
        String r02 = r62.g(1);
        C1967f r12 = this.f543b;
        D5.b.B(r02.equals(r12.f17067a), "Tried to deserialize key from different project.", new Object[0]);
        D5.b.B(r62.g(3).equals(r12.f17068b), "Tried to deserialize key from different database.", new Object[0]);
        return new C1969h(o(r62));
    }

    public z3.h c(w0 r15) {
        int r32 = 0;
        if (r15.J() == false) goto L15;
        T3.J r02 = r15.B();
        int r52 = AbstractC1756i.e(r02.x());
        if (r52 == 0) goto L13;
        if (r52 == 1) goto L11;
        if (r52 != 2) goto L9;
        z3.m r03 = z3.m.f17155c;
    L14:
        z3.m r9 = r03;
        ArrayList r10 = new ArrayList();
        Iterator r04 = r15.H().iterator();
    L18:
        if (r04.hasNext() == false) goto L44;
        C0543x r53 = (C0543x) r04.next();
        int r6 = AbstractC1756i.e(r53.F());
        if (r6 == 0) goto L39;
        if (r6 != 1) goto L23;
        C1971j r7 = C1971j.k(r53.B());
        t0 r54 = r53.C();
        z3.k r8 = new z3.k();
        if (AbstractC1976o.h(r54) == false) goto L33;
    L36:
        boolean r11 = true;
    L37:
        D5.b.B(r11, "NumericIncrementTransformOperation expects a NumberValue operand", new Object[0]);
        r8.f17152a = r54;
        z3.g r62 = new z3.g(r7, r8);
    L43:
        r10.add(r62);
        goto L18
    L33:
        if (AbstractC1976o.g(r54) == true) goto L36;
        r11 = false;
        goto L37
    L23:
        if (r6 != 4) goto L25;
        r62 = new z3.g(C1971j.k(r53.B()), new z3.b((com.google.protobuf.J) r53.A().a()));
        goto L43
    L25:
        if (r6 != 5) goto L27;
        r62 = new z3.g(C1971j.k(r53.B()), new C1989a((com.google.protobuf.J) r53.D().a()));
        goto L43
    L27:
        D5.b.r("Unknown FieldTransform proto: %s", new Object[]{r53});
        throw null;
    L39:
        if (r53.E() != EnumC0542w.f6936c) goto L41;
        boolean r63 = true;
    L42:
        D5.b.B(r63, "Unknown transform setToServerValue: %s", new Object[]{r53.E()});
        r62 = new z3.g(C1971j.k(r53.B()), z3.n.f17158a);
        goto L43
    L41:
        r63 = false;
        goto L42
    L44:
        int r05 = r15.D().ordinal();
        if (r05 == 0) goto L55;
        if (r05 == 1) goto L53;
        if (r05 == 2) goto L49;
        D5.b.r("Unknown mutation operation: %d", new Object[]{r15.D()});
        throw null;
    L49:
        return new z3.q(b(r15.I()), r9);
    L53:
        return new z3.e(b(r15.C()), r9);
    L55:
        if (r15.M() == false) goto L62;
        C1969h r64 = b(r15.F().A());
        C1973l r72 = C1973l.g(r15.F().z());
        C0539t r152 = r15.G();
        int r12 = r152.y();
        HashSet r22 = new HashSet(r12);
    L57:
        if (r32 >= r12) goto L60;
        r22.add(C1971j.k(r152.x(r32)));
        r32 = r32 + 1;
        goto L57
    L60:
        return new z3.l(r64, r72, new z3.f(r22), r9, r10);
    L62:
        return new z3.o(b(r15.F().A()), C1973l.g(r15.F().z()), r9, r10);
    L9:
        D5.b.r("Unknown precondition", new Object[0]);
        throw null;
    L11:
        z3.m r55 = new z3.m(f(r02.A()), null);
    L12:
        r03 = r55;
        goto L14
    L13:
        r55 = new z3.m(null, Boolean.valueOf(r02.z()));
        goto L12
    L15:
        r03 = z3.m.f17155c;
        goto L14
    }

    public String i(C1969h r22) {
        C1974m r23 = r22.f17072a;
        return l(this.f543b, r23);
    }

    public w0 j(z3.h r10) {
        u0 r22 = w0.N();
        if ((r10 instanceof z3.o) == false) goto L6;
        C1969h r32 = r10.f17143a;
        C1973l r52 = ((z3.o) r10).f17159d;
        C0534n r6 = C0536p.C();
        String r33 = i(r32);
        r6.f();
        C0536p.v((C0536p) r6.f10708b, r33);
        Map r34 = r52.b().N().y();
        r6.f();
        C0536p.w((C0536p) r6.f10708b).putAll(r34);
        C0536p r35 = (C0536p) r6.b();
        r22.f();
        w0.x((w0) r22.f10708b, r35);
    L18:
        Iterator r36 = r10.f17145c.iterator();
    L20:
        if (r36.hasNext() == false) goto L36;
        z3.g r53 = (z3.g) r36.next();
        z3.p r62 = r53.f17142b;
        boolean r7 = r62 instanceof z3.n;
        C1971j r54 = r53.f17141a;
        if (r7 == false) goto L25;
        C0541v r63 = C0543x.G();
        String r55 = r54.c();
        r63.f();
        C0543x.w((C0543x) r63.f10708b, r55);
        r63.f();
        C0543x.y((C0543x) r63.f10708b);
        com.google.protobuf.D r56 = r63.b();
    L33:
        r22.f();
        w0.w((w0) r22.f10708b, (C0543x) r56);
        goto L20
    L25:
        if ((r62 instanceof z3.b) == false) goto L28;
        C0541v r72 = C0543x.G();
        String r57 = r54.c();
        r72.f();
        C0543x.w((C0543x) r72.f10708b, r57);
        C0519a r58 = C0521b.B();
        r58.f();
        C0521b.w((C0521b) r58.f10708b, ((z3.b) r62).f17136a);
        r72.f();
        C0543x.v((C0543x) r72.f10708b, (C0521b) r58.b());
        r56 = r72.b();
        goto L33
    L28:
        if ((r62 instanceof C1989a) == false) goto L31;
        C0541v r73 = C0543x.G();
        String r59 = r54.c();
        r73.f();
        C0543x.w((C0543x) r73.f10708b, r59);
        C0519a r510 = C0521b.B();
        r510.f();
        C0521b.w((C0521b) r510.f10708b, ((C1989a) r62).f17136a);
        r73.f();
        C0543x.x((C0543x) r73.f10708b, (C0521b) r510.b());
        r56 = r73.b();
        goto L33
    L31:
        if ((r62 instanceof z3.k) == false) goto L34;
        C0541v r74 = C0543x.G();
        String r511 = r54.c();
        r74.f();
        C0543x.w((C0543x) r74.f10708b, r511);
        t0 r512 = ((z3.k) r62).f17152a;
        r74.f();
        C0543x.z((C0543x) r74.f10708b, r512);
        r56 = r74.b();
        goto L33
    L34:
        D5.b.r("Unknown transform: %s", new Object[]{r62});
        throw null;
    L36:
        z3.m r102 = r10.f17144b;
        C1975n r37 = r102.f17156a;
        Boolean r513 = r102.f17157b;
        if (r37 != null) goto L40;
        if (r513 != null) goto L40;
    L51:
        return (w0) r22.b();
    L40:
        if (r37 != null) goto L43;
        if (r513 != null) goto L43;
        boolean r38 = true;
    L44:
        D5.b.B(true ^ r38, "Can't serialize an empty precondition", new Object[0]);
        T3.I r12 = T3.J.B();
        C1975n r103 = r102.f17156a;
        if (r103 == null) goto L47;
        A0 r104 = m(r103.f17089a);
        r12.f();
        T3.J.w((T3.J) r12.f10708b, r104);
        T3.J r105 = (T3.J) r12.b();
    L49:
        r22.f();
        w0.y((w0) r22.f10708b, r105);
        goto L51
    L47:
        if (r513 == null) goto L52;
        boolean r106 = r513.booleanValue();
        r12.f();
        T3.J.v((T3.J) r12.f10708b, r106);
        r105 = (T3.J) r12.b();
        goto L49
    L52:
        D5.b.r("Unknown Precondition", new Object[0]);
        throw null;
    L43:
        r38 = false;
        goto L44
    L6:
        if ((r10 instanceof z3.l) == false) goto L13;
        C1969h r39 = r10.f17143a;
        C1973l r514 = ((z3.l) r10).f17153d;
        C0534n r64 = C0536p.C();
        String r310 = i(r39);
        r64.f();
        C0536p.v((C0536p) r64.f10708b, r310);
        Map r311 = r514.b().N().y();
        r64.f();
        C0536p.w((C0536p) r64.f10708b).putAll(r311);
        C0536p r312 = (C0536p) r64.b();
        r22.f();
        w0.x((w0) r22.f10708b, r312);
        C0538s r515 = C0539t.z();
        Iterator r313 = ((z3.l) r10).f17154e.f17140a.iterator();
    L9:
        if (r313.hasNext() == false) goto L11;
        String r65 = ((C1971j) r313.next()).c();
        r515.f();
        C0539t.v((C0539t) r515.f10708b, r65);
        goto L9
    L11:
        C0539t r314 = (C0539t) r515.b();
        r22.f();
        w0.v((w0) r22.f10708b, r314);
        goto L18
    L13:
        if ((r10 instanceof z3.e) == false) goto L16;
        String r315 = i(r10.f17143a);
        r22.f();
        w0.z((w0) r22.f10708b, r315);
        goto L18
    L16:
        if ((r10 instanceof z3.q) == false) goto L54;
        String r316 = i(r10.f17143a);
        r22.f();
        w0.A((w0) r22.f10708b, r316);
        goto L18
    L54:
        D5.b.r("unknown mutation type %s", new Object[]{r10.getClass()});
        throw null;
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Iterable, java.lang.Object] */
    public l0 k(C1824A r10) {
        k0 r02 = l0.A();
        T3.K r12 = g0.O();
        C1974m r22 = r10.f16144d;
        C1967f r32 = this.f543b;
        String r6 = r10.f16145e;
        if (r6 == null) goto L10;
        if ((r22.f17066a.size() % 2) != 0) goto L7;
        boolean r7 = true;
    L8:
        D5.b.B(r7, "Collection Group queries should be within a document path or root.", new Object[0]);
        String r23 = l(r32, r22);
        r02.f();
        l0.w((l0) r02.f10708b, r23);
        T3.L r24 = T3.M.z();
        r24.f();
        T3.M.v((T3.M) r24.f10708b, r6);
        r24.f();
        T3.M.w((T3.M) r24.f10708b);
        r12.f();
        g0.v((g0) r12.f10708b, (T3.M) r24.b());
    L14:
        List r25 = r10.f16143c;
        if (r25.size() <= 0) goto L17;
        Z r26 = h(new C1828d(1, r25));
        r12.f();
        g0.w((g0) r12.f10708b, r26);
    L17:
        Iterator r27 = r10.f16142b.iterator();
    L19:
        if (r27.hasNext() == false) goto L26;
        v3.t r33 = (v3.t) r27.next();
        C0520a0 r52 = C0522b0.z();
        if (AbstractC1756i.c(r33.f16237a, 1) == false) goto L23;
        T3.Q r62 = T3.Q.f6888c;
        r52.f();
        C0522b0.w((C0522b0) r52.f10708b, r62);
    L24:
        T3.W r34 = g(r33.f16238b);
        r52.f();
        C0522b0.v((C0522b0) r52.f10708b, r34);
        C0522b0 r35 = (C0522b0) r52.b();
        r12.f();
        g0.x((g0) r12.f10708b, r35);
        goto L19
    L23:
        T3.Q r63 = T3.Q.f6889d;
        r52.f();
        C0522b0.w((C0522b0) r52.f10708b, r63);
        goto L24
    L26:
        if (r10.e() == false) goto L28;
        com.google.protobuf.E r28 = com.google.protobuf.F.y();
        int r36 = (int) r10.f16146f;
        r28.f();
        com.google.protobuf.F.v((com.google.protobuf.F) r28.f10708b, r36);
        r12.f();
        g0.A((g0) r12.f10708b, (com.google.protobuf.F) r28.b());
    L28:
        C1827c r29 = r10.g;
        if (r29 == null) goto L31;
        C0532l r37 = C0533m.z();
        ?? r53 = r29.f16181b;
        r37.f();
        C0533m.v((C0533m) r37.f10708b, r53);
        r37.f();
        C0533m.w((C0533m) r37.f10708b, r29.f16180a);
        r12.f();
        g0.y((g0) r12.f10708b, (C0533m) r37.b());
    L31:
        C1827c r102 = r10.f16147h;
        if (r102 == null) goto L34;
        C0532l r210 = C0533m.z();
        ?? r38 = r102.f16181b;
        r210.f();
        C0533m.v((C0533m) r210.f10708b, r38);
        boolean r103 = !r102.f16180a;
        r210.f();
        C0533m.w((C0533m) r210.f10708b, r103);
        r12.f();
        g0.z((g0) r12.f10708b, (C0533m) r210.b());
    L34:
        r02.f();
        l0.v((l0) r02.f10708b, (g0) r12.b());
        return (l0) r02.b();
    L7:
        r7 = false;
        goto L8
    L10:
        if ((r22.f17066a.size() % 2) == 0) goto L12;
        boolean r64 = true;
    L13:
        D5.b.B(r64, "Document queries with filters are not supported.", new Object[0]);
        String r39 = l(r32, (C1974m) r22.j());
        r02.f();
        l0.w((l0) r02.f10708b, r39);
        T3.L r310 = T3.M.z();
        String r211 = r22.f();
        r310.f();
        T3.M.v((T3.M) r310.f10708b, r211);
        r12.f();
        g0.v((g0) r12.f10708b, (T3.M) r310.b());
        goto L14
    L12:
        r64 = false;
        goto L13
    }

    public String toString() {
        switch(this.f542a) {
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        return "DatabaseInfo(databaseId:" + this.f543b + " host:firestore.googleapis.com)";
    }

    public H(C1967f r22) {
        this.f542a = 0;
        this.f543b = r22;
        this.f544c = n(r22).c();
    }
}
