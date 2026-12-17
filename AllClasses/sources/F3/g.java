package F3;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class g implements j {

    /* renamed from: a, reason: collision with root package name */
    public final k f2270a;

    /* renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f2271b;

    public g(k r12, TaskCompletionSource r22) {
        this.f2270a = r12;
        this.f2271b = r22;
    }

    @Override // F3.j
    public final boolean a(G3.b r8) {
        if (r8.f2731b == 4) goto L5;
        return false;
    L5:
        if (this.f2270a.a(r8) == true) goto L14;
        String r22 = r8.f2732c;
        if (r22 == null) goto L11;
        a r02 = new a(r22, r8.f2734e, r8.f2735f);
        this.f2271b.setResult(r02);
        return true;
    L11:
        throw new NullPointerException("Null token");
    L14:
        return false;
    }

    @Override // F3.j
    public final boolean b(Exception r22) {
        this.f2271b.trySetException(r22);
        return true;
    }
}
