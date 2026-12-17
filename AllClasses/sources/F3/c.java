package F3;

import I.v;
import c3.C0794f;
import java.io.IOException;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2257a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f2258b;

    public /* synthetic */ c(d r12, int r22) {
        this.f2257a = r22;
        this.f2258b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f2257a) {
            case 0: goto L51;
            case 1: goto L49;
            default: goto L4;
        };
    L4:
        d r02 = this.f2258b;
        r02.getClass();
        Object r12 = d.f2259m;
        monitor-enter(r12);
        C0794f r22 = r02.f2260a;     // Catch: Throwable -> L10
        r22.a();     // Catch: Throwable -> L10
        v r23 = v.h(r22.f9837a);     // Catch: Throwable -> L10
        G3.b r32 = r02.f2262c.R();     // Catch: Throwable -> L43
        if (r23 == null) goto L12;
        r23.S();     // Catch: Throwable -> L10
    L12:
        monitor-exit(r12);     // Catch: Throwable -> L10
        int r13 = r32.f2731b;     // Catch: f -> L26
        boolean r24 = false;
        if (r13 != 5) goto L16;
        boolean r6 = true;
    L17:
        if (r6 == false) goto L19;
    L28:
        G3.b r14 = r02.i(r32);     // Catch: f -> L26
    L29:
        r02.f(r14);
        r02.m(r32, r14);
        if (r14.f2731b != 4) goto L32;
        r02.l(r14.f2730a);
    L32:
        int r25 = r14.f2731b;
        if (r25 != 5) goto L36;
        r02.j(new f());
        return;
    L36:
        if (r25 == 2) goto L40;
        if (r25 == 1) goto L40;
        r02.k(r14);
        return;
    L40:
        r02.j(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
        return;
    L19:
        if (r13 != 3) goto L21;
        r24 = true;
    L21:
        if (r24 == true) goto L28;
        if (r02.f2263d.a(r32) == false) goto L57;
        r14 = r02.c(r32);     // Catch: f -> L26
        goto L29
    L57:
        return;
    L16:
        r6 = false;
    L26:
        e = move-exception;
        r02.j(e);
        return;
    L43:
        th = move-exception;
        if (r23 == null) goto L46;
        r23.S();     // Catch: Throwable -> L10
    L46:
        throw th;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L49:
        this.f2258b.b();
        return;
    L51:
        this.f2258b.b();
    }
}
