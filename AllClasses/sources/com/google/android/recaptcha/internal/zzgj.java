package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzgj implements zzgx {
    public static final zzgj zza = null;

    static {
        zza = new zzgj();
    }

    private zzgj() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r8, zzgd r9, zzue... r10) {
        if (r10.length != 3) goto L32;
        Object r82 = r9.zzc().zza(r10[0]);
        if (true == (r82 instanceof Integer)) goto L7;
        r82 = null;
    L7:
        Integer r83 = (Integer) r82;
        if (r83 == null) goto L30;
        int r84 = r83.intValue();
        if (r84 == 0) goto L28;
        Object r42 = r9.zzc().zza(r10[1]);
        if (true == (r42 instanceof Object)) goto L14;
        r42 = null;
    L14:
        if (r42 == null) goto L26;
        Object r102 = r9.zzc().zza(r10[2]);
        if (true == (r102 instanceof Object)) goto L18;
        r102 = null;
    L18:
        if (r102 == null) goto L24;
        if (r42.equals(r102) == false) goto L33;
        r9.zzg(r9.zza() + r84);
        return;
    L33:
        return;
    L24:
        throw new zzce(4, 5, null);
    L26:
        throw new zzce(4, 5, null);
    L28:
        throw new zzce(4, 6, null);
    L30:
        throw new zzce(4, 5, null);
    L32:
        throw new zzce(4, 3, null);
    }
}
