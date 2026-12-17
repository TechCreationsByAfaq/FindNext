package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzhl implements zzgx {
    public static final zzhl zza = null;

    static {
        zza = new zzhl();
    }

    private zzhl() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r32, zzgd r42, zzue... r52) {
        if (r52.length != 1) goto L7;
        Object r53 = r42.zzc().zza(r52[0]);
        r42.zzc().zze(r32, r53);
        return;
    L7:
        throw new zzce(4, 3, null);
    }
}
