package M0;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final v f3792a;

    /* renamed from: b, reason: collision with root package name */
    public final u f3793b;

    public w(v r12, u r22) {
        this.f3792a = r12;
        this.f3793b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof w) == true) goto L8;
        return false;
    L8:
        w r53 = (w) r52;
        u r12 = r53.f3793b;
        if (kotlin.jvm.internal.l.c(this.f3793b, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f3792a, r53.f3792a) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = 0;
        v r12 = this.f3792a;
        if (r12 == null) goto L5;
        int r13 = r12.hashCode();
    L6:
        int r14 = r13 * 31;
        u r22 = this.f3793b;
        if (r22 == null) goto L10;
        r02 = r22.hashCode();
    L10:
        return r14 + r02;
    L5:
        r13 = 0;
        goto L6
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f3792a + ", paragraphSyle=" + this.f3793b + ')';
    }
}
