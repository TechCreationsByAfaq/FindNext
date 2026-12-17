package S;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f6358a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6359b;

    public L(Integer r12, Object r22) {
        this.f6358a = r12;
        this.f6359b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof L) == true) goto L8;
        return false;
    L8:
        L r53 = (L) r52;
        Integer r12 = r53.f6358a;
        if (this.f6358a.equals(r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f6359b, r53.f6359b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f6358a.hashCode() * 31;
        Object r12 = this.f6359b;
        if ((r12 instanceof Enum) == false) goto L5;
        int r13 = ((Enum) r12).ordinal();
    L9:
        return r13 + r02;
    L5:
        if (r12 == null) goto L7;
        r13 = r12.hashCode();
        goto L9
    L7:
        r13 = 0;
        goto L9
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f6358a + ", right=" + this.f6359b + ')';
    }
}
