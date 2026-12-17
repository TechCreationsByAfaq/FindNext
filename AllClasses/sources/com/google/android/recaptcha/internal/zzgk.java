package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzgk implements zzgx {
    public static final zzgk zza = null;

    static {
        zza = new zzgk();
    }

    private zzgk() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r12, zzgd r13, zzue... r14) {
        int r22 = r14.length;
        if (r22 == 0) goto L42;
        zztf r52 = zzti.zzf();
        int r6 = 0;
    L5:
        if (r6 >= r22) goto L39;
        Object r7 = r13.zzc().zza(r14[r6]);
        if (r7 == null) goto L38;
        zztg r8 = zzth.zzf();
        if ((r7 instanceof Integer) == false) goto L12;
        r8.zzu(((Number) r7).intValue());
    L36:
        r52.zzf((zzth) r8.zzi());
        r6 = r6 + 1;
        goto L5
    L12:
        if ((r7 instanceof Short) == false) goto L15;
        r8.zzt(((Number) r7).shortValue());
        goto L36
    L15:
        if ((r7 instanceof Byte) == false) goto L18;
        r8.zzf(zzle.zzk(new byte[]{((Number) r7).byteValue()}, 0, 1));
        goto L36
    L18:
        if ((r7 instanceof Long) == false) goto L21;
        r8.zzv(((Number) r7).longValue());
        goto L36
    L21:
        if ((r7 instanceof Double) == false) goto L24;
        r8.zzr(((Number) r7).doubleValue());
        goto L36
    L24:
        if ((r7 instanceof Float) == false) goto L27;
        r8.zzs(((Number) r7).floatValue());
        goto L36
    L27:
        if ((r7 instanceof Boolean) == false) goto L30;
        r8.zze(((Boolean) r7).booleanValue());
        goto L36
    L30:
        if ((r7 instanceof Character) == false) goto L33;
        r8.zzq(String.valueOf(((Character) r7).charValue()));
        goto L36
    L33:
        if ((r7 instanceof String) == false) goto L35;
        r8.zzw((String) r7);
        goto L36
    L35:
        r8.zzw(r7.toString());
        goto L36
    L38:
        throw new zzce(4, 4, null);
    L39:
        zzge r132 = r13.zzc();
        byte[] r142 = ((zzti) r52.zzi()).zzd();
        r132.zze(r12, zzkh.zzh().zzi(r142, 0, r142.length));
        return;
    L42:
        throw new zzce(4, 3, null);
    }
}
