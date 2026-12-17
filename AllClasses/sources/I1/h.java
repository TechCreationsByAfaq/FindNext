package I1;

import T3.A;
import com.google.android.gms.common.api.internal.I;
import e5.C1028b1;
import e5.N0;
import java.util.ArrayList;
import java.util.List;
import m5.AbstractC1379b;
import m5.C1378a;

/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2941a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2942b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2943c;

    public /* synthetic */ h(Object r12, int r22, int r32) {
        this.f2941a = r32;
        this.f2943c = r12;
        this.f2942b = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f2941a) {
            case 0: goto L29;
            case 1: goto L27;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        ((N0) this.f2943c).f11355f.c(this.f2942b);
        return;
    L6:
        f5.j r02 = (f5.j) this.f2943c;
        AbstractC1379b.c();     // Catch: Throwable -> L24
        C1378a r12 = AbstractC1379b.f13436a;     // Catch: Throwable -> L18
        r12.getClass();     // Catch: Throwable -> L18
        C1028b1 r22 = r02.f11575a;     // Catch: Throwable -> L18
        int r32 = this.f2942b;     // Catch: Throwable -> L18
        r22.getClass();     // Catch: Throwable -> L18
        if (r32 <= 0) goto L11;
        boolean r42 = true;
    L12:
        v0.c.p("numMessages must be > 0", r42);     // Catch: Throwable -> L18
        if (r22.c() == true) goto L16;
        r22.f11601r += r32;
        r22.b();     // Catch: Throwable -> L18
    L16:
        r12.getClass();     // Catch: Throwable -> L24
        return;
    L11:
        r42 = false;
    L18:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L21
    L23:
        throw th;     // Catch: Throwable -> L24
    L21:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        r02.n(th);
        return;
    L27:
        ((I) this.f2943c).i(this.f2942b);
        return;
    L29:
        ArrayList r03 = (ArrayList) this.f2943c;
        int r13 = r03.size();
        int r43 = 0;
        if (this.f2942b == 1) goto L33;
    L31:
        if (r43 >= r13) goto L35;
        ((g) r03.get(r43)).a();
        r43 = r43 + 1;
        goto L31
    L35:
        return;
    L33:
        if (r43 >= r13) goto L44;
        ((g) r03.get(r43)).b();
        r43 = r43 + 1;
        goto L33
    }

    public h(List r12, int r22, Throwable r32) {
        this.f2941a = 0;
        A.q(r12, "initCallbacks cannot be null");
        this.f2943c = new ArrayList(r12);
        this.f2942b = r22;
    }
}
