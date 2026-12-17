package c3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import r.C1595d;

/* renamed from: c3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0793e extends BroadcastReceiver {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference f9834b = null;

    /* renamed from: a, reason: collision with root package name */
    public final Context f9835a;

    static {
        f9834b = new AtomicReference();
    }

    public C0793e(Context r12) {
        this.f9835a = r12;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r22, Intent r32) {
        Object r23 = C0794f.j;
        monitor-enter(r23);
        Iterator r33 = ((C1595d) C0794f.f9836k.values()).iterator();     // Catch: Throwable -> L8
    L6:
        if (r33.hasNext() == false) goto L10;
        ((C0794f) r33.next()).f();     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r23);     // Catch: Throwable -> L8
        this.f9835a.unregisterReceiver(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
