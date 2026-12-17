package com.google.android.gms.internal.mlkit_common;

import android.util.Log;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class zzo {
    private static final Method zza = null;
    private static final Method zzb = null;
    private static final Method zzc = null;
    private static final Field zzd = null;
    private static final Field zze = null;
    private static final Field zzf = null;
    private static final Object zzg = null;
    private static final Throwable zzh = null;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Class<?> r32 = Class.forName("libcore.io.Libcore");     // Catch: Throwable -> L30
        Class<?> r42 = Class.forName("libcore.io.StructStat");     // Catch: Throwable -> L30
        Class<?> r52 = Class.forName("libcore.io.OsConstants");     // Catch: Throwable -> L30
        Class<?> r6 = Class.forName("libcore.io.ForwardingOs");     // Catch: Throwable -> L30
        Method r53 = r52.getDeclaredMethod("S_ISLNK", new Class[]{Integer.TYPE});     // Catch: Throwable -> L30
        r53.setAccessible(true);     // Catch: Throwable -> L27
        Method r7 = r6.getDeclaredMethod("lstat", new Class[]{String.class});     // Catch: Throwable -> L27
        Method r02 = r6.getDeclaredMethod("fstat", new Class[]{FileDescriptor.class});     // Catch: Throwable -> L25
        Field r62 = r32.getDeclaredField("os");     // Catch: Throwable -> L22
        r62.setAccessible(true);     // Catch: Throwable -> L22
        Object r33 = r62.get(r32);     // Catch: Throwable -> L22
        Field r63 = r42.getField("st_dev");     // Catch: Throwable -> L19
        Field r8 = r42.getField("st_ino");     // Catch: Throwable -> L17
        Field r43 = r42.getField("st_mode");     // Catch: Throwable -> L15
        r63.setAccessible(true);     // Catch: Throwable -> L13
        r8.setAccessible(true);     // Catch: Throwable -> L13
        r43.setAccessible(true);     // Catch: Throwable -> L13
        zza = r53;
        zzb = r7;
        zzc = r02;
        zzd = r63;
        zze = r8;
        zzf = r43;
        zzg = r33;
        zzh = null;
        return;
    L13:
        Throwable th = th;
    L46:
        Log.d("StructStatHelper", "Reflection failed", th);     // Catch: Throwable -> L35
        zza = r53;
        zzb = r7;
        zzc = r02;
        zzd = r63;
        zze = r8;
        zzf = r43;
        zzg = r33;
        zzh = th;
        return;
    L35:
        th = move-exception;
        zza = r53;
        zzb = r7;
        zzc = r02;
        zzd = r63;
        zze = r8;
        zzf = r43;
        zzg = r33;
        zzh = null;
        throw th;
    L15:
        th = th;
        r43 = null;
    L17:
        th = th;
        r43 = null;
        r8 = null;
    L19:
        th = th;
        r43 = null;
        r33 = r33;
    L21:
        r63 = r43;
        r8 = r63;
    L22:
        th = th;
        Field r34 = null;
    L24:
        r43 = r34;
        r33 = r34;
    L25:
        th = move-exception;
        th = th;
        r02 = null;
        r34 = null;
    L27:
        th = move-exception;
        th = th;
        r02 = null;
        r33 = null;
        r43 = null;
        r63 = null;
    L29:
        r7 = r63;
        r8 = r7;
    L30:
        th = move-exception;
        th = th;
        r02 = null;
        r33 = null;
        r43 = null;
        r53 = null;
        r63 = null;
        goto L29
    }

    public static zzq zza(final FileDescriptor r12) {
        return (zzq) zzf(new zzn(r12));
    }

    public static /* synthetic */ zzq zzb(FileDescriptor r42) {
        return zze(zzc.invoke(zzg, new Object[]{r42}));
    }

    public static /* synthetic */ zzq zzc(String r42) {
        return zze(zzb.invoke(zzg, new Object[]{r42}));
    }

    public static zzq zzd(final String r12) {
        return (zzq) zzf(new zzm(r12));
    }

    private static zzq zze(Object r8) {
        long r22 = ((Long) zzd.get(r8)).longValue();
        long r42 = ((Long) zze.get(r8)).longValue();
        Integer r82 = (Integer) zzf.get(r8);
        r82.intValue();
        return new zzq(r22, r42, ((Boolean) zza.invoke(null, new Object[]{r82})).booleanValue(), null);
    }

    private static Object zzf(Callable r12) {
        Throwable r02 = zzh;     // Catch: Throwable -> L6
        if (r02 != null) goto L9;
        return r12.call();
    L9:
        throw new IOException(r02);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw new IOException(th);
    }
}
