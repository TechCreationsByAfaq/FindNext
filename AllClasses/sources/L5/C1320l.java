package l5;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: l5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1320l implements Map {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f13217a;

    public C1320l() {
        this.f13217a = new HashMap();
    }

    public final double b() {
        HashMap r02 = this.f13217a;
        if (r02.isEmpty() == false) goto L6;
        return 0.0d;
    L6:
        Iterator r03 = r02.values().iterator();
        int r12 = 0;
        int r22 = 0;
    L8:
        if (r03.hasNext() == false) goto L13;
        r22 = r22 + 1;
        if (((C1319k) r03.next()).d() == false) goto L8;
        r12 = r12 + 1;
        goto L8
    L13:
        return (r12 / r22) * 100.0d;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f13217a.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object r22) {
        return this.f13217a.containsKey(r22);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object r22) {
        return this.f13217a.containsValue(r22);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f13217a.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object r22) {
        if (r22 != this) goto L4;
    L7:
        return true;
    L4:
        if (this.f13217a.equals(r22) == true) goto L7;
        return false;
    }

    @Override // java.util.Map
    public final Object get(Object r22) {
        return this.f13217a.get(r22);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f13217a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f13217a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f13217a.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object r22, Object r32) {
        return this.f13217a.put(r22, r32);
    }

    @Override // java.util.Map
    public final void putAll(Map r22) {
        this.f13217a.putAll(r22);
    }

    @Override // java.util.Map
    public final Object remove(Object r22) {
        return this.f13217a.remove(r22);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f13217a.size();
    }

    public final String toString() {
        return this.f13217a.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f13217a.values();
    }
}
