package e5;

/* renamed from: e5.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1060m0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1066o0 f11732a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f11733b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1077s0 f11734c;

    public RunnableC1060m0(C1077s0 r12, C1066o0 r22, boolean r32) {
        this.f11734c = r12;
        this.f11732a = r22;
        this.f11733b = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11734c.f11806t.c(this.f11732a, this.f11733b);
    }
}
