package com.google.android.recaptcha.internal;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzgg implements zzgx {
    public static final zzgg zza = null;

    static {
        zza = new zzgg();
    }

    private zzgg() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r8, zzgd r9, zzue... r10) {
        if (r10.length != 2) goto L32;
        Object r02 = r9.zzc().zza(r10[0]);
        if (true == (r02 instanceof Object)) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L30;
        Object r102 = r9.zzc().zza(r10[1]);
        if (true == (r102 instanceof Integer)) goto L12;
        r102 = null;
    L12:
        Integer r103 = (Integer) r102;
        if (r103 == null) goto L28;
        int r104 = r103.intValue();
        if ((r02 instanceof Integer) == false) goto L18;
        Object r105 = Integer.valueOf(((Number) r02).intValue() + r104);
    L23:
        r9.zzc().zze(r8, r105);
        return;
    L18:
        if ((r02 instanceof int[]) == false) goto L26;
        int[] r03 = (int[]) r02;
        int r22 = r03.length;
        ArrayList r32 = new ArrayList(r22);
        int r42 = 0;
    L20:
        if (r42 >= r22) goto L22;
        r32.add(Integer.valueOf(r03[r42] + r104));
        r42 = r42 + 1;
        goto L20
    L22:
        r105 = r32.toArray(new Integer[0]);
        goto L23
    L26:
        throw new zzce(4, 5, null);
    L28:
        throw new zzce(4, 5, null);
    L30:
        throw new zzce(4, 5, null);
    L32:
        throw new zzce(4, 3, null);
    }
}
