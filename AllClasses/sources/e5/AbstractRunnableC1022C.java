package e5;

import c5.C0827o;
import f5.C1116c;
import java.io.IOException;

/* renamed from: e5.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC1022C implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11230a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11231b;

    public /* synthetic */ AbstractRunnableC1022C(Object r12, int r22) {
        this.f11230a = r22;
        this.f11231b = r12;
    }

    public abstract void a();

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11230a) {
            case 0: goto L14;
            default: goto L4;
        };
    L4:
        C1116c r02 = (C1116c) this.f11231b;
    L8:
        e = move-exception;
        r02.f11969d.q(e);
        return;
    L6:
        if (r02.f11974n == null) goto L11;
        a();     // Catch: Exception -> L8
        return;
    L11:
        throw new IOException("Unable to perform write due to unavailable sink.");     // Catch: Exception -> L8
    L14:
        C0827o r03 = (C0827o) this.f11231b;
        C0827o r12 = r03.a();
        b();     // Catch: Throwable -> L18
        r03.c(r12);
        return;
    L18:
        th = move-exception;
        r03.c(r12);
        throw th;
    }
}
