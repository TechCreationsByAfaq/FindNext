package S;

import L5.C0309n;
import d4.AbstractC0984a;
import java.util.ArrayList;
import s5.AbstractC1693g;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* renamed from: S.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0470g implements S {

    /* renamed from: a, reason: collision with root package name */
    public final B.J f6429a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6430b;

    /* renamed from: c, reason: collision with root package name */
    public Throwable f6431c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f6432d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f6433e;

    /* renamed from: f, reason: collision with root package name */
    public final C0466e f6434f;

    public C0470g(B.J r22) {
        this.f6429a = r22;
        this.f6430b = new Object();
        this.f6432d = new ArrayList();
        this.f6433e = new ArrayList();
        this.f6434f = new C0466e(0);
    }

    public static final void a(C0470g r7, Throwable r8) {
        Object r02 = r7.f6430b;
        monitor-enter(r02);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (r7.f6431c == null) goto L8;
        monitor-exit(r02);
        return;
    L8:
        r7.f6431c = r8;     // Catch: Throwable -> L11
        ArrayList r12 = r7.f6432d;     // Catch: Throwable -> L11
        int r22 = r12.size();     // Catch: Throwable -> L11
        int r42 = 0;
    L9:
        if (r42 >= r22) goto L13;
        ((C0468f) r12.get(r42)).f6423b.resumeWith(K2.h.s(r8));     // Catch: Throwable -> L11
        r42 = r42 + 1;     // Catch: Throwable -> L11
        goto L9
    L13:
        r7.f6432d.clear();     // Catch: Throwable -> L11
        r7.f6434f.set(0);     // Catch: Throwable -> L11
        monitor-exit(r02);
    }

    @Override // S.S
    public final Object b(B5.c r52, AbstractC1783c r6) {
        C0309n r02 = new C0309n(1, AbstractC1693g.H(r6));
        r02.s();
        C0468f r62 = new C0468f(r52, r02);
        Object r53 = this.f6430b;
        monitor-enter(r53);
        Throwable r22 = this.f6431c;     // Catch: Throwable -> L9
        if (r22 == null) goto L11;
        r02.resumeWith(K2.h.s(r22));     // Catch: Throwable -> L9
        monitor-exit(r53);
    L22:
        Object r54 = r02.r();
        EnumC1740a r63 = EnumC1740a.f15587a;
        return r54;
    L11:
        boolean r23 = this.f6432d.isEmpty();     // Catch: Throwable -> L9
        this.f6432d.add(r62);     // Catch: Throwable -> L9
        if (r23 == false) goto L14;
        this.f6434f.set(1);     // Catch: Throwable -> L9
    L14:
        monitor-exit(r53);
        r02.u(new A.x0(23, this, r62));
        if (r23 == false) goto L22;
        this.f6429a.invoke();     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        a(this, th);
    L9:
        th = move-exception;
        throw th;
    }

    public final void c(long r8) {
        Object r02 = this.f6430b;
        monitor-enter(r02);
        ArrayList r12 = this.f6432d;     // Catch: Throwable -> L12
        this.f6432d = this.f6433e;     // Catch: Throwable -> L12
        this.f6433e = r12;     // Catch: Throwable -> L12
        int r32 = 0;
        this.f6434f.set(0);     // Catch: Throwable -> L12
        int r22 = r12.size();     // Catch: Throwable -> L12
    L5:
        if (r32 >= r22) goto L14;
        C0468f r42 = (C0468f) r12.get(r32);     // Catch: Throwable -> L12
        r42.getClass();     // Catch: Throwable -> L12
        Object r52 = r42.f6422a.invoke(Long.valueOf(r8));     // Catch: Throwable -> L9
    L11:
        r42.f6423b.resumeWith(r52);     // Catch: Throwable -> L12
        r32 = r32 + 1;     // Catch: Throwable -> L12
    L9:
        th = move-exception;
        r52 = K2.h.s(th);     // Catch: Throwable -> L12
        goto L11
    L14:
        r12.clear();     // Catch: Throwable -> L12
        monitor-exit(r02);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // s5.InterfaceC1696j
    public final Object fold(Object r12, B5.e r22) {
        return r22.invoke(r12, this);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1694h get(InterfaceC1695i r12) {
        return AbstractC0984a.D(this, r12);
    }

    @Override // s5.InterfaceC1694h
    public final InterfaceC1695i getKey() {
        return Q.f6392b;
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j minusKey(InterfaceC1695i r12) {
        return AbstractC0984a.K(this, r12);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j plus(InterfaceC1696j r12) {
        return AbstractC0984a.M(this, r12);
    }
}
