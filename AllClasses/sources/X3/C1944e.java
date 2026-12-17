package x3;

import B3.C0092q;
import B3.O;
import K.K;
import T3.t0;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import c3.C0803o;
import c5.p0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import l0.C1278f;
import m3.AbstractC1368c;
import m3.C1370e;
import u.AbstractC1756i;
import v.U;
import v.x0;
import v3.C1824A;
import v3.C1827c;
import y3.C1962a;
import y3.C1963b;
import y3.C1965d;
import y3.C1969h;
import y3.C1971j;
import y3.C1974m;
import y3.C1975n;

/* renamed from: x3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1944e {

    /* renamed from: m, reason: collision with root package name */
    public static final long f16895m = 0;

    /* renamed from: a, reason: collision with root package name */
    public final y f16896a;

    /* renamed from: b, reason: collision with root package name */
    public r f16897b;

    /* renamed from: c, reason: collision with root package name */
    public v3.C f16898c;

    /* renamed from: d, reason: collision with root package name */
    public C1278f f16899d;

    /* renamed from: e, reason: collision with root package name */
    public final C0092q f16900e;

    /* renamed from: f, reason: collision with root package name */
    public C1278f f16901f;
    public final K g;

    /* renamed from: h, reason: collision with root package name */
    public final p0 f16902h;

    /* renamed from: i, reason: collision with root package name */
    public final F f16903i;
    public final SparseArray j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f16904k;

    /* renamed from: l, reason: collision with root package name */
    public final K2.k f16905l;

    static {
        f16895m = TimeUnit.MINUTES.toSeconds(5);
    }

    public C1944e(y r52, K r6, u3.e r7) {
        D5.b.B(r52.f16974h, "LocalStore was passed an unstarted persistence implementation", new Object[0]);
        this.f16896a = r52;
        this.g = r6;
        F r62 = r52.f16970c;
        this.f16903i = r62;
        K2.k r02 = new K2.k(0, r62.f16870c);
        r02.f3472a += 2;
        this.f16905l = r02;
        this.f16900e = r52.f16971d;
        p0 r63 = new p0(28);
        this.f16902h = r63;
        this.j = new SparseArray();
        this.f16904k = new HashMap();
        r52.f().f16958e = r63;
        c(r7);
    }

    public static boolean d(H r7, H r8, O r9) {
        if (r7.g.isEmpty() == false) goto L5;
        return true;
    L5:
        C0803o r02 = r8.f16878e.f17089a;
        C0803o r22 = r7.f16878e.f17089a;
        long r32 = r02.f9858a - r22.f9858a;
        long r52 = f16895m;
        if (r32 < r52) goto L8;
        return true;
    L8:
        C0803o r82 = r8.f16879f.f17089a;
        C0803o r72 = r7.f16879f.f17089a;
        if ((r82.f9858a - r72.f9858a) < r52) goto L12;
        return true;
    L12:
        if (r9 != null) goto L14;
        return false;
    L14:
        int r83 = r9.f568c.f13416a.size();
        int r03 = r9.f569d.f13416a.size() + r83;
        if ((r9.f570e.f13416a.size() + r03) <= 0) goto L18;
        return true;
    L18:
        return false;
    }

    public final H a(C1824A r52) {
        H r02 = this.f16903i.c(r52);
        if (r02 == null) goto L5;
        int r12 = r02.f16875b;
    L6:
        SparseArray r22 = this.j;
        if (r22.get(r12) != null) goto L9;
        r22.put(r12, r02);
        this.f16904k.put(r52, Integer.valueOf(r12));
    L9:
        return r02;
    L5:
        j r03 = new j();
        C3.a r13 = new C3.a(this, r03, r52, 5);
        this.f16896a.i("Allocate target", r13);
        r12 = r03.f16915a;
        r02 = (H) r03.f16916b;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object, java.util.Collection] */
    public final p0 b(v3.u r30, boolean r31) {
        int r7 = 0;
        int r8 = 1;
        C1824A r9 = r30.f();
        Integer r10 = (Integer) this.f16904k.get(r9);
        F r11 = this.f16903i;
        if (r10 == null) goto L5;
        H r92 = (H) this.j.get(r10.intValue());
    L6:
        C1975n r102 = C1975n.f17088b;
        C1370e r12 = C1969h.f17071c;
        if (r92 == null) goto L23;
        int r122 = r92.f16875b;
        r11.getClass();
        C1370e r13 = C1969h.f17071c;
        C1278f r112 = r11.f16868a.g("SELECT path FROM target_documents WHERE target_id = ?");
        r112.i(new Object[]{Integer.valueOf(r122)});
        Cursor r113 = r112.O();
        r12 = r13;
    L228:
        if (r113.moveToNext() == false) goto L14;
        r12 = r12.a(new C1969h(U.d(r113.getString(0))));     // Catch: Throwable -> L15
        goto L228
    L14:
        r113.close();
        C1975n r93 = r92.f16879f;
    L24:
        if (r31 == true) goto L27;
        r93 = r102;
    L27:
        K r114 = this.g;
        D5.b.B(r114.f3186b, "initialize() not called", new Object[0]);
        r114.getClass();
        if (r30.e() == false) goto L30;
    L29:
        v3.u r42 = r30;
        C1975n r21 = r93;
        C1975n r22 = r102;
        K r02 = r114;
        C1370e r17 = r12;
        AbstractC1368c r14 = null;
    L196:
        if (r14 == null) goto L199;
        C1370e r123 = r17;
    L213:
        return new p0(27, r14, r123);
    L199:
        if (r30.e() == false) goto L201;
    L200:
        r123 = r17;
        AbstractC1368c r19 = null;
    L209:
        if (r19 == null) goto L211;
        r14 = r19;
        goto L213
    L211:
        Z3.a r15 = new Z3.a(15);
        I2.b.z(1, "QueryEngine", "Using full collection scan to execute query: %s", new Object[]{r30.toString()});
        r14 = ((C1278f) r02.f3187c).s(r42, C1963b.f17057d, r15);
        goto L213
    L201:
        C1975n r94 = r21;
        if (r94.equals(r22) == true) goto L200;
        r123 = r17;
        C1370e r16 = K.e(r42, ((C1278f) r02.f3187c).r(r123));
        r123.f13416a.size();
        I2.b.z(1, "QueryEngine", "Re-using previous result from %s to execute query: %s", new Object[]{r94.toString(), r30.toString()});
        C1963b r52 = C1963b.f17057d;
        C0803o r53 = r94.f17089a;
        int r6 = r53.f9859b + 1;
        double r72 = r6;
        long r82 = r53.f9858a;
        if (r72 != 1.0E9d) goto L207;
        C0803o r54 = new C0803o(0, r82 + 1);
    L208:
        r19 = r02.d(r16, r42, new C1963b(new C1975n(r54), C1969h.b(), -1));
        goto L209
    L207:
        r54 = new C0803o(r6, r82);
        goto L208
    L30:
        C1824A r132 = r30.f();
        r r142 = (r) r114.f3188d;
        List r152 = r142.f(r132);
        Iterator r162 = r152.iterator();
        int r172 = 3;
    L32:
        if (r162.hasNext() == false) goto L62;
        C1824A r43 = (C1824A) r162.next();
        C1962a r23 = r142.c(r43);
        if (r23 == null) goto L64;
        int r24 = r23.f17055c.size();
        HashSet r32 = new HashSet();
        Iterator r62 = r43.f16143c.iterator();
        int r212 = r7;
    L38:
        if (r62.hasNext() == false) goto L52;
        Iterator r222 = ((v3.k) r62.next()).c().iterator();
    L41:
        if (r222.hasNext() == false) goto L38;
        v3.j r73 = (v3.j) r222.next();
        if (r73.f16211c.equals(C1971j.f17075b) == true) goto L41;
        v3.i r55 = v3.i.f16203m;
        v3.i r83 = r73.f16209a;
        if (r83.equals(r55) == false) goto L48;
    L51:
        r212 = 1;
        goto L41
    L48:
        if (r83.equals(v3.i.f16204n) == true) goto L51;
        r32.add(r73.f16211c);
        goto L41
    L52:
        Iterator r44 = r43.f16142b.iterator();
    L54:
        if (r44.hasNext() == false) goto L59;
        v3.t r56 = (v3.t) r44.next();
        if (r56.f16238b.equals(C1971j.f17075b) == true) goto L54;
        r32.add(r56.f16238b);
        goto L54
    L59:
        if (r24 >= (r32.size() + r212)) goto L61;
        r172 = 2;
    L61:
        r7 = 0;
        r8 = 1;
    L64:
        if (r132.e() == false) goto L70;
        int r33 = 1;
        if (r152.size() <= 1) goto L72;
        if (r8 != 3) goto L72;
        r8 = 2;
    L72:
        if (AbstractC1756i.c(r8, r33) == true) goto L29;
        r r25 = (r) r114.f3188d;
        D5.b.B(r25.f16948h, "IndexManager not started", new Object[0]);
        ArrayList r34 = new ArrayList();
        ArrayList r45 = new ArrayList();
        ArrayList r57 = new ArrayList();
        Iterator r63 = r25.f(r132).iterator();
    L76:
        if (r63.hasNext() == false) goto L81;
        C1824A r74 = (C1824A) r63.next();
        C1962a r84 = r25.c(r74);
        if (r84 == null) goto L79;
        r57.add(Pair.create(r74, r84));
        goto L76
    L79:
        r21 = r93;
        r22 = r102;
        K r242 = r114;
        r17 = r12;
        C1824A r18 = r132;
        ArrayList r26 = null;
        int r58 = 0;
    L186:
        if (r26 == null) goto L188;
        boolean r03 = 1;
    L189:
        D5.b.B(r03, "index manager must return results for partial and full indexes.", new Object[r58]);
        r02 = r242;
        AbstractC1368c r35 = ((C1278f) r02.f3187c).r(r26);
        r r46 = (r) r02.f3188d;
        r46.getClass();
        ArrayList r59 = new ArrayList();
        Iterator r110 = r46.f(r18).iterator();
    L191:
        if (r110.hasNext() == false) goto L195;
        C1962a r64 = r46.c((C1824A) r110.next());
        if (r64 == null) goto L191;
        r59.add(r64);
        goto L191
    L195:
        C1963b r111 = r.e(r59);
        r42 = r30;
        C1370e r36 = K.e(r42, r35);
        r26.size();
        C1975n r27 = r111.f17059a;
        r14 = r02.d(r36, r42, r111);
        goto L196
    L188:
        r03 = r58;
        goto L189
    L81:
        Iterator r510 = r57.iterator();
    L83:
        if (r510.hasNext() == false) goto L168;
        Pair r65 = (Pair) r510.next();
        C1824A r153 = (C1824A) r65.first;
        C1962a r66 = (C1962a) r65.second;
        r153.getClass();
        C1965d r115 = r66.a();
        if (r115 != null) goto L87;
    L86:
        Iterator r163 = r510;
        C1370e r173 = r12;
        List r116 = null;
    L97:
        LinkedHashMap r511 = new LinkedHashMap();
        Iterator r124 = r66.b().iterator();
    L99:
        if (r124.hasNext() == false) goto L116;
        Iterator r312 = r124;
        C1965d r125 = (C1965d) r124.next();
        C1975n r213 = r93;
        Iterator r95 = r153.d(r125.f17064a).iterator();
    L102:
        if (r95.hasNext() == false) goto L115;
        Iterator r243 = r95;
        v3.j r96 = (v3.j) r95.next();
        C1975n r223 = r102;
        int r103 = r96.f16209a.ordinal();
        C1971j r04 = r125.f17064a;
        t0 r97 = r96.f16210b;
        C1965d r252 = r125;
        if (r103 != 2) goto L106;
    L113:
        r511.put(r04, r97);
    L114:
        r102 = r223;
        r95 = r243;
        r125 = r252;
        goto L102
    L106:
        if (r103 == 3) goto L112;
        if (r103 == 8) goto L113;
        if (r103 != 9) goto L114;
    L112:
        r511.put(r04, r97);
        Collection r05 = r511.values();
    L117:
        ArrayList r512 = new ArrayList();
        Iterator r98 = r66.b().iterator();
        boolean r104 = true;
    L119:
        if (r98.hasNext() == false) goto L125;
        C1965d r126 = (C1965d) r98.next();
        Iterator r313 = r98;
        K r244 = r114;
        boolean r99 = AbstractC1756i.c(r126.f17065b, 1);
        C1827c r117 = r153.g;
        if (r99 == false) goto L123;
        Pair r910 = r153.a(r126, r117);
    L124:
        r512.add((t0) r910.first);
        r104 = r104 & ((Boolean) r910.second).booleanValue();
        r98 = r313;
        r114 = r244;
        goto L119
    L123:
        r910 = r153.c(r126, r117);
        goto L124
    L125:
        K r245 = r114;
        C1827c r911 = new C1827c(r512, r104);
        ArrayList r513 = new ArrayList();
        Iterator r105 = r66.b().iterator();
        boolean r118 = true;
    L127:
        if (r105.hasNext() == false) goto L133;
        C1965d r127 = (C1965d) r105.next();
        Iterator r314 = r105;
        C1824A r253 = r132;
        boolean r106 = AbstractC1756i.c(r127.f17065b, 1);
        C1827c r133 = r153.f16147h;
        if (r106 == false) goto L131;
        Pair r107 = r153.c(r127, r133);
    L132:
        r513.add((t0) r107.first);
        r118 = r118 & ((Boolean) r107.second).booleanValue();
        r105 = r314;
        r132 = r253;
        goto L127
    L131:
        r107 = r153.a(r127, r133);
        goto L132
    L133:
        C1824A r254 = r132;
        I2.b.z(1, "r", "Using index '%s' to execute '%s' (Arrays: %s, Lower bound: %s, Upper bound: %s)", new Object[]{r66, r153, r116, r911, new C1827c(r513, r118)});
        Object[] r108 = r.b(r66, r153, r911.f16181b);
        if (r911.f16180a == false) goto L136;
        String r912 = ">=";
    L137:
        Object[] r514 = r.b(r66, r153, r513);
        if (r118 == false) goto L140;
        String r119 = "<=";
    L141:
        Object[] r06 = r.b(r66, r153, r05);
        if (r116 == null) goto L144;
        int r128 = r116.size();
    L145:
        int r134 = Math.max(r108.length, r514.length) * r128;
        StringBuilder r129 = new StringBuilder();
        r129.append("SELECT document_key, directional_value FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value ");
        r129.append(r912);
        r129.append(" ? AND directional_value ");
        r129.append(r119);
        r129.append(" ? ");
        StringBuilder r85 = C3.v.g(r129, r134, " UNION ");
        if (r06 == null) goto L148;
        StringBuilder r913 = new StringBuilder("SELECT document_key, directional_value FROM (");
        r913.append(r85);
        r913.append(") WHERE directional_value NOT IN (");
        r913.append(C3.v.g("?", r06.length, ", "));
        r913.append(")");
        r85 = r913;
    L148:
        if (r116 == null) goto L150;
        int r75 = r116.size();
    L151:
        int r76 = r134 / r75;
        int r1110 = r134 * 5;
        if (r06 == null) goto L154;
        int r914 = r06.length;
    L155:
        Object[] r915 = new Object[r1110 + r914];
        int r1111 = 0;
        int r1210 = 0;
    L156:
        if (r1111 >= r134) goto L163;
        r915[r1210] = Integer.valueOf(r66.f17053a);
        int r262 = r1210 + 2;
        r915[r1210 + 1] = r25.f16944c;
        int r143 = r1210 + 3;
        if (r116 == null) goto L160;
        t0 r154 = (t0) r116.get(r1111 / r76);
        List r315 = r116;
        w3.c r120 = new w3.c();
        C1962a r272 = r66;
        int r28 = r134;
        w3.b r135 = r120.a(1);
        x0.f(r154, r135);
        r135.g();
        w3.e r121 = r120.f16360a;
        byte[] r130 = Arrays.copyOf(r121.f16365a, r121.f16366b);
    L161:
        r915[r262] = r130;
        int r67 = r1210 + 4;
        int r136 = r1111 % r76;
        r915[r143] = r108[r136];
        r1210 = r1210 + 5;
        r915[r67] = r514[r136];
        r1111 = r1111 + 1;
        r116 = r315;
        r66 = r272;
        r134 = r28;
        goto L156
    L160:
        r315 = r116;
        r272 = r66;
        r28 = r134;
        r130 = r.f16941k;
        goto L161
    L163:
        if (r06 == null) goto L167;
        int r515 = r06.length;
        int r77 = 0;
    L165:
        if (r77 >= r515) goto L167;
        r915[r1210] = r06[r77];
        r77 = r77 + 1;
        r1210 = r1210 + 1;
    L167:
        ArrayList r07 = new ArrayList();
        r07.add(r85.toString());
        r07.addAll(Arrays.asList(r915));
        Object[] r08 = r07.toArray();
        r34.add(String.valueOf(r08[0]));
        r45.addAll(Arrays.asList(r08).subList(1, r08.length));
        r510 = r163;
        r12 = r173;
        r93 = r213;
        r102 = r223;
        r114 = r245;
        r132 = r254;
        goto L83
    L154:
        r914 = 0;
        goto L155
    L150:
        r75 = 1;
        goto L151
    L144:
        r128 = 1;
        goto L145
    L140:
        r119 = "<";
        goto L141
    L136:
        r912 = ">";
        goto L137
    L115:
        r124 = r312;
        r93 = r213;
        goto L99
    L116:
        r213 = r93;
        r223 = r102;
        r05 = null;
        goto L117
    L87:
        Iterator r131 = r153.d(r115.f17064a).iterator();
    L89:
        if (r131.hasNext() == false) goto L86;
        Iterator r316 = r131;
        v3.j r137 = (v3.j) r131.next();
        r163 = r510;
        int r516 = r137.f16209a.ordinal();
        r173 = r12;
        t0 r138 = r137.f16210b;
        if (r516 == 6) goto L96;
        if (r516 == 7) goto L95;
        r131 = r316;
        r510 = r163;
        r12 = r173;
        goto L89
    L95:
        r116 = r138.G().a();
        goto L97
    L96:
        r116 = Collections.singletonList(r138);
        goto L97
    L168:
        r21 = r93;
        r22 = r102;
        r242 = r114;
        r17 = r12;
        StringBuilder r09 = new StringBuilder();
        r09.append(TextUtils.join(" UNION ", r34));
        r09.append("ORDER BY directional_value, document_key ");
        r18 = r132;
        List r37 = r18.f16142b;
        if (AbstractC1756i.c(((v3.t) r37.get(r37.size() - 1)).f16237a, 1) == false) goto L171;
        String r38 = "asc ";
    L172:
        r09.append(r38);
        String r010 = f5.f.s("SELECT DISTINCT document_key FROM (", r09.toString(), ")");
        if (r18.e() == false) goto L176;
        r010 = r010 + " LIMIT " + r18.f16146f;
    L176:
        if (r45.size() >= 1000) goto L178;
        boolean r39 = true;
    L179:
        D5.b.B(r39, "Cannot perform query with more than 999 bind elements", new Object[0]);
        C1278f r011 = r25.f16942a.g(r010);
        r011.i(r45.toArray());
        r26 = new ArrayList();
        Cursor r310 = r011.O();
    L226:
        if (r310.moveToNext() == false) goto L185;
        r26.add(new C1969h(C1974m.k(r310.getString(0))));     // Catch: Throwable -> L214
        goto L226
    L185:
        r310.close();
        r58 = 0;
        I2.b.z(1, "r", "Index scan returned %s documents", new Object[]{Integer.valueOf(r26.size())});
    L214:
        th = move-exception;
        if (r310 == null) goto L276;
        r310.close();     // Catch: Throwable -> L219
        throw th;
    L219:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L276:
        throw th;
    L178:
        r39 = false;
        goto L179
    L171:
        r38 = "desc ";
        goto L172
    L70:
        r33 = 1;
        goto L72
    L62:
        r8 = r172;
    L15:
        th = move-exception;
        if (r113 == null) goto L274;
        r113.close();     // Catch: Throwable -> L20
        throw th;
    L20:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L274:
        throw th;
    L23:
        r93 = r102;
        goto L24
    L5:
        r92 = r11.c(r9);
        goto L6
    }

    public final void c(u3.e r52) {
        y r02 = this.f16896a;
        r r12 = r02.d(r52);
        this.f16897b = r12;
        this.f16898c = r02.e(r52, r12);
        C1278f r53 = r02.c(r52);
        this.f16899d = r53;
        v3.C r13 = this.f16898c;
        r r22 = this.f16897b;
        C0092q r32 = this.f16900e;
        this.f16901f = new C1278f(r32, r13, r53, r22);
        r32.f650d = r22;
        C1278f r54 = this.f16901f;
        r r03 = this.f16897b;
        K r14 = this.g;
        r14.f3187c = r54;
        r14.f3188d = r03;
        r14.f3186b = true;
    }
}
