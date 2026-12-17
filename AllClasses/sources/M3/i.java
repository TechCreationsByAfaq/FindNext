package M3;

import com.google.android.gms.common.api.internal.InterfaceC0843c;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class i implements InterfaceC0843c {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReference f4053a = null;

    static {
        f4053a = new AtomicReference();
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0843c
    public final void a(boolean r42) {
        Random r02 = j.j;
        monitor-enter(j.class);
        Iterator r12 = j.f4054k.values().iterator();     // Catch: Throwable -> L9
    L5:
        if (r12.hasNext() == false) goto L11;
        ((b) r12.next()).b(r42);     // Catch: Throwable -> L9
        goto L5
    L11:
        monitor-exit(j.class);
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
