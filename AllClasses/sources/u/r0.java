package u;

/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final r f15816a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1772z f15817b;

    public r0(r r12, InterfaceC1772z r22) {
        this.f15816a = r12;
        this.f15817b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof r0) == true) goto L8;
        return false;
    L8:
        r0 r53 = (r0) r52;
        r r12 = r53.f15816a;
        if (kotlin.jvm.internal.l.c(this.f15816a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f15817b, r53.f15817b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f15816a.hashCode() * 31;
        return (this.f15817b.hashCode() + r02) * 31;
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f15816a + ", easing=" + this.f15817b + ", arcMode=ArcMode(value=0))";
    }
}
