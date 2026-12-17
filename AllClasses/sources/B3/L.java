package B3;

import T3.h0;
import T3.i0;
import T3.l0;
import T3.m0;
import android.database.Cursor;
import c5.AbstractC0819g;
import c5.C0815c;
import c5.C0827o;
import c5.Z;
import c5.j0;
import com.google.protobuf.A0;
import com.google.protobuf.AbstractC0911k;
import e5.AbstractC1033d0;
import e5.C1050j;
import e5.EnumC1082u;
import e5.InterfaceC1079t;
import e5.InterfaceC1088w;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import l0.C1278f;
import v3.C1824A;
import x3.C1944e;
import y3.C1967f;
import y3.C1975n;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public boolean f550a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f551b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f552c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f553d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f554e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f555f;
    public final Object g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f556h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f557i;
    public Object j;

    /* renamed from: k, reason: collision with root package name */
    public Object f558k;

    public L(InterfaceC1088w r22, C.G r32, Z r42, C0815c r52, L3.c r6, AbstractC0819g[] r7) {
        this.f557i = new Object();
        this.f551b = r22;
        this.f552c = r32;
        this.f553d = r42;
        this.f554e = r52;
        this.f555f = C0827o.b();
        this.g = r6;
        this.f556h = r7;
    }

    public void a() {
        this.f550a = true;
        AbstractC0911k r12 = (AbstractC0911k) ((C1944e) this.f553d).f16898c.f16159f;
        X r22 = (X) this.f557i;
        r22.getClass();
        r12.getClass();
        r22.f597t = r12;
        if (i() == false) goto L5;
        k();
    L6:
        c();
        return;
    L5:
        ((F) this.g).c(1);
        goto L6
    }

    public void b(j0 r42) {
        v0.c.p("Cannot fail with OK status", !r42.e());
        v0.c.z("apply() or fail() already called", !this.f550a);
        d(new e5.W(AbstractC1033d0.h(r42), EnumC1082u.f11816a, (AbstractC0819g[]) this.f556h));
    }

    public void c() {
        ArrayDeque r22 = (ArrayDeque) this.f558k;
        if (r22.isEmpty() == false) goto L5;
        int r32 = -1;
    L6:
        boolean r42 = this.f550a;
        X r52 = (X) this.f557i;
        if (r42 == false) goto L44;
        if (r22.size() >= 10) goto L44;
        v3.C r43 = ((C1944e) this.f553d).f16898c;
        C1278f r7 = ((x3.y) r43.f16155b).g("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id >= ? ORDER BY batch_id ASC LIMIT 1");
        r7.i(new Object[]{1000000, (String) r43.f16158e, Integer.valueOf(r32 + 1)});
        Cursor r33 = r7.O();
        if (r33.moveToFirst() == false) goto L15;
        z3.i r44 = r43.a(r33.getBlob(1), r33.getInt(0));     // Catch: Throwable -> L36
        r33.close();
    L16:
        if (r44 == null) goto L18;
        if (this.f550a == true) goto L27;
    L29:
        boolean r34 = false;
    L30:
        D5.b.B(r34, "addToWritePipeline called when pipeline is full", new Object[0]);
        r22.add(r44);
        if (r52.c() == false) goto L35;
        if (r52.f596s == false) goto L35;
        r52.j(r44.f17149d);
    L35:
        r32 = r44.f17146a;
        goto L6
    L27:
        if (r22.size() >= 10) goto L29;
        r34 = true;
        goto L30
    L18:
        if (r22.size() != 0) goto L44;
        if (r52.c() == false) goto L44;
        if (r52.f619b != null) goto L44;
        r52.f619b = r52.f623f.a(r52.g, AbstractC0082g.f615o, r52.f622e);
        goto L44
    L15:
        r33.close();
        r44 = null;
    L36:
        th = move-exception;
        if (r33 != null) goto L47;
    L42:
        throw th;
    L47:
        r33.close();     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        th.addSuppressed(th);
    L44:
        if (j() == false) goto L58;
        D5.b.B(j(), "startWriteStream() called when shouldStartWriteStream() is false.", new Object[0]);
        r52.g();
        return;
    L58:
        return;
    L5:
        r32 = ((z3.i) r22.getLast()).f17146a;
        goto L6
    }

    public void d(InterfaceC1079t r52) {
        boolean r12 = true;
        v0.c.z("already finalized", !this.f550a);
        this.f550a = true;
        Object r02 = this.f557i;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (((InterfaceC1079t) this.j) != null) goto L9;
        this.j = r52;     // Catch: Throwable -> L7
        boolean r22 = true;
    L10:
        monitor-exit(r02);     // Catch: Throwable -> L7
        if (r22 == false) goto L17;
        C1050j r53 = (C1050j) ((L3.c) this.g).f3528b;
        if (r53.f11702b.decrementAndGet() != 0) goto L31;
        C1050j.h(r53);
        return;
    L31:
        return;
    L17:
        if (((e5.O) this.f558k) != null) goto L20;
        r12 = false;
    L20:
        v0.c.z("delayedStream is null", r12);
        e5.M r54 = ((e5.O) this.f558k).r(r52);
        if (r54 == null) goto L23;
        r54.run();
    L23:
        C1050j r55 = (C1050j) ((L3.c) this.g).f3528b;
        if (r55.f11702b.decrementAndGet() != 0) goto L32;
        C1050j.h(r55);
        return;
    L32:
        return;
    L9:
        r22 = false;
        goto L10
    }

    public void e(x3.H r42) {
        Integer r02 = Integer.valueOf(r42.f16875b);
        HashMap r12 = (HashMap) this.f555f;
        if (r12.containsKey(r02) == false) goto L5;
        return;
    L5:
        r12.put(r02, r42);
        if (i() == false) goto L9;
        k();
        return;
    L9:
        if (((W) this.f556h).c() == false) goto L13;
        h(r42);
        return;
    }

    public void f() {
        this.f550a = false;
        W r22 = (W) this.f556h;
        boolean r32 = r22.d();
        M r42 = M.f559a;
        if (r32 == false) goto L5;
        r22.a(r42, j0.f9985e);
    L5:
        X r33 = (X) this.f557i;
        if (r33.d() == false) goto L8;
        r33.a(r42, j0.f9985e);
    L8:
        ArrayDeque r43 = (ArrayDeque) this.f558k;
        if (r43.isEmpty() == true) goto L11;
        I2.b.z(1, "RemoteStore", "Stopping write stream with %d pending writes", new Object[]{Integer.valueOf(r43.size())});
        r43.clear();
    L11:
        this.j = null;
        ((F) this.g).c(1);
        r33.b();
        r22.b();
        a();
    }

    public void g(int r52) {
        ((E) this.j).g(r52).f571a++;
        W r02 = (W) this.f556h;
        D5.b.B(r02.c(), "Unwatching targets requires an open stream", new Object[0]);
        T3.B r12 = T3.D.A();
        String r22 = r02.f593r.f544c;
        r12.f();
        T3.D.w((T3.D) r12.f10708b, r22);
        r12.f();
        T3.D.y((T3.D) r12.f10708b, r52);
        r02.i((T3.D) r12.b());
    }

    public void h(x3.H r14) {
        ((E) this.j).g(r14.f16875b).f571a++;
        if (r14.g.isEmpty() == true) goto L5;
    L6:
        r14 = new x3.H(r14.f16874a, r14.f16875b, r14.f16876c, r14.f16877d, r14.f16878e, r14.f16879f, r14.g, Integer.valueOf(((x2.i) this.f552c).C(r14.f16875b).f13416a.size()));
    L7:
        W r22 = (W) this.f556h;
        D5.b.B(r22.c(), "Watching queries requires an open stream", new Object[0]);
        T3.B r32 = T3.D.A();
        H r42 = r22.f593r;
        String r52 = r42.f544c;
        r32.f();
        T3.D.w((T3.D) r32.f10708b, r52);
        h0 r53 = m0.B();
        C1824A r6 = r14.f16874a;
        if (r6.f() == false) goto L10;
        i0 r7 = T3.j0.z();
        String r43 = H.l(r42.f543b, r6.f16144d);
        r7.f();
        T3.j0.v((T3.j0) r7.f10708b, r43);
        T3.j0 r44 = (T3.j0) r7.b();
        r53.f();
        m0.w((m0) r53.f10708b, r44);
    L11:
        r53.f();
        m0.z((m0) r53.f10708b, r14.f16875b);
        AbstractC0911k r45 = r14.g;
        boolean r62 = r45.isEmpty();
        C1975n r72 = r14.f16878e;
        if (r62 == true) goto L14;
    L16:
        r53.f();
        m0.x((m0) r53.f10708b, r45);
    L17:
        Integer r63 = r14.f16880h;
        if (r63 != null) goto L20;
    L24:
        m0 r46 = (m0) r53.b();
        r32.f();
        T3.D.x((T3.D) r32.f10708b, r46);
        x3.n r142 = r14.f16877d;
        int r47 = r142.ordinal();
        HashMap r54 = null;
        if (r47 == 0) goto L36;
        if (r47 != 1) goto L28;
        String r143 = "existence-filter-mismatch";
    L37:
        if (r143 == null) goto L40;
        r54 = new HashMap(1);
        r54.put("goog-listen-tags", r143);
    L40:
        if (r54 == null) goto L42;
        r32.f();
        T3.D.v((T3.D) r32.f10708b).putAll(r54);
    L42:
        r22.i((T3.D) r32.b());
        return;
    L28:
        if (r47 != 2) goto L30;
        r143 = "existence-filter-mismatch-bloom";
        goto L37
    L30:
        if (r47 != 3) goto L32;
        r143 = "limbo-document";
        goto L37
    L32:
        D5.b.r("Unrecognized query purpose: %s", new Object[]{r142});
        throw null;
    L36:
        r143 = null;
        goto L37
    L20:
        if (r45.isEmpty() == true) goto L22;
    L23:
        com.google.protobuf.E r48 = com.google.protobuf.F.y();
        int r64 = r63.intValue();
        r48.f();
        com.google.protobuf.F.v((com.google.protobuf.F) r48.f10708b, r64);
        r53.f();
        m0.A((m0) r53.f10708b, (com.google.protobuf.F) r48.b());
        goto L24
    L22:
        if (r72.a(C1975n.f17088b) <= 0) goto L24;
    L14:
        if (r72.a(C1975n.f17088b) <= 0) goto L16;
        A0 r65 = H.m(r72.f17089a);
        r53.f();
        m0.y((m0) r53.f10708b, r65);
        goto L17
    L10:
        l0 r49 = r42.k(r6);
        r53.f();
        m0.v((m0) r53.f10708b, r49);
        goto L11
    L5:
        if (r14.f16878e.a(C1975n.f17088b) <= 0) goto L7;
        goto L6
    }

    public boolean i() {
        if (this.f550a == true) goto L5;
    L9:
        return false;
    L5:
        if (((W) this.f556h).d() == true) goto L9;
        if (((HashMap) this.f555f).isEmpty() == true) goto L9;
        return true;
    }

    public boolean j() {
        if (this.f550a == true) goto L5;
    L9:
        return false;
    L5:
        if (((X) this.f557i).d() == true) goto L9;
        if (((ArrayDeque) this.f558k).isEmpty() == true) goto L9;
        return true;
    }

    public void k() {
        D5.b.B(i(), "startWatchStream() called when shouldStartWatchStream() is false.", new Object[0]);
        C1967f r22 = (C1967f) this.f551b;
        E r02 = new E();
        r02.f525b = new HashMap();
        r02.f526c = new HashMap();
        r02.f527d = new HashMap();
        r02.f528e = new HashMap();
        r02.f529f = r22;
        r02.f524a = this;
        this.j = r02;
        ((W) this.f556h).g();
        F r03 = (F) this.g;
        if (r03.f531b != 0) goto L10;
        boolean r23 = true;
        r03.b(1);
        if (r03.f532c == null) goto L8;
        r23 = false;
    L8:
        D5.b.B(r23, "onlineStateTimer shouldn't be started yet", new Object[0]);
        r03.f532c = r03.f534e.a(C3.f.f920f, 10000, new RunnableC0079d(r03, 1));
        return;
    }

    public void l(int r7) {
        HashMap r12 = (HashMap) this.f555f;
        if (((x3.H) r12.remove(Integer.valueOf(r7))) == null) goto L5;
        boolean r22 = true;
    L6:
        D5.b.B(r22, "stopListening called on target no currently watched: %d", new Object[]{Integer.valueOf(r7)});
        W r02 = (W) this.f556h;
        if (r02.c() == false) goto L10;
        g(r7);
    L10:
        if (r12.isEmpty() == true) goto L12;
        return;
    L12:
        if (r02.c() == false) goto L19;
        if (r02.c() == true) goto L16;
        return;
    L16:
        if (r02.f619b != null) goto L24;
        r02.f619b = r02.f623f.a(r02.g, AbstractC0082g.f615o, r02.f622e);
        return;
    L24:
        return;
    L19:
        if (this.f550a == false) goto L26;
        ((F) this.g).c(1);
        return;
    L26:
        return;
    L5:
        r22 = false;
        goto L6
    }

    public L(C1967f r32, x2.i r42, C1944e r52, r r6, C3.g r7, I.v r8) {
        this.f550a = false;
        this.f551b = r32;
        this.f552c = r42;
        this.f553d = r52;
        this.f554e = r6;
        this.f555f = new HashMap();
        this.f558k = new ArrayDeque();
        this.g = new F(r7, new C0091p(r42, 1));
        J r33 = new J(this);
        r6.getClass();
        C3.g r53 = r6.f654b;
        H r02 = r6.f653a;
        this.f556h = new W(r6.f655c, r53, r02, r33);
        K r34 = new K(this);
        C3.g r54 = r6.f654b;
        H r03 = r6.f653a;
        this.f557i = new X(r6.f655c, r54, r03, r34);
        I r35 = new I(0, this, r7);
        ArrayList r43 = (ArrayList) r8.f2903c;
        monitor-enter(r43);
        ((ArrayList) r8.f2903c).add(r35);     // Catch: Throwable -> L7
        monitor-exit(r43);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
