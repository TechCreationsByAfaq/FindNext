package com.google.android.gms.tasks;

import android.app.Activity;
import com.google.android.gms.common.api.internal.AbstractC0853m;
import com.google.android.gms.common.api.internal.InterfaceC0854n;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class zzv extends AbstractC0853m {
    private final List zza;

    private zzv(InterfaceC0854n r22) {
        super(r22);
        this.zza = new ArrayList();
        this.mLifecycleFragment.c("TaskOnStopCallback", this);
    }

    public static zzv zza(Activity r22) {
        InterfaceC0854n r23 = AbstractC0853m.getFragment(r22);
        monitor-enter(r23);
        zzv r02 = (zzv) r23.e(zzv.class, "TaskOnStopCallback");     // Catch: Throwable -> L7
        if (r02 != null) goto L9;
        r02 = new zzv(r23);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r23);     // Catch: Throwable -> L7
        return r02;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0853m
    public final void onStop() {
        List r02 = this.zza;
        monitor-enter(r02);
        Iterator r12 = this.zza.iterator();     // Catch: Throwable -> L10
    L6:
        if (r12.hasNext() == false) goto L12;
        zzq r22 = (zzq) ((WeakReference) r12.next()).get();     // Catch: Throwable -> L10
        if (r22 == null) goto L6;
        r22.zzc();     // Catch: Throwable -> L10
        goto L6
    L12:
        this.zza.clear();     // Catch: Throwable -> L10
        monitor-exit(r02);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void zzb(zzq r42) {
        List r02 = this.zza;
        monitor-enter(r02);
        this.zza.add(new WeakReference(r42));     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
