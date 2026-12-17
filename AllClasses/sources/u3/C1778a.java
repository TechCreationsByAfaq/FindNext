package u3;

import c3.C0790b;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* renamed from: u3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1778a extends v0.c {
    public final synchronized Task b0() {
        monitor-enter(this);
        Task r02 = Tasks.forException(new C0790b("AppCheck is not available"));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    L6:
        th = move-exception;
        throw th;
    }
}
