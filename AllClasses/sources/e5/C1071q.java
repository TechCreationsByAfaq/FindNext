package e5;

import c5.AbstractC0834w;
import c5.C0827o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m5.AbstractC1379b;
import m5.C1380c;

/* renamed from: e5.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1071q extends AbstractRunnableC1022C {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11757c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11758d;

    public C1071q(N0 r22, C0827o r32) {
        this.f11757c = 1;
        this.f11758d = r22;
        super(r32, 0);
    }

    @Override // e5.AbstractRunnableC1022C
    public final void b() {
        switch(this.f11757c) {
            case 0: goto L24;
            case 1: goto L22;
            default: goto L4;
        };
    L4:
        H r02 = (H) this.f11758d;
        r02.getClass();
        List r12 = new ArrayList();
    L5:
        monitor-enter(r02);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (r02.f11288c.isEmpty() == true) goto L8;
        List r22 = r02.f11288c;     // Catch: Throwable -> L11
        r02.f11288c = r12;     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
        Iterator r13 = r22.iterator();
    L17:
        if (r13.hasNext() == false) goto L19;
        ((Runnable) r13.next()).run();
        goto L17
    L19:
        r22.clear();
        r12 = r22;
        goto L5
    L8:
        r02.f11288c = null;     // Catch: Throwable -> L11
        r02.f11287b = true;     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
        return;
    L22:
        ((N0) this.f11758d).h();
        return;
    L24:
        B.O r03 = (B.O) this.f11758d;
        AbstractC1379b.c();
        C1380c r14 = ((C1076s) r03.f320d).f11776b;     // Catch: Throwable -> L34
        AbstractC1379b.a();     // Catch: Throwable -> L34
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L34
        if (((c5.j0) r03.f319c) == null) goto L40;
    L32:
        AbstractC1379b.f13436a.getClass();
        return;
    L40:
        ((AbstractC0834w) r03.f318b).k();     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        c5.j0 r15 = c5.j0.f9986f.f(th).g("Failed to call onReady.");     // Catch: Throwable -> L34
        r03.f319c = r15;     // Catch: Throwable -> L34
        ((C1076s) r03.f320d).j.i(r15);     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L37
    L39:
        throw th;
    L37:
        th = move-exception;
        th.addSuppressed(th);
        goto L39
    }

    public C1071q(N0 r22, H r32) {
        this.f11757c = 2;
        this.f11758d = r32;
        super(r22.f11352c, 0);
    }

    public C1071q(B.O r22) {
        this.f11757c = 0;
        this.f11758d = r22;
        super(((C1076s) r22.f320d).f11780f, 0);
    }
}
