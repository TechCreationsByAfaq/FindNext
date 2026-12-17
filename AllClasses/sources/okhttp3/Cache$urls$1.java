package okhttp3;

import C5.a;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Cache$urls$1 implements Iterator<String>, a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f14150a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        this.f14150a = false;
        throw null;
    }

    @Override // java.util.Iterator
    public final String next() {
        this.f14150a = false;
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f14150a == true) goto L7;
        throw new IllegalStateException("remove() before next()");
    L7:
        throw null;
    }
}
