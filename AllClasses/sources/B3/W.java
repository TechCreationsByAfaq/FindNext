package B3;

import A.AbstractC0028w;
import T3.C0528h;
import T3.C0537q;
import T3.C0540u;
import T3.C0545z;
import T3.o0;
import c5.a0;
import c5.j0;
import com.google.protobuf.AbstractC0891a;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0909j;
import com.google.protobuf.C0930u;
import e4.C1019a;
import j5.AbstractC1235c;
import j5.C1234b;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import m3.AbstractC1368c;
import m3.C1369d;
import m3.C1370e;
import u.AbstractC1756i;
import v3.C1824A;
import v3.EnumC1829e;
import x3.C1944e;
import y3.C1967f;
import y3.C1969h;
import y3.C1972k;
import y3.C1973l;
import y3.C1975n;

/* loaded from: classes.dex */
public final class W extends AbstractC0082g {

    /* renamed from: s, reason: collision with root package name */
    public static final C0909j f592s = null;

    /* renamed from: r, reason: collision with root package name */
    public final H f593r;

    static {
        f592s = AbstractC0911k.f10824b;
    }

    public W(A r10, C3.g r11, H r12, J r13) {
        C.G r02 = T3.A.f6876d;
        if (r02 == null) goto L5;
    L12:
        C.G r42 = r02;
        super(r10, r42, r11, C3.f.f916b, C3.f.f915a, r13);
        this.f593r = r12;
        return;
    L5:
        monitor-enter(T3.A.class);
        r02 = T3.A.f6876d;     // Catch: Throwable -> L9
        if (r02 != null) goto L11;
        a0 r32 = a0.f9924c;     // Catch: Throwable -> L9
        String r43 = C.G.b("google.firestore.v1.Firestore", "Listen");     // Catch: Throwable -> L9
        T3.D r03 = T3.D.z();     // Catch: Throwable -> L9
        C0930u r22 = AbstractC1235c.f12807a;     // Catch: Throwable -> L9
        r02 = new C.G(r32, r43, new C1234b(r03), new C1234b(T3.E.v()), true);     // Catch: Throwable -> L9
        T3.A.f6876d = r02;     // Catch: Throwable -> L9
    L11:
        monitor-exit(T3.A.class);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // B3.AbstractC0082g
    public final void e(AbstractC0891a r12) {
        j((T3.E) r12);
    }

    @Override // B3.AbstractC0082g
    public final /* bridge */ /* synthetic */ void f(AbstractC0891a r12) {
        j((T3.E) r12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.protobuf.I, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    public final void j(T3.E r31) {
        int r52 = 1;
        this.f626k.f953f = 0;
        H r02 = this.f593r;
        r02.getClass();
        int r8 = AbstractC1756i.e(r31.A());
        V r9 = V.f588c;
        char r11 = 2;
        if (r8 == 0) goto L15;
        if (r8 == 1) goto L14;
        if (r8 == 2) goto L13;
        if (r8 == 3) goto L11;
        if (r8 != 4) goto L10;
        C0545z r03 = r31.z();
        x1.j r13 = new T(r03.x(), new C0093s(r03.y(), r03.v(), 0));
    L31:
        if (r31.A() == 1) goto L35;
        C1975n r04 = C1975n.f17088b;
    L33:
        C1975n r32 = r04;
        L r6 = ((J) this.f627l).f548a;
        ((F) r6.g).c(2);
        if (((W) r6.f556h) != null) goto L41;
    L43:
        boolean r05 = false;
    L44:
        D5.b.B(r05, "WatchStream and WatchStreamAggregator should both be non-null", new Object[0]);
        boolean r06 = r13 instanceof U;
        if (r06 == false) goto L47;
        U r7 = (U) r13;
    L48:
        HashMap r82 = (HashMap) r6.f555f;
        v3.x r14 = (v3.x) ((x2.i) r6.f552c).f16851b;
        if (r7 == null) goto L67;
        if (r7.f583h.equals(r9) == false) goto L67;
        j0 r92 = r7.f585k;
        if (r92 == null) goto L67;
        Iterator r07 = r7.f584i.iterator();
    L56:
        if (r07.hasNext() == false) goto L376;
        Integer r22 = (Integer) r07.next();
        if (r82.containsKey(r22) == false) goto L56;
        r82.remove(r22);
        E r33 = (E) r6.j;
        r22.getClass();
        ((HashMap) r33.f525b).remove(r22);
        int r23 = r22.intValue();
        v3.z r34 = r14.b();
        r34.a("handleRejectedListen");
        HashMap r42 = r34.g;
        v3.y r72 = (v3.y) r42.get(Integer.valueOf(r23));
        if (r72 == null) goto L62;
        C1969h r73 = r72.f16262a;
    L63:
        if (r73 != null) goto L64;
        C1944e r43 = r34.f16264a;
        r43.f16896a.i("Release target", new I.g(r43, r23, r52));
        r34.h(r23, r92);
        goto L56
    L64:
        r34.f16269f.remove(r73);
        r42.remove(Integer.valueOf(r23));
        r34.g();
        C1975n r24 = C1975n.f17088b;
        r34.c(new G(r24, Collections.emptyMap(), Collections.emptyMap(), Collections.singletonMap(r73, C1972k.h(r73, r24)), Collections.singleton(r73), 1));
        goto L56
    L62:
        r73 = null;
        goto L63
    L376:
        return;
    L67:
        if ((r13 instanceof S) == false) goto L93;
        E r08 = (E) r6.j;
        S r132 = (S) r13;
        r08.getClass();
        Iterator r25 = r132.f578h.iterator();
    L69:
        boolean r74 = r25.hasNext();
        C1972k r93 = r132.f580k;
        C1969h r10 = r132.j;
        if (r74 == false) goto L87;
        Integer r75 = (Integer) r25.next();
        int r112 = r75.intValue();
        if (r93 == null) goto L86;
        if (r93.d() == false) goto L86;
        if (r08.j(r112) == false) goto L69;
        AbstractC1368c r102 = ((x2.i) ((L) r08.f524a).f552c).C(r112).f13416a;
        C1969h r12 = r93.f17077a;
        if (r102.a(r12) == false) goto L81;
        EnumC1829e r103 = EnumC1829e.f16187c;
    L82:
        P r113 = r08.g(r112);
        r113.f573c = true;
        r113.f572b.put(r12, r103);
        ((HashMap) r08.f526c).put(r12, r93);
        Set r94 = (Set) ((HashMap) r08.f527d).get(r12);
        if (r94 != null) goto L85;
        r94 = new HashSet();
        ((HashMap) r08.f527d).put(r12, r94);
    L85:
        r94.add(r75);
        goto L69
    L81:
        r103 = EnumC1829e.f16186b;
    L86:
        r08.m(r112, r10, r93);
        goto L69
    L87:
        Iterator r26 = r132.f579i.iterator();
    L89:
        if (r26.hasNext() == false) goto L91;
        r08.m(((Integer) r26.next()).intValue(), r10, r93);
    L91:
        C1975n r262 = r32;
        v3.x r232 = r14;
    L230:
        C1975n r15 = r262;
        if (r15.equals(C1975n.f17088b) == false) goto L233;
        return;
    L233:
        if (r15.a(((C1944e) r6.f553d).f16903i.b()) < 0) goto L375;
        D5.b.B(!r15.equals(r0), "Can't raise event for unknown SnapshotVersion", new Object[0]);
        E r09 = (E) r6.j;
        r09.getClass();
        HashMap r27 = new HashMap();
        Iterator r35 = ((HashMap) r09.f525b).entrySet().iterator();
    L236:
        if (r35.hasNext() == false) goto L252;
        Map.Entry r44 = (Map.Entry) r35.next();
        Integer r53 = (Integer) r44.getKey();
        int r76 = r53.intValue();
        P r45 = (P) r44.getValue();
        x3.H r95 = r09.l(r76);
        if (r95 == null) goto L236;
        if (r45.f575e == false) goto L249;
        C1824A r96 = r95.f16874a;
        if (r96.f() == false) goto L249;
        C1969h r104 = new C1969h(r96.f16144d);
        if (((HashMap) r09.f526c).get(r104) != null) goto L249;
        if (((x2.i) ((L) r09.f524a).f552c).C(r76).f13416a.a(r104) == true) goto L249;
        r09.m(r76, r104, C1972k.h(r104, r15));
    L249:
        if (r45.f573c == false) goto L236;
        r27.put(r53, r45.a());
        r45.f573c = false;
        r45.f572b.clear();
        goto L236
    L252:
        HashSet r36 = new HashSet();
        Iterator r46 = ((HashMap) r09.f527d).entrySet().iterator();
    L254:
        if (r46.hasNext() == false) goto L264;
        Map.Entry r54 = (Map.Entry) r46.next();
        C1969h r77 = (C1969h) r54.getKey();
        Iterator r55 = ((Set) r54.getValue()).iterator();
    L257:
        if (r55.hasNext() == false) goto L263;
        x3.H r97 = r09.l(((Integer) r55.next()).intValue());
        if (r97 == null) goto L257;
        if (r97.f16877d.equals(x3.n.f16927d) == true) goto L257;
    L263:
        r36.add(r77);
        goto L254
    L264:
        Iterator r47 = ((HashMap) r09.f526c).values().iterator();
    L266:
        if (r47.hasNext() == false) goto L268;
        ((C1972k) r47.next()).f17080d = r15;
        goto L266
    L268:
        Map r28 = Collections.unmodifiableMap(r27);
        G r48 = new G(r15, r28, Collections.unmodifiableMap((HashMap) r09.f528e), Collections.unmodifiableMap((HashMap) r09.f526c), Collections.unmodifiableSet(r36), 1);
        r09.f526c = new HashMap();
        r09.f527d = new HashMap();
        r09.f528e = new HashMap();
        Iterator r010 = r28.entrySet().iterator();
    L270:
        if (r010.hasNext() == false) goto L276;
        Map.Entry r29 = (Map.Entry) r010.next();
        O r37 = (O) r29.getValue();
        if (r37.f566a.isEmpty() == true) goto L270;
        Integer r210 = (Integer) r29.getKey();
        r210.getClass();
        x3.H r56 = (x3.H) r82.get(r210);
        if (r56 == null) goto L270;
        r82.put(r210, r56.a(r37.f566a, r15));
        goto L270
    L276:
        Iterator r011 = ((Map) r48.f539d).entrySet().iterator();
    L278:
        if (r011.hasNext() == false) goto L282;
        Map.Entry r16 = (Map.Entry) r011.next();
        Integer r211 = (Integer) r16.getKey();
        int r114 = r211.intValue();
        x3.H r38 = (x3.H) r82.get(r211);
        if (r38 == null) goto L278;
        r82.put(r211, r38.a(AbstractC0911k.f10824b, r38.f16878e));
        r6.g(r114);
        r6.h(new x3.H(r38.f16874a, r114, r38.f16876c, (x3.n) r16.getValue()));
        goto L278
    L282:
        r232.b().c(r48);
        return;
    L375:
        return;
    L93:
        if ((r13 instanceof T) == false) goto L175;
        E r78 = (E) r6.j;
        T r133 = (T) r13;
        r78.getClass();
        C0093s r012 = r133.f582i;
        int r98 = r133.f581h;
        x3.H r122 = r78.l(r98);
        if (r122 == null) goto L91;
        C1824A r123 = r122.f16874a;
        boolean r134 = r123.f();
        int r152 = r012.f657b;
        if (r134 == false) goto L104;
        if (r152 != 0) goto L100;
        C1969h r013 = new C1969h(r123.f16144d);
        r78.m(r98, r013, C1972k.h(r013, C1975n.f17088b));
        goto L91
    L100:
        if (r152 != 1) goto L102;
        boolean r014 = true;
    L103:
        D5.b.B(r014, "Single document existence filter with count: %d", new Object[]{Integer.valueOf(r152)});
        goto L91
    L102:
        r014 = false;
        goto L103
    L104:
        O r124 = r78.g(r98).a();
        L r135 = (L) r78.f524a;
        int r57 = (r124.f568c.f13416a.size() + ((x2.i) r135.f552c).C(r98).f13416a.size()) - r124.f570e.f13416a.size();
        if (r57 == r152) goto L91;
        C0528h r105 = (C0528h) r012.f658c;
        if (r105 != null) goto L109;
    L115:
        C0089n r015 = null;
    L118:
        C1967f r212 = (C1967f) r78.f529f;
        if (r015 == null) goto L149;
        C1370e r115 = ((x2.i) r135.f552c).C(r98);
        StringBuilder r125 = new StringBuilder("projects/");
        r125.append(r212.f17067a);
        r125.append("/databases/");
        String r49 = S0.r.u(r125, r212.f17068b, "/documents/");
        Iterator r116 = r115.iterator();
        int r126 = 0;
    L121:
        C1369d r136 = (C1369d) r116;
        if (((Iterator) r136.f13415b).hasNext() == false) goto L144;
        C1969h r17 = (C1969h) r136.next();
        StringBuilder r137 = new StringBuilder();
        r137.append(r49);
        String r312 = r49;
        r137.append(r17.f17072a.c());
        String r410 = r137.toString();
        int r138 = r015.f638b;
        if (r138 != 0) goto L126;
        C1967f r272 = r212;
        C1975n r263 = r32;
        Iterator r20 = r116;
        v3.x r233 = r14;
        C1972k r213 = null;
        int r117 = 1;
        C0528h r142 = r105;
    L139:
        r78.m(r98, r17, r213);
        r126 = r126 + r117;
    L141:
        r49 = r312;
        r105 = r142;
        r116 = r20;
        r14 = r233;
        r32 = r263;
        r212 = r272;
        goto L121
    L126:
        r20 = r116;
        byte[] r411 = ((MessageDigest) r015.f641e).digest(r410.getBytes(StandardCharsets.UTF_8));
        r233 = r14;
        if (r411.length != 16) goto L143;
        long r21 = C0089n.e(r411, 0);
        long r242 = C0089n.e(r411, 8);
        int r412 = 0;
    L130:
        if (r412 >= r015.f639c) goto L140;
        r142 = r105;
        long r106 = (r412 * r242) + r21;
        r272 = r212;
        r263 = r32;
        long r214 = r138;
        long r107 = r106 - ((((r106 >>> 1) / r214) << 1) * r214);
        if (r107 >= r214) goto L135;
        r214 = 0;
    L135:
        int r215 = (int) (r107 - r214);
        r117 = 1;
        if (((1 << (r215 % 8)) & ((AbstractC0911k) r015.f640d).d(r215 / 8)) == 0) goto L138;
        r412 = r412 + 1;
        r105 = r142;
        r32 = r263;
        r212 = r272;
        goto L130
    L138:
        r213 = null;
        goto L139
    L140:
        r272 = r212;
        r263 = r32;
        r142 = r105;
        goto L141
    L143:
        throw new RuntimeException(AbstractC0028w.p(new StringBuilder("Invalid md5 hash array length: "), r411.length, " (expected 16)"));
    L144:
        C1967f r273 = r212;
        r262 = r32;
        r232 = r14;
        C0528h r143 = r105;
        if (r152 != (r57 - r126)) goto L147;
        r11 = 1;
    L150:
        if (r11 == 1) goto L156;
        r78.n(r98);
        if (r11 != 3) goto L154;
        x3.n r016 = x3.n.f16926c;
    L155:
        ((HashMap) r78.f528e).put(Integer.valueOf(r98), r016);
        goto L156
    L154:
        r016 = x3.n.f16925b;
    L156:
        Q r017 = Q.f576b;
        C1967f r216 = r273;
        String r18 = r216.f17067a;
        if (r143 == null) goto L160;
        r143.v().v().size();
        r143.v().getClass();
    L160:
        if (r18 == null) goto L174;
        if (r216.f17068b == null) goto L172;
        Iterator r018 = r017.f577a.iterator();
    L165:
        if (r018.hasNext() == false) goto L230;
        if (((AtomicReference) r018.next()).get() == null) goto L165;
        throw new ClassCastException();
    L172:
        throw new NullPointerException("Null databaseId");
    L174:
        throw new NullPointerException("Null projectId");
    L147:
        r11 = 3;
        goto L150
    L149:
        r273 = r212;
        r262 = r32;
        r232 = r14;
        r143 = r105;
        goto L150
    L109:
        if (r105.y() == false) goto L115;
        r015 = C0089n.c(r105.v().v(), r105.v().x(), r105.x());     // Catch: C0088m -> L116
        if (r015.f638b != 0) goto L118;
    L116:
        e = move-exception;
        I2.b.z(2, "WatchChangeAggregator", "Applying bloom filter failed: (" + e.getMessage() + "); ignoring the bloom filter and falling back to full re-query.", new Object[0]);
        goto L115
    L175:
        r262 = r32;
        r232 = r14;
        D5.b.B(r06, "Expected watchChange to be an instance of WatchTargetChange", new Object[0]);
        E r019 = (E) r6.j;
        U r139 = (U) r13;
        r019.getClass();
        ?? r19 = r139.f584i;
        boolean r217 = r19.isEmpty();
        HashMap r39 = (HashMap) r019.f525b;
        if (r217 == false) goto L184;
        r19 = new ArrayList();
        Iterator r218 = r39.keySet().iterator();
    L180:
        if (r218.hasNext() == false) goto L184;
        Integer r413 = (Integer) r218.next();
        if (r019.j(r413.intValue()) == false) goto L180;
        r19.add(r413);
    L184:
        Iterator r110 = r19.iterator();
    L186:
        if (r110.hasNext() == false) goto L230;
        Integer r219 = (Integer) r110.next();
        int r414 = r219.intValue();
        P r58 = r019.g(r414);
        V r79 = r139.f583h;
        int r99 = r79.ordinal();
        AbstractC0911k r108 = r139.j;
        if (r99 != 0) goto L190;
        if (r019.j(r414) == false) goto L186;
        if (r108.isEmpty() == true) goto L186;
        r58.f573c = true;
        r58.f574d = r108;
        goto L186
    L190:
        if (r99 != 1) goto L191;
        int r220 = r58.f571a - 1;
        r58.f571a = r220;
        if (r220 != 0) goto L222;
        r58.f573c = false;
        r58.f572b.clear();
    L222:
        if (r108.isEmpty() == true) goto L186;
        r58.f573c = true;
        r58.f574d = r108;
        goto L186
    L191:
        if (r99 != 2) goto L193;
        int r415 = r58.f571a - 1;
        r58.f571a = r415;
        if (r415 != 0) goto L213;
        r39.remove(r219);
    L213:
        if (r139.f585k != null) goto L215;
        boolean r221 = true;
    L216:
        D5.b.B(r221, "WatchChangeAggregator does not handle errored targets", new Object[0]);
        goto L186
    L215:
        r221 = false;
        goto L216
    L193:
        if (r99 != 3) goto L194;
        if (r019.j(r414) == false) goto L186;
        r58.f573c = true;
        r58.f575e = true;
        if (r108.isEmpty() == true) goto L186;
        r58.f573c = true;
        r58.f574d = r108;
        goto L186
    L194:
        if (r99 != 4) goto L201;
        if (r019.j(r414) == false) goto L186;
        r019.n(r414);
        if (r108.isEmpty() == true) goto L186;
        r58.f573c = true;
        r58.f574d = r108;
        goto L186
    L201:
        D5.b.r("Unknown target watch change state: %s", new Object[]{r79});
        throw null;
    L47:
        r7 = null;
        goto L48
    L41:
        if (((E) r6.j) == null) goto L43;
        r05 = true;
        goto L44
    L35:
        if (r31.B().A() == 0) goto L37;
        r04 = C1975n.f17088b;
        goto L33
    L37:
        r04 = H.f(r31.B().x());
        goto L33
    L10:
        throw new IllegalArgumentException("Unknown change type set");
    L11:
        C0540u r83 = r31.y();
        x1.j r84 = new S(Collections.emptyList(), r83.x(), r02.b(r83.w()), null);
    L12:
        r13 = r84;
        goto L31
    L13:
        T3.r r85 = r31.x();
        com.google.protobuf.I r1310 = r85.y();
        C1972k r020 = C1972k.h(r02.b(r85.w()), H.f(r85.x()));
        r84 = new S(Collections.emptyList(), r1310, r020.f17077a, r020);
        goto L12
    L14:
        C0537q r86 = r31.w();
        com.google.protobuf.I r1311 = r86.y();
        com.google.protobuf.I r144 = r86.x();
        C1969h r021 = r02.b(r86.w().A());
        C1975n r153 = H.f(r86.w().B());
        D5.b.B(!r153.equals(C1975n.f17088b), "Got a document change without an update time", new Object[0]);
        C1973l r310 = C1973l.g(r86.w().z());
        C1972k r62 = new C1972k(r021);
        r62.a(r153, r310);
        r13 = new S(r1311, r144, r021, r62);
        goto L31
    L15:
        o0 r022 = r31.B();
        int r311 = r022.z().ordinal();
        if (r311 == 0) goto L28;
        if (r311 == 1) goto L27;
        if (r311 == 2) goto L26;
        if (r311 == 3) goto L25;
        if (r311 != 4) goto L24;
        V r313 = V.f590e;
    L22:
        j0 r63 = null;
    L29:
        r13 = new U(r313, r022.B(), r022.y(), r63);
        goto L31
    L24:
        throw new IllegalArgumentException("Unknown target change type");
    L25:
        r313 = V.f589d;
        goto L22
    L26:
        C1019a r314 = r022.v();
        r63 = j0.c(r314.v()).g(r314.x());
        r313 = r9;
        goto L29
    L27:
        r313 = V.f587b;
        goto L22
    L28:
        r313 = V.f586a;
        goto L22
    }
}
