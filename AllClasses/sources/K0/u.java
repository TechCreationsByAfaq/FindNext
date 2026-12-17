package K0;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f3428a;

    /* renamed from: b, reason: collision with root package name */
    public final B5.e f3429b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3430c;

    public u(String r12, B5.e r22) {
        this.f3428a = r12;
        this.f3429b = r22;
    }

    public final void a(j r12, Object r22) {
        r12.k(this, r22);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f3428a;
    }

    public /* synthetic */ u(String r22) {
        this(r22, q.f3393r);
    }

    public u(String r12, boolean r22, B5.e r32) {
        this(r12, r32);
        this.f3430c = r22;
    }
}
