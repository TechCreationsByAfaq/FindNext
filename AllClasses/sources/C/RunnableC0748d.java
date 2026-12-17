package c;

/* renamed from: c.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0748d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9578a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0756l f9579b;

    public /* synthetic */ RunnableC0748d(AbstractActivityC0756l r12, int r22) {
        this.f9578a = r22;
        this.f9579b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f9578a) {
            case 0: goto L17;
            default: goto L19;
        };
    L17:
        this.f9579b.invalidateOptionsMenu();
        return;
    L19:
        AbstractActivityC0756l.f(this.f9579b);     // Catch: NullPointerException -> L7 IllegalStateException -> L12
    L21:
        return;
    L12:
        e = move-exception;
        if (kotlin.jvm.internal.l.c(e.getMessage(), "Can not perform this action after onSaveInstanceState") == false) goto L16;
        return;
    L16:
        throw e;
    L7:
        e = move-exception;
        if (kotlin.jvm.internal.l.c(e.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference") == true) goto L22;
        throw e;
    }
}
