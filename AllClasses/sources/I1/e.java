package I1;

import B.O;
import B3.C0092q;
import T3.A;
import a.AbstractC0552a;
import android.os.Build;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes.dex */
public final class e extends A {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f2937h;

    public e(f r12) {
        this.f2937h = r12;
    }

    @Override // T3.A
    public final void E(Throwable r22) {
        this.f2937h.f2938a.e(r22);
    }

    @Override // T3.A
    public final void F(C0092q r7) {
        f r02 = this.f2937h;
        r02.f2940c = r7;
        C0092q r12 = r02.f2940c;
        j r22 = r02.f2938a;
        Z3.a r32 = r22.g;
        d r23 = r22.f2952i;
        if (Build.VERSION.SDK_INT < 34) goto L5;
        Set<int[]> r42 = n.a();
    L6:
        r02.f2939b = new O(r12, r32, r23, r42);
        j r72 = r02.f2938a;
        r72.getClass();
        ArrayList r03 = new ArrayList();
        r72.f2945a.writeLock().lock();
        r72.f2947c = 1;     // Catch: Throwable -> L10
        r03.addAll(r72.f2946b);     // Catch: Throwable -> L10
        r72.f2946b.clear();     // Catch: Throwable -> L10
        r72.f2945a.writeLock().unlock();
        r72.f2948d.post(new h(r03, r72.f2947c, null));
        return;
    L10:
        th = move-exception;
        r72.f2945a.writeLock().unlock();
        throw th;
    L5:
        r42 = AbstractC0552a.I();
        goto L6
    }
}
