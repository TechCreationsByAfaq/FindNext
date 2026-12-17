package N5;

/* loaded from: classes.dex */
public final class h extends i {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f4333a;

    public h(Throwable r12) {
        this.f4333a = r12;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof h) == false) goto L7;
        Throwable r23 = ((h) r22).f4333a;
        if (kotlin.jvm.internal.l.c(this.f4333a, r23) == false) goto L7;
        return true;
    L7:
        return false;
    }

    public final int hashCode() {
        Throwable r02 = this.f4333a;
        if (r02 != null) goto L7;
        return 0;
    L7:
        return r02.hashCode();
    }

    @Override // N5.i
    public final String toString() {
        return "Closed(" + this.f4333a + ')';
    }
}
