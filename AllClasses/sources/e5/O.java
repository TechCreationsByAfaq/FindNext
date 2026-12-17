package e5;

import c5.C0828p;
import c5.InterfaceC0821i;
import j5.C1233a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class O implements InterfaceC1079t {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f11368a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC1085v f11369b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1079t f11370c;

    /* renamed from: d, reason: collision with root package name */
    public c5.j0 f11371d;

    /* renamed from: e, reason: collision with root package name */
    public List f11372e;

    /* renamed from: f, reason: collision with root package name */
    public N f11373f;
    public long g;

    /* renamed from: h, reason: collision with root package name */
    public long f11374h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f11375i;

    public O() {
        this.f11372e = new ArrayList();
        this.f11375i = new ArrayList();
    }

    @Override // e5.d2
    public final void a(InterfaceC0821i r42) {
        if (this.f11369b != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called before start", r02);
        this.f11375i.add(new D(6, this, r42));
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.InterfaceC1079t
    public final void b(int r42) {
        if (this.f11369b != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called before start", r02);
        this.f11375i.add(new L(this, r42, 2));
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.d2
    public final void c(int r32) {
        if (this.f11369b == null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called after start", r02);
        if (this.f11368a == false) goto L9;
        this.f11370c.c(r32);
        return;
    L9:
        n(new L(this, r32, 0));
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.InterfaceC1079t
    public final void d(int r42) {
        if (this.f11369b != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called before start", r02);
        this.f11375i.add(new L(this, r42, 1));
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.InterfaceC1079t
    public final void e(InterfaceC1085v r52) {
        v0.c.t(r52, "listener");
        if (this.f11369b != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("already started", r02);
        monitor-enter(this);
        c5.j0 r03 = this.f11371d;     // Catch: Throwable -> L11
        boolean r12 = this.f11368a;     // Catch: Throwable -> L11
        if (r12 == true) goto L13;
        N r22 = new N(r52);     // Catch: Throwable -> L11
        this.f11373f = r22;     // Catch: Throwable -> L11
        r52 = r22;
    L13:
        this.f11369b = r52;     // Catch: Throwable -> L11
        this.g = System.nanoTime();     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        if (r03 == null) goto L18;
        r52.e(r03, EnumC1082u.f11816a, new c5.Z());
        return;
    L18:
        if (r12 == false) goto L25;
        p(r52);
        return;
    L25:
        return;
    L11:
        th = move-exception;
        throw th;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.InterfaceC1079t
    public final void f(c5.r r42) {
        if (this.f11369b != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called before start", r02);
        v0.c.t(r42, "decompressorRegistry");
        this.f11375i.add(new D(7, this, r42));
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.d2
    public final void flush() {
        if (this.f11369b == null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called after start", r02);
        if (this.f11368a == false) goto L9;
        this.f11370c.flush();
        return;
    L9:
        n(new M(this, 2));
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.d2
    public final boolean g() {
        if (this.f11368a == true) goto L5;
        return false;
    L5:
        return this.f11370c.g();
    }

    @Override // e5.InterfaceC1079t
    public void h(S.P0 r6) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f11369b != null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L10:
        if (this.f11370c == null) goto L12;
        r6.b(Long.valueOf(this.f11374h - this.g), "buffered_nanos");     // Catch: Throwable -> L7
        this.f11370c.h(r6);     // Catch: Throwable -> L7
    L13:
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L12:
        r6.b(Long.valueOf(System.nanoTime() - this.g), "buffered_nanos");     // Catch: Throwable -> L7
        r6.f6391b.add("waiting_for_connection");     // Catch: Throwable -> L7
        goto L13
    }

    @Override // e5.InterfaceC1079t
    public void i(c5.j0 r6) {
        boolean r12 = false;
        boolean r22 = true;
        if (this.f11369b == null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called after start", r02);
        v0.c.t(r6, "reason");
        monitor-enter(this);
        InterfaceC1079t r03 = this.f11370c;     // Catch: Throwable -> L15
        if (r03 != null) goto L17;
        C1037e1 r32 = C1037e1.f11659a;     // Catch: Throwable -> L15
        if (r03 == null) goto L14;
        r22 = false;
    L14:
        v0.c.y(r03, "realStream already set to %s", r22);     // Catch: Throwable -> L15
        this.f11370c = r32;     // Catch: Throwable -> L15
        this.f11374h = System.nanoTime();     // Catch: Throwable -> L15
        this.f11371d = r6;     // Catch: Throwable -> L15
    L18:
        monitor-exit(this);     // Catch: Throwable -> L15
        if (r12 == false) goto L21;
        n(new D(10, this, r6));
        return;
    L21:
        o();
        q(r6);
        this.f11369b.e(r6, EnumC1082u.f11816a, new c5.Z());
        return;
    L17:
        r12 = true;
    L15:
        th = move-exception;
        throw th;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.InterfaceC1079t
    public final void j(C0828p r42) {
        if (this.f11369b != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called before start", r02);
        this.f11375i.add(new D(8, this, r42));
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.d2
    public final void k() {
        if (this.f11369b != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called before start", r02);
        this.f11375i.add(new M(this, 0));
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.d2
    public final void l(C1233a r32) {
        if (this.f11369b == null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called after start", r02);
        if (this.f11368a == false) goto L9;
        this.f11370c.l(r32);
        return;
    L9:
        n(new D(9, this, r32));
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.InterfaceC1079t
    public final void m() {
        if (this.f11369b == null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called after start", r02);
        n(new M(this, 3));
        return;
    L5:
        r02 = false;
        goto L6
    }

    public final void n(Runnable r32) {
        if (this.f11369b == null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("May only be called after start", r02);
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (this.f11368a == true) goto L15;
        this.f11372e.add(r32);     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return;
    L15:
        monitor-exit(this);     // Catch: Throwable -> L13
        r32.run();
        return;
    L5:
        r02 = false;
        goto L6
    }

    public final void o() {
        List r02 = new ArrayList();
    L3:
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.f11372e.isEmpty() == true) goto L6;
        List r12 = this.f11372e;     // Catch: Throwable -> L11
        this.f11372e = r02;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        Iterator r03 = r12.iterator();
    L17:
        if (r03.hasNext() == false) goto L19;
        ((Runnable) r03.next()).run();
        goto L17
    L19:
        r12.clear();
        r02 = r12;
        goto L3
    L6:
        this.f11372e = null;     // Catch: Throwable -> L11
        this.f11368a = true;     // Catch: Throwable -> L11
        N r04 = this.f11373f;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        if (r04 == null) goto L26;
        r04.f();
        return;
    }

    public final void p(InterfaceC1085v r32) {
        Iterator r02 = this.f11375i.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((Runnable) r02.next()).run();
        goto L4
    L6:
        this.f11375i = null;
        this.f11370c.e(r32);
    }

    public final M r(InterfaceC1079t r6) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f11370c == null) goto L9;
        monitor-exit(this);     // Catch: Throwable -> L7
        return null;
    L9:
        v0.c.t(r6, "stream");     // Catch: Throwable -> L7
        InterfaceC1079t r02 = this.f11370c;     // Catch: Throwable -> L7
        if (r02 != null) goto L12;
        boolean r32 = true;
    L13:
        v0.c.y(r02, "realStream already set to %s", r32);     // Catch: Throwable -> L7
        this.f11370c = r6;     // Catch: Throwable -> L7
        this.f11374h = System.nanoTime();     // Catch: Throwable -> L7
        InterfaceC1085v r62 = this.f11369b;     // Catch: Throwable -> L7
        if (r62 != null) goto L16;
        this.f11372e = null;     // Catch: Throwable -> L7
        this.f11368a = true;     // Catch: Throwable -> L7
    L16:
        monitor-exit(this);     // Catch: Throwable -> L7
        if (r62 != null) goto L19;
        return null;
    L19:
        p(r62);
        return new M(this, 1);
    L12:
        r32 = false;
        goto L13
    }

    public void q(c5.j0 r12) {
    }
}
