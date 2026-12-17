package com.google.android.recaptcha.internal;

import S0.r;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class zzjh {
    private boolean zza;
    private long zzb;
    private long zzc;

    public zzjh() {
    }

    public static zzjh zzb() {
        zzjh r02 = new zzjh();
        r02.zze();
        return r02;
    }

    public static zzjh zzc() {
        return new zzjh();
    }

    private final long zzg() {
        if (this.zza == false) goto L6;
        return (System.nanoTime() - this.zzc) + this.zzb;
    L6:
        return this.zzb;
    }

    public final String toString() {
        long r02 = zzg();
        TimeUnit r22 = TimeUnit.DAYS;
        TimeUnit r32 = TimeUnit.NANOSECONDS;
        if (r22.convert(r02, r32) > 0) goto L21;
        r22 = TimeUnit.HOURS;
        if (r22.convert(r02, r32) > 0) goto L21;
        r22 = TimeUnit.MINUTES;
        if (r22.convert(r02, r32) > 0) goto L21;
        r22 = TimeUnit.SECONDS;
        if (r22.convert(r02, r32) > 0) goto L21;
        r22 = TimeUnit.MILLISECONDS;
        if (r22.convert(r02, r32) > 0) goto L21;
        r22 = TimeUnit.MICROSECONDS;
        if (r22.convert(r02, r32) > 0) goto L21;
        r22 = r32;
    L21:
        String r03 = String.format(Locale.ROOT, "%.4g", new Object[]{Double.valueOf(r02 / r32.convert(1, r22))});
        switch(zzjg.zza[r22.ordinal()]) {
            case 1: goto L31;
            case 2: goto L30;
            case 3: goto L29;
            case 4: goto L28;
            case 5: goto L27;
            case 6: goto L26;
            case 7: goto L25;
            default: goto L24;
        };
    L25:
        String r12 = "d";
    L33:
        return r.r(r03, " ", r12);
    L26:
        r12 = "h";
        goto L33
    L27:
        r12 = "min";
        goto L33
    L28:
        r12 = "s";
        goto L33
    L29:
        r12 = "ms";
        goto L33
    L30:
        r12 = "μs";
        goto L33
    L31:
        r12 = "ns";
        goto L33
    L24:
        throw new AssertionError();
    }

    public final long zza(TimeUnit r42) {
        return r42.convert(zzg(), TimeUnit.NANOSECONDS);
    }

    public final zzjh zzd() {
        this.zzb = 0;
        this.zza = false;
        return this;
    }

    public final zzjh zze() {
        zzjf.zze(!this.zza, "This stopwatch is already running.");
        this.zza = true;
        this.zzc = System.nanoTime();
        return this;
    }

    public final zzjh zzf() {
        long r02 = System.nanoTime();
        zzjf.zze(this.zza, "This stopwatch is already stopped.");
        this.zza = false;
        long r22 = this.zzb;
        this.zzb = (r02 - this.zzc) + r22;
        return this;
    }
}
