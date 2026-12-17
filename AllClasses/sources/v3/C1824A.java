package v3;

import T3.t0;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u.AbstractC1756i;
import y3.AbstractC1976o;
import y3.C1965d;
import y3.C1969h;
import y3.C1971j;
import y3.C1974m;

/* renamed from: v3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1824A {

    /* renamed from: a, reason: collision with root package name */
    public String f16141a;

    /* renamed from: b, reason: collision with root package name */
    public final List f16142b;

    /* renamed from: c, reason: collision with root package name */
    public final List f16143c;

    /* renamed from: d, reason: collision with root package name */
    public final C1974m f16144d;

    /* renamed from: e, reason: collision with root package name */
    public final String f16145e;

    /* renamed from: f, reason: collision with root package name */
    public final long f16146f;
    public final C1827c g;

    /* renamed from: h, reason: collision with root package name */
    public final C1827c f16147h;

    public C1824A(C1974m r12, String r22, List r32, List r42, long r52, C1827c r7, C1827c r8) {
        this.f16144d = r12;
        this.f16145e = r22;
        this.f16142b = r42;
        this.f16143c = r32;
        this.f16146f = r52;
        this.g = r7;
        this.f16147h = r8;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, java.util.List] */
    public final Pair a(C1965d r11, C1827c r12) {
        t0 r02 = AbstractC1976o.f17092c;
        C1971j r112 = r11.f17064a;
        Iterator r13 = d(r112).iterator();
        int r22 = 1;
        boolean r32 = true;
    L3:
        int r52 = -1;
        if (r13.hasNext() == false) goto L51;
        j r42 = (j) r13.next();
        t0 r7 = AbstractC1976o.f17092c;
        int r8 = r42.f16209a.ordinal();
        t0 r43 = r42.f16210b;
        if (r8 == 0) goto L23;
        if (r8 == 1) goto L23;
        if (r8 != 2) goto L11;
    L21:
        r7 = r43;
    L19:
        boolean r44 = true;
    L39:
        int r82 = AbstractC1976o.b(r02, r7);
        if (r82 == 0) goto L42;
        r52 = r82;
    L49:
        if (r52 >= 0) goto L3;
        r32 = r44;
        r02 = r7;
        goto L3
    L42:
        if (r32 == false) goto L45;
        if (r44 == false) goto L49;
    L45:
        if (r32 == true) goto L48;
        if (r44 == false) goto L48;
        r52 = 1;
    L48:
        r52 = 0;
        goto L49
    L11:
        if (r8 == 3) goto L19;
        if (r8 != 4) goto L15;
        r7 = r43;
        r44 = false;
        goto L39
    L15:
        if (r8 == 5) goto L21;
        if (r8 == 8) goto L21;
    L23:
        switch(AbstractC1756i.e(r43.R())) {
            case 0: goto L38;
            case 1: goto L37;
            case 2: goto L36;
            case 3: goto L36;
            case 4: goto L35;
            case 5: goto L34;
            case 6: goto L33;
            case 7: goto L32;
            case 8: goto L31;
            case 9: goto L30;
            case 10: goto L27;
            default: goto L25;
        };
    L30:
        r43 = AbstractC1976o.f17102o;
        goto L21
    L31:
        r43 = AbstractC1976o.f17101n;
        goto L21
    L32:
        r43 = AbstractC1976o.f17100m;
        goto L21
    L33:
        r43 = AbstractC1976o.f17099l;
        goto L21
    L34:
        r43 = AbstractC1976o.f17098k;
        goto L21
    L35:
        r43 = AbstractC1976o.j;
        goto L21
    L36:
        r43 = AbstractC1976o.f17097i;
        goto L21
    L37:
        r43 = AbstractC1976o.f17096h;
        goto L21
    L38:
        r43 = AbstractC1976o.f17091b;
        goto L21
    L27:
        if (AbstractC1976o.j(r43) == false) goto L29;
        r43 = AbstractC1976o.g;
        goto L21
    L29:
        r43 = AbstractC1976o.f17103p;
        goto L21
    L25:
        throw new IllegalArgumentException("Unknown value type: ".concat(S0.r.A(r43.R())));
    L51:
        if (r12 == null) goto L71;
        int r14 = 0;
    L53:
        List r45 = this.f16142b;
        if (r14 >= r45.size()) goto L71;
        if (((t) r45.get(r14)).f16238b.equals(r112) == true) goto L57;
        r14 = r14 + 1;
        goto L53
    L57:
        t0 r113 = (t0) r12.f16181b.get(r14);
        int r15 = AbstractC1976o.b(r02, r113);
        boolean r122 = r12.f16180a;
        if (r15 == 0) goto L60;
        r22 = r15;
    L67:
        if (r22 >= 0) goto L71;
        r02 = r113;
        r32 = r122;
        goto L71
    L60:
        if (r32 == false) goto L63;
        if (r122 == true) goto L63;
        r22 = -1;
    L63:
        if (r32 == true) goto L66;
        if (r122 == true) goto L67;
    L66:
        r22 = 0;
    L71:
        return new Pair(r02, Boolean.valueOf(r32));
    }

    public final String b() {
        String r02 = this.f16141a;
        if (r02 == null) goto L5;
        return r02;
    L5:
        StringBuilder r03 = new StringBuilder();
        r03.append(this.f16144d.c());
        String r12 = this.f16145e;
        if (r12 == null) goto L8;
        r03.append("|cg:");
        r03.append(r12);
    L8:
        r03.append("|f:");
        Iterator r13 = this.f16143c.iterator();
    L10:
        if (r13.hasNext() == false) goto L12;
        r03.append(((k) r13.next()).a());
        goto L10
    L12:
        r03.append("|ob:");
        Iterator r14 = this.f16142b.iterator();
    L14:
        if (r14.hasNext() == false) goto L21;
        t r22 = (t) r14.next();
        r03.append(r22.f16238b.c());
        if (AbstractC1756i.c(r22.f16237a, 1) == false) goto L18;
        String r23 = "asc";
    L19:
        r03.append(r23);
        goto L14
    L18:
        r23 = "desc";
        goto L19
    L21:
        if (e() == false) goto L23;
        r03.append("|l:");
        r03.append(this.f16146f);
    L23:
        String r15 = "a:";
        C1827c r32 = this.g;
        if (r32 == null) goto L30;
        r03.append("|lb:");
        if (r32.f16180a == false) goto L28;
        String r42 = "b:";
    L29:
        r03.append(r42);
        r03.append(r32.a());
        goto L30
    L28:
        r42 = "a:";
    L30:
        C1827c r33 = this.f16147h;
        if (r33 == null) goto L37;
        r03.append("|ub:");
        if (r33.f16180a == true) goto L36;
        r15 = "b:";
    L36:
        r03.append(r15);
        r03.append(r33.a());
    L37:
        String r04 = r03.toString();
        this.f16141a = r04;
        return r04;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, java.util.List] */
    public final Pair c(C1965d r11, C1827c r12) {
        t0 r02 = AbstractC1976o.f17094e;
        C1971j r112 = r11.f17064a;
        Iterator r13 = d(r112).iterator();
        int r22 = 1;
        boolean r32 = true;
    L3:
        int r52 = -1;
        if (r13.hasNext() == false) goto L51;
        j r42 = (j) r13.next();
        t0 r7 = AbstractC1976o.f17094e;
        int r8 = r42.f16209a.ordinal();
        t0 r43 = r42.f16210b;
        if (r8 == 0) goto L38;
        if (r8 != 1) goto L9;
    L37:
        r7 = r43;
    L19:
        boolean r44 = true;
    L39:
        int r82 = AbstractC1976o.b(r02, r7);
        if (r82 == 0) goto L42;
        r52 = r82;
    L49:
        if (r52 <= 0) goto L3;
        r32 = r44;
        r02 = r7;
        goto L3
    L42:
        if (r32 == false) goto L45;
        if (r44 == true) goto L45;
        r52 = 1;
    L45:
        if (r32 == true) goto L48;
        if (r44 == true) goto L49;
    L48:
        r52 = 0;
        goto L49
    L9:
        if (r8 == 2) goto L37;
        if (r8 == 3) goto L19;
        if (r8 == 4) goto L21;
        if (r8 == 5) goto L21;
        if (r8 == 8) goto L37;
    L21:
        switch(AbstractC1756i.e(r43.R())) {
            case 0: goto L35;
            case 1: goto L34;
            case 2: goto L33;
            case 3: goto L33;
            case 4: goto L32;
            case 5: goto L31;
            case 6: goto L30;
            case 7: goto L29;
            case 8: goto L28;
            case 9: goto L27;
            case 10: goto L25;
            default: goto L23;
        };
    L27:
        r7 = AbstractC1976o.g;
    L36:
        r44 = false;
        goto L39
    L28:
        r7 = AbstractC1976o.f17102o;
        goto L36
    L29:
        r7 = AbstractC1976o.f17101n;
        goto L36
    L30:
        r7 = AbstractC1976o.f17100m;
        goto L36
    L31:
        r7 = AbstractC1976o.f17099l;
        goto L36
    L32:
        r7 = AbstractC1976o.f17098k;
        goto L36
    L33:
        r7 = AbstractC1976o.j;
        goto L36
    L34:
        r7 = AbstractC1976o.f17097i;
        goto L36
    L35:
        r7 = AbstractC1976o.f17096h;
        goto L36
    L25:
        if (AbstractC1976o.j(r43) == false) goto L36;
        r7 = AbstractC1976o.f17103p;
        goto L36
    L23:
        throw new IllegalArgumentException("Unknown value type: ".concat(S0.r.A(r43.R())));
    L38:
        r7 = r43;
        goto L36
    L51:
        if (r12 == null) goto L71;
        int r14 = 0;
    L53:
        List r45 = this.f16142b;
        if (r14 >= r45.size()) goto L71;
        if (((t) r45.get(r14)).f16238b.equals(r112) == true) goto L57;
        r14 = r14 + 1;
        goto L53
    L57:
        t0 r113 = (t0) r12.f16181b.get(r14);
        int r15 = AbstractC1976o.b(r02, r113);
        boolean r122 = r12.f16180a;
        if (r15 == 0) goto L60;
        r22 = r15;
    L67:
        if (r22 <= 0) goto L71;
        r02 = r113;
        r32 = r122;
        goto L71
    L60:
        if (r32 == false) goto L63;
        if (r122 == false) goto L67;
    L63:
        if (r32 == true) goto L66;
        if (r122 == false) goto L66;
        r22 = -1;
    L66:
        r22 = 0;
    L71:
        return new Pair(r02, Boolean.valueOf(r32));
    }

    public final ArrayList d(C1971j r52) {
        ArrayList r02 = new ArrayList();
        Iterator r12 = this.f16143c.iterator();
    L4:
        if (r12.hasNext() == false) goto L10;
        k r22 = (k) r12.next();
        if ((r22 instanceof j) == false) goto L4;
        j r23 = (j) r22;
        if (r23.f16211c.equals(r52) == false) goto L4;
        r02.add(r23);
        goto L4
    L10:
        return r02;
    }

    public final boolean e() {
        if (this.f16146f == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L43:
        return false;
    L8:
        if (C1824A.class != r7.getClass()) goto L43;
        C1824A r72 = (C1824A) r7;
        String r22 = r72.f16145e;
        String r32 = this.f16145e;
        if (r32 != null) goto L13;
        if (r22 == null) goto L18;
    L16:
        return false;
    L18:
        if (this.f16146f == r72.f16146f) goto L21;
        return false;
    L21:
        if (this.f16142b.equals(r72.f16142b) == true) goto L24;
        return false;
    L24:
        if (this.f16143c.equals(r72.f16143c) == true) goto L27;
        return false;
    L27:
        if (this.f16144d.equals(r72.f16144d) == true) goto L29;
        return false;
    L29:
        C1827c r23 = r72.g;
        C1827c r33 = this.g;
        if (r33 != null) goto L32;
        if (r23 == null) goto L36;
    L35:
        return false;
    L36:
        C1827c r73 = r72.f16147h;
        C1827c r24 = this.f16147h;
        if (r24 != null) goto L44;
        if (r73 != null) goto L42;
        return true;
    L42:
        return false;
    L44:
        return r24.equals(r73);
    L32:
        if (r33.equals(r23) == true) goto L36;
    L13:
        if (r32.equals(r22) == true) goto L18;
        goto L16
    }

    public final boolean f() {
        if (C1969h.e(this.f16144d) == true) goto L5;
    L9:
        return false;
    L5:
        if (this.f16145e != null) goto L9;
        if (this.f16143c.isEmpty() == false) goto L9;
        return true;
    }

    public final int hashCode() {
        int r02 = this.f16142b.hashCode() * 31;
        int r12 = 0;
        String r22 = this.f16145e;
        if (r22 == null) goto L5;
        int r23 = r22.hashCode();
    L6:
        int r03 = (this.f16144d.hashCode() + ((this.f16143c.hashCode() + ((r02 + r23) * 31)) * 31)) * 31;
        long r32 = this.f16146f;
        int r04 = (r03 + ((int) (r32 ^ (r32 >>> 32)))) * 31;
        C1827c r24 = this.g;
        if (r24 == null) goto L9;
        int r25 = r24.hashCode();
    L10:
        int r05 = (r04 + r25) * 31;
        C1827c r26 = this.f16147h;
        if (r26 == null) goto L14;
        r12 = r26.hashCode();
    L14:
        return r05 + r12;
    L9:
        r25 = 0;
        goto L10
    L5:
        r23 = 0;
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Query(");
        r02.append(this.f16144d.c());
        String r12 = this.f16145e;
        if (r12 == null) goto L5;
        r02.append(" collectionGroup=");
        r02.append(r12);
    L5:
        List r13 = this.f16143c;
        int r32 = 0;
        if (r13.isEmpty() == true) goto L13;
        r02.append(" where ");
        int r22 = 0;
    L9:
        if (r22 >= r13.size()) goto L13;
        if (r22 <= 0) goto L12;
        r02.append(" and ");
    L12:
        r02.append(r13.get(r22));
        r22 = r22 + 1;
    L13:
        List r14 = this.f16142b;
        if (r14.isEmpty() == true) goto L21;
        r02.append(" order by ");
    L17:
        if (r32 >= r14.size()) goto L21;
        if (r32 <= 0) goto L20;
        r02.append(", ");
    L20:
        r02.append(r14.get(r32));
        r32 = r32 + 1;
    L21:
        r02.append(")");
        return r02.toString();
    }
}
