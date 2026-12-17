package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class Z extends AbstractMap {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f9208f = 0;

    /* renamed from: a, reason: collision with root package name */
    public List f9209a;

    /* renamed from: b, reason: collision with root package name */
    public Map f9210b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9211c;

    /* renamed from: d, reason: collision with root package name */
    public volatile c0 f9212d;

    /* renamed from: e, reason: collision with root package name */
    public Map f9213e;

    public static Z h() {
        Z r02 = new Z();
        r02.f9209a = Collections.emptyList();
        r02.f9210b = Collections.emptyMap();
        r02.f9213e = Collections.emptyMap();
        return r02;
    }

    public final int b(Comparable r52) {
        int r02 = this.f9209a.size();
        int r12 = r02 - 1;
        if (r12 < 0) goto L11;
        int r22 = r52.compareTo(((a0) this.f9209a.get(r12)).f9214a);
        if (r22 <= 0) goto L9;
        int r03 = r02 + 1;
    L8:
        return -r03;
    L9:
        if (r22 != 0) goto L11;
        return r12;
    L11:
        int r04 = 0;
    L12:
        if (r04 > r12) goto L19;
        int r23 = (r04 + r12) / 2;
        int r32 = r52.compareTo(((a0) this.f9209a.get(r23)).f9214a);
        if (r32 < 0) goto L15;
        if (r32 <= 0) goto L18;
        r04 = r23 + 1;
        goto L12
    L18:
        return r23;
    L15:
        r12 = r23 - 1;
        goto L12
    L19:
        r03 = r04 + 1;
        goto L8
    }

    public final void c() {
        if (this.f9211c == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        c();
        if (this.f9209a.isEmpty() == true) goto L6;
        this.f9209a.clear();
    L6:
        if (this.f9210b.isEmpty() == true) goto L9;
        this.f9210b.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object r22) {
        Comparable r23 = (Comparable) r22;
        if (b(r23) < 0) goto L5;
    L8:
        return true;
    L5:
        if (this.f9210b.containsKey(r23) == true) goto L8;
        return false;
    }

    public final Map.Entry e(int r22) {
        return (Map.Entry) this.f9209a.get(r22);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f9212d != null) goto L6;
        this.f9212d = new c0(this, 0);
    L6:
        return this.f9212d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Z) == false) goto L8;
        Z r82 = (Z) r8;
        int r12 = size();
        if (r12 == r82.size()) goto L12;
        return false;
    L12:
        int r22 = this.f9209a.size();
        if (r22 != r82.f9209a.size()) goto L15;
        int r42 = 0;
    L17:
        if (r42 >= r22) goto L22;
        if (e(r42).equals(r82.e(r42)) == false) goto L20;
        r42 = r42 + 1;
        goto L17
    L20:
        return false;
    L22:
        if (r22 != r12) goto L24;
        return true;
    L24:
        return this.f9210b.equals(r82.f9210b);
    L15:
        return ((AbstractSet) entrySet()).equals(r82.entrySet());
    L8:
        return super.equals(r8);
    }

    public final Set f() {
        if (this.f9210b.isEmpty() == false) goto L5;
        Set r02 = Collections.emptySet();
    L7:
        return r02;
    L5:
        r02 = this.f9210b.entrySet();
        goto L7
    }

    public final SortedMap g() {
        c();
        if (this.f9210b.isEmpty() == false) goto L8;
        if ((this.f9210b instanceof TreeMap) == true) goto L8;
        TreeMap r02 = new TreeMap();
        this.f9210b = r02;
        this.f9213e = r02.descendingMap();
    L8:
        return (SortedMap) this.f9210b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object r22) {
        Comparable r23 = (Comparable) r22;
        int r02 = b(r23);
        if (r02 < 0) goto L7;
        return ((a0) this.f9209a.get(r02)).f9215b;
    L7:
        return this.f9210b.get(r23);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int r02 = this.f9209a.size();
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r12 >= r02) goto L6;
        r22 = r22 + ((a0) this.f9209a.get(r12)).hashCode();
        r12 = r12 + 1;
        goto L3
    L6:
        if (this.f9210b.size() > 0) goto L8;
        return r22;
    L8:
        return r22 + this.f9210b.hashCode();
    }

    public final Object j(Comparable r52, Object r6) {
        c();
        int r02 = b(r52);
        if (r02 >= 0) goto L5;
        c();
        if (this.f9209a.isEmpty() == true) goto L9;
    L11:
        int r03 = -(r02 + 1);
        if (r03 < 16) goto L16;
        return g().put(r52, r6);
    L16:
        if (this.f9209a.size() != 16) goto L18;
        a0 r12 = (a0) this.f9209a.remove(15);
        g().put(r12.f9214a, r12.f9215b);
    L18:
        this.f9209a.add(r03, new a0(this, r52, r6));
        return null;
    L9:
        if ((this.f9209a instanceof ArrayList) == true) goto L11;
        this.f9209a = new ArrayList(16);
        goto L11
    L5:
        return ((a0) this.f9209a.get(r02)).setValue(r6);
    }

    public final Object k(int r6) {
        c();
        Object r62 = ((a0) this.f9209a.remove(r6)).f9215b;
        if (this.f9210b.isEmpty() == true) goto L5;
        Iterator r02 = g().entrySet().iterator();
        List r12 = this.f9209a;
        Map.Entry r32 = (Map.Entry) r02.next();
        r12.add(new a0(this, (Comparable) r32.getKey(), r32.getValue()));
        r02.remove();
    L5:
        return r62;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object r12, Object r22) {
        return j((Comparable) r12, r22);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object r22) {
        c();
        Comparable r23 = (Comparable) r22;
        int r02 = b(r23);
        if (r02 < 0) goto L7;
        return k(r02);
    L7:
        if (this.f9210b.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.f9210b.remove(r23);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        int r02 = this.f9209a.size();
        return this.f9210b.size() + r02;
    }
}
