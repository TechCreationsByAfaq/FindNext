package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzhi {
    static final boolean zza = false;
    private static final Unsafe zzb = null;
    private static final Class zzc = null;
    private static final boolean zzd = false;
    private static final zzhh zze = null;
    private static final boolean zzf = false;
    private static final boolean zzg = false;

    static {
        boolean r22 = false;
        Unsafe r52 = zzg();
        zzb = r52;
        zzc = zzdr.zza();
        Class<?> r6 = Long.TYPE;
        boolean r7 = zzs(r6);
        zzd = r7;
        boolean r8 = zzs(Integer.TYPE);
        zzhh r9 = null;
        if (r52 == null) goto L9;
        if (r7 == false) goto L7;
        r9 = new zzhg(r52);
        goto L9
    L7:
        if (r8 == false) goto L9;
        r9 = new zzhf(r52);
    L9:
        zze = r9;
        if (r9 != null) goto L37;
    L11:
        boolean r62 = false;
    L19:
        zzf = r62;
        zzhh r63 = zze;
        if (r63 != null) goto L39;
    L21:
        boolean r02 = false;
    L27:
        zzg = r02;
        zzw(byte[].class);
        zzw(boolean[].class);
        zzx(boolean[].class);
        zzw(int[].class);
        zzx(int[].class);
        zzw(long[].class);
        zzx(long[].class);
        zzw(float[].class);
        zzx(float[].class);
        zzw(double[].class);
        zzx(double[].class);
        zzw(Object[].class);
        zzx(Object[].class);
        Field r03 = zzy();
        if (r03 == null) goto L33;
        zzhh r12 = zze;
        if (r12 == null) goto L33;
        r12.zzk(r03);
    L33:
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) goto L35;
        r22 = true;
    L35:
        zza = r22;
        return;
    L39:
        Class<?> r64 = r63.zza.getClass();     // Catch: Throwable -> L25
        r64.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L25
        r64.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L25
        r64.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L25
        Class<?> r42 = Long.TYPE;     // Catch: Throwable -> L25
        r64.getMethod("getInt", new Class[]{Object.class, r42});     // Catch: Throwable -> L25
        r64.getMethod("putInt", new Class[]{Object.class, r42, Integer.TYPE});     // Catch: Throwable -> L25
        r64.getMethod("getLong", new Class[]{Object.class, r42});     // Catch: Throwable -> L25
        r64.getMethod("putLong", new Class[]{Object.class, r42, r42});     // Catch: Throwable -> L25
        r64.getMethod("getObject", new Class[]{Object.class, r42});     // Catch: Throwable -> L25
        r64.getMethod("putObject", new Class[]{Object.class, r42, Object.class});     // Catch: Throwable -> L25
        r02 = true;
    L25:
        th = move-exception;
        zzh(th);
        goto L21
    L37:
        Class<?> r92 = r9.zza.getClass();     // Catch: Throwable -> L17
        r92.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L17
        r92.getMethod("getLong", new Class[]{Object.class, r6});     // Catch: Throwable -> L17
        if (zzy() == null) goto L11;
        r62 = true;
    L17:
        th = move-exception;
        zzh(th);
        goto L11
    }

    private zzhi() {
    }

    public static double zza(Object r12, long r22) {
        return zze.zza(r12, r22);
    }

    public static float zzb(Object r12, long r22) {
        return zze.zzb(r12, r22);
    }

    public static int zzc(Object r12, long r22) {
        return zze.zzi(r12, r22);
    }

    public static long zzd(Object r12, long r22) {
        return zze.zzj(r12, r22);
    }

    public static Object zze(Class r12) {
        return zzb.allocateInstance(r12);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public static Object zzf(Object r12, long r22) {
        return zze.zzl(r12, r22);
    }

    public static Unsafe zzg() {
        return (Unsafe) AccessController.doPrivileged(new zzhe());
    L4:
        return null;
    }

    public static /* bridge */ /* synthetic */ void zzh(Throwable r42) {
        Logger.getLogger(zzhi.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(r42.toString()));
    }

    public static /* synthetic */ void zzi(Object r42, long r52, boolean r7) {
        long r02 = (-4) & r52;
        zzhh r22 = zze;
        int r32 = r22.zzi(r42, r02);
        int r53 = ((~((int) r52)) & 3) << 3;
        int r6 = (~(255 << r53)) & r32;
        r22.zzm(r42, r02, ((r7 ? 1 : 0) << r53) | r6);
    }

    public static /* synthetic */ void zzj(Object r42, long r52, boolean r7) {
        long r02 = (-4) & r52;
        zzhh r22 = zze;
        int r32 = r22.zzi(r42, r02);
        int r53 = (((int) r52) & 3) << 3;
        int r6 = (~(255 << r53)) & r32;
        r22.zzm(r42, r02, ((r7 ? 1 : 0) << r53) | r6);
    }

    public static void zzk(Object r12, long r22, boolean r42) {
        zze.zzc(r12, r22, r42);
    }

    public static void zzl(Object r6, long r7, double r9) {
        zze.zzd(r6, r7, r9);
    }

    public static void zzm(Object r12, long r22, float r42) {
        zze.zze(r12, r22, r42);
    }

    public static void zzn(Object r12, long r22, int r42) {
        zze.zzm(r12, r22, r42);
    }

    public static void zzo(Object r6, long r7, long r9) {
        zze.zzn(r6, r7, r9);
    }

    public static void zzp(Object r12, long r22, Object r42) {
        zze.zzo(r12, r22, r42);
    }

    public static /* bridge */ /* synthetic */ boolean zzq(Object r32, long r42) {
        if (((byte) ((zze.zzi(r32, (-4) & r42) >>> ((int) (((~r42) & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static /* bridge */ /* synthetic */ boolean zzr(Object r32, long r42) {
        if (((byte) ((zze.zzi(r32, (-4) & r42) >>> ((int) ((r42 & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean zzs(Class r11) {
        int r6 = zzdr.zza;
        Class r62 = zzc;     // Catch: Throwable -> L5
        Class r7 = Boolean.TYPE;     // Catch: Throwable -> L5
        r62.getMethod("peekLong", new Class[]{r11, r7});     // Catch: Throwable -> L5
        r62.getMethod("pokeLong", new Class[]{r11, Long.TYPE, r7});     // Catch: Throwable -> L5
        Class r8 = Integer.TYPE;     // Catch: Throwable -> L5
        r62.getMethod("pokeInt", new Class[]{r11, r8, r7});     // Catch: Throwable -> L5
        r62.getMethod("peekInt", new Class[]{r11, r7});     // Catch: Throwable -> L5
        r62.getMethod("pokeByte", new Class[]{r11, Byte.TYPE});     // Catch: Throwable -> L5
        r62.getMethod("peekByte", new Class[]{r11});     // Catch: Throwable -> L5
        r62.getMethod("pokeByteArray", new Class[]{r11, byte[].class, r8, r8});     // Catch: Throwable -> L5
        r62.getMethod("peekByteArray", new Class[]{r11, byte[].class, r8, r8});     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }

    public static boolean zzt(Object r12, long r22) {
        return zze.zzf(r12, r22);
    }

    public static boolean zzu() {
        return zzg;
    }

    public static boolean zzv() {
        return zzf;
    }

    private static int zzw(Class r12) {
        if (zzg == true) goto L5;
        return -1;
    L5:
        return zze.zzg(r12);
    }

    private static int zzx(Class r12) {
        if (zzg == true) goto L5;
        return -1;
    L5:
        return zze.zzh(r12);
    }

    private static Field zzy() {
        int r02 = zzdr.zza;
        Field r03 = zzz(Buffer.class, "effectiveDirectAddress");
        if (r03 != null) goto L11;
        Field r04 = zzz(Buffer.class, "address");
        if (r04 != null) goto L7;
    L9:
        return null;
    L7:
        if (r04.getType() != Long.TYPE) goto L9;
        return r04;
    L11:
        return r03;
    }

    private static Field zzz(Class r02, String r12) {
        return r02.getDeclaredField(r12);
    L4:
        return null;
    }
}
