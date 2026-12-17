package O5;

import java.util.concurrent.atomic.AtomicReference;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public final class T extends P5.d {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f4679a;

    public T() {
        this.f4679a = new AtomicReference(null);
    }

    @Override // P5.d
    public final boolean a(P5.b r22) {
        S r23 = (S) r22;
        AtomicReference r24 = this.f4679a;
        if (r24.get() == null) goto L5;
        return false;
    L5:
        r24.set(H.f4649b);
        return true;
    }

    @Override // P5.d
    public final InterfaceC1690d[] b(P5.b r22) {
        S r23 = (S) r22;
        this.f4679a.set(null);
        return P5.c.f5607a;
    }
}
