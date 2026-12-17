package p5;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: p5.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1554t implements Map, Serializable, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1554t f14915a = null;

    static {
        f14915a = new C1554t();
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object r12) {
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object r32) {
        if ((r32 instanceof Void) == true) goto L5;
        return false;
    L5:
        kotlin.jvm.internal.l.g((Void) r32, "value");
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return C1555u.f14916a;
    }

    @Override // java.util.Map
    public final boolean equals(Object r22) {
        if ((r22 instanceof Map) == true) goto L5;
    L7:
        return false;
    L5:
        if (((Map) r22).isEmpty() == false) goto L7;
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object r12) {
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return C1555u.f14916a;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object r12, Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return 0;
    }

    public final String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return C1553s.f14914a;
    }
}
