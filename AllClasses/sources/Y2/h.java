package Y2;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class h extends q {

    /* renamed from: a, reason: collision with root package name */
    public boolean f7463a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7464b;

    public h(Object r12) {
        this.f7464b = r12;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f7463a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f7463a == true) goto L7;
        this.f7463a = true;
        return this.f7464b;
    L7:
        throw new NoSuchElementException();
    }
}
