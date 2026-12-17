package com.google.android.gms.internal.mlkit_code_scanner;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.C0884t;
import com.google.android.gms.common.internal.C0887w;
import com.google.android.gms.common.internal.C0889y;
import com.google.android.gms.common.internal.InterfaceC0888x;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import z2.C1987b;

/* loaded from: classes.dex */
public final class zzoa {
    private final InterfaceC0888x zza;
    private final AtomicLong zzb;

    public zzoa(Context r9, String r10) {
        this.zzb = new AtomicLong(-1);
        C0889y r6 = new C0889y("mlkit:vision");
        l r7 = l.f10309c;
        this.zza = new C1987b(r9, null, C1987b.f17134a, r6, r7);
    }

    public static zzoa zza(Context r22) {
        return new zzoa(r22, "mlkit:vision");
    }

    public final /* synthetic */ void zzb(long r12, Exception r32) {
        this.zzb.set(r12);
    }

    public final synchronized void zzc(int r20, int r21, long r22, long r24) {
        monitor-enter(this);
        final long r23 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L15
        if (this.zzb.get() != (-1)) goto L9;
    L12:
        InterfaceC0888x r42 = this.zza;     // Catch: Throwable -> L15
        C1987b r43 = (C1987b) r42;     // Catch: Throwable -> L15
        r43.c(new C0887w(0, Arrays.asList(new C0884t[]{new C0884t(24323, r21, 0, r22, r24, null, null, 0, -1)}))).addOnFailureListener(new zznz(this, r23));     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L9:
        if ((r23 - this.zzb.get()) > TimeUnit.MINUTES.toMillis(30)) goto L12;
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }
}
