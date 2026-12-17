package com.google.android.gms.internal.location;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class zzfd {
    public static boolean zza(CountDownLatch r32, long r42, TimeUnit r6) {
        boolean r02 = false;
        long r43 = r6.toNanos(30);     // Catch: Throwable -> L9
        long r12 = System.nanoTime() + r43;
    L17:
        boolean r33 = r32.await(r43, TimeUnit.NANOSECONDS);     // Catch: Throwable -> L9 InterruptedException -> L11
    L6:
        if (r02 == false) goto L8;
        Thread.currentThread().interrupt();
    L8:
        return r33;
    L11:
        r02 = true;
        r43 = r12 - System.nanoTime();
    L9:
        th = move-exception;
        if (r02 == false) goto L16;
        Thread.currentThread().interrupt();
    L16:
        throw th;
    }
}
