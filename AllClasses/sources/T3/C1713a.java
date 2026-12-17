package t3;

import com.google.protobuf.AbstractC0911k;

/* renamed from: t3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1713a implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0911k f15537a;

    public C1713a(AbstractC0911k r12) {
        this.f15537a = r12;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r22) {
        return C3.v.c(this.f15537a, ((C1713a) r22).f15537a);
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof C1713a) == false) goto L7;
        AbstractC0911k r23 = ((C1713a) r22).f15537a;
        if (this.f15537a.equals(r23) == false) goto L7;
        return true;
    L7:
        return false;
    }

    public final int hashCode() {
        return this.f15537a.hashCode();
    }

    public final String toString() {
        return "Blob { bytes=" + C3.v.h(this.f15537a) + " }";
    }
}
