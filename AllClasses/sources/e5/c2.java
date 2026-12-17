package e5;

import c5.AbstractC0819g;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class c2 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0819g[] f11625a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f11626b;

    static {
        new c2(new AbstractC0819g[0]);
    }

    public c2(AbstractC0819g[] r32) {
        this.f11626b = new AtomicBoolean(false);
        this.f11625a = r32;
    }

    public final void a(long r52) {
        AbstractC0819g[] r02 = this.f11625a;
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02[r22].g(r52);
        r22 = r22 + 1;
        goto L3
    }
}
