package S;

import B.C0045n;
import C.C0110l;
import L5.C0306l0;
import L5.C0309n;
import L5.InterfaceC0302j0;
import L5.InterfaceC0305l;
import android.util.Log;
import c0.AbstractC0782g;
import c0.C0778c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import o5.C1507g;
import o5.C1514n;
import p5.AbstractC1545k;
import p5.AbstractC1551q;
import p5.C1553s;
import r.C1585C;
import s5.AbstractC1693g;
import s5.InterfaceC1696j;
import t5.EnumC1740a;

/* renamed from: S.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0494s0 extends r {

    /* renamed from: v, reason: collision with root package name */
    public static final O5.S f6548v = null;

    /* renamed from: w, reason: collision with root package name */
    public static final AtomicReference f6549w = null;

    /* renamed from: a, reason: collision with root package name */
    public final C0470g f6550a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6551b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC0302j0 f6552c;

    /* renamed from: d, reason: collision with root package name */
    public Throwable f6553d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f6554e;

    /* renamed from: f, reason: collision with root package name */
    public Object f6555f;
    public C1585C g;

    /* renamed from: h, reason: collision with root package name */
    public final U.d f6556h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f6557i;
    public final ArrayList j;

    /* renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f6558k;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f6559l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f6560m;

    /* renamed from: n, reason: collision with root package name */
    public LinkedHashSet f6561n;

    /* renamed from: o, reason: collision with root package name */
    public C0309n f6562o;

    /* renamed from: p, reason: collision with root package name */
    public L3.c f6563p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f6564q;

    /* renamed from: r, reason: collision with root package name */
    public final O5.S f6565r;

    /* renamed from: s, reason: collision with root package name */
    public final C0306l0 f6566s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1696j f6567t;

    /* renamed from: u, reason: collision with root package name */
    public final Q f6568u;

    static {
        f6548v = O5.H.b(Y.b.f7340d);
        f6549w = new AtomicReference(Boolean.FALSE);
    }

    public C0494s0(InterfaceC1696j r52) {
        C0470g r02 = new C0470g(new B.J(this, 28));
        this.f6550a = r02;
        this.f6551b = new Object();
        this.f6554e = new ArrayList();
        this.g = new C1585C();
        this.f6556h = new U.d(new C0495t[16]);
        this.f6557i = new ArrayList();
        this.j = new ArrayList();
        this.f6558k = new LinkedHashMap();
        this.f6559l = new LinkedHashMap();
        this.f6565r = O5.H.b(EnumC0483m0.f6466c);
        C0306l0 r22 = new C0306l0((InterfaceC0302j0) r52.get(L5.A.f3530b));
        r22.invokeOnCompletion(new C0045n(this, 23));
        this.f6566s = r22;
        this.f6567t = r52.plus(r02).plus(r22);
        this.f6568u = new Q(8);
    }

    public static final void D(ArrayList r02, C0494s0 r12, C0495t r22) {
        r02.clear();
        Object r03 = r12.f6551b;
        monitor-enter(r03);
        Iterator r13 = r12.j.iterator();     // Catch: Throwable -> L10
        if (r13.hasNext() == true) goto L8;
        monitor-exit(r03);
        return;
    L8:
        ((V) r13.next()).getClass();     // Catch: Throwable -> L10
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public static final Object p(C0494s0 r22, C0492r0 r32) {
        if (r22.z() == true) goto L22;
        C0309n r02 = new C0309n(1, AbstractC1693g.H(r32));
        r02.s();
        Object r33 = r22.f6551b;
        monitor-enter(r33);
    L18:
        th = move-exception;
        throw th;
    L7:
        if (r22.z() == false) goto L9;
        C0309n r23 = r02;
    L11:
        monitor-exit(r33);
        if (r23 == null) goto L14;
        r23.resumeWith(C1514n.f14137a);
    L14:
        Object r24 = r02.r();
        if (r24 != EnumC1740a.f15587a) goto L25;
        return r24;
    L25:
        return C1514n.f14137a;
    L9:
        r22.f6562o = r02;     // Catch: Throwable -> L18
        r23 = null;
        goto L11
    L22:
        return C1514n.f14137a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(C0494s0 r9) {
        Object r02 = r9.f6551b;
        monitor-enter(r02);
        int r22 = 0;
        if (r9.f6558k.isEmpty() == true) goto L16;
        Collection r12 = r9.f6558k.values();     // Catch: Throwable -> L13
        kotlin.jvm.internal.l.g(r12, "<this>");     // Catch: Throwable -> L13
        ArrayList r32 = new ArrayList();     // Catch: Throwable -> L13
        Iterator r13 = r12.iterator();     // Catch: Throwable -> L13
    L8:
        if (r13.hasNext() == false) goto L10;
        AbstractC1551q.k0((Iterable) r13.next(), r32);     // Catch: Throwable -> L13
        goto L8
    L10:
        r9.f6558k.clear();     // Catch: Throwable -> L13
        ArrayList r14 = new ArrayList(r32.size());     // Catch: Throwable -> L13
        int r42 = r32.size();     // Catch: Throwable -> L13
        int r52 = 0;
    L11:
        if (r52 >= r42) goto L15;
        V r6 = (V) r32.get(r52);     // Catch: Throwable -> L13
        r14.add(new C1507g(r6, r9.f6559l.get(r6)));     // Catch: Throwable -> L13
        r52 = r52 + 1;     // Catch: Throwable -> L13
        goto L11
    L15:
        r9.f6559l.clear();     // Catch: Throwable -> L13
        C1553s r15 = r14;
    L17:
        monitor-exit(r02);
        int r92 = r15.size();
    L19:
        if (r22 >= r92) goto L21;
        C1507g r03 = (C1507g) r15.get(r22);
        V r33 = (V) r03.f14126a;
        U r04 = (U) r03.f14127b;
        r22 = r22 + 1;
        goto L19
    L21:
        return;
    L16:
        r15 = C1553s.f14914a;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public static final boolean r(C0494s0 r12) {
        Object r02 = r12.f6551b;
        monitor-enter(r02);
        boolean r13 = r12.y();     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r13;
    L7:
        th = move-exception;
        throw th;
    }

    public static final C0495t s(C0494s0 r52, C0495t r6, C1585C r7) {
        if (r6.f6585v.f6488E == false) goto L5;
        return null;
    L5:
        if (r6.f6586w == true) goto L54;
        LinkedHashSet r53 = r52.f6561n;
        if (r53 != null) goto L9;
    L11:
        C0045n r54 = new C0045n(r6, 24);
        A.x0 r22 = new A.x0(26, r6, r7);
        AbstractC0782g r32 = c0.m.k();
        if ((r32 instanceof C0778c) == false) goto L14;
        C0778c r33 = (C0778c) r32;
    L15:
        if (r33 == null) goto L48;
        C0778c r55 = r33.C(r54, r22);
        if (r55 == null) goto L48;
        AbstractC0782g r23 = r55.j();     // Catch: Throwable -> L44
        if (r7 != null) goto L50;
    L35:
        boolean r72 = r6.v();     // Catch: Throwable -> L33
        AbstractC0782g.p(r23);     // Catch: Throwable -> L44
        v(r55);
        if (r72 == true) goto L55;
        r6 = null;
    L55:
        return r6;
    L50:
    L33:
        th = move-exception;
        AbstractC0782g.p(r23);     // Catch: Throwable -> L44
        throw th;     // Catch: Throwable -> L44
    L21:
        if (r7.h() != true) goto L35;
        C0110l r34 = new C0110l(19, r7, r6);     // Catch: Throwable -> L33
        C0488p r73 = r6.f6585v;     // Catch: Throwable -> L33
        if (r73.f6488E == true) goto L31;
        r73.f6488E = true;     // Catch: Throwable -> L33
        r34.invoke();     // Catch: Throwable -> L28
        r73.f6488E = false;     // Catch: Throwable -> L33
        goto L35
    L28:
        th = move-exception;
        r73.f6488E = false;     // Catch: Throwable -> L33
        throw th;     // Catch: Throwable -> L33
    L31:
        C0464d.x("Preparing a composition while composing is not supported");     // Catch: Throwable -> L33
        throw null;     // Catch: Throwable -> L33
    L44:
        th = move-exception;
        v(r55);
        throw th;
    L48:
        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
    L14:
        r33 = null;
        goto L15
    L9:
        if (r53.contains(r6) != true) goto L11;
        return null;
    L54:
        return null;
    }

    public static final boolean t(C0494s0 r8) {
        Object r02 = r8.f6551b;
        monitor-enter(r02);
        boolean r22 = true;
        if (r8.g.g() == true) goto L7;
        U.f r42 = new U.f(r8.g);     // Catch: Throwable -> L66
        r8.g = new C1585C();     // Catch: Throwable -> L66
        monitor-exit(r02);
        Object r03 = r8.f6551b;
        monitor-enter(r03);
        List r12 = r8.A();     // Catch: Throwable -> L63
        monitor-exit(r03);
        int r04 = r12.size();     // Catch: Throwable -> L25
        int r52 = 0;
    L21:
        if (r52 >= r04) goto L27;
        ((C0495t) r12.get(r52)).w(r42);     // Catch: Throwable -> L25
        if (((EnumC0483m0) r8.f6565r.getValue()).compareTo(EnumC0483m0.f6465b) <= 0) goto L27;
        r52 = r52 + 1;     // Catch: Throwable -> L25
    L27:
        Object r05 = r8.f6551b;     // Catch: Throwable -> L25
        monitor-enter(r05);     // Catch: Throwable -> L25
        r8.g = new C1585C();     // Catch: Throwable -> L48
        monitor-exit(r05);     // Catch: Throwable -> L25
        Object r06 = r8.f6551b;
        monitor-enter(r06);
    L45:
        th = move-exception;
        throw th;
    L34:
        if (r8.x() != null) goto L44;
        if (r8.f6556h.m() == false) goto L38;
    L41:
        monitor-exit(r06);
    L42:
        return r22;
    L38:
        if (r8.y() == true) goto L41;
        r22 = false;
        goto L41
    L44:
        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");     // Catch: Throwable -> L45
    L48:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        monitor-enter(r8.f6551b);
        C1585C r82 = r8.g;     // Catch: Throwable -> L60
        r82.getClass();     // Catch: Throwable -> L60
        Iterator<E> r23 = r42.iterator();     // Catch: Throwable -> L60
    L54:
        if (r23.hasNext() == false) goto L59;
        Object r32 = r23.next();     // Catch: Throwable -> L60
        r82.f14997b[r82.d(r32)] = r32;     // Catch: Throwable -> L60
        goto L54
    L59:
        throw th;
    L60:
        th = move-exception;
        throw th;
    L63:
        th = move-exception;
        throw th;
    L7:
        if (r8.f6556h.m() == false) goto L9;
    L12:
        monitor-exit(r02);
        goto L42
    L9:
        if (r8.y() == true) goto L12;
        r22 = false;
    L66:
        th = move-exception;
        throw th;
    }

    public static final void u(C0494s0 r32, InterfaceC0302j0 r42) {
        Object r02 = r32.f6551b;
        monitor-enter(r02);
        Throwable r12 = r32.f6553d;     // Catch: Throwable -> L13
        if (r12 == null) goto L7;
        throw r12;     // Catch: Throwable -> L13
    L7:
        if (((EnumC0483m0) r32.f6565r.getValue()).compareTo(EnumC0483m0.f6465b) <= 0) goto L18;
        if (r32.f6552c != null) goto L16;
        r32.f6552c = r42;     // Catch: Throwable -> L13
        r32.x();     // Catch: Throwable -> L13
        monitor-exit(r02);
        return;
    L16:
        throw new IllegalStateException("Recomposer already running");     // Catch: Throwable -> L13
    L18:
        throw new IllegalStateException("Recomposer shut down");     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public static void v(C0778c r22) {
    L8:
        th = move-exception;
        r22.c();
        throw th;
    L3:
        if ((r22.v() instanceof c0.h) == true) goto L7;
        r22.c();
        return;
    L7:
        throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");     // Catch: Throwable -> L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final List A() {
        Object r02 = this.f6555f;
        ?? r03 = r02;
        if (r02 != null) goto L9;
        ArrayList r04 = this.f6554e;
        if (r04.isEmpty() == false) goto L7;
        RandomAccess r05 = C1553s.f14914a;
    L8:
        this.f6555f = r05;
        r03 = r05;
        goto L9
    L7:
        r05 = new ArrayList(r04);
    L9:
        return r03;
    }

    public final void B() {
        Object r02 = this.f6551b;
        monitor-enter(r02);
        this.f6564q = true;     // Catch: Throwable -> L8
        monitor-exit(r02);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void C(C0495t r42) {
        Object r43 = this.f6551b;
        monitor-enter(r43);
        ArrayList r02 = this.j;     // Catch: Throwable -> L11
        if (r02.size() > 0) goto L9;
        monitor-exit(r43);
        return;
    L9:
        ((V) r02.get(0)).getClass();     // Catch: Throwable -> L11
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public final List E(List r18, C1585C r19) {
        HashMap r02 = new HashMap(r18.size());
        int r22 = r18.size();
        int r32 = 0;
        int r42 = 0;
    L3:
        if (r42 >= r22) goto L8;
        Object r6 = r18.get(r42);
        ((V) r6).getClass();
        Object r7 = r02.get(null);
        if (r7 != null) goto L7;
        r7 = new ArrayList();
        r02.put(null, r7);
    L7:
        ((ArrayList) r7).add(r6);
        r42 = r42 + 1;
        goto L3
    L8:
        Iterator r23 = r02.entrySet().iterator();
    L10:
        if (r23.hasNext() == false) goto L85;
        Map.Entry r43 = (Map.Entry) r23.next();
        C0495t r52 = (C0495t) r43.getKey();
        List r44 = (List) r43.getValue();
        C0464d.R(!r52.f6585v.f6488E);
        C0045n r62 = new C0045n(r52, 24);
        A.x0 r72 = new A.x0(26, r52, r19);
        AbstractC0782g r8 = c0.m.k();
        Object r11 = null;
        if ((r8 instanceof C0778c) == false) goto L14;
        C0778c r82 = (C0778c) r8;
    L15:
        if (r82 == null) goto L83;
        C0778c r63 = r82.C(r62, r72);
        if (r63 == null) goto L83;
        AbstractC0782g r73 = r63.j();     // Catch: Throwable -> L79
        Object r83 = this.f6551b;     // Catch: Throwable -> L55
        monitor-enter(r83);     // Catch: Throwable -> L55
        ArrayList r10 = new ArrayList(r44.size());     // Catch: Throwable -> L37
        int r12 = r44.size();     // Catch: Throwable -> L37
        int r13 = r32;
    L22:
        if (r13 >= r12) goto L39;
        V r14 = (V) r44.get(r13);     // Catch: Throwable -> L37
        LinkedHashMap r15 = this.f6558k;     // Catch: Throwable -> L37
        r14.getClass();     // Catch: Throwable -> L37
        List r112 = (List) r15.get(r11);     // Catch: Throwable -> L37
        if (r112 != null) goto L26;
        r11 = null;
        Object r152 = null;
    L35:
        r10.add(new C1507g(r14, r152));     // Catch: Throwable -> L37
        r13 = r13 + 1;
        r32 = 0;
        goto L22
    L26:
        if (r112.isEmpty() == true) goto L33;
        Object r16 = r112.remove(r32);     // Catch: Throwable -> L37
        if (r112.isEmpty() == false) goto L30;
        r11 = null;
        r15.remove(null);     // Catch: Throwable -> L37
    L31:
        r152 = r16;
        goto L35
    L30:
        r11 = null;
        goto L31
    L33:
        throw new NoSuchElementException("List is empty.");     // Catch: Throwable -> L37
    L39:
        monitor-exit(r83);     // Catch: Throwable -> L55
        int r33 = r10.size();     // Catch: Throwable -> L55
        int r45 = 0;
    L41:
        if (r45 >= r33) goto L72;
        if (((C1507g) r10.get(r45)).f14127b != null) goto L45;
        r45 = r45 + 1;     // Catch: Throwable -> L55
        goto L41
    L45:
        int r34 = r10.size();     // Catch: Throwable -> L55
        int r46 = 0;
    L46:
        if (r46 >= r34) goto L72;
        if (((C1507g) r10.get(r46)).f14127b == null) goto L50;
        r46 = r46 + 1;     // Catch: Throwable -> L55
        goto L46
    L50:
        ArrayList r35 = new ArrayList(r10.size());     // Catch: Throwable -> L55
        int r47 = r10.size();     // Catch: Throwable -> L55
        int r84 = 0;
    L51:
        if (r84 >= r47) goto L58;
        C1507g r113 = (C1507g) r10.get(r84);     // Catch: Throwable -> L55
        if (r113.f14127b != null) goto L57;
        V r114 = (V) r113.f14126a;     // Catch: Throwable -> L55
    L57:
        r84 = r84 + 1;     // Catch: Throwable -> L55
        goto L51
    L58:
        Object r48 = this.f6551b;     // Catch: Throwable -> L55
        monitor-enter(r48);     // Catch: Throwable -> L55
        AbstractC1551q.k0(r35, this.j);     // Catch: Throwable -> L69
        monitor-exit(r48);     // Catch: Throwable -> L55
        ArrayList r36 = new ArrayList(r10.size());     // Catch: Throwable -> L55
        int r49 = r10.size();     // Catch: Throwable -> L55
        int r85 = 0;
    L63:
        if (r85 >= r49) goto L68;
        Object r115 = r10.get(r85);     // Catch: Throwable -> L55
        if (((C1507g) r115).f14127b == null) goto L67;
        r36.add(r115);     // Catch: Throwable -> L55
    L67:
        r85 = r85 + 1;     // Catch: Throwable -> L55
        goto L63
    L68:
        r10 = r36;
        goto L72
    L69:
        th = move-exception;
        throw th;     // Catch: Throwable -> L55
    L72:
        r52.o(r10);     // Catch: Throwable -> L55
        AbstractC0782g.p(r73);     // Catch: Throwable -> L79
        v(r63);
        r32 = 0;
    L37:
        th = move-exception;
        throw th;     // Catch: Throwable -> L55
    L55:
        th = move-exception;
        AbstractC0782g.p(r73);     // Catch: Throwable -> L79
        throw th;     // Catch: Throwable -> L79
    L79:
        th = move-exception;
        v(r63);
        throw th;
    L83:
        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
    L14:
        r82 = null;
        goto L15
    L85:
        return AbstractC1545k.J0(r02.keySet());
    }

    public final void F(Exception r52, C0495t r6) {
        int r02 = 9;
        if (((Boolean) f6549w.get()).booleanValue() == true) goto L5;
    L17:
        Object r62 = this.f6551b;
        monitor-enter(r62);
        L3.c r12 = this.f6563p;     // Catch: Throwable -> L24
        if (r12 != null) goto L27;
        this.f6563p = new L3.c(r52, r02);     // Catch: Throwable -> L24
        monitor-exit(r62);
        throw r52;
    L27:
        throw ((Exception) r12.f3528b);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    L5:
        if ((r52 instanceof C0478k) == true) goto L17;
        Object r13 = this.f6551b;
        monitor-enter(r13);
        int r32 = AbstractC0460b.f6409b;     // Catch: Throwable -> L14
        Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", r52);     // Catch: Throwable -> L14
        this.f6557i.clear();     // Catch: Throwable -> L14
        this.f6556h.h();     // Catch: Throwable -> L14
        this.g = new C1585C();     // Catch: Throwable -> L14
        this.j.clear();     // Catch: Throwable -> L14
        this.f6558k.clear();     // Catch: Throwable -> L14
        this.f6559l.clear();     // Catch: Throwable -> L14
        this.f6563p = new L3.c(r52, r02);     // Catch: Throwable -> L14
        if (r6 == null) goto L11;
        G(r6);     // Catch: Throwable -> L14
    L11:
        x();     // Catch: Throwable -> L14
        monitor-exit(r13);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public final void G(C0495t r32) {
        ArrayList r02 = this.f6560m;
        if (r02 != null) goto L6;
        r02 = new ArrayList();
        this.f6560m = r02;
    L6:
        if (r02.contains(r32) == true) goto L8;
        r02.add(r32);
    L8:
        this.f6554e.remove(r32);
        this.f6555f = null;
    }

    public final void H() {
        Object r02 = this.f6551b;
        monitor-enter(r02);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.f6564q == false) goto L10;
        this.f6564q = false;     // Catch: Throwable -> L8
        InterfaceC0305l r12 = x();     // Catch: Throwable -> L8
    L11:
        monitor-exit(r02);
        if (r12 == null) goto L19;
        C0309n r13 = (C0309n) r12;
        r13.resumeWith(C1514n.f14137a);
        return;
    L19:
        return;
    L10:
        r12 = null;
        goto L11
    }

    @Override // S.r
    public final void a(C0495t r7, a0.a r8) {
        boolean r02 = r7.f6585v.f6488E;
        C0045n r12 = new C0045n(r7, 24);     // Catch: Exception -> L40
        A.x0 r22 = new A.x0(26, r7, null);     // Catch: Exception -> L40
        AbstractC0782g r42 = c0.m.k();     // Catch: Exception -> L40
        if ((r42 instanceof C0778c) == false) goto L6;
        C0778c r43 = (C0778c) r42;     // Catch: Exception -> L40
    L7:
        if (r43 == null) goto L49;
        C0778c r13 = r43.C(r12, r22);     // Catch: Exception -> L40
        if (r13 == null) goto L49;
        AbstractC0782g r23 = r13.j();     // Catch: Throwable -> L45
        r7.i(r8);     // Catch: Throwable -> L42
        AbstractC0782g.p(r23);     // Catch: Throwable -> L45
        v(r13);     // Catch: Exception -> L40
        if (r02 == true) goto L16;
        c0.m.k().m();
    L16:
        Object r82 = this.f6551b;
        monitor-enter(r82);
    L24:
        th = move-exception;
        throw th;
    L19:
        if (((EnumC0483m0) this.f6565r.getValue()).compareTo(EnumC0483m0.f6465b) > 0) goto L21;
    L26:
        monitor-exit(r82);
        C(r7);     // Catch: Exception -> L35
        r7.d();     // Catch: Exception -> L32
        r7.f();     // Catch: Exception -> L32
        if (r02 == true) goto L62;
        c0.m.k().m();
        return;
    L62:
        return;
    L32:
        e = move-exception;
        F(e, null);
        return;
    L35:
        e = move-exception;
        F(e, r7);
        return;
    L21:
        if (A().contains(r7) == true) goto L26;
        this.f6554e.add(r7);     // Catch: Throwable -> L24
        this.f6555f = null;     // Catch: Throwable -> L24
        goto L26
    L42:
        th = move-exception;
        AbstractC0782g.p(r23);     // Catch: Throwable -> L45
        throw th;     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        v(r13);     // Catch: Exception -> L40
        throw th;     // Catch: Exception -> L40
    L49:
        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");     // Catch: Exception -> L40
    L6:
        r43 = null;
    L40:
        e = move-exception;
        F(e, r7);
    }

    @Override // S.r
    public final boolean c() {
        return ((Boolean) f6549w.get()).booleanValue();
    }

    @Override // S.r
    public final boolean d() {
        return false;
    }

    @Override // S.r
    public final boolean e() {
        return false;
    }

    @Override // S.r
    public final int g() {
        return 1000;
    }

    @Override // S.r
    public final InterfaceC1696j h() {
        return this.f6567t;
    }

    @Override // S.r
    public final void i(C0495t r32) {
        Object r02 = this.f6551b;
        monitor-enter(r02);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.f6556h.i(r32) == true) goto L10;
        this.f6556h.b(r32);     // Catch: Throwable -> L8
        InterfaceC0305l r33 = x();     // Catch: Throwable -> L8
    L11:
        monitor-exit(r02);
        if (r33 == null) goto L19;
        C0309n r34 = (C0309n) r33;
        r34.resumeWith(C1514n.f14137a);
        return;
    L19:
        return;
    L10:
        r33 = null;
        goto L11
    }

    @Override // S.r
    public final void l(C0495t r32) {
        Object r02 = this.f6551b;
        monitor-enter(r02);
        LinkedHashSet r12 = this.f6561n;     // Catch: Throwable -> L7
        if (r12 != null) goto L9;
        r12 = new LinkedHashSet();     // Catch: Throwable -> L7
        this.f6561n = r12;     // Catch: Throwable -> L7
    L9:
        r12.add(r32);     // Catch: Throwable -> L7
        monitor-exit(r02);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // S.r
    public final void o(C0495t r32) {
        Object r02 = this.f6551b;
        monitor-enter(r02);
        this.f6554e.remove(r32);     // Catch: Throwable -> L7
        this.f6555f = null;     // Catch: Throwable -> L7
        this.f6556h.n(r32);     // Catch: Throwable -> L7
        this.f6557i.remove(r32);     // Catch: Throwable -> L7
        monitor-exit(r02);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void w() {
        Object r02 = this.f6551b;
        monitor-enter(r02);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (((EnumC0483m0) this.f6565r.getValue()).compareTo(EnumC0483m0.f6468e) < 0) goto L10;
        O5.S r12 = this.f6565r;     // Catch: Throwable -> L8
        EnumC0483m0 r32 = EnumC0483m0.f6465b;     // Catch: Throwable -> L8
        r12.getClass();     // Catch: Throwable -> L8
        r12.h(null, r32);     // Catch: Throwable -> L8
    L10:
        monitor-exit(r02);
        this.f6566s.cancel(null);
    }

    public final InterfaceC0305l x() {
        O5.S r02 = this.f6565r;
        int r12 = ((EnumC0483m0) r02.getValue()).compareTo(EnumC0483m0.f6465b);
        ArrayList r22 = this.j;
        ArrayList r32 = this.f6557i;
        U.d r42 = this.f6556h;
        if (r12 > 0) goto L9;
        this.f6554e.clear();
        this.f6555f = C1553s.f14914a;
        this.g = new C1585C();
        r42.h();
        r32.clear();
        r22.clear();
        this.f6560m = null;
        C0309n r03 = this.f6562o;
        if (r03 == null) goto L7;
        r03.f(null);
    L7:
        this.f6562o = null;
        this.f6563p = null;
        return null;
    L9:
        L3.c r13 = this.f6563p;
        EnumC0483m0 r6 = EnumC0483m0.f6469f;
        EnumC0483m0 r7 = EnumC0483m0.f6466c;
        if (r13 == null) goto L13;
    L30:
        r02.getClass();
        r02.h(null, r7);
        if (r7 != r6) goto L34;
        C0309n r04 = this.f6562o;
        this.f6562o = null;
        return r04;
    L34:
        return null;
    L13:
        if (this.f6552c != null) goto L18;
        this.g = new C1585C();
        r42.h();
        if (y() == false) goto L30;
        r7 = EnumC0483m0.f6467d;
        goto L30
    L18:
        if (r42.m() == false) goto L20;
    L29:
        r7 = r6;
        goto L30
    L20:
        if (this.g.h() == true) goto L29;
        if (r32.isEmpty() == false) goto L29;
        if (r22.isEmpty() == false) goto L29;
        if (y() == true) goto L29;
        r7 = EnumC0483m0.f6468e;
        goto L30
    }

    public final boolean y() {
        if (this.f6564q == false) goto L5;
    L7:
        return false;
    L5:
        if (this.f6550a.f6434f.get() == 0) goto L7;
        return true;
    }

    public final boolean z() {
        Object r02 = this.f6551b;
        monitor-enter(r02);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.g.h() == false) goto L7;
    L14:
        boolean r12 = true;
    L15:
        monitor-exit(r02);
        return r12;
    L7:
        if (this.f6556h.m() == true) goto L14;
        if (y() == true) goto L14;
        r12 = false;
        goto L15
    }

    @Override // S.r
    public final void j(Set r12) {
    }
}
