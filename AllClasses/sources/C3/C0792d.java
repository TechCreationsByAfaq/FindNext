package c3;

import android.util.Log;
import com.google.android.gms.common.api.internal.InterfaceC0843c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: c3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0792d implements InterfaceC0843c {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReference f9833a = null;

    static {
        f9833a = new AtomicReference();
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0843c
    public final void a(boolean r6) {
        Object r02 = C0794f.j;
        monitor-enter(r02);
        Iterator r12 = new ArrayList(C0794f.f9836k.values()).iterator();     // Catch: Throwable -> L16
    L6:
        if (r12.hasNext() == false) goto L18;
        C0794f r22 = (C0794f) r12.next();     // Catch: Throwable -> L16
        if (r22.f9841e.get() == false) goto L6;
        Log.d("FirebaseApp", "Notifying background state change listeners.");     // Catch: Throwable -> L16
        Iterator r23 = r22.f9843h.iterator();     // Catch: Throwable -> L16
    L11:
        if (r23.hasNext() == false) goto L6;
        C0794f r32 = ((C0791c) r23.next()).f9832a;     // Catch: Throwable -> L16
        if (r6 == false) goto L14;
        r32.getClass();     // Catch: Throwable -> L16
        goto L11
    L14:
        ((D3.e) r32.g.get()).a();     // Catch: Throwable -> L16
        goto L11
    L18:
        monitor-exit(r02);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }
}
