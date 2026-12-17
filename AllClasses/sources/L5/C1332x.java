package l5;

import c5.AbstractC0816d;
import c5.C0813a;
import c5.C0814b;
import c5.C0830s;
import c5.EnumC0823k;
import c5.I;
import c5.J;
import c5.K;
import c5.M;
import c5.j0;
import c5.p0;
import e5.C1070p1;
import e5.E0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: l5.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1332x extends M {

    /* renamed from: m, reason: collision with root package name */
    public static final Logger f13252m = null;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f13253f;
    public final AbstractC0816d g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f13254h;

    /* renamed from: i, reason: collision with root package name */
    public final C1070p1 f13255i;
    public EnumC0823k j;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicInteger f13256k;

    /* renamed from: l, reason: collision with root package name */
    public K f13257l;

    static {
        f13252m = Logger.getLogger(C1332x.class.getName());
    }

    public C1332x(AbstractC0816d r32) {
        this.f13253f = new LinkedHashMap();
        this.f13255i = new C1070p1();
        this.g = r32;
        Level r33 = Level.FINE;
        f13252m.log(r33, "Created");
        this.f13256k = new AtomicInteger(new Random().nextInt());
        this.f13257l = new C1330v();
    }

    @Override // c5.M
    public final j0 a(J r7) {
        this.f13254h = true;     // Catch: Throwable -> L16
        p0 r72 = g(r7);     // Catch: Throwable -> L16
        j0 r02 = (j0) r72.f10032b;
        if (r02.e() == true) goto L9;
        this.f13254h = false;
        return r02;
    L9:
        j();     // Catch: Throwable -> L16
        Iterator r73 = ((ArrayList) r72.f10033c).iterator();     // Catch: Throwable -> L16
    L10:
        if (r73.hasNext() == false) goto L14;
        C1317i r22 = (C1317i) r73.next();     // Catch: Throwable -> L16
        r22.f13204b.f();     // Catch: Throwable -> L16
        r22.f13206d = EnumC0823k.f10002e;     // Catch: Throwable -> L16
        f13252m.log(Level.FINE, "Child balancer {0} deleted", r22.f13203a);     // Catch: Throwable -> L16
        goto L10
    L14:
        this.f13254h = false;
        return r02;
    L16:
        th = move-exception;
        this.f13254h = false;
        throw th;
    }

    @Override // c5.M
    public final void c(j0 r32) {
        if (this.j == EnumC0823k.f9999b) goto L6;
        EnumC0823k r02 = EnumC0823k.f10000c;
        E0 r12 = new E0(I.a(r32));
        this.g.t(r02, r12);
        return;
    }

    @Override // c5.M
    public final void f() {
        Level r02 = Level.FINE;
        Logger r12 = f13252m;
        r12.log(r02, "Shutdown");
        LinkedHashMap r03 = this.f13253f;
        Iterator r22 = r03.values().iterator();
    L4:
        if (r22.hasNext() == false) goto L6;
        C1317i r32 = (C1317i) r22.next();
        r32.f13204b.f();
        r32.f13206d = EnumC0823k.f10002e;
        r12.log(Level.FINE, "Child balancer {0} deleted", r32.f13203a);
        goto L4
    L6:
        r03.clear();
    }

    public final p0 g(J r15) {
        int r12 = 17;
        Level r22 = Level.FINE;
        Logger r32 = f13252m;
        r32.log(r22, "Received resolution result: {0}", r15);
        HashMap r23 = new HashMap();
        List r42 = r15.f9893a;
        Iterator r52 = r42.iterator();
    L3:
        boolean r6 = r52.hasNext();
        LinkedHashMap r7 = this.f13253f;
        if (r6 == false) goto L9;
        C1318j r8 = new C1318j((C0830s) r52.next());
        C1317i r62 = (C1317i) r7.get(r8);
        if (r62 != null) goto L7;
        r23.put(r8, new C1317i(this, r8, this.f13255i, new E0(I.f9888e)));
        goto L3
    L7:
        r23.put(r8, r62);
        goto L3
    L9:
        Object r63 = null;
        if (r23.isEmpty() == false) goto L13;
        j0 r152 = j0.f9992n.g("NameResolver returned no usable address. " + r15);
        c(r152);
        return new p0(r12, r152, r63);
    L13:
        Iterator r153 = r23.entrySet().iterator();
    L15:
        if (r153.hasNext() == false) goto L42;
        Map.Entry r53 = (Map.Entry) r153.next();
        Object r9 = r53.getKey();
        C1070p1 r10 = ((C1317i) r53.getValue()).f13205c;
        ((C1317i) r53.getValue()).getClass();
        if (r7.containsKey(r9) == true) goto L19;
        r7.put(r9, (C1317i) r53.getValue());
    L22:
        C1317i r54 = (C1317i) r7.get(r9);
        if ((r9 instanceof C0830s) == false) goto L25;
        C1318j r82 = new C1318j((C0830s) r9);
    L26:
        Iterator r102 = r42.iterator();
    L28:
        if (r102.hasNext() == false) goto L32;
        C0830s r11 = (C0830s) r102.next();
        if (r82.equals(new C1318j(r11)) == false) goto L28;
    L33:
        v0.c.t(r11, r9 + " no longer present in load balancer children");
        C0814b r83 = C0814b.f9926b;
        List r84 = Collections.singletonList(r11);
        C0814b r103 = C0814b.f9926b;
        C0813a r112 = M.f9899e;
        Boolean r122 = Boolean.TRUE;
        IdentityHashMap r13 = new IdentityHashMap(1);
        r13.put(r112, r122);
        Iterator r104 = r103.f9927a.entrySet().iterator();
    L35:
        if (r104.hasNext() == false) goto L39;
        Map.Entry r113 = (Map.Entry) r104.next();
        if (r13.containsKey(r113.getKey()) == true) goto L35;
        r13.put((C0813a) r113.getKey(), r113.getValue());
        goto L35
    L39:
        J r114 = new J(r84, new C0814b(r13), null);
        ((C1317i) r7.get(r9)).getClass();
        if (r54.f13208f == true) goto L15;
        r54.f13204b.d(r114);
        goto L15
    L32:
        r11 = null;
        goto L33
    L25:
        v0.c.p("key is wrong type", r9 instanceof C1318j);
        r82 = (C1318j) r9;
        goto L26
    L19:
        C1317i r55 = (C1317i) r7.get(r9);
        if (r55.f13208f == false) goto L22;
        r55.f13208f = false;
        goto L22
    L42:
        ArrayList r154 = new ArrayList();
        Collection r43 = r7.keySet();
        Y2.c r56 = Y2.e.f7457b;
        if ((r43 instanceof Y2.a) == false) goto L47;
        Y2.e r44 = ((Y2.a) r43).a();
        if (r44.k() == false) goto L55;
        Object[] r45 = r44.toArray(Y2.a.f7446a);
        r44 = Y2.e.l(r45.length, r45);
    L55:
        Y2.c r46 = r44.m(0);
    L57:
        if (r46.hasNext() == false) goto L66;
        Object r57 = r46.next();
        if (r23.containsKey(r57) == true) goto L57;
        C1317i r58 = (C1317i) r7.get(r57);
        if (r58.f13208f == true) goto L64;
        LinkedHashMap r64 = r58.g.f13253f;
        C1318j r85 = r58.f13203a;
        r64.remove(r85);
        r58.f13208f = true;
        r32.log(Level.FINE, "Child balancer {0} deactivated", r85);
    L64:
        r154.add(r58);
        goto L57
    L66:
        return new p0(r12, j0.f9985e, r154);
    L47:
        Object[] r47 = r43.toArray();
        int r59 = r47.length;
        int r65 = 0;
    L48:
        if (r65 >= r59) goto L54;
        if (r47[r65] == null) goto L53;
        r65 = r65 + 1;
        goto L48
    L53:
        throw new NullPointerException(f5.f.q(r65, "at index "));
    L54:
        r44 = Y2.e.l(r47.length, r47);
        goto L55
    }

    public final C1331w h(Collection r32) {
        ArrayList r02 = new ArrayList();
        Iterator r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L7;
        r02.add(((C1317i) r33.next()).f13207e);
        goto L4
    L7:
        return new C1331w(r02, this.f13256k);
    }

    public final void i(EnumC0823k r22, K r32) {
        if (r22 == this.j) goto L5;
    L6:
        this.g.t(r22, r32);
        this.j = r22;
        this.f13257l = r32;
        return;
    L5:
        if (r32.equals(this.f13257l) == false) goto L6;
    }

    public final void j() {
        ArrayList r02 = new ArrayList();
        LinkedHashMap r12 = this.f13253f;
        Iterator r22 = r12.values().iterator();
    L3:
        boolean r32 = r22.hasNext();
        EnumC0823k r42 = EnumC0823k.f9999b;
        if (r32 == false) goto L11;
        C1317i r33 = (C1317i) r22.next();
        if (r33.f13208f == true) goto L3;
        if (r33.f13206d != r42) goto L3;
        r02.add(r33);
        goto L3
    L11:
        if (r02.isEmpty() == false) goto L21;
        Iterator r03 = r12.values().iterator();
    L14:
        if (r03.hasNext() == false) goto L20;
        EnumC0823k r23 = ((C1317i) r03.next()).f13206d;
        EnumC0823k r34 = EnumC0823k.f9998a;
        if (r23 == r34) goto L19;
        if (r23 != EnumC0823k.f10001d) goto L14;
    L19:
        i(r34, new C1330v());
        return;
    L20:
        i(EnumC0823k.f10000c, h(r12.values()));
        return;
    L21:
        i(r42, h(r02));
    }
}
