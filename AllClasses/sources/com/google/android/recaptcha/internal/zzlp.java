package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzlp implements zznh {
    static final zznh zza = null;

    static {
        zza = new zzlp();
    }

    private zzlp() {
    }

    @Override // com.google.android.recaptcha.internal.zznh
    public final boolean zza(int r32) {
        zzlq r02 = zzlq.zza;
        if (r32 == 0) goto L25;
        if (r32 != 1) goto L6;
        zzlq r33 = zzlq.zzg;
    L26:
        if (r33 == null) goto L28;
        return true;
    L28:
        return false;
    L6:
        if (r32 != 2) goto L8;
        r33 = zzlq.zzh;
        goto L26
    L8:
        if (r32 != 900) goto L10;
        r33 = zzlq.zzb;
        goto L26
    L10:
        if (r32 == Integer.MAX_VALUE) goto L21;
        switch(r32) {
            case 998: goto L20;
            case 999: goto L19;
            case 1000: goto L18;
            case 1001: goto L17;
            default: goto L12;
        };
    L12:
        switch(r32) {
            case 99997: goto L16;
            case 99998: goto L15;
            case 99999: goto L14;
            default: goto L13;
        };
    L13:
        r33 = null;
        goto L26
    L14:
        r33 = zzlq.zzk;
        goto L26
    L15:
        r33 = zzlq.zzj;
        goto L26
    L16:
        r33 = zzlq.zzi;
        goto L26
    L17:
        r33 = zzlq.zzf;
        goto L26
    L18:
        r33 = zzlq.zze;
        goto L26
    L19:
        r33 = zzlq.zzd;
        goto L26
    L20:
        r33 = zzlq.zzc;
        goto L26
    L21:
        r33 = zzlq.zzl;
        goto L26
    L25:
        r33 = zzlq.zza;
        goto L26
    }
}
