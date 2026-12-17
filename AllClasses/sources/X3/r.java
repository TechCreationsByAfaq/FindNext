package x3;

import T3.t0;
import android.database.Cursor;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeSet;
import l0.C1278f;
import m3.AbstractC1368c;
import v.AbstractC1818y;
import v.U;
import v.x0;
import v3.C1824A;
import v3.C1827c;
import v3.C1828d;
import w3.C1847a;
import y3.AbstractC1976o;
import y3.C1962a;
import y3.C1963b;
import y3.C1965d;
import y3.C1969h;
import y3.C1971j;
import y3.C1972k;
import y3.C1974m;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: k, reason: collision with root package name */
    public static final byte[] f16941k = null;

    /* renamed from: a, reason: collision with root package name */
    public final y f16942a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.f f16943b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16944c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f16945d;

    /* renamed from: e, reason: collision with root package name */
    public final l f16946e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f16947f;
    public final PriorityQueue g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f16948h;

    /* renamed from: i, reason: collision with root package name */
    public int f16949i;
    public long j;

    static {
        f16941k = new byte[0];
    }

    public r(y r42, C2.f r52, u3.e r6) {
        this.f16945d = new HashMap();
        this.f16946e = new l();
        this.f16947f = new HashMap();
        this.g = new PriorityQueue(10, new C3.t(9));
        this.f16948h = false;
        this.f16949i = -1;
        this.j = -1;
        this.f16942a = r42;
        this.f16943b = r52;
        String r43 = r6.f15874a;
        if (r43 != null) goto L6;
        r43 = "";
    L6:
        this.f16944c = r43;
    }

    public static Object[] b(C1962a r20, C1824A r21, Collection r22) {
        if (r22 != null) goto L5;
        return null;
    L5:
        ArrayList r02 = new ArrayList();
        r02.add(new w3.c());
        Iterator r12 = r22.iterator();
        Iterator r23 = r20.b().iterator();
    L7:
        if (r23.hasNext() == false) goto L42;
        C1965d r32 = (C1965d) r23.next();
        t0 r52 = (t0) r12.next();
        Iterator r6 = r02.iterator();
    L10:
        if (r6.hasNext() == false) goto L7;
        w3.c r7 = (w3.c) r6.next();
        C1971j r8 = r32.f17064a;
        Iterator r10 = r21.f16143c.iterator();
    L12:
        boolean r11 = r10.hasNext();
        int r122 = r32.f17065b;
        if (r11 == false) goto L37;
        v3.k r112 = (v3.k) r10.next();
        if ((r112 instanceof v3.j) == false) goto L38;
        v3.j r113 = (v3.j) r112;
        if (r113.f16211c.equals(r8) == false) goto L38;
        v3.i r13 = v3.i.f16205o;
        v3.i r114 = r113.f16209a;
        if (r114.equals(r13) == true) goto L25;
        if (r114.equals(v3.i.f16206p) == false) goto L38;
    L25:
        if (AbstractC1976o.f(r52) == false) goto L37;
        ArrayList r72 = new ArrayList(r02);
        r02 = new ArrayList();
        Iterator r82 = r52.G().a().iterator();
    L28:
        if (r82.hasNext() == false) goto L36;
        t0 r102 = (t0) r82.next();
        Iterator r115 = r72.iterator();
    L31:
        if (r115.hasNext() == false) goto L28;
        w3.c r132 = (w3.c) r115.next();
        w3.c r14 = new w3.c();
        w3.e r133 = r132.f16360a;
        byte[] r134 = Arrays.copyOf(r133.f16365a, r133.f16366b);
        w3.e r15 = r14.f16360a;
        r15.a(r134.length);
        int r42 = r134.length;
        Iterator r222 = r12;
        int r16 = 0;
    L33:
        if (r16 >= r42) goto L35;
        byte r162 = r134[r16];
        Iterator r17 = r23;
        byte[] r24 = r15.f16365a;
        C1965d r18 = r32;
        int r33 = r15.f16366b;
        int r19 = r42;
        r15.f16366b = r33 + 1;
        r24[r33] = r162;
        r16 = r16 + 1;
        r23 = r17;
        r32 = r18;
        r42 = r19;
        goto L33
    L35:
        w3.b r110 = r14.a(r122);
        x0.f(r102, r110);
        r110.g();
        r02.add(r14);
        r12 = r222;
        r23 = r23;
        r32 = r32;
        goto L31
    L36:
        Iterator r223 = r12;
        Iterator r172 = r23;
        C1965d r182 = r32;
    L40:
        r12 = r223;
        r23 = r172;
        r32 = r182;
    L38:
        r12 = r12;
        r23 = r23;
        r32 = r32;
    L37:
        r223 = r12;
        r172 = r23;
        r182 = r32;
        w3.b r111 = r7.a(r122);
        x0.f(r52, r111);
        r111.g();
        goto L40
    L42:
        Object[] r116 = new Object[r02.size()];
        int r43 = 0;
    L44:
        if (r43 >= r02.size()) goto L46;
        w3.e r25 = ((w3.c) r02.get(r43)).f16360a;
        r116[r43] = Arrays.copyOf(r25.f16365a, r25.f16366b);
        r43 = r43 + 1;
        goto L44
    L46:
        return r116;
    }

    public static C1963b e(Collection r42) {
        D5.b.B(!r42.isEmpty(), "Found empty index group when looking for least recent index offset.", new Object[0]);
        Iterator r43 = r42.iterator();
        C1963b r02 = ((C1962a) r43.next()).f17056d.f17063b;
        int r12 = r02.f17061c;
    L4:
        if (r43.hasNext() == false) goto L10;
        C1963b r22 = ((C1962a) r43.next()).f17056d.f17063b;
        if (r22.a(r02) >= 0) goto L8;
        r02 = r22;
    L8:
        r12 = Math.max(r22.f17061c, r12);
        goto L4
    L10:
        return new C1963b(r02.f17059a, r02.f17060b, r12);
    }

    public final void a(C1974m r7) {
        D5.b.B(this.f16948h, "IndexManager not started", new Object[0]);
        if ((r7.f17066a.size() % 2) != 1) goto L5;
        boolean r22 = true;
    L6:
        D5.b.B(r22, "Expected a collection path.", new Object[0]);
        if (this.f16946e.a(r7) == false) goto L10;
        this.f16942a.b("INSERT OR REPLACE INTO collection_parents (collection_id, parent) VALUES (?, ?)", new Object[]{r7.f(), U.e((C1974m) r7.j())});
        return;
    L10:
        return;
    L5:
        r22 = false;
        goto L6
    }

    public final C1962a c(C1824A r15) {
        D5.b.B(this.f16948h, "IndexManager not started", new Object[0]);
        String r02 = r15.f16145e;
        C1974m r22 = r15.f16144d;
        if (r02 != null) goto L6;
        r02 = r22.f();
    L6:
        TreeSet r32 = new TreeSet(new C3.t(13));
        ArrayList r42 = new ArrayList();
        Iterator r52 = r15.f16143c.iterator();
    L8:
        if (r52.hasNext() == false) goto L13;
        v3.j r6 = (v3.j) ((v3.k) r52.next());
        if (r6.f() == true) goto L11;
        r42.add(r6);
        goto L8
    L11:
        r32.add(r6);
        goto L8
    L13:
        String r53 = r15.f16145e;
        if (r53 != null) goto L17;
        r53 = r22.f();
    L17:
        Collection r23 = d(r53);
        C1962a r62 = null;
        if (r23.isEmpty() == false) goto L20;
        return null;
    L20:
        Iterator r24 = r23.iterator();
    L22:
        if (r24.hasNext() == false) goto L66;
        C1962a r54 = (C1962a) r24.next();
        D5.b.B(r54.f17054b.equals(r02), "Collection IDs do not match", new Object[0]);
        if (r32.size() > 1) goto L22;
        C1965d r7 = r54.a();
        if (r7 == null) goto L33;
        Iterator r8 = r42.iterator();
    L30:
        if (r8.hasNext() == false) goto L22;
        if (AbstractC1818y.d((v3.j) r8.next(), r7) == false) goto L30;
    L33:
        Iterator r72 = r15.f16142b.iterator();
        ArrayList r82 = r54.b();
        HashSet r9 = new HashSet();
        int r10 = 0;
    L35:
        if (r10 >= r82.size()) goto L43;
        C1965d r11 = (C1965d) r82.get(r10);
        Iterator r12 = r42.iterator();
    L38:
        if (r12.hasNext() == false) goto L43;
        if (AbstractC1818y.d((v3.j) r12.next(), r11) == false) goto L38;
        r9.add(((C1965d) r82.get(r10)).f17064a.c());
        r10 = r10 + 1;
    L43:
        if (r10 == r82.size()) goto L62;
        if (r32.size() <= 0) goto L56;
        v3.j r112 = (v3.j) r32.first();
        if (r9.contains(r112.f16211c.c()) == true) goto L54;
        C1965d r92 = (C1965d) r82.get(r10);
        if (AbstractC1818y.d(r112, r92) == false) goto L22;
        if (AbstractC1818y.e((v3.t) r72.next(), r92) == false) goto L22;
    L54:
        r10 = r10 + 1;
    L56:
        if (r10 >= r82.size()) goto L62;
        C1965d r93 = (C1965d) r82.get(r10);
        if (r72.hasNext() == false) goto L22;
        if (AbstractC1818y.e((v3.t) r72.next(), r93) == false) goto L22;
        r10 = r10 + 1;
    L62:
        if (r62 == null) goto L65;
        if (r54.f17055c.size() <= r62.f17055c.size()) goto L22;
    L65:
        r62 = r54;
        goto L22
    L66:
        return r62;
    }

    public final Collection d(String r42) {
        D5.b.B(this.f16948h, "IndexManager not started", new Object[0]);
        Map r43 = (Map) this.f16947f.get(r42);
        if (r43 != null) goto L6;
        return Collections.emptyList();
    L6:
        return r43.values();
    }

    public final List f(C1824A r15) {
        HashMap r02 = this.f16945d;
        if (r02.containsKey(r15) == true) goto L5;
        ArrayList r12 = new ArrayList();
        if (r15.f16143c.isEmpty() == false) goto L9;
        r12.add(r15);
    L23:
        r02.put(r15, r12);
        return r12;
    L9:
        C1828d r22 = new C1828d(1, r15.f16143c);
        if (Collections.unmodifiableList(r22.f16182a).isEmpty() == false) goto L12;
        List r23 = Collections.emptyList();
    L19:
        Iterator r24 = r23.iterator();
    L21:
        if (r24.hasNext() == false) goto L23;
        List r7 = ((v3.k) r24.next()).b();
        C1827c r11 = r15.g;
        C1827c r122 = r15.f16147h;
        r12.add(new C1824A(r15.f16144d, r15.f16145e, r7, r15.f16142b, r15.f16146f, r11, r122));
        goto L21
    L12:
        v3.k r25 = K2.h.p(K2.h.q(r22));
        D5.b.B(K2.h.D(r25), "computeDistributedNormalForm did not result in disjunctive normal form", new Object[0]);
        if ((r25 instanceof v3.j) == false) goto L15;
    L18:
        r23 = Collections.singletonList(r25);
        goto L19
    L15:
        if (K2.h.E(r25) == true) goto L18;
        r23 = r25.b();
        goto L19
    L5:
        return (List) r02.get(r15);
    }

    public final void g(C1962a r52) {
        HashMap r02 = this.f16947f;
        String r12 = r52.f17054b;
        Map r22 = (Map) r02.get(r12);
        if (r22 != null) goto L5;
        r22 = new HashMap();
        r02.put(r12, r22);
    L5:
        int r03 = r52.f17053a;
        C1962a r13 = (C1962a) r22.get(Integer.valueOf(r03));
        PriorityQueue r32 = this.g;
        if (r13 == null) goto L8;
        r32.remove(r13);
    L8:
        r22.put(Integer.valueOf(r03), r52);
        r32.add(r52);
        this.f16949i = Math.max(this.f16949i, r03);
        this.j = Math.max(this.j, r52.f17056d.f17062a);
    }

    public final void h(AbstractC1368c r20) {
        int r32 = 3;
        int r42 = 2;
        int r52 = 1;
        int r7 = 0;
        D5.b.B(this.f16948h, "IndexManager not started", new Object[0]);
        Iterator r6 = r20.iterator();
    L4:
        if (r6.hasNext() == false) goto L76;
        Map.Entry r8 = (Map.Entry) r6.next();
        C1974m r9 = ((C1969h) r8.getKey()).f17072a;
        Iterator r92 = d(r9.g(r9.f17066a.size() - r42)).iterator();
    L7:
        if (r92.hasNext() == false) goto L75;
        C1962a r10 = (C1962a) r92.next();
        C1969h r11 = (C1969h) r8.getKey();
        TreeSet r12 = new TreeSet();
        y r13 = this.f16942a;
        C1278f r14 = r13.g("SELECT array_value, directional_value FROM index_entries WHERE index_id = ? AND document_key = ? AND uid = ?");
        Integer r15 = Integer.valueOf(r10.f17053a);
        String r02 = r11.f17072a.c();
        String r22 = this.f16944c;
        Object[] r43 = new Object[r32];
        r43[r7] = r15;
        r43[r52] = r02;
        r43[2] = r22;
        r14.i(r43);
        Cursor r44 = r14.O();
    L77:
        boolean r03 = r44.moveToNext();     // Catch: Throwable -> L67
        int r142 = r10.f17053a;
        if (r03 == false) goto L15;
        r12.add(new C1847a(r142, r11, r44.getBlob(r7), r44.getBlob(r52)));     // Catch: Throwable -> L67
        goto L77
    L15:
        r44.close();
        C1972k r04 = (C1972k) r8.getValue();
        TreeSet r33 = new TreeSet();
        w3.c r45 = new w3.c();
        Iterator r112 = r10.b().iterator();
    L17:
        if (r112.hasNext() == false) goto L22;
        C1965d r152 = (C1965d) r112.next();
        t0 r53 = r04.f17081e.h(r152.f17064a);
        if (r53 == null) goto L20;
        w3.b r72 = r45.a(r152.f17065b);
        x0.f(r53, r72);
        r72.g();
        goto L17
    L20:
        byte[] r46 = null;
    L23:
        if (r46 == null) goto L35;
        C1965d r54 = r10.a();
        if (r54 == null) goto L33;
        t0 r55 = r04.f17081e.h(r54.f17064a);
        if (AbstractC1976o.f(r55) == false) goto L35;
        Iterator r56 = r55.G().a().iterator();
    L31:
        if (r56.hasNext() == false) goto L35;
        t0 r73 = (t0) r56.next();
        w3.c r102 = new w3.c();
        w3.b r153 = r102.a(1);
        x0.f(r73, r153);
        r153.g();
        w3.e r74 = r102.f16360a;
        r33.add(new C1847a(r142, r04.f17077a, Arrays.copyOf(r74.f16365a, r74.f16366b), r46));
        goto L31
    L33:
        r33.add(new C1847a(r142, r04.f17077a, new byte[0], r46));
    L35:
        if (r12.equals(r33) == true) goto L66;
        C1972k r05 = (C1972k) r8.getValue();
        I2.b.z(1, "r", "Updating index entries for document '%s'", new Object[]{r05.f17077a});
        SecureRandom r47 = C3.v.f960a;
        Iterator r48 = r12.iterator();
        Iterator r34 = r33.iterator();
        if (r12.comparator() == null) goto L39;
        Comparator r57 = r12.comparator();
    L40:
        Object r75 = C3.v.a(r48);
        Object r103 = C3.v.a(r34);
    L41:
        if (r75 != null) goto L45;
        if (r103 == null) goto L66;
    L45:
        if (r75 == null) goto L55;
        if (r103 == null) goto L55;
        int r113 = r57.compare(r75, r103);
        if (r113 >= 0) goto L50;
        boolean r114 = false;
        boolean r122 = true;
    L54:
        boolean r18 = r122;
        boolean r123 = r114;
        boolean r115 = r18;
    L58:
        C1969h r143 = r05.f17077a;
        if (r123 == false) goto L61;
        C1847a r104 = (C1847a) r103;
        C1972k r202 = r05;
        r13.b("INSERT INTO index_entries (index_id, uid, array_value, directional_value, document_key) VALUES(?, ?, ?, ?, ?)", new Object[]{Integer.valueOf(r104.f16354a), r22, r104.f16356c, r104.f16357d, r143.f17072a.c()});
        Object r116 = C3.v.a(r34);
        Object r105 = r75;
    L65:
        r05 = r202;
        r75 = r105;
        r103 = r116;
        goto L41
    L61:
        r202 = r05;
        if (r115 == false) goto L64;
        C1847a r76 = (C1847a) r75;
        r13.b("DELETE FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value = ? AND document_key = ?", new Object[]{Integer.valueOf(r76.f16354a), r22, r76.f16356c, r76.f16357d, r143.f17072a.c()});
        r116 = r103;
        r105 = C3.v.a(r48);
        goto L65
    L64:
        r105 = C3.v.a(r48);
        r116 = C3.v.a(r34);
        goto L65
    L50:
        if (r113 <= 0) goto L53;
        r114 = true;
    L52:
        r122 = false;
        goto L54
    L53:
        r114 = false;
    L55:
        if (r75 == null) goto L57;
        r115 = true;
        r123 = false;
        goto L58
    L57:
        r115 = false;
        r123 = true;
        goto L58
    L39:
        r57 = new C3.t(0);
    L66:
        r52 = 1;
        r32 = 3;
        r7 = 0;
        r42 = 2;
        goto L7
    L22:
        w3.e r49 = r45.f16360a;
        r46 = Arrays.copyOf(r49.f16365a, r49.f16366b);
    L67:
        th = move-exception;
        if (r44 == null) goto L91;
        r44.close();     // Catch: Throwable -> L72
        throw th;
    L72:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L91:
        throw th;
    L75:
        r7 = r7;
        goto L4
    }
}
