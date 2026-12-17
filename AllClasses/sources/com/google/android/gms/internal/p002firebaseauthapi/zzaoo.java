package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.lang.reflect.Method;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class zzaoo {
    private static final ThreadLocal<SimpleDateFormat> zza = null;

    static {
        zzans r02 = (zzans) ((zzalf) zzans.zzc().zza(-62135596800L).zza(0).zze());
        zzans r03 = (zzans) ((zzalf) zzans.zzc().zza(253402300799L).zza(999999999).zze());
        zzans r04 = (zzans) ((zzalf) zzans.zzc().zza(0).zza(0).zze());
        zza = new zzaon();
        zzc("now");
        zzc("getEpochSecond");
        zzc("getNano");
    }

    private static boolean zza(long r22) {
        if (r22 >= (-62135596800L)) goto L5;
        return false;
    L5:
        if (r22 > 253402300799L) goto L10;
        return true;
    L10:
        return false;
    }

    private static long zzb(String r8) {
        int r02 = r8.indexOf(58);
        if (r02 == (-1)) goto L12;
        String r12 = r8.substring(0, r02);
        String r03 = r8.substring(r02 + 1);
        return ((Long.parseLong(r12) * 60) + Long.parseLong(r03)) * 60;
    L8:
        e = move-exception;
        ParseException r13 = new ParseException("Invalid offset value: ".concat(r8), 0);
        r13.initCause(e);
        throw r13;
    L12:
        throw new ParseException("Invalid offset value: ".concat(r8), 0);
    }

    private static Method zzc(String r22) {
        return Class.forName("java.time.Instant").getMethod(r22, new Class[0]);
    L4:
        return null;
    }

    public static long zza(zzans r22) {
        return zzb(r22).zzb();
    }

    public static zzans zza(String r15) {
        boolean r02 = true;
        int r12 = r15.indexOf(84);
        if (r12 == (-1)) goto L84;
        int r6 = r15.indexOf(90, r12);
        if (r6 != (-1)) goto L7;
        r6 = r15.indexOf(43, r12);
    L7:
        if (r6 != (-1)) goto L9;
        r6 = r15.indexOf(45, r12);
    L9:
        if (r6 == (-1)) goto L82;
        String r13 = r15.substring(0, r6);
        int r8 = r13.indexOf(46);
        if (r8 == (-1)) goto L13;
        String r42 = r13.substring(0, r8);
        String r43 = r13.substring(r8 + 1);
        r13 = r42;
    L14:
        long r82 = zza.get().parse(r13).getTime() / 1000;
        if (r43.isEmpty() == false) goto L17;
        int r10 = 0;
    L31:
        if (r15.charAt(r6) == 'Z') goto L33;
        long r14 = zzb(r15.substring(r6 + 1));
        if (r15.charAt(r6) != '+') goto L40;
        r82 = r82 - r14;
    L85:
    L71:
        e = move-exception;
        ParseException r16 = new ParseException(f.s("Failed to parse timestamp ", r15, " Timestamp is out of range."), 0);
        r16.initCause(e);
        throw r16;
    L42:
        if (zza(r82) == false) goto L78;
        if (r10 <= (-1000000000)) goto L46;
        if (r10 >= 1000000000) goto L46;
    L57:
        if (r10 >= 0) goto L74;
        r10 = r10 + 1000000000;     // Catch: IllegalArgumentException -> L71
        long r62 = r82 - 1;     // Catch: IllegalArgumentException -> L71
        if ((1 ^ r82) < 0) goto L61;
        boolean r17 = true;
    L63:
        if ((r82 ^ r62) >= 0) goto L67;
        r02 = false;
    L67:
        if ((r02 | r17) == false) goto L70;
        r82 = r62;
        goto L74
    L70:
        throw new ArithmeticException();     // Catch: IllegalArgumentException -> L71
    L61:
        r17 = false;
    L74:
        return zzb((zzans) ((zzalf) zzans.zzc().zza(r82).zza(r10).zze()));
    L46:
        long r63 = r10 / 1000000000;     // Catch: IllegalArgumentException -> L71
        long r11 = r82 + r63;     // Catch: IllegalArgumentException -> L71
        if ((r63 ^ r82) >= 0) goto L49;
        boolean r18 = true;
    L51:
        if ((r82 ^ r11) < 0) goto L53;
        boolean r64 = true;
    L55:
        if ((r18 | r64) == false) goto L76;
        r10 = r10 % 1000000000;     // Catch: IllegalArgumentException -> L71
        r82 = r11;
        goto L57
    L76:
        throw new ArithmeticException();     // Catch: IllegalArgumentException -> L71
    L53:
        r64 = false;
        goto L55
    L49:
        r18 = false;
        goto L51
    L78:
        throw new IllegalArgumentException(zzac.zza("Timestamp is not valid. Input seconds is too large. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. ", new Object[]{Long.valueOf(r82)}));     // Catch: IllegalArgumentException -> L71
    L40:
        r82 = r82 + r14;
        goto L85
    L33:
        if (r15.length() == (r6 + 1)) goto L85;
        throw new ParseException(f.s("Failed to parse timestamp: invalid trailing data \"", r15.substring(r6), "\""), 0);
    L17:
        int r19 = 0;
        r10 = 0;
    L19:
        if (r19 >= 9) goto L31;
        r10 = r10 * 10;
        if (r19 >= r43.length()) goto L29;
        if (r43.charAt(r19) < '0') goto L28;
        if (r43.charAt(r19) > '9') goto L28;
        r10 = (r43.charAt(r19) - '0') + r10;
    L28:
        throw new ParseException("Invalid nanoseconds.", 0);
    L29:
        r19 = r19 + 1;
        goto L19
    L13:
        r43 = "";
        goto L14
    L82:
        throw new ParseException("Failed to parse timestamp: missing valid timezone offset.", 0);
    L84:
        throw new ParseException(f.s("Failed to parse timestamp: invalid timestamp \"", r15, "\""), 0);
    }

    private static zzans zzb(zzans r42) {
        long r02 = r42.zzb();
        int r22 = r42.zza();
        if (zza(r02) == false) goto L9;
        if (r22 < 0) goto L9;
        if (r22 >= 1000000000) goto L9;
        return r42;
    L9:
        throw new IllegalArgumentException(zzac.zza("Timestamp is not valid. See proto definition for valid values. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. Nanos (%s) must be in range [0, +999,999,999].", new Object[]{Long.valueOf(r02), Integer.valueOf(r22)}));
    }

    public static /* synthetic */ SimpleDateFormat zza() {
        SimpleDateFormat r02 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
        GregorianCalendar r12 = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        r12.setGregorianChange(new Date(Long.MIN_VALUE));
        r02.setCalendar(r12);
        return r02;
    }
}
