package com.google.protobuf;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class F0 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public Iterator f10717a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10717a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f10717a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
