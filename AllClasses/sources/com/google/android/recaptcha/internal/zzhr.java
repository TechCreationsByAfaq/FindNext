package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzhr implements zzgx {
    public static final zzhr zza = null;

    static {
        zza = new zzhr();
    }

    private zzhr() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r8, zzgd r9, zzue... r10) {
        if (r10.length != 2) goto L30;
        int r12 = 0;
        Object r02 = r9.zzc().zza(r10[0]);
        if (true == (r02 instanceof int[])) goto L7;
        r02 = null;
    L7:
        int[] r03 = (int[]) r02;
        if (r03 == null) goto L28;
        Object r102 = r9.zzc().zza(r10[1]);
        if (true == (r102 instanceof String)) goto L12;
        r102 = null;
    L12:
        String r103 = (String) r102;
        if (r103 == null) goto L26;
        zzge r92 = r9.zzc();
        StringBuilder r32 = new StringBuilder();
        int r42 = r03.length;     // Catch: Exception -> L19
    L16:
        if (r12 >= r42) goto L21;
        r32.append(r103.charAt(r03[r12]));     // Catch: Exception -> L19
        r12 = r12 + 1;
        goto L16
    L21:
        r92.zze(r8, r32.toString());
        return;
    L19:
        e = move-exception;
        throw new zzce(4, 22, e);
    L26:
        throw new zzce(4, 5, null);
    L28:
        throw new zzce(4, 5, null);
    L30:
        throw new zzce(4, 3, null);
    }
}
