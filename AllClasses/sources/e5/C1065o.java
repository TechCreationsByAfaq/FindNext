package e5;

import c5.AbstractC0834w;
import java.io.InputStream;
import java.util.logging.Logger;
import m5.AbstractC1379b;
import m5.C1378a;
import m5.C1380c;

/* renamed from: e5.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1065o extends AbstractRunnableC1022C {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11743c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B.O f11744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11745e;

    public C1065o(B.O r22, c5.Z r32) {
        this.f11743c = 0;
        this.f11744d = r22;
        this.f11745e = r32;
        super(((C1076s) r22.f320d).f11780f, 0);
    }

    @Override // e5.AbstractRunnableC1022C
    public final void b() {
        switch(this.f11743c) {
            case 0: goto L14;
            default: goto L4;
        };
    L4:
        AbstractC1379b.c();
        C1380c r02 = ((C1076s) this.f11744d.f320d).f11776b;     // Catch: Throwable -> L8
        AbstractC1379b.a();     // Catch: Throwable -> L8
        C1378a r03 = AbstractC1379b.f13436a;     // Catch: Throwable -> L8
        r03.getClass();     // Catch: Throwable -> L8
        c();     // Catch: Throwable -> L8
        r03.getClass();
        return;
    L8:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L11
    L13:
        throw th;
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    L14:
        B.O r04 = this.f11744d;
        AbstractC1379b.c();
        C1380c r12 = ((C1076s) r04.f320d).f11776b;     // Catch: Throwable -> L24
        AbstractC1379b.a();     // Catch: Throwable -> L24
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L24
        if (((c5.j0) r04.f319c) == null) goto L30;
    L22:
        AbstractC1379b.f13436a.getClass();
        return;
    L30:
        ((AbstractC0834w) r04.f318b).i((c5.Z) this.f11745e);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        c5.j0 r13 = c5.j0.f9986f.f(th).g("Failed to read headers");     // Catch: Throwable -> L24
        r04.f319c = r13;     // Catch: Throwable -> L24
        ((C1076s) r04.f320d).j.i(r13);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L27
    L29:
        throw th;
    L27:
        th = move-exception;
        th.addSuppressed(th);
        goto L29
    }

    public void c() {
        B.O r02 = this.f11744d;
        c5.j0 r12 = (c5.j0) r02.f319c;
        C1076s r22 = (C1076s) r02.f320d;
        L3.c r32 = (L3.c) this.f11745e;
        if (r12 == null) goto L24;
        Logger r03 = AbstractC1033d0.f11627a;
    L5:
        InputStream r04 = r32.r();
        if (r04 == null) goto L8;
        AbstractC1033d0.b(r04);
        goto L5
    L8:
        return;
    L24:
        InputStream r13 = r32.r();     // Catch: Throwable -> L13
        if (r13 == null) goto L31;
        ((AbstractC0834w) r02.f318b).j(r22.f11775a.c(r13));     // Catch: Throwable -> L15
        r13.close();     // Catch: Throwable -> L13
        goto L24
    L15:
        th = move-exception;
        AbstractC1033d0.b(r13);     // Catch: Throwable -> L13
        throw th;     // Catch: Throwable -> L13
    L31:
        return;
    L13:
        th = move-exception;
        Logger r42 = AbstractC1033d0.f11627a;
    L19:
        InputStream r43 = r32.r();
        if (r43 == null) goto L22;
        AbstractC1033d0.b(r43);
        goto L19
    L22:
        c5.j0 r14 = c5.j0.f9986f.f(th).g("Failed to read message.");
        r02.f319c = r14;
        r22.j.i(r14);
    }

    public C1065o(B.O r22, L3.c r32) {
        this.f11743c = 1;
        this.f11744d = r22;
        this.f11745e = r32;
        super(((C1076s) r22.f320d).f11780f, 0);
    }
}
