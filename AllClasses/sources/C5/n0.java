package c5;

/* loaded from: classes.dex */
public final class n0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f10015a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f10016b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f10017c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f10018d;

    public n0(q0 r12, o0 r22, m0 r32, long r42) {
        this.f10018d = r12;
        this.f10015a = r22;
        this.f10016b = r32;
        this.f10017c = r42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10018d.execute(this.f10015a);
    }

    public final String toString() {
        return this.f10016b.toString() + "(scheduled in SynchronizationContext with delay of " + this.f10017c + ")";
    }
}
