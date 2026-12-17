package V2;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class C extends A {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f7095l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ A f7096m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ e f7097n;

    public C(e r12, TaskCompletionSource r22, TaskCompletionSource r32, A r42) {
        this.f7097n = r12;
        this.f7095l = r32;
        this.f7096m = r42;
        super(r22);
    }

    @Override // V2.A
    public final void b() {
        Object r02 = this.f7097n.f7111f;
        monitor-enter(r02);
        e r12 = this.f7097n;     // Catch: Throwable -> L7
        TaskCompletionSource r22 = this.f7095l;     // Catch: Throwable -> L7
        r12.f7110e.add(r22);     // Catch: Throwable -> L7
        r22.getTask().addOnCompleteListener(new I.v(26, r12, r22));     // Catch: Throwable -> L7
        if (this.f7097n.f7115l.getAndIncrement() <= 0) goto L9;
        this.f7097n.f7107b.b("Already connected to the service.", new Object[0]);     // Catch: Throwable -> L7
    L9:
        e.b(this.f7097n, this.f7096m);     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
