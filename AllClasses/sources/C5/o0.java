package c5;

/* loaded from: classes.dex */
public final class o0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f10021a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10022b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10023c;

    public o0(Runnable r12) {
        this.f10021a = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f10022b == true) goto L6;
        this.f10023c = true;
        this.f10021a.run();
        return;
    }
}
