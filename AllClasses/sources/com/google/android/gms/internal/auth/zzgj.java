package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzgj {
    private static final Class zza = null;
    private static final zzgy zzb = null;
    private static final zzgy zzc = null;
    private static final zzgy zzd = null;

    static {
        Class<?> r02 = Class.forName("com.google.protobuf.GeneratedMessage");     // Catch: Throwable -> L4
    L5:
        zza = r02;
        zzb = zzj(false);
        zzc = zzj(true);
        zzd = new zzha();
        return;
    L4:
        r02 = null;
        goto L5
    }

    public static zzgy zza() {
        return zzb;
    }

    public static zzgy zzb() {
        return zzc;
    }

    public static zzgy zzc() {
        return zzd;
    }

    public static Object zzd(int r6, List r7, zzex r8, Object r9, zzgy r10) {
        if (r8 != null) goto L5;
        return r9;
    L5:
        if ((r7 instanceof RandomAccess) == false) goto L19;
        int r02 = r7.size();
        int r12 = 0;
        int r22 = 0;
    L7:
        if (r12 >= r02) goto L15;
        Integer r32 = (Integer) r7.get(r12);
        int r42 = r32.intValue();
        if (r8.zza() == false) goto L13;
        if (r12 == r22) goto L12;
        r7.set(r22, r32);
    L12:
        r22 = r22 + 1;
    L14:
        r12 = r12 + 1;
        goto L7
    L13:
        r9 = zze(r6, r42, r9, r10);
        goto L14
    L15:
        if (r22 == r02) goto L25;
        r7.subList(r22, r02).clear();
        return r9;
    L25:
        return r9;
    L19:
        Iterator r72 = r7.iterator();
    L21:
        if (r72.hasNext() == false) goto L25;
        int r03 = ((Integer) r72.next()).intValue();
        if (r8.zza() == true) goto L21;
        r9 = zze(r6, r03, r9, r10);
        r72.remove();
        goto L21
    }

    public static Object zze(int r22, int r32, Object r42, zzgy r52) {
        if (r42 != null) goto L4;
        r42 = r52.zzc();
    L4:
        r52.zzd(r42, r22, r32);
        return r42;
    }

    public static void zzf(zzgy r12, Object r22, Object r32) {
        r12.zzf(r22, r12.zzb(r12.zza(r22), r12.zza(r32)));
    }

    public static void zzg(Class r12) {
        if (zzeu.class.isAssignableFrom(r12) == true) goto L11;
        Class r02 = zza;
        if (r02 != null) goto L7;
        return;
    L7:
        if (r02.isAssignableFrom(r12) == false) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }

    public static boolean zzh(Object r22, Object r32) {
        if (r22 != r32) goto L5;
        return true;
    L5:
        if (r22 == null) goto L11;
        if (r22.equals(r32) == true) goto L13;
        return false;
    L13:
        return true;
    L11:
        return false;
    }

    public static void zzi(zzfr r02, Object r12, Object r22, long r32) {
        zzhi.zzp(r12, r32, zzfr.zza(zzhi.zzf(r12, r32), zzhi.zzf(r22, r32)));
    }

    private static zzgy zzj(boolean r6) {
        Class<?> r32 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");     // Catch: Throwable -> L5
    L6:
        if (r32 != null) goto L11;
        return null;
    L11:
        return (zzgy) r32.getConstructor(new Class[]{Boolean.TYPE}).newInstance(new Object[]{Boolean.valueOf(r6)});
    L10:
        return null;
    L5:
        r32 = null;
        goto L6
    }
}
