package com.mapbox.common.location;

import com.mapbox.common.location.LocationUpdatesReceiver;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Add missing generic type declarations: [T] */
/* loaded from: classes.dex */
public final class LocationUpdatesReceiver$CircularArray$iterator$1<T> implements Iterator<T>, C5.a {
    private final AtomicInteger index;
    final /* synthetic */ LocationUpdatesReceiver.CircularArray<T> this$0;

    public LocationUpdatesReceiver$CircularArray$iterator$1(LocationUpdatesReceiver.CircularArray<T> r22) {
        this.this$0 = r22;
        this.index = new AtomicInteger(0);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.index.get() >= this.this$0.getSize()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator
    public T next() {
        return this.this$0.get(this.index.getAndIncrement());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
