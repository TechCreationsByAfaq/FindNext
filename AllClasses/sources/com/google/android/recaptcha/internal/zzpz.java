package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzpz {
    static {
        zzmj r02 = zzml.zzi();
        r02.zzf(-315576000000L);
        r02.zze(-999999999);
        zzml r03 = (zzml) r02.zzi();
        zzmj r04 = zzml.zzi();
        r04.zzf(315576000000L);
        r04.zze(999999999);
        zzml r05 = (zzml) r04.zzi();
        zzmj r06 = zzml.zzi();
        r06.zzf(0);
        r06.zze(0);
        zzml r07 = (zzml) r06.zzi();
    }

    public static zzml zza(long r9) {
        int r22 = (int) (r9 % 1000000000);
        long r92 = r9 / 1000000000;
        if (r22 <= (-1000000000)) goto L5;
        if (r22 >= 1000000000) goto L5;
    L7:
        if (r92 <= 0) goto L11;
        if (r22 >= 0) goto L11;
        r22 = r22 + 1000000000;
        r92 = r92 - 1;
    L11:
        if (r92 >= 0) goto L14;
        if (r22 <= 0) goto L14;
        r22 = r22 - 1000000000;
        r92 = r92 + 1;
    L14:
        zzmj r12 = zzml.zzi();
        r12.zzf(r92);
        r12.zze(r22);
        zzml r93 = (zzml) r12.zzi();
        long r13 = r93.zzg();
        int r10 = r93.zzf();
        if (r13 < (-315576000000L)) goto L28;
        if (r13 > 315576000000L) goto L28;
        if (r10 < (-999999999)) goto L28;
        if (r10 >= 1000000000) goto L28;
        if (r13 < 0) goto L24;
        if (r10 < 0) goto L24;
    L26:
        return r93;
    L24:
        if (r13 > 0) goto L28;
        if (r10 <= 0) goto L26;
    L28:
        throw new IllegalArgumentException("Duration is not valid. See proto definition for valid values. Seconds (" + r13 + ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (" + r10 + ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
    L5:
        r92 = zzkk.zza(r92, r22 / 1000000000);
        r22 = r22 % 1000000000;
        goto L7
    }
}
