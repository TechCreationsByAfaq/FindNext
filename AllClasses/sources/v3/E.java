package v3;

import B3.O;
import E0.M;
import S.N;
import c5.p0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m3.AbstractC1368c;
import m3.C1369d;
import m3.C1370e;
import u.AbstractC1756i;
import y3.AbstractC1968g;
import y3.C1969h;
import y3.C1970i;
import y3.C1972k;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final u f16162a;

    /* renamed from: b, reason: collision with root package name */
    public int f16163b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f16164c;

    /* renamed from: d, reason: collision with root package name */
    public C1970i f16165d;

    /* renamed from: e, reason: collision with root package name */
    public C1370e f16166e;

    /* renamed from: f, reason: collision with root package name */
    public C1370e f16167f;
    public C1370e g;

    public E(u r52, C1370e r6) {
        this.f16162a = r52;
        this.f16163b = 1;
        D r53 = new D(new M(r52.c()), 1);
        this.f16165d = new C1970i(AbstractC1968g.f17069a, new C1370e(Collections.emptyList(), r53));
        this.f16166e = r6;
        C1370e r54 = C1969h.f17071c;
        this.f16167f = r54;
        this.g = r54;
    }

    public static int b(C1830f r32) {
        int r02 = r32.f16190a.ordinal();
        if (r02 == 0) goto L14;
        int r12 = 1;
        if (r02 == 1) goto L13;
        r12 = 2;
        if (r02 == 2) goto L13;
        if (r02 != 3) goto L12;
        return 2;
    L12:
        throw new IllegalArgumentException("Unknown change type: " + r32.f16190a);
    L13:
        return r12;
    L14:
        return 0;
    }

    public final p0 a(N r19, O r20, boolean r21) {
        D5.b.B(!r19.f6371b, "Cannot apply changes that need a refill", new Object[0]);
        C1970i r11 = this.f16165d;
        this.f16165d = (C1970i) r19.f6372c;
        this.g = (C1370e) r19.f6374e;
        C2.f r52 = (C2.f) r19.f6373d;
        r52.getClass();
        ArrayList r12 = new ArrayList(((HashMap) r52.f898b).values());
        u r9 = this.f16162a;
        Collections.sort(r12, new D(new M(r9.c()), 0));
        if (r20 == null) goto L17;
        Iterator r53 = r20.f568c.iterator();
    L5:
        C1369d r6 = (C1369d) r53;
        if (((Iterator) r6.f13415b).hasNext() == false) goto L8;
        this.f16166e = this.f16166e.a((C1969h) r6.next());
        goto L5
    L8:
        Iterator r54 = r20.f569d.iterator();
    L9:
        C1369d r62 = (C1369d) r54;
        if (((Iterator) r62.f13415b).hasNext() == false) goto L12;
        C1969h r63 = (C1969h) r62.next();
        D5.b.B(this.f16166e.f13416a.a(r63), "Modified document %s not found in view.", new Object[]{r63});
        goto L9
    L12:
        Iterator r55 = r20.f570e.iterator();
    L13:
        C1369d r64 = (C1369d) r55;
        if (((Iterator) r64.f13415b).hasNext() == false) goto L16;
        this.f16166e = this.f16166e.d((C1969h) r64.next());
        goto L13
    L16:
        this.f16164c = r20.f567b;
    L17:
        if (r21 == false) goto L20;
        List r56 = Collections.emptyList();
    L49:
        if (this.f16167f.f13416a.size() == 0) goto L51;
    L54:
        int r65 = 2;
    L56:
        if (r65 == this.f16163b) goto L58;
        boolean r15 = true;
    L59:
        this.f16163b = r65;
        if (r12.size() != 0) goto L64;
        if (r15 == true) goto L64;
        F r13 = null;
    L74:
        return new p0(23, r13, r56);
    L64:
        if (r65 != 2) goto L66;
        boolean r132 = true;
    L67:
        if (r20 != null) goto L70;
    L68:
        boolean r17 = false;
    L72:
        r13 = new F(r9, (C1970i) r19.f6372c, r11, r12, r132, (C1370e) r19.f6374e, r15, false, r17);
        goto L74
    L70:
        if (r20.f566a.isEmpty() == true) goto L68;
        r17 = true;
        goto L72
    L66:
        r132 = false;
        goto L67
    L58:
        r15 = false;
        goto L59
    L51:
        if (this.f16164c == false) goto L54;
        if (r21 == true) goto L54;
        r65 = 3;
        goto L56
    L20:
        if (this.f16164c == true) goto L22;
        r56 = Collections.emptyList();
        goto L49
    L22:
        C1370e r57 = this.f16167f;
        this.f16167f = C1969h.f17071c;
        Iterator r66 = this.f16165d.f17074b.iterator();
    L23:
        C1369d r7 = (C1369d) r66;
        if (((Iterator) r7.f13415b).hasNext() == false) goto L35;
        C1972k r72 = (C1972k) r7.next();
        C1969h r8 = r72.f17077a;
        if (this.f16166e.f13416a.a(r8) == true) goto L23;
        C1972k r82 = (C1972k) this.f16165d.f17073a.c(r8);
        if (r82 == null) goto L23;
        if (r82.c() == true) goto L23;
        this.f16167f = this.f16167f.a(r72.f17077a);
        goto L23
    L35:
        ArrayList r67 = new ArrayList(this.f16167f.f13416a.size() + r57.f13416a.size());
        Iterator r73 = r57.iterator();
    L36:
        C1369d r83 = (C1369d) r73;
        if (((Iterator) r83.f13415b).hasNext() == false) goto L41;
        C1969h r84 = (C1969h) r83.next();
        if (this.f16167f.f13416a.a(r84) == true) goto L36;
        r67.add(new s(r.f16233b, r84));
        goto L36
    L41:
        Iterator r74 = this.f16167f.iterator();
    L42:
        C1369d r85 = (C1369d) r74;
        if (((Iterator) r85.f13415b).hasNext() == false) goto L47;
        C1969h r86 = (C1969h) r85.next();
        if (r57.f13416a.a(r86) == true) goto L42;
        r67.add(new s(r.f16232a, r86));
        goto L42
    L47:
        r56 = r67;
        goto L49
    }

    public final N c(AbstractC1368c r19, N r20) {
        E r02 = this;
        if (r20 == null) goto L5;
        C2.f r22 = (C2.f) r20.f6373d;
    L6:
        if (r20 == null) goto L8;
        C1970i r32 = (C1970i) r20.f6372c;
    L9:
        if (r20 == null) goto L11;
        C1370e r42 = (C1370e) r20.f6374e;
    L12:
        u r52 = r02.f16162a;
        if (AbstractC1756i.c(1, 1) == true) goto L15;
    L17:
        C1972k r7 = null;
    L19:
        if (AbstractC1756i.c(1, 2) == true) goto L21;
    L23:
        C1972k r8 = null;
    L24:
        M r9 = new M(r52.c());
        Iterator r12 = r19.iterator();
        C1970i r14 = r32;
        boolean r15 = false;
    L25:
        boolean r16 = r12.hasNext();
        EnumC1829e r6 = EnumC1829e.f16185a;
        if (r16 == false) goto L91;
        Map.Entry r162 = (Map.Entry) r12.next();
        C1969h r10 = (C1969h) r162.getKey();
        C1972k r13 = (C1972k) r32.f17073a.c(r10);
        if (r52.d((C1972k) r162.getValue()) == false) goto L30;
        C1972k r11 = (C1972k) r162.getValue();
    L31:
        C1970i r163 = r32;
        if (r13 == null) goto L36;
        u r17 = r52;
        if (r02.g.f13416a.a(r13.f17077a) == false) goto L37;
        boolean r33 = true;
    L38:
        if (r11 != null) goto L40;
    L46:
        boolean r03 = false;
    L47:
        if (r13 == null) goto L70;
        if (r11 == null) goto L70;
        if (r13.f17081e.equals(r11.f17081e) == false) goto L52;
        char r53 = 2;
        if (r33 == r03) goto L81;
        r22.d(new C1830f(EnumC1829e.f16188d, r11));
    L74:
        boolean r04 = true;
    L82:
        if (r04 == false) goto L90;
        if (r11 == null) goto L89;
        r14.getClass();
        C1969h r05 = r11.f17077a;
        C1970i r34 = r14.a(r05);
        r14 = new C1970i(r34.f17073a.k(r05, r11), r34.f17074b.a(r11));
        if (r11.c() == false) goto L88;
        C1370e r06 = r42.a(r05);
    L87:
        r42 = r06;
        goto L90
    L88:
        r06 = r42.d(r05);
        goto L87
    L89:
        r14 = r14.a(r10);
        r06 = r42.d(r10);
    L90:
        r02 = this;
        r32 = r163;
        r52 = r17;
    L81:
        r04 = false;
        goto L82
    L52:
        if (r13.c() == false) goto L58;
        r53 = 2;
        if (AbstractC1756i.c(r11.f17082f, 2) == true) goto L56;
    L59:
        r22.d(new C1830f(EnumC1829e.f16187c, r11));
        if (r7 != null) goto L62;
    L63:
        if (r8 == null) goto L74;
        if (r9.compare(r11, r8) >= 0) goto L74;
    L80:
        r04 = true;
        r15 = true;
        goto L82
    L62:
        if (r9.compare(r11, r7) > 0) goto L80;
    L56:
        if (r11.c() == true) goto L59;
    L58:
        r53 = 2;
    L70:
        r53 = 2;
        if (r13 != null) goto L75;
        if (r11 == null) goto L75;
        r22.d(new C1830f(EnumC1829e.f16186b, r11));
    L75:
        if (r13 == null) goto L81;
        if (r11 != null) goto L81;
        r22.d(new C1830f(r6, r13));
        if (r7 != null) goto L80;
        if (r8 == null) goto L74;
    L40:
        if (r11.c() == false) goto L42;
    L45:
        r03 = true;
        goto L47
    L42:
        if (r02.g.f13416a.a(r11.f17077a) == false) goto L46;
        if (AbstractC1756i.c(r11.f17082f, 2) == false) goto L46;
    L37:
        r33 = false;
        goto L38
    L36:
        r17 = r52;
        goto L37
    L30:
        r11 = null;
        goto L31
    L91:
        if (r15 == false) goto L95;
        if (r20 == null) goto L95;
        boolean r62 = false;
    L96:
        D5.b.B(r62, "View was refilled using docs that themselves needed refilling.", new Object[0]);
        return new N(r14, r22, r42, r15);
    L95:
        r62 = true;
        goto L96
    L21:
        if (r32.f17073a.size() != (-1)) goto L23;
        r8 = (C1972k) r32.f17074b.f13416a.i();
        goto L24
    L15:
        if (r32.f17073a.size() != (-1)) goto L17;
        r7 = (C1972k) r32.f17074b.f13416a.e();
        goto L19
    L11:
        r42 = r02.g;
        goto L12
    L8:
        r32 = r02.f16165d;
        goto L9
    L5:
        r22 = new C2.f(26);
        goto L6
    }
}
