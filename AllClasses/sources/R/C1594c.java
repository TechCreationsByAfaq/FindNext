package r;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: r.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1594c implements Iterator, Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public int f15017a;

    /* renamed from: b, reason: collision with root package name */
    public int f15018b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15019c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1596e f15020d;

    public C1594c(C1596e r12) {
        this.f15020d = r12;
        this.f15017a = r12.f15007c - 1;
        this.f15018b = -1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object r52) {
        if (this.f15019c == false) goto L14;
        if ((r52 instanceof Map.Entry) == true) goto L7;
        return false;
    L7:
        Map.Entry r53 = (Map.Entry) r52;
        Object r02 = r53.getKey();
        int r22 = this.f15018b;
        C1596e r32 = this.f15020d;
        if (kotlin.jvm.internal.l.c(r02, r32.g(r22)) == true) goto L10;
        return false;
    L10:
        if (kotlin.jvm.internal.l.c(r53.getValue(), r32.k(this.f15018b)) == false) goto L16;
        return true;
    L16:
        return false;
    L14:
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f15019c == false) goto L7;
        return this.f15020d.g(this.f15018b);
    L7:
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f15019c == false) goto L7;
        return this.f15020d.k(this.f15018b);
    L7:
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f15018b >= this.f15017a) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (this.f15019c == false) goto L14;
        int r02 = this.f15018b;
        C1596e r12 = this.f15020d;
        Object r03 = r12.g(r02);
        Object r13 = r12.k(this.f15018b);
        int r22 = 0;
        if (r03 != null) goto L7;
        int r04 = 0;
    L8:
        if (r13 == null) goto L12;
        r22 = r13.hashCode();
    L12:
        return r04 ^ r22;
    L7:
        r04 = r03.hashCode();
        goto L8
    L14:
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        this.f15018b++;
        this.f15019c = true;
        return this;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f15019c == false) goto L7;
        this.f15020d.h(this.f15018b);
        this.f15018b--;
        this.f15017a--;
        this.f15019c = false;
        return;
    L7:
        throw new IllegalStateException();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r32) {
        if (this.f15019c == false) goto L7;
        return this.f15020d.j(this.f15018b, r32);
    L7:
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
