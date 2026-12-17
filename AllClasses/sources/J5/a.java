package J5;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a implements i {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f3128a;

    public a(i r22) {
        this.f3128a = new AtomicReference(r22);
    }

    @Override // J5.i
    public final Iterator iterator() {
        i r02 = (i) this.f3128a.getAndSet(null);
        if (r02 == null) goto L7;
        return r02.iterator();
    L7:
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
