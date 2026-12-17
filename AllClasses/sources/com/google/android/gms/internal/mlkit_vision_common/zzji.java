package com.google.android.gms.internal.mlkit_vision_common;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public class zzji implements Closeable {
    private static final Map zza = null;
    private final String zzb;
    private int zzc;
    private double zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        zza = new HashMap();
    }

    private zzji(String r32) {
        this.zzg = 2147483647L;
        this.zzh = -2147483648L;
        this.zzb = r32;
    }

    private final void zza() {
        this.zzc = 0;
        this.zzd = 0.0d;
        this.zze = 0;
        this.zzg = 2147483647L;
        this.zzh = -2147483648L;
    }

    public static zzji zze(String r22) {
        zzkg.zza();
        if (zzkg.zzb() == false) goto L5;
        Map r23 = zza;
        if (r23.get("detectorTaskWithResource#run") != null) goto L10;
        r23.put("detectorTaskWithResource#run", new zzji("detectorTaskWithResource#run"));
    L10:
        return (zzji) r23.get("detectorTaskWithResource#run");
    L5:
        return zzjg.zza();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long r02 = this.zze;
        if (r02 == 0) goto L7;
        zzd(r02);
        return;
    L7:
        throw new IllegalStateException("Did you forget to call start()?");
    }

    public zzji zzb() {
        this.zze = SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }

    public void zzc(long r7) {
        long r02 = SystemClock.elapsedRealtimeNanos() / 1000;
        long r22 = this.zzf;
        if (r22 != 0) goto L5;
    L7:
        this.zzf = r02;
        this.zzc++;
        this.zzd += r7;
        this.zzg = Math.min(this.zzg, r7);
        this.zzh = Math.max(this.zzh, r7);
        if ((this.zzc % 50) != 0) goto L11;
        Locale r72 = Locale.US;
        zzkg.zza();
    L11:
        if ((this.zzc % 500) != 0) goto L14;
        zza();
        return;
    L14:
        return;
    L5:
        if ((r02 - r22) < 1000000) goto L7;
        zza();
        goto L7
    }

    public void zzd(long r52) {
        zzc((SystemClock.elapsedRealtimeNanos() / 1000) - r52);
    }

    public /* synthetic */ zzji(String r12, zzjh r22) {
        this("unusedTag");
    }
}
