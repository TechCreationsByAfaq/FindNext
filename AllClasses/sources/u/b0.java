package u;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f15694a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f15695b;

    public b0(Object r12, Object r22) {
        this.f15694a = r12;
        this.f15695b = r22;
    }

    public final boolean a(Object r22, Object r32) {
        if (r22.equals(this.f15694a) == true) goto L5;
    L7:
        return false;
    L5:
        if (r32.equals(this.f15695b) == false) goto L7;
        return true;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof b0) == false) goto L9;
        b0 r33 = (b0) r32;
        Object r02 = r33.f15694a;
        if (kotlin.jvm.internal.l.c(this.f15694a, r02) == false) goto L9;
        Object r34 = r33.f15695b;
        if (kotlin.jvm.internal.l.c(this.f15695b, r34) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        int r02 = 0;
        Object r12 = this.f15694a;
        if (r12 == null) goto L5;
        int r13 = r12.hashCode();
    L6:
        int r14 = r13 * 31;
        Object r22 = this.f15695b;
        if (r22 == null) goto L10;
        r02 = r22.hashCode();
    L10:
        return r14 + r02;
    L5:
        r13 = 0;
        goto L6
    }
}
