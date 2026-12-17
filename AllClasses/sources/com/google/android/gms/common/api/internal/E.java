package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class E implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10180a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10181b;

    public E(E r12, TaskCompletionSource r22) {
        this.f10181b = r12;
        this.f10180a = r22;
    }

    public void a(Status r52, boolean r6) {
        Map r02 = (Map) this.f10180a;
        monitor-enter(r02);
        HashMap r12 = new HashMap((Map) this.f10180a);     // Catch: Throwable -> L30
        monitor-exit(r02);     // Catch: Throwable -> L30
        Map r22 = (Map) this.f10181b;
        monitor-enter(r22);
        HashMap r03 = new HashMap((Map) this.f10181b);     // Catch: Throwable -> L27
        monitor-exit(r22);     // Catch: Throwable -> L27
        Iterator r13 = r12.entrySet().iterator();
    L12:
        if (r13.hasNext() == false) goto L18;
        Map.Entry r23 = (Map.Entry) r13.next();
        if (r6 == true) goto L17;
        if (((Boolean) r23.getValue()).booleanValue() == false) goto L12;
    L17:
        ((BasePendingResult) r23.getKey()).forceFailureUnlessReady(r52);
        goto L12
    L18:
        Iterator r04 = r03.entrySet().iterator();
    L20:
        if (r04.hasNext() == false) goto L26;
        Map.Entry r14 = (Map.Entry) r04.next();
        if (r6 == true) goto L25;
        if (((Boolean) r14.getValue()).booleanValue() == false) goto L20;
    L25:
        ((TaskCompletionSource) r14.getKey()).trySetException(new com.google.android.gms.common.api.j(r52));
        goto L20
    L26:
        return;
    L27:
        th = move-exception;
        throw th;
    L30:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task r22) {
        ((Map) ((E) this.f10181b).f10181b).remove((TaskCompletionSource) this.f10180a);
    }

    public E() {
        this.f10180a = Collections.synchronizedMap(new WeakHashMap());
        this.f10181b = Collections.synchronizedMap(new WeakHashMap());
    }
}
