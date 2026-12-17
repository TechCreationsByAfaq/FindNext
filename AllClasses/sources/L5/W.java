package L5;

/* loaded from: classes.dex */
public final class W extends X {

    /* renamed from: c, reason: collision with root package name */
    public final I0 f3572c;

    public W(long r12, I0 r32) {
        super(r12);
        this.f3572c = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3572c.run();
    }

    @Override // L5.X
    public final String toString() {
        return super.toString() + this.f3572c;
    }
}
