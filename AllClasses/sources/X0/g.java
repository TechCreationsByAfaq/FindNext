package X0;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: c, reason: collision with root package name */
    public static final g f7266c = null;

    /* renamed from: a, reason: collision with root package name */
    public final float f7267a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7268b;

    static {
        f7266c = new g(17, f.f7264b);
    }

    public g(int r12, float r22) {
        this.f7267a = r22;
        this.f7268b = r12;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof g) == true) goto L8;
        return false;
    L8:
        g r53 = (g) r52;
        float r12 = r53.f7267a;
        float r32 = f.f7263a;
        if (Float.compare(this.f7267a, r12) == 0) goto L11;
    L13:
        return false;
    L11:
        if (this.f7268b != r53.f7268b) goto L13;
        return true;
    }

    public final int hashCode() {
        float r02 = f.f7263a;
        return (Float.floatToIntBits(this.f7267a) * 31) + this.f7268b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("LineHeightStyle(alignment=");
        float r12 = this.f7267a;
        if (r12 != 0.0f) goto L6;
        float r13 = f.f7263a;
        String r14 = "LineHeightStyle.Alignment.Top";
    L15:
        r02.append(r14);
        r02.append(", trim=");
        int r22 = this.f7268b;
        if (r22 != 1) goto L19;
        String r15 = "LineHeightStyle.Trim.FirstLineTop";
    L27:
        r02.append(r15);
        r02.append(')');
        return r02.toString();
    L19:
        if (r22 != 16) goto L22;
        r15 = "LineHeightStyle.Trim.LastLineBottom";
        goto L27
    L22:
        if (r22 != 17) goto L24;
        r15 = "LineHeightStyle.Trim.Both";
        goto L27
    L24:
        if (r22 != 0) goto L26;
        r15 = "LineHeightStyle.Trim.None";
        goto L27
    L26:
        r15 = "Invalid";
        goto L27
    L6:
        if (r12 != f.f7263a) goto L9;
        r14 = "LineHeightStyle.Alignment.Center";
        goto L15
    L9:
        if (r12 != f.f7264b) goto L12;
        r14 = "LineHeightStyle.Alignment.Proportional";
        goto L15
    L12:
        if (r12 != f.f7265c) goto L14;
        r14 = "LineHeightStyle.Alignment.Bottom";
        goto L15
    L14:
        r14 = "LineHeightStyle.Alignment(topPercentage = " + r12 + ')';
        goto L15
    }
}
