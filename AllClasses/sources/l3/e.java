package l3;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13096a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f13097b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f13098c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2.f f13099d;

    public /* synthetic */ e(g r12, Runnable r22, C2.f r32, int r42) {
        this.f13096a = r42;
        this.f13097b = r12;
        this.f13098c = r22;
        this.f13099d = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f13096a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        g r02 = this.f13097b;
        final C2.f r22 = this.f13099d;
        final Runnable r32 = this.f13098c;
        final int r42 = 1;
        Runnable r12 = new RunnableC1301c(r32, r22, r42);
        r02.f13104a.execute(r12);
        return;
    L6:
        g r03 = this.f13097b;
        final C2.f r23 = this.f13099d;
        final Runnable r33 = this.f13098c;
        final int r43 = 2;
        Runnable r13 = new RunnableC1301c(r33, r23, r43);
        r03.f13104a.execute(r13);
        return;
    L8:
        g r04 = this.f13097b;
        final C2.f r24 = this.f13099d;
        final Runnable r34 = this.f13098c;
        final int r44 = 0;
        Runnable r14 = new RunnableC1301c(r34, r24, r44);
        r04.f13104a.execute(r14);
    }
}
