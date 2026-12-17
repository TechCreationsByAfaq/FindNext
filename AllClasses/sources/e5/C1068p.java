package e5;

import B3.C0092q;
import c5.AbstractC0834w;
import m5.AbstractC1379b;
import m5.C1378a;
import m5.C1380c;

/* renamed from: e5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1068p extends AbstractRunnableC1022C {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c5.j0 f11750c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5.Z f11751d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B.O f11752e;

    public C1068p(B.O r12, c5.j0 r22, c5.Z r32) {
        this.f11752e = r12;
        this.f11750c = r22;
        this.f11751d = r32;
        super(((C1076s) r12.f320d).f11780f, 0);
    }

    @Override // e5.AbstractRunnableC1022C
    public final void b() {
        AbstractC1379b.c();
        C1380c r02 = ((C1076s) this.f11752e.f320d).f11776b;     // Catch: Throwable -> L6
        AbstractC1379b.a();     // Catch: Throwable -> L6
        C1378a r03 = AbstractC1379b.f13436a;     // Catch: Throwable -> L6
        r03.getClass();     // Catch: Throwable -> L6
        c();     // Catch: Throwable -> L6
        r03.getClass();
        return;
    L6:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    public final void c() {
        c5.j0 r02 = this.f11750c;
        c5.Z r12 = this.f11751d;
        c5.j0 r22 = (c5.j0) this.f11752e.f319c;
        if (r22 == null) goto L5;
        r12 = new c5.Z();
        r02 = r22;
    L5:
        ((C1076s) this.f11752e.f320d).f11783k = true;
        B.O r23 = this.f11752e;     // Catch: Throwable -> L12
        C1076s r32 = (C1076s) r23.f320d;     // Catch: Throwable -> L12
        AbstractC0834w r24 = (AbstractC0834w) r23.f318b;     // Catch: Throwable -> L12
        r32.getClass();     // Catch: Throwable -> L12
        r24.g(r02, r12);     // Catch: Throwable -> L12
        ((C1076s) this.f11752e.f320d).g();
        C0092q r13 = ((C1076s) this.f11752e.f320d).f11779e;
        if (r02.e() == false) goto L10;
        ((B0) r13.f650d).m();
        return;
    L10:
        ((B0) r13.f651e).m();
        return;
    L12:
        th = move-exception;
        ((C1076s) this.f11752e.f320d).g();
        C0092q r25 = ((C1076s) this.f11752e.f320d).f11779e;
        if (r02.e() == false) goto L16;
        ((B0) r25.f650d).m();
    L17:
        throw th;
    L16:
        ((B0) r25.f651e).m();
        goto L17
    }
}
