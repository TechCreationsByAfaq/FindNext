package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzgl implements zzgx {
    public static final zzgl zza = null;

    static {
        zza = new zzgl();
    }

    private zzgl() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r52, zzgd r6, zzue... r7) {
        if (r7.length != 2) goto L39;
        Object r53 = r6.zzc().zza(r7[0]);
        if (true == (r53 instanceof String)) goto L7;
        r53 = null;
    L7:
        String r54 = (String) r53;
        if (r54 == null) goto L37;
        Object r72 = r6.zzc().zza(r7[1]);
        if (r72 == null) goto L35;
        if ((r72 instanceof Integer) == false) goto L14;
    L32:
        r6.zzi().zzb(r54, new String[]{r72.toString()});
        return;
    L14:
        if ((r72 instanceof Short) == true) goto L32;
        if ((r72 instanceof Byte) == true) goto L32;
        if ((r72 instanceof Long) == true) goto L32;
        if ((r72 instanceof Double) == true) goto L32;
        if ((r72 instanceof Float) == true) goto L32;
        if ((r72 instanceof Boolean) == true) goto L32;
        if ((r72 instanceof Character) == true) goto L32;
        if ((r72 instanceof String) == true) goto L32;
        throw new zzce(4, 7, null);
    L35:
        throw new zzce(4, 4, null);
    L37:
        throw new zzce(4, 5, null);
    L39:
        throw new zzce(4, 3, null);
    }
}
