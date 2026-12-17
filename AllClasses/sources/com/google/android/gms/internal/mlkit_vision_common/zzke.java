package com.google.android.gms.internal.mlkit_vision_common;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class zzke {
    public static void zza(zzjt r02, int r12, int r22, long r32, int r52, int r6, int r7, int r8) {
        r02.zzb(zzc(r12, r22, r32, r52, r6, r7, r8), zzgz.zzbu);
    }

    public static void zzb(zzjt r02, int r12, int r22, long r32, int r52, int r6, int r7, int r8) {
        r02.zzb(zzc(r12, r22, r32, r52, r6, r7, r8), zzgz.zzbT);
    }

    private static zzkd zzc(int r12, int r13, long r14, int r16, int r17, int r18, int r19) {
        return new zzkd(r12, r13, r18, r16, r17, SystemClock.elapsedRealtime() - r14, r19);
    }
}
