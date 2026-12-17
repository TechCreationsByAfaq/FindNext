package J5;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class q implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f3155a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f3156b;

    public q(g r12) {
        this.f3156b = r12;
        this.f3155a = ((i) r12.f3140b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3155a.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // java.util.Iterator
    public final Object next() {
        return ((kotlin.jvm.internal.m) this.f3156b.f3141c).invoke(this.f3155a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
