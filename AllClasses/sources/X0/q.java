package X0;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: c, reason: collision with root package name */
    public static final q f7287c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final q f7288d = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f7289a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7290b;

    static {
        f7287c = new q(2, false);
        f7288d = new q(1, true);
    }

    public q(int r12, boolean r22) {
        this.f7289a = r12;
        this.f7290b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof q) == true) goto L8;
        return false;
    L8:
        q r53 = (q) r52;
        int r12 = r53.f7289a;
        if (this.f7289a == r12) goto L11;
        return false;
    L11:
        if (this.f7290b == r53.f7290b) goto L13;
        return false;
    L13:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f7289a * 31;
        if (this.f7290b == false) goto L5;
        int r12 = 1231;
    L7:
        return r02 + r12;
    L5:
        r12 = 1237;
        goto L7
    }

    public final String toString() {
        if (equals(f7287c) == false) goto L6;
        return "TextMotion.Static";
    L6:
        if (equals(f7288d) == false) goto L8;
        return "TextMotion.Animated";
    L8:
        return "Invalid";
    }
}
