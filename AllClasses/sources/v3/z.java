package v3;

import B3.C0095u;
import B3.G;
import B3.L;
import B3.O;
import B3.RunnableC0081f;
import O5.K;
import S.N;
import c5.i0;
import c5.j0;
import c5.p0;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import m3.AbstractC1368c;
import m3.C1369d;
import m3.C1370e;
import x3.C1940a;
import x3.C1944e;
import x3.C1945f;
import x3.H;
import y3.C1969h;
import y3.C1972k;
import y3.C1975n;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final C1944e f16264a;

    /* renamed from: b, reason: collision with root package name */
    public final L f16265b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f16266c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f16267d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f16268e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f16269f;
    public final HashMap g;

    /* renamed from: h, reason: collision with root package name */
    public final p0 f16270h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f16271i;
    public final HashMap j;

    /* renamed from: k, reason: collision with root package name */
    public final K2.k f16272k;

    /* renamed from: l, reason: collision with root package name */
    public u3.e f16273l;

    /* renamed from: m, reason: collision with root package name */
    public K f16274m;

    public z(C1944e r12, L r22, u3.e r32) {
        this.f16264a = r12;
        this.f16265b = r22;
        this.f16266c = new HashMap();
        this.f16267d = new HashMap();
        this.f16268e = new LinkedHashSet();
        this.f16269f = new HashMap();
        this.g = new HashMap();
        this.f16270h = new p0(28);
        this.f16271i = new HashMap();
        this.f16272k = new K2.k(1, 1);
        this.f16273l = r32;
        this.j = new HashMap();
    }

    public static void e(j0 r42, String r52, Object... r6) {
        i0 r12 = r42.f9995a;
        String r22 = r42.f9996b;
        if (r22 != null) goto L7;
        r22 = "";
    L7:
        if (r12 != i0.f9971q) goto L12;
        if (r22.contains("requires an index") == false) goto L12;
    L13:
        I2.b.z(2, "Firestore", "%s: %s", new Object[]{String.format(r52, r6), r42});
        return;
    L12:
        if (r12 == i0.f9969o) goto L13;
    }

    public final void a(String r52) {
        if (this.f16274m == null) goto L5;
        boolean r22 = true;
    L6:
        D5.b.B(r22, "Trying to call %s before setting callback", new Object[]{r52});
        return;
    L5:
        r22 = false;
        goto L6
    }

    public final void b(AbstractC1368c r12, G r13) {
        ArrayList r02 = new ArrayList();
        ArrayList r14 = new ArrayList();
        Iterator r22 = this.f16266c.entrySet().iterator();
    L3:
        boolean r32 = r22.hasNext();
        C1944e r42 = this.f16264a;
        if (r32 == false) goto L29;
        w r33 = (w) ((Map.Entry) r22.next()).getValue();
        E r52 = r33.f16253c;
        O r6 = null;
        N r7 = r52.c(r12, null);
        boolean r9 = false;
        if (r7.f6371b == false) goto L8;
        r7 = r52.c((AbstractC1368c) r42.b(r33.f16251a, false).f10032b, r7);
    L8:
        int r43 = r33.f16252b;
        if (r13 == null) goto L13;
        r6 = (O) ((Map) r13.f538c).get(Integer.valueOf(r43));
    L13:
        if (r13 != null) goto L15;
    L17:
        p0 r34 = r33.f16253c.a(r7, r6, r9);
        l(r43, (List) r34.f10033c);
        F r35 = (F) r34.f10032b;
        if (r35 == null) goto L3;
        r02.add(r35);
        ArrayList r72 = new ArrayList();
        C3.t r8 = C1969h.f17070b;
        C1370e r62 = new C1370e(r72, r8);
        C1370e r73 = new C1370e(new ArrayList(), r8);
        Iterator r82 = r35.f16171d.iterator();
    L21:
        if (r82.hasNext() == false) goto L28;
        C1830f r92 = (C1830f) r82.next();
        int r10 = r92.f16190a.ordinal();
        C1972k r93 = r92.f16191b;
        if (r10 != 0) goto L24;
        r73 = r73.a(r93.f17077a);
        goto L21
    L24:
        if (r10 != 1) goto L21;
        r62 = r62.a(r93.f17077a);
        goto L21
    L28:
        r14.add(new C1945f(r43, r35.f16172e, r62, r73));
        goto L3
    L15:
        if (((Map) r13.f539d).get(Integer.valueOf(r43)) == null) goto L17;
        r9 = true;
        goto L17
    L29:
        this.f16274m.d(r02);
        r42.f16896a.i("notifyLocalViewChanges", new RunnableC0081f(23, r42, r14));
    }

    public final void c(G r11) {
        a("handleRemoteEvent");
        Iterator r02 = ((Map) r11.f538c).entrySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L20;
        Map.Entry r12 = (Map.Entry) r02.next();
        Integer r22 = (Integer) r12.getKey();
        O r13 = (O) r12.getValue();
        y r23 = (y) this.g.get(r22);
        if (r23 == null) goto L4;
        int r32 = r13.f568c.f13416a.size();
        C1370e r42 = r13.f569d;
        int r52 = r42.f13416a.size() + r32;
        C1370e r33 = r13.f570e;
        if ((r33.f13416a.size() + r52) > 1) goto L10;
        boolean r6 = true;
    L11:
        D5.b.B(r6, "Limbo resolution for single document contains multiple changes.", new Object[0]);
        if (r13.f568c.f13416a.size() > 0) goto L13;
        if (r42.f13416a.size() > 0) goto L16;
        if (r33.f13416a.size() <= 0) goto L4;
        D5.b.B(r23.f16263b, "Received remove for limbo target document without add.", new Object[0]);
        r23.f16263b = false;
        goto L4
    L16:
        D5.b.B(r23.f16263b, "Received change for limbo target document without add.", new Object[0]);
        goto L4
    L13:
        r23.f16263b = true;
        goto L4
    L10:
        r6 = false;
        goto L11
    L20:
        C1944e r03 = this.f16264a;
        b((AbstractC1368c) r03.f16896a.h("Apply remote event", new C0095u(r03, r11, (C1975n) r11.f537b, 9)), r11);
    }

    public final int d(u r18, boolean r19) {
        a("listen");
        HashMap r42 = this.f16266c;
        D5.b.B(!r42.containsKey(r18), "We already listen to query: %s", new Object[]{r18});
        C1824A r52 = r18.f();
        C1944e r6 = this.f16264a;
        H r53 = r6.a(r52);
        int r7 = r53.f16875b;
        p0 r62 = r6.b(r18, true);
        HashMap r8 = this.f16267d;
        if (r8.get(Integer.valueOf(r7)) == null) goto L5;
        int r9 = ((w) r42.get((u) ((List) r8.get(Integer.valueOf(r7))).get(0))).f16253c.f16163b;
    L7:
        if (r9 != 3) goto L9;
        boolean r13 = true;
    L10:
        C1370e r16 = C1969h.f17071c;
        O r92 = new O(r53.g, r13, r16, r16, r16);
        E r10 = new E(r18, (C1370e) r62.f10033c);
        p0 r22 = r10.a(r10.c((AbstractC1368c) r62.f10032b, null), r92, false);
        l(r7, (List) r22.f10033c);
        r42.put(r18, new w(r18, r7, r10));
        if (r8.containsKey(Integer.valueOf(r7)) == true) goto L13;
        r8.put(Integer.valueOf(r7), new ArrayList(1));
    L13:
        ((List) r8.get(Integer.valueOf(r7))).add(r18);
        this.f16274m.d(Collections.singletonList((F) r22.f10032b));
        if (r19 == false) goto L17;
        this.f16265b.e(r53);
    L17:
        return r53.f16875b;
    L9:
        r13 = false;
        goto L10
    L5:
        r9 = 1;
        goto L7
    }

    public final void f(int r32, j0 r42) {
        Map r02 = (Map) this.f16271i.get(this.f16273l);
        if (r02 == null) goto L11;
        Integer r33 = Integer.valueOf(r32);
        TaskCompletionSource r12 = (TaskCompletionSource) r02.get(r33);
        if (r12 == null) goto L12;
        if (r42 == null) goto L8;
        r12.setException(C3.v.f(r42));
    L9:
        r02.remove(r33);
        return;
    L8:
        r12.setResult(null);
        goto L9
    L12:
        return;
    }

    public final void g() {
    L2:
        LinkedHashSet r02 = this.f16268e;
        if (r02.isEmpty() == true) goto L7;
        HashMap r12 = this.f16269f;
        if (r12.size() >= 100) goto L10;
        Iterator r03 = r02.iterator();
        C1969h r22 = (C1969h) r03.next();
        r03.remove();
        K2.k r04 = this.f16272k;
        int r52 = r04.f3472a;
        r04.f3472a = r52 + 2;
        this.g.put(Integer.valueOf(r52), new y(r22));
        r12.put(r22, Integer.valueOf(r52));
        H r05 = new H(u.a(r22.f17072a).f(), r52, -1, x3.n.f16927d);
        this.f16265b.e(r05);
        goto L2
    L10:
        return;
    }

    public final void h(int r9, j0 r10) {
        HashMap r02 = this.f16267d;
        Iterator r12 = ((List) r02.get(Integer.valueOf(r9))).iterator();
    L4:
        if (r12.hasNext() == false) goto L14;
        u r22 = (u) r12.next();
        this.f16266c.remove(r22);
        if (r10.e() == true) goto L4;
        HashMap r32 = (HashMap) this.f16274m.f4659c;
        h r42 = (h) r32.get(r22);
        if (r42 == null) goto L13;
        Iterator r43 = r42.f16195a.iterator();
    L11:
        if (r43.hasNext() == false) goto L13;
        v r52 = (v) r43.next();
        r52.f16247c.a(null, C3.v.f(r10));
    L13:
        r32.remove(r22);
        e(r10, "Listen for %s failed", new Object[]{r22});
        goto L4
    L14:
        r02.remove(Integer.valueOf(r9));
        p0 r102 = this.f16270h;
        r102.getClass();
        C1369d r03 = ((C1370e) r102.f10033c).c(new C1940a(C1969h.b(), r9));
        C1370e r13 = C1969h.f17071c;
    L16:
        if (((Iterator) r03.f13415b).hasNext() == false) goto L20;
        C1940a r23 = (C1940a) r03.next();
        if (r23.f16884b != r9) goto L20;
        r13 = r13.a(r23.f16883a);
    L20:
        r102.u(r9);
        Iterator r92 = r13.iterator();
    L21:
        C1369d r04 = (C1369d) r92;
        if (((Iterator) r04.f13415b).hasNext() == false) goto L26;
        C1969h r05 = (C1969h) r04.next();
        if (r102.d(r05) == true) goto L21;
        i(r05);
        goto L21
    }

    public final void i(C1969h r52) {
        this.f16268e.remove(r52);
        HashMap r02 = this.f16269f;
        Integer r12 = (Integer) r02.get(r52);
        if (r12 == null) goto L6;
        this.f16265b.l(r12.intValue());
        r02.remove(r52);
        this.g.remove(r12);
        g();
        return;
    }

    public final void j(int r52) {
        HashMap r02 = this.j;
        if (r02.containsKey(Integer.valueOf(r52)) == false) goto L11;
        Iterator r12 = ((List) r02.get(Integer.valueOf(r52))).iterator();
    L6:
        if (r12.hasNext() == false) goto L8;
        ((TaskCompletionSource) r12.next()).setResult(null);
        goto L6
    L8:
        r02.remove(Integer.valueOf(r52));
        return;
    }

    public final void k(u r6, boolean r7) {
        a("stopListening");
        HashMap r02 = this.f16266c;
        w r12 = (w) r02.get(r6);
        if (r12 == null) goto L5;
        boolean r32 = true;
    L6:
        D5.b.B(r32, "Trying to stop listening to a query not found", new Object[0]);
        r02.remove(r6);
        int r03 = r12.f16252b;
        List r13 = (List) this.f16267d.get(Integer.valueOf(r03));
        r13.remove(r6);
        if (r13.isEmpty() == false) goto L13;
        C1944e r62 = this.f16264a;
        r62.f16896a.i("Release target", new I.g(r62, r03, 1));
        if (r7 == false) goto L11;
        this.f16265b.l(r03);
    L11:
        h(r03, j0.f9985e);
        return;
    L13:
        return;
    L5:
        r32 = false;
        goto L6
    }

    public final void l(int r8, List r9) {
        Iterator r92 = r9.iterator();
    L4:
        if (r92.hasNext() == false) goto L18;
        s r22 = (s) r92.next();
        int r32 = r22.f16235a.ordinal();
        p0 r52 = this.f16270h;
        C1969h r6 = r22.f16236b;
        if (r32 != 0) goto L7;
        r52.getClass();
        C1940a r23 = new C1940a(r6, r8);
        r52.f10032b = ((C1370e) r52.f10032b).a(r23);
        r52.f10033c = ((C1370e) r52.f10033c).a(r23);
        if (this.f16269f.containsKey(r6) == true) goto L4;
        LinkedHashSet r24 = this.f16268e;
        if (r24.contains(r6) == true) goto L4;
        I2.b.z(1, "z", "New document in limbo: %s", new Object[]{r6});
        r24.add(r6);
        g();
        goto L4
    L7:
        if (r32 != 1) goto L11;
        I2.b.z(1, "z", "Document no longer in limbo: %s", new Object[]{r6});
        r52.getClass();
        C1940a r25 = new C1940a(r6, r8);
        r52.f10032b = ((C1370e) r52.f10032b).d(r25);
        r52.f10033c = ((C1370e) r52.f10033c).d(r25);
        if (r52.d(r6) == true) goto L4;
        i(r6);
        goto L4
    L11:
        D5.b.r("Unknown limbo change type: %s", new Object[]{r22.f16235a});
        throw null;
    }
}
