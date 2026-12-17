package B3;

/* renamed from: B3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0076a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f598a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0082g f599b;

    public /* synthetic */ RunnableC0076a(AbstractC0082g r12, int r22) {
        this.f598a = r22;
        this.f599b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0082g r22 = this.f599b;
        switch(this.f598a) {
            case 0: goto L8;
            default: goto L5;
        };
    L8:
        M r32 = r22.f624h;
        if (r32 != M.f564f) goto L11;
        boolean r42 = true;
    L12:
        D5.b.B(r42, "State should still be backoff but was %s", new Object[]{r32});
        r22.f624h = M.f559a;
        r22.g();
        D5.b.B(r22.d(), "Stream should have started", new Object[0]);
        return;
    L11:
        r42 = false;
        goto L12
    L5:
        if (r22.c() == false) goto L14;
        r22.f624h = M.f562d;
        return;
    }
}
