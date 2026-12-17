package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0663d implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public int f9227a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9228b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0666g f9229c;

    public C0663d(C0666g r22) {
        this.f9229c = r22;
        this.f9227a = 0;
        this.f9228b = r22.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f9227a >= this.f9228b) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int r02 = this.f9227a;
        if (r02 >= this.f9228b) goto L7;
        this.f9227a = r02 + 1;
        return Byte.valueOf(this.f9229c.k(r02));
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
