package B0;

import A.C0023q;
import E0.G1;
import S.C0464d;
import S.C0488p;
import S.C0495t;
import S.InterfaceC0476j;
import android.view.ViewGroup;
import c0.AbstractC0782g;
import c0.C0777b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import r.C1585C;

/* loaded from: classes.dex */
public final class B implements InterfaceC0476j {

    /* renamed from: a, reason: collision with root package name */
    public final D0.F f396a;

    /* renamed from: b, reason: collision with root package name */
    public S.r f397b;

    /* renamed from: c, reason: collision with root package name */
    public c0 f398c;

    /* renamed from: d, reason: collision with root package name */
    public int f399d;

    /* renamed from: e, reason: collision with root package name */
    public int f400e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f401f;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f402l;

    /* renamed from: m, reason: collision with root package name */
    public final C0072w f403m;

    /* renamed from: n, reason: collision with root package name */
    public final C0070u f404n;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f405o;

    /* renamed from: p, reason: collision with root package name */
    public final b0 f406p;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedHashMap f407q;

    /* renamed from: r, reason: collision with root package name */
    public final U.d f408r;

    /* renamed from: s, reason: collision with root package name */
    public int f409s;

    /* renamed from: t, reason: collision with root package name */
    public int f410t;

    /* renamed from: u, reason: collision with root package name */
    public final String f411u;

