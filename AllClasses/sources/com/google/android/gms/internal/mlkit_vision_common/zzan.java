package com.google.android.gms.internal.mlkit_vision_common;

import p3.b;
import p3.c;
import p3.g;

/* loaded from: classes.dex */
final class zzan implements g {
    private boolean zza;
    private boolean zzb;
    private c zzc;
    private final zzaj zzd;

    public zzan(zzaj r22) {
        this.zza = false;
        this.zzb = false;
        this.zzd = r22;
    }

    private final void zzb() {
        if (this.zza == true) goto L7;
        this.zza = true;
        return;
    L7:
        throw new b("Cannot encode a second value in the ValueEncoderContext");
    }

    public final g add(double r42) {
        zzb();
        this.zzd.zza(this.zzc, r42, this.zzb);
        return this;
    }

    public final void zza(c r22, boolean r32) {
        this.zza = false;
        this.zzc = r22;
        this.zzb = r32;
    }

    public final g add(float r42) {
        zzb();
        this.zzd.zzb(this.zzc, r42, this.zzb);
        return this;
    }

    public final g add(int r42) {
        zzb();
        this.zzd.zzd(this.zzc, r42, this.zzb);
        return this;
    }

    public final g add(long r42) {
        zzb();
        this.zzd.zze(this.zzc, r42, this.zzb);
        return this;
    }

    @Override // p3.g
    public final g add(String r42) {
        zzb();
        this.zzd.zzc(this.zzc, r42, this.zzb);
        return this;
    }

    @Override // p3.g
    public final g add(boolean r42) {
        zzb();
        zzaj r02 = this.zzd;
        c r12 = this.zzc;
        boolean r22 = this.zzb;
        r02.zzd(r12, r42 ? 1 : 0, r22);
        return this;
    }

    public final g add(byte[] r42) {
        zzb();
        this.zzd.zzc(this.zzc, r42, this.zzb);
        return this;
    }
}
