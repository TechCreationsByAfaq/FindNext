package L5;

/* loaded from: classes.dex */
public final class V extends X {

    /* renamed from: c, reason: collision with root package name */
    public final C0309n f3570c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Z f3571d;

    public V(Z r12, long r22, C0309n r42) {
        this.f3571d = r12;
        super(r22);
        this.f3570c = r42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3570c.C(this.f3571d);
    }

    @Override // L5.X
    public final String toString() {
        return super.toString() + this.f3570c;
    }
}