    public B(D0.F r12, c0 r22) {
        this.f396a = r12;
        this.f398c = r22;
        this.f401f = new HashMap();
        this.f402l = new HashMap();
        this.f403m = new C0072w(this);
        this.f404n = new C0070u(this);
        this.f405o = new HashMap();
        this.f406p = new b0();
        this.f407q = new LinkedHashMap();
        this.f408r = new U.d(new Object[16]);
        this.f411u = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static C0495t i(C0495t r12, D0.F r22, boolean r32, S.r r42, a0.a r52) {
        if (r12 != null) goto L4;
    L5:
        ViewGroup.LayoutParams r13 = G1.f1817a;
        r12 = new C0495t(r42, new B.O(r22));
    L6:
        if (r32 == true) goto L8;
        r12.j(r52);
    L13:
        return r12;
    L8:
        C0488p r23 = r12.f6585v;
        r23.f6519y = 100;
        r23.f6518x = true;
        r12.j(r52);
        if (r23.f6488E == false) goto L11;
    L14:
        C0464d.U("Cannot disable reuse from root if it was caused by other groups");
        throw null;
    L11:
        if (r23.f6519y != 100) goto L14;
        r23.f6519y = -1;
        r23.f6518x = false;
        goto L13
    L4:
        if (r12.f6586w == false) goto L6;
        goto L5
    }

    public final void a(int r13) {
        boolean r02 = false;
        this.f409s = 0;
        int r12 = (((U.a) this.f396a.p()).f6948a.f6956c - this.f410t) - 1;
        if (r13 > r12) goto L35;
        this.f406p.clear();
        if (r13 > r12) goto L10;
        int r32 = r13;
    L7:
        Object r42 = this.f401f.get((D0.F) ((U.a) this.f396a.p()).get(r32));
        kotlin.jvm.internal.l.d(r42);
        this.f406p.f452a.add(((C0069t) r42).f476a);
        if (r32 == r12) goto L10;
        r32 = r32 + 1;
    L10:
        this.f398c.b(this.f406p);
        AbstractC0782g r33 = c0.r.c();
        if (r33 == null) goto L13;
        B5.c r43 = r33.f();
    L14:
        AbstractC0782g r52 = c0.r.d(r33);
        boolean r6 = false;
    L15:
        if (r12 < r13) goto L34;
        D0.F r7 = (D0.F) ((U.a) this.f396a.p()).get(r12);     // Catch: Throwable -> L24
        Object r8 = this.f401f.get(r7);     // Catch: Throwable -> L24
        kotlin.jvm.internal.l.d(r8);     // Catch: Throwable -> L24
        C0069t r82 = (C0069t) r8;     // Catch: Throwable -> L24
        Object r9 = r82.f476a;     // Catch: Throwable -> L24
        if (this.f406p.f452a.contains(r9) == false) goto L26;
        this.f409s++;
        if (((Boolean) r82.f481f.getValue()).booleanValue() == false) goto L30;
        D0.N r62 = r7.f1053C;     // Catch: Throwable -> L24
        r62.f1161r.f1132p = 3;     // Catch: Throwable -> L24
        D0.K r63 = r62.f1162s;     // Catch: Throwable -> L24
        if (r63 == null) goto L23;
        r63.f1103n = 3;     // Catch: Throwable -> L24
    L23:
        r82.f481f.setValue(Boolean.FALSE);     // Catch: Throwable -> L24
        r6 = true;
    L30:
        this.f402l.remove(r9);     // Catch: Throwable -> L24
        r12 = r12 - 1;
        goto L15
    L26:
        D0.F r10 = this.f396a;     // Catch: Throwable -> L24
        r10.f1073q = true;     // Catch: Throwable -> L24
        this.f401f.remove(r7);     // Catch: Throwable -> L24
        C0495t r72 = r82.f478c;     // Catch: Throwable -> L24
        if (r72 == null) goto L29;
        r72.l();     // Catch: Throwable -> L24
    L29:
        this.f396a.O(r12, 1);     // Catch: Throwable -> L24
        r10.f1073q = false;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        c0.r.g(r33, r52, r43);
        throw th;
    L34:
        c0.r.g(r33, r52, r43);
    L36:
        if (r6 == false) goto L51;
        Object r132 = c0.m.f9689b;
        monitor-enter(r132);
        C1585C r14 = ((C0777b) c0.m.f9695i.get()).f9658h;     // Catch: Throwable -> L44
        if (r14 == null) goto L46;
        if (r14.h() != true) goto L46;
        r02 = true;
    L46:
        monitor-exit(r132);
        if (r02 == false) goto L51;
        c0.m.a();
    L44:
        th = move-exception;
        throw th;
    L51:
        b();
        return;
    L13:
        r43 = null;
        goto L14
    L35:
        r6 = false;
        goto L36
    }

    public final void b() {
        int r02 = ((U.a) this.f396a.p()).f6948a.f6956c;
        HashMap r12 = this.f401f;
        if (r12.size() != r02) goto L14;
        if (((r02 - this.f409s) - this.f410t) < 0) goto L11;
        HashMap r03 = this.f405o;
        if (r03.size() != this.f410t) goto L10;
        return;
    L10:
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.f410t + ". Map size " + r03.size()).toString());
    L11:
        StringBuilder r04 = f5.f.u("Incorrect state. Total children ", r02, ". Reusable children ");
        r04.append(this.f409s);
        r04.append(". Precomposed children ");
        r04.append(this.f410t);
        throw new IllegalArgumentException(r04.toString().toString());
    L14:
        throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + r12.size() + ") and the children count on the SubcomposeLayout (" + r02 + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
    }

    public final void c(boolean r11) {
        int r02 = 0;
        this.f410t = 0;
        this.f405o.clear();
        D0.F r12 = this.f396a;
        int r22 = ((U.a) r12.p()).f6948a.f6956c;
        if (this.f409s == r22) goto L30;
        this.f409s = r22;
        AbstractC0782g r32 = c0.r.c();
        if (r32 == null) goto L7;
        B5.c r42 = r32.f();
    L8:
        AbstractC0782g r52 = c0.r.d(r32);
    L9:
        if (r02 >= r22) goto L29;
        D0.F r6 = (D0.F) ((U.a) r12.p()).get(r02);     // Catch: Throwable -> L22
        C0069t r7 = (C0069t) this.f401f.get(r6);     // Catch: Throwable -> L22
        if (r7 == null) goto L26;
        if (((Boolean) r7.f481f.getValue()).booleanValue() == false) goto L26;
        D0.N r62 = r6.f1053C;     // Catch: Throwable -> L22
        r62.f1161r.f1132p = 3;     // Catch: Throwable -> L22
        D0.K r63 = r62.f1162s;     // Catch: Throwable -> L22
        if (r63 == null) goto L17;
        r63.f1103n = 3;     // Catch: Throwable -> L22
    L17:
        if (r11 == false) goto L24;
        C0495t r64 = r7.f478c;     // Catch: Throwable -> L22
        if (r64 == null) goto L21;
        r64.k();     // Catch: Throwable -> L22
    L21:
        r7.f481f = C0464d.M(Boolean.FALSE, S.Q.f6396f);     // Catch: Throwable -> L22
    L25:
        r7.f476a = W.f442a;     // Catch: Throwable -> L22
        goto L26
    L24:
        r7.f481f.setValue(Boolean.FALSE);     // Catch: Throwable -> L22
    L26:
        r02 = r02 + 1;
    L22:
        th = move-exception;
        c0.r.g(r32, r52, r42);
        throw th;
    L29:
        c0.r.g(r32, r52, r42);
        this.f402l.clear();
        goto L30
    L7:
        r42 = null;
    L30:
        b();
    }

    public final X d(Object r8, B5.e r9) {
        D0.F r02 = this.f396a;
        if (r02.E() == false) goto L5;
        b();
        if (this.f402l.containsKey(r8) == true) goto L17;
        this.f407q.remove(r8);
        HashMap r12 = this.f405o;
        Object r22 = r12.get(r8);
        if (r22 != null) goto L15;
        r22 = j(r8);
        if (r22 == null) goto L13;
        int r52 = ((U.a) r02.p()).f6948a.k(r22);
        int r6 = ((U.a) r02.p()).f6948a.f6956c;
        r02.f1073q = true;
        r02.I(r52, r6, 1);
        r02.f1073q = false;
        this.f410t++;
    L14:
        r12.put(r8, r22);
        goto L15
    L13:
        int r23 = ((U.a) r02.p()).f6948a.f6956c;
        D0.F r53 = new D0.F(2);
        r02.f1073q = true;
        r02.y(r23, r53);
        r02.f1073q = false;
        this.f410t++;
        r22 = r53;
    L15:
        f((D0.F) r22, r8, r9);
    L17:
        return new A(this, r8);
    L5:
        return new C0075z();
    }

    @Override // S.InterfaceC0476j
    public final void e() {
        c(false);
    }

    public final void f(D0.F r12, Object r13, B5.e r14) {
        HashMap r02 = this.f401f;
        Object r15 = r02.get(r12);
        B5.c r22 = null;
        Object r16 = r15;
        if (r15 != null) goto L5;
        a0.a r32 = AbstractC0058h.f460a;
        C0069t r17 = new C0069t();
        r17.f476a = r13;
        r17.f477b = r32;
        r17.f478c = null;
        r17.f481f = C0464d.M(Boolean.TRUE, S.Q.f6396f);
        r02.put(r12, r17);
        r16 = r17;
    L5:
        C0069t r18 = (C0069t) r16;
        C0495t r132 = r18.f478c;
        if (r132 == null) goto L18;
        Object r42 = r132.f6572d;
        monitor-enter(r42);
        if (((r.z) r132.f6582s.f877b).f15093e <= 0) goto L12;
        boolean r133 = true;
    L13:
        monitor-exit(r42);
    L20:
        if (r18.f477b != r14) goto L24;
        if (r133 == true) goto L24;
        if (r18.f479d == true) goto L24;
        return;
    L24:
        r18.f477b = r14;
        AbstractC0782g r134 = c0.r.c();
        if (r134 == null) goto L27;
        r22 = r134.f();
    L27:
        AbstractC0782g r142 = c0.r.d(r134);
        D0.F r43 = this.f396a;     // Catch: Throwable -> L33
        r43.f1073q = true;     // Catch: Throwable -> L33
        B5.e r52 = r18.f477b;     // Catch: Throwable -> L33
        C0495t r6 = r18.f478c;     // Catch: Throwable -> L33
        S.r r7 = this.f397b;     // Catch: Throwable -> L33
        if (r7 == null) goto L36;
        r18.f478c = i(r6, r12, r18.f480e, r7, new a0.a(-1750409193, new C0023q(5, r18, r52), true));     // Catch: Throwable -> L33
        r18.f480e = false;     // Catch: Throwable -> L33
        r43.f1073q = false;     // Catch: Throwable -> L33
        c0.r.g(r134, r142, r22);
        r18.f479d = false;
        return;
    L36:
        throw new IllegalStateException("parent composition reference not set");     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        c0.r.g(r134, r142, r22);
        throw th;
    L12:
        r133 = false;
    L15:
        th = move-exception;
        throw th;
    L18:
        r133 = true;
        goto L20
    }

    @Override // S.InterfaceC0476j
    public final void g() {
        D0.F r12 = this.f396a;
        r12.f1073q = true;
        HashMap r02 = this.f401f;
        Iterator r22 = r02.values().iterator();
    L4:
        if (r22.hasNext() == false) goto L8;
        C0495t r32 = ((C0069t) r22.next()).f478c;
        if (r32 == null) goto L4;
        r32.l();
        goto L4
    L8:
        r12.N();
        r12.f1073q = false;
        r02.clear();
        this.f402l.clear();
        this.f410t = 0;
        this.f409s = 0;
        this.f405o.clear();
        b();
    }

    @Override // S.InterfaceC0476j
    public final void h() {
        c(true);
    }

    public final D0.F j(Object r12) {
        if (this.f409s != 0) goto L5;
        return null;
    L5:
        D0.F r02 = this.f396a;
        int r22 = ((U.a) r02.p()).f6948a.f6956c - this.f410t;
        int r32 = r22 - this.f409s;
        int r23 = r22 - 1;
        int r52 = r23;
    L6:
        HashMap r6 = this.f401f;
        if (r52 < r32) goto L12;
        Object r8 = r6.get((D0.F) ((U.a) r02.p()).get(r52));
        kotlin.jvm.internal.l.d(r8);
        if (((C0069t) r8).f476a.equals(r12) == true) goto L10;
        r52 = r52 - 1;
        goto L6
    L10:
        int r82 = r52;
    L13:
        if (r82 != (-1)) goto L23;
    L14:
        if (r23 < r32) goto L22;
        Object r53 = r6.get((D0.F) ((U.a) r02.p()).get(r23));
        kotlin.jvm.internal.l.d(r53);
        C0069t r54 = (C0069t) r53;
        Object r9 = r54.f476a;
        if (r9 == W.f442a) goto L21;
        if (this.f398c.g(r12, r9) == true) goto L21;
        r23 = r23 - 1;
    L21:
        r54.f476a = r12;
        r52 = r23;
        r82 = r52;
        goto L23
    L22:
        r52 = r23;
    L23:
        if (r82 == (-1)) goto L34;
        if (r52 == r32) goto L27;
        r02.f1073q = true;
        r02.I(r52, r32, 1);
        r02.f1073q = false;
    L27:
        this.f409s--;
        D0.F r13 = (D0.F) ((U.a) r02.p()).get(r32);
        Object r122 = r6.get(r13);
        kotlin.jvm.internal.l.d(r122);
        C0069t r123 = (C0069t) r122;
        r123.f481f = C0464d.M(Boolean.TRUE, S.Q.f6396f);
        r123.f480e = true;
        r123.f479d = true;
        return r13;
    L34:
        return null;
    L12:
        r82 = -1;
        goto L13
    }
}
