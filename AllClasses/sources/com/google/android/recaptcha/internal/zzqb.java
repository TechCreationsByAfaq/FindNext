package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public final class zzqb {
    private static final ThreadLocal zza = null;

    static {
        zzph r02 = zzpj.zzi();
        r02.zzf(-62135596800L);
        r02.zze(0);
        zzpj r03 = (zzpj) r02.zzi();
        zzph r04 = zzpj.zzi();
        r04.zzf(253402300799L);
        r04.zze(999999999);
        zzpj r05 = (zzpj) r04.zzi();
        zzph r06 = zzpj.zzi();
        r06.zzf(0);
        r06.zze(0);
        zzpj r07 = (zzpj) r06.zzi();
        zza = new zzqa();
        zzd("now");
        zzd("getEpochSecond");
        zzd("getNano");
    }

    public static zzpj zza(zzpj r52) {
        long r02 = r52.zzg();
        boolean r22 = zze(r02);
        int r32 = r52.zzf();
        if (r22 == false) goto L9;
        if (r32 < 0) goto L9;
        if (r32 >= 1000000000) goto L9;
        return r52;
    L9:
        throw new IllegalArgumentException("Timestamp is not valid. See proto definition for valid values. Seconds (" + r02 + ") must be in range [-62,135,596,800, +253,402,300,799]. Nanos (" + r32 + ") must be in range [0, +999,999,999].");
    }

    public static zzpj zzb(long r6) {
        long r22 = r6 / 1000;
        if (zze(r22) == false) goto L13;
        int r62 = (int) ((r6 % 1000) * 1000000);
        if (r62 <= (-1000000000)) goto L7;
        if (r62 >= 1000000000) goto L7;
    L8:
        if (r62 >= 0) goto L10;
        r62 = r62 + 1000000000;
        r22 = zzkk.zzb(r22, 1);
    L10:
        zzph r7 = zzpj.zzi();
        r7.zzf(r22);
        r7.zze(r62);
        zzpj r63 = (zzpj) r7.zzi();
        zza(r63);
        return r63;
    L7:
        r22 = zzkk.zza(r22, r62 / 1000000000);
        r62 = r62 % 1000000000;
        goto L8
    L13:
        throw new IllegalArgumentException("Timestamp is not valid. Input seconds is too large. Seconds (" + r22 + ") must be in range [-62,135,596,800, +253,402,300,799]. ");
    }

    public static String zzc(zzpj r7) {
        zza(r7);
        long r22 = r7.zzg();
        int r72 = r7.zzf();
        StringBuilder r42 = new StringBuilder();
        r42.append(((SimpleDateFormat) zza.get()).format(new Date(r22 * 1000)));
        if (r72 == 0) goto L12;
        r42.append(".");
        if ((r72 % 1000000) != 0) goto L8;
        String r73 = String.format(Locale.ENGLISH, "%1$03d", new Object[]{Integer.valueOf(r72 / 1000000)});
    L11:
        r42.append(r73);
        goto L12
    L8:
        if ((r72 % 1000) != 0) goto L10;
        r73 = String.format(Locale.ENGLISH, "%1$06d", new Object[]{Integer.valueOf(r72 / 1000)});
        goto L11
    L10:
        r73 = String.format(Locale.ENGLISH, "%1$09d", new Object[]{Integer.valueOf(r72)});
    L12:
        r42.append("Z");
        return r42.toString();
    }

    private static Method zzd(String r22) {
        return Class.forName("java.time.Instant").getMethod(r22, new Class[0]);
    L4:
        return null;
    }

    private static boolean zze(long r22) {
        if (r22 >= (-62135596800L)) goto L5;
        return false;
    L5:
        if (r22 > 253402300799L) goto L10;
        return true;
    L10:
        return false;
    }
}
