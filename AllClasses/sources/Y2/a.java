package Y2;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;

/* loaded from: classes.dex */
public abstract class a extends AbstractCollection implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final Object[] f7446a = null;

    static {
        f7446a = new Object[0];
    }

    public abstract e a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection r12) {
        throw new UnsupportedOperationException();
    }

    public abstract int c(int r12, Object[] r22);

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public Object[] d() {
        return null;
    }

    public int e() {
        throw new UnsupportedOperationException();
    }

    public int i() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean k();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f7446a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] r42) {
        r42.getClass();
        int r02 = size();
        if (r42.length >= r02) goto L14;
        Object[] r12 = d();
        if (r12 == null) goto L9;
        return Arrays.copyOfRange(r12, i(), e(), r42.getClass());
    L9:
        if (r42.length == 0) goto L12;
        r42 = Arrays.copyOf(r42, 0);
    L12:
        r42 = Arrays.copyOf(r42, r02);
    L16:
        c(0, r42);
        return r42;
    L14:
        if (r42.length <= r02) goto L16;
        r42[r02] = null;
        goto L16
    }
}
