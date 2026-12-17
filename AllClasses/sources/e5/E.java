package e5;

import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class E implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11241a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N0 f11242b;

    public /* synthetic */ E(N0 r12, int r22) {
        this.f11241a = r22;
        this.f11242b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11241a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        N0 r02 = this.f11242b;
        LinkedHashSet r12 = r02.f11361n.g.f11410E;
        if (r12 == null) goto L14;
        r12.remove(r02);
        O0 r03 = r02.f11361n;
        if (r03.g.f11410E.isEmpty() == false) goto L15;
        R0 r13 = r03.g;
        r13.f11431c0.c(r13.f11411F, false);
        R0 r14 = r03.g;
        r14.f11410E = null;
        if (r14.f11415J.get() == false) goto L16;
        r03.g.f11414I.H(R0.f11401j0);
        return;
    L16:
        return;
    L15:
        return;
    L14:
        return;
    L12:
        this.f11242b.f11355f.b();
    }
}
