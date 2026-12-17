package A;

/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public float f151a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f152b;

    /* renamed from: c, reason: collision with root package name */
    public AbstractC0005b f153c;

    public k0() {
        this.f151a = 0.0f;
        this.f152b = true;
        this.f153c = null;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof k0) == true) goto L8;
        return false;
    L8:
        k0 r53 = (k0) r52;
        if (Float.compare(this.f151a, r53.f151a) == 0) goto L12;
        return false;
    L12:
        if (this.f152b == r53.f152b) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f153c, r53.f153c) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f151a) * 31;
        if (this.f152b == false) goto L5;
        int r12 = 1231;
    L6:
        int r03 = (r02 + r12) * 31;
        AbstractC0005b r13 = this.f153c;
        if (r13 != null) goto L9;
        int r14 = 0;
    L11:
        return (r03 + r14) * 31;
    L9:
        r14 = r13.hashCode();
        goto L11
    L5:
        r12 = 1237;
        goto L6
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f151a + ", fill=" + this.f152b + ", crossAxisAlignment=" + this.f153c + ", flowLayoutData=null)";
    }
}
