package com.google.android.recaptcha.internal;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzps {
    static final long zza = 0;
    static final boolean zzb = false;
    private static final Unsafe zzc = null;
    private static final Class zzd = null;
    private static final boolean zze = false;
    private static final zzpr zzf = null;
    private static final boolean zzg = false;
    private static final boolean zzh = false;

    static {
        boolean r22 = false;
        Unsafe r52 = zzg();
        zzc = r52;
        int r6 = zzks.zza;
        zzd = Memory.class;
        Class<?> r62 = Long.TYPE;
        boolean r7 = zzv(r62);
        zze = r7;
        boolean r8 = zzv(Integer.TYPE);
        zzpr r9 = null;
        if (r52 == null) goto L9;
        if (r7 == false) goto L7;
        r9 = new zzpq(r52);
        goto L9
    L7:
        if (r8 == false) goto L9;
        r9 = new zzpp(r52);
    L9:
        zzf = r9;
        if (r9 != null) goto L37;
    L11:
        boolean r63 = false;
    L19:
        zzg = r63;
        zzpr r64 = zzf;
        if (r64 != null) goto L39;
    L21:
        boolean r02 = false;
    L27:
        zzh = r02;
        zza = zzz(byte[].class);
        zzz(boolean[].class);
        zzA(boolean[].class);
        zzz(int[].class);
        zzA(int[].class);
        zzz(long[].class);
        zzA(long[].class);
        zzz(float[].class);
        zzA(float[].class);
        zzz(double[].class);
        zzA(double[].class);
        zzz(Object[].class);
        zzA(Object[].class);
        Field r03 = zzB();
        if (r03 == null) goto L33;
        zzpr r12 = zzf;
        if (r12 == null) goto L33;
        r12.zza.objectFieldOffset(r03);
    L33:
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) goto L35;
        r22 = true;
    L35:
        zzb = r22;
        return;
    L39:
        Class<?> r65 = r64.zza.getClass();     // Catch: Throwable -> L25
        r65.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L25
        r65.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L25
        r65.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L25
        Class<?> r72 = Long.TYPE;     // Catch: Throwable -> L25
        r65.getMethod("getInt", new Class[]{Object.class, r72});     // Catch: Throwable -> L25
        r65.getMethod("putInt", new Class[]{Object.class, r72, Integer.TYPE});     // Catch: Throwable -> L25
        r65.getMethod("getLong", new Class[]{Object.class, r72});     // Catch: Throwable -> L25
        r65.getMethod("putLong", new Class[]{Object.class, r72, r72});     // Catch: Throwable -> L25
        r65.getMethod("getObject", new Class[]{Object.class, r72});     // Catch: Throwable -> L25
        r65.getMethod("putObject", new Class[]{Object.class, r72, Object.class});     // Catch: Throwable -> L25
        r02 = true;
    L25:
        th = move-exception;
        zzh(th);
        goto L21
    L37:
        Class<?> r92 = r9.zza.getClass();     // Catch: Throwable -> L17
        r92.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L17
        r92.getMethod("getLong", new Class[]{Object.class, r62});     // Catch: Throwable -> L17
        if (zzB() == null) goto L11;
        r63 = true;
    L17:
        th = move-exception;
        zzh(th);
        goto L11
    }

    private zzps() {
    }

    private static int zzA(Class r12) {
        if (zzh == true) goto L5;
        return -1;
    L5:
        return zzf.zza.arrayIndexScale(r12);
    }

    private static Field zzB() {
        int r02 = zzks.zza;
        Field r03 = zzC(Buffer.class, "effectiveDirectAddress");
        if (r03 != null) goto L11;
        Field r04 = zzC(Buffer.class, "address");
        if (r04 != null) goto L7;
    L9:
        return null;
    L7:
        if (r04.getType() != Long.TYPE) goto L9;
        return r04;
    L11:
        return r03;
    }

    private static Field zzC(Class r02, String r12) {
        return r02.getDeclaredField(r12);
    L4:
        return null;
    }

    private static void zzD(Object r52, long r6, byte r8) {
        zzpr r02 = zzf;
        long r22 = (-4) & r6;
        int r12 = r02.zza.getInt(r52, r22);
        int r62 = ((~((int) r6)) & 3) << 3;
        int r13 = r12 & (~(255 << r62));
        r02.zza.putInt(r52, r22, ((255 & r8) << r62) | r13);
    }

    private static void zzE(Object r52, long r6, byte r8) {
        zzpr r02 = zzf;
        long r22 = (-4) & r6;
        int r62 = (((int) r6) & 3) << 3;
        int r12 = r02.zza.getInt(r52, r22) & (~(255 << r62));
        r02.zza.putInt(r52, r22, ((255 & r8) << r62) | r12);
    }

    public static double zza(Object r12, long r22) {
        return zzf.zza(r12, r22);
    }

    public static float zzb(Object r12, long r22) {
        return zzf.zzb(r12, r22);
    }

    public static int zzc(Object r12, long r22) {
        return zzf.zza.getInt(r12, r22);
    }

    public static long zzd(Object r12, long r22) {
        return zzf.zza.getLong(r12, r22);
    }

    public static Object zze(Class r12) {
        return zzc.allocateInstance(r12);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public static Object zzf(Object r12, long r22) {
        return zzf.zza.getObject(r12, r22);
    }

    public static Unsafe zzg() {
        return (Unsafe) AccessController.doPrivileged(new zzpo());
    L4:
        return null;
    }

    public static /* bridge */ /* synthetic */ void zzh(Throwable r42) {
        Logger.getLogger(zzps.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(r42.toString()));
    }

    public static /* synthetic */ void zzi(Object r02, long r12, boolean r32) {
        zzD(r02, r12, r32 ? 1 : 0);
    }

    public static /* synthetic */ void zzj(Object r02, long r12, boolean r32) {
        zzE(r02, r12, r32 ? 1 : 0);
    }

    public static /* bridge */ /* synthetic */ void zzk(Object r02, long r12, byte r32) {
        zzD(r02, r12, r32);
    }

    public static /* bridge */ /* synthetic */ void zzl(Object r02, long r12, byte r32) {
        zzE(r02, r12, r32);
    }

    public static void zzm(Object r12, long r22, boolean r42) {
        zzf.zzc(r12, r22, r42);
    }

    public static void zzn(byte[] r32, long r42, byte r6) {
        zzf.zzd(r32, zza + r42, r6);
    }

    public static void zzo(Object r6, long r7, double r9) {
        zzf.zze(r6, r7, r9);
    }

    public static void zzp(Object r12, long r22, float r42) {
        zzf.zzf(r12, r22, r42);
    }

    public static void zzq(Object r12, long r22, int r42) {
        zzf.zza.putInt(r12, r22, r42);
    }

    public static void zzr(Object r7, long r8, long r10) {
        zzf.zza.putLong(r7, r8, r10);
    }

    public static void zzs(Object r12, long r22, Object r42) {
        zzf.zza.putObject(r12, r22, r42);
    }

    public static /* bridge */ /* synthetic */ boolean zzt(Object r32, long r42) {
        if (((byte) ((zzf.zza.getInt(r32, (-4) & r42) >>> ((int) (((~r42) & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static /* bridge */ /* synthetic */ boolean zzu(Object r32, long r42) {
        if (((byte) ((zzf.zza.getInt(r32, (-4) & r42) >>> ((int) ((r42 & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean zzv(Class r11) {
        int r6 = zzks.zza;
        Class r62 = zzd;     // Catch: Throwable -> L5
        Class r8 = Boolean.TYPE;     // Catch: Throwable -> L5
        r62.getMethod("peekLong", new Class[]{r11, r8});     // Catch: Throwable -> L5
        r62.getMethod("pokeLong", new Class[]{r11, Long.TYPE, r8});     // Catch: Throwable -> L5
        Class r9 = Integer.TYPE;     // Catch: Throwable -> L5
        r62.getMethod("pokeInt", new Class[]{r11, r9, r8});     // Catch: Throwable -> L5
        r62.getMethod("peekInt", new Class[]{r11, r8});     // Catch: Throwable -> L5
        r62.getMethod("pokeByte", new Class[]{r11, Byte.TYPE});     // Catch: Throwable -> L5
        r62.getMethod("peekByte", new Class[]{r11});     // Catch: Throwable -> L5
        r62.getMethod("pokeByteArray", new Class[]{r11, byte[].class, r9, r9});     // Catch: Throwable -> L5
        r62.getMethod("peekByteArray", new Class[]{r11, byte[].class, r9, r9});     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }

    public static boolean zzw(Object r12, long r22) {
        return zzf.zzg(r12, r22);
    }

    public static boolean zzx() {
        return zzh;
    }

    public static boolean zzy() {
        return zzg;
    }

    private static int zzz(Class r12) {
        if (zzh == true) goto L5;
        return -1;
    L5:
        return zzf.zza.arrayBaseOffset(r12);
    }
}
