package o5;

import java.io.Serializable;

/* renamed from: o5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1509i implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f14128a;

    public C1509i(Throwable r22) {
        kotlin.jvm.internal.l.g(r22, "exception");
        this.f14128a = r22;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof C1509i) == false) goto L7;
        Throwable r23 = ((C1509i) r22).f14128a;
        if (kotlin.jvm.internal.l.c(this.f14128a, r23) == false) goto L7;
        return true;
    L7:
        return false;
    }

    public final int hashCode() {
        return this.f14128a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f14128a + ')';
    }
}
