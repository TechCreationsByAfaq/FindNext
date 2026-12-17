package S5;

import A.AbstractC0028w;
import L5.F;

/* loaded from: classes.dex */
public final class j extends i {

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f6799c;

    public j(Runnable r12, long r22, boolean r42) {
        super(r22, r42);
        this.f6799c = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6799c.run();
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Task[");
        Runnable r12 = this.f6799c;
        r02.append(r12.getClass().getSimpleName());
        r02.append('@');
        r02.append(F.n(r12));
        r02.append(", ");
        r02.append(this.f6797a);
        r02.append(", ");
        if (this.f6798b == false) goto L5;
        String r13 = "Blocking";
    L7:
        return AbstractC0028w.q(r02, r13, ']');
    L5:
        r13 = "Non-blocking";
        goto L7
    }
}
