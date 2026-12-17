package F3;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class h implements j {

    /* renamed from: a, reason: collision with root package name */
    public final TaskCompletionSource f2272a;

    public h(TaskCompletionSource r12) {
        this.f2272a = r12;
    }

    @Override // F3.j
    public final boolean a(G3.b r32) {
        int r12 = r32.f2731b;
        if (r12 != 3) goto L6;
    L10:
        this.f2272a.trySetResult(r32.f2730a);
        return true;
    L6:
        if (r12 == 4) goto L10;
        if (r12 == 5) goto L10;
        return false;
    }

    @Override // F3.j
    public final boolean b(Exception r12) {
        return false;
    }
}
