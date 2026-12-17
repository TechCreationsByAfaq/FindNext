package com.google.android.gms.internal.p002firebaseauthapi;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzanz {
    static final boolean zza = false;
    private static final Unsafe zzb = null;
    private static final Class<?> zzc = null;
    private static final boolean zzd = false;
    private static final boolean zze = false;
    private static final zzc zzf = null;
    private static final boolean zzg = false;
    private static final boolean zzh = false;
    private static final long zzi = 0;

    public static final class zza extends zzc {
        public zza(Unsafe r12) {
            super(r12);
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final double zza(Object r12, long r22) {
            return Double.longBitsToDouble(zze(r12, r22));
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final float zzb(Object r12, long r22) {
            return Float.intBitsToFloat(zzd(r12, r22));
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final boolean zzc(Object r22, long r32) {
            if (zzanz.zza == false) goto L7;
            return zzanz.zzf(r22, r32);
        L7:
            return zzanz.zzg(r22, r32);
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final void zza(Object r22, long r32, boolean r52) {
            if (zzanz.zza == false) goto L6;
            zzanz.zza(r22, r32, r52);
            return;
        L6:
            zzanz.zzb(r22, r32, r52);
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final void zza(Object r22, long r32, byte r52) {
            if (zzanz.zza == false) goto L6;
            zzanz.zza(r22, r32, r52);
            return;
        L6:
            zzanz.zzb(r22, r32, r52);
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final void zza(Object r7, long r8, double r10) {
            zza(r7, r8, Double.doubleToLongBits(r10));
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final void zza(Object r12, long r22, float r42) {
            zza(r12, r22, Float.floatToIntBits(r42));
        }
    }

    public static final class zzb extends zzc {
        public zzb(Unsafe r12) {
            super(r12);
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final double zza(Object r12, long r22) {
            return Double.longBitsToDouble(zze(r12, r22));
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final float zzb(Object r12, long r22) {
            return Float.intBitsToFloat(zzd(r12, r22));
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final boolean zzc(Object r22, long r32) {
            if (zzanz.zza == false) goto L7;
            return zzanz.zzf(r22, r32);
        L7:
            return zzanz.zzg(r22, r32);
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final void zza(Object r22, long r32, boolean r52) {
            if (zzanz.zza == false) goto L6;
            zzanz.zza(r22, r32, r52);
            return;
        L6:
            zzanz.zzb(r22, r32, r52);
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final void zza(Object r22, long r32, byte r52) {
            if (zzanz.zza == false) goto L6;
            zzanz.zza(r22, r32, r52);
            return;
        L6:
            zzanz.zzb(r22, r32, r52);
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final void zza(Object r7, long r8, double r10) {
            zza(r7, r8, Double.doubleToLongBits(r10));
        }

        @Override // com.google.android.gms.internal.firebase-auth-api.zzanz.zzc
        public final void zza(Object r12, long r22, float r42) {
            zza(r12, r22, Float.floatToIntBits(r42));
        }
    }

    public static abstract class zzc {
        Unsafe zza;

        public zzc(Unsafe r12) {
            this.zza = r12;
        }

        public abstract double zza(Object r12, long r22);

        public abstract void zza(Object r12, long r22, byte r42);

        public abstract void zza(Object r12, long r22, double r42);

        public abstract void zza(Object r12, long r22, float r42);

        public final void zza(Object r22, long r32, int r52) {
            this.zza.putInt(r22, r32, r52);
        }

        public abstract void zza(Object r12, long r22, boolean r42);

        public abstract float zzb(Object r12, long r22);

        public final boolean zzb() {
            Unsafe r12 = this.zza;
            if (r12 != null) goto L12;
            return false;
        L12:
            Class<?> r13 = r12.getClass();     // Catch: Throwable -> L9
            r13.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L9
            r13.getMethod("getLong", new Class[]{Object.class, Long.TYPE});     // Catch: Throwable -> L9
            if (zzanz.zza() != null) goto L8;
            return false;
        L8:
            return true;
        L9:
            th = move-exception;
            zzanz.zza(th);
            return false;
        }

        public abstract boolean zzc(Object r12, long r22);

        public final int zzd(Object r22, long r32) {
            return this.zza.getInt(r22, r32);
        }

        public final long zze(Object r22, long r32) {
            return this.zza.getLong(r22, r32);
        }

        public final void zza(Object r7, long r8, long r10) {
            this.zza.putLong(r7, r8, r10);
        }

        public final boolean zza() {
            Unsafe r52 = this.zza;
            if (r52 != null) goto L10;
            return false;
        L10:
            Class<?> r53 = r52.getClass();     // Catch: Throwable -> L7
            r53.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L7
            r53.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L7
            r53.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L7
            Class<?> r7 = Long.TYPE;     // Catch: Throwable -> L7
            r53.getMethod("getInt", new Class[]{Object.class, r7});     // Catch: Throwable -> L7
            r53.getMethod("putInt", new Class[]{Object.class, r7, Integer.TYPE});     // Catch: Throwable -> L7
            r53.getMethod("getLong", new Class[]{Object.class, r7});     // Catch: Throwable -> L7
            r53.getMethod("putLong", new Class[]{Object.class, r7, r7});     // Catch: Throwable -> L7
            r53.getMethod("getObject", new Class[]{Object.class, r7});     // Catch: Throwable -> L7
            r53.getMethod("putObject", new Class[]{Object.class, r7, Object.class});     // Catch: Throwable -> L7
            return true;
        L7:
            th = move-exception;
            zzanz.zza(th);
            return false;
        }
    }

    static {
        Unsafe r02 = zzb();
        zzb = r02;
        zzc = zzajs.zza();
        boolean r12 = zzd(Long.TYPE);
        zzd = r12;
        boolean r22 = zzd(Integer.TYPE);
        zze = r22;
        if (r02 == null) goto L8;
        if (r12 == false) goto L6;
        zzc r13 = new zza(r02);
    L9:
        zzf = r13;
        boolean r03 = false;
        if (r13 != null) goto L12;
        boolean r23 = false;
    L13:
        zzg = r23;
        if (r13 != null) goto L16;
        boolean r24 = false;
    L17:
        zzh = r24;
        zzi = zzb(byte[].class);
        zzb(boolean[].class);
        zzc(boolean[].class);
        zzb(int[].class);
        zzc(int[].class);
        zzb(long[].class);
        zzc(long[].class);
        zzb(float[].class);
        zzc(float[].class);
        zzb(double[].class);
        zzc(double[].class);
        zzb(Object[].class);
        zzc(Object[].class);
        Field r25 = zze();
        if (r25 == null) goto L23;
        if (r13 == null) goto L23;
        r13.zza.objectFieldOffset(r25);
    L23:
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) goto L25;
        r03 = true;
    L25:
        zza = r03;
        return;
    L16:
        r24 = r13.zza();
        goto L17
    L12:
        r23 = r13.zzb();
        goto L13
    L6:
        if (r22 == false) goto L8;
        r13 = new zzb(r02);
    L8:
        r13 = null;
        goto L9
    }

    private zzanz() {
    }

    public static /* synthetic */ Field zza() {
        return zze();
    }

    public static /* synthetic */ void zzb(Object r02, long r12, byte r32) {
        zzd(r02, r12, r32);
    }

    private static int zzc(Class<?> r12) {
        if (zzh == true) goto L5;
        return -1;
    L5:
        return zzf.zza.arrayIndexScale(r12);
    }

    public static long zzd(Object r12, long r22) {
        return zzf.zze(r12, r22);
    }

    public static Object zze(Object r12, long r22) {
        return zzf.zza.getObject(r12, r22);
    }

    public static /* synthetic */ boolean zzf(Object r22, long r32) {
        if (((byte) (zzc(r22, (-4) & r32) >>> ((int) (((~r32) & 3) << 3)))) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static /* synthetic */ boolean zzg(Object r22, long r32) {
        if (((byte) (zzc(r22, (-4) & r32) >>> ((int) ((r32 & 3) << 3)))) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean zzh(Object r12, long r22) {
        return zzf.zzc(r12, r22);
    }

    public static /* synthetic */ void zza(Object r02, long r12, byte r32) {
        zzc(r02, r12, r32);
    }

    public static float zzb(Object r12, long r22) {
        return zzf.zzb(r12, r22);
    }

    private static void zzd(Object r42, long r52, byte r7) {
        long r02 = (-4) & r52;
        int r53 = (((int) r52) & 3) << 3;
        int r22 = zzc(r42, r02) & (~(255 << r53));
        zza(r42, r02, ((255 & r7) << r53) | r22);
    }

    public static double zza(Object r12, long r22) {
        return zzf.zza(r12, r22);
    }

    private static int zzb(Class<?> r12) {
        if (zzh == true) goto L5;
        return -1;
    L5:
        return zzf.zza.arrayBaseOffset(r12);
    }

    public static int zzc(Object r12, long r22) {
        return zzf.zzd(r12, r22);
    }

    private static Field zze() {
        Field r02 = zza(Buffer.class, "effectiveDirectAddress");
        if (r02 == null) goto L5;
        return r02;
    L5:
        Field r03 = zza(Buffer.class, "address");
        if (r03 != null) goto L8;
        return null;
    L8:
        if (r03.getType() != Long.TYPE) goto L12;
        return r03;
    L12:
        return null;
    }

    public static <T> T zza(Class<T> r12) {
        return (T) zzb.allocateInstance(r12);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public static void zzc(Object r12, long r22, boolean r42) {
        zzf.zza(r12, r22, r42);
    }

    private static boolean zzd(Class<?> r11) {
        Class<?> r6 = zzc;     // Catch: Throwable -> L5
        Class<?> r8 = Boolean.TYPE;     // Catch: Throwable -> L5
        r6.getMethod("peekLong", new Class[]{r11, r8});     // Catch: Throwable -> L5
        r6.getMethod("pokeLong", new Class[]{r11, Long.TYPE, r8});     // Catch: Throwable -> L5
        Class<?> r9 = Integer.TYPE;     // Catch: Throwable -> L5
        r6.getMethod("pokeInt", new Class[]{r11, r9, r8});     // Catch: Throwable -> L5
        r6.getMethod("peekInt", new Class[]{r11, r8});     // Catch: Throwable -> L5
        r6.getMethod("pokeByte", new Class[]{r11, Byte.TYPE});     // Catch: Throwable -> L5
        r6.getMethod("peekByte", new Class[]{r11});     // Catch: Throwable -> L5
        r6.getMethod("pokeByteArray", new Class[]{r11, byte[].class, r9, r9});     // Catch: Throwable -> L5
        r6.getMethod("peekByteArray", new Class[]{r11, byte[].class, r9, r9});     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }

    public static Unsafe zzb() {
        return (Unsafe) AccessController.doPrivileged(new zzany());
    L4:
        return null;
    }

    private static void zzc(Object r42, long r52, byte r7) {
        long r02 = (-4) & r52;
        int r22 = zzc(r42, r02);
        int r53 = ((~((int) r52)) & 3) << 3;
        int r23 = r22 & (~(255 << r53));
        zza(r42, r02, ((255 & r7) << r53) | r23);
    }

    private static Field zza(Class<?> r02, String r12) {
        return r02.getDeclaredField(r12);
    L4:
        return null;
    }

    public static /* synthetic */ void zza(Throwable r42) {
        Logger.getLogger(zzanz.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(r42)));
    }

    public static /* synthetic */ void zzb(Object r02, long r12, boolean r32) {
        zzd(r02, r12, r32 ? 1 : 0);
    }

    public static boolean zzc() {
        return zzh;
    }

    public static /* synthetic */ void zza(Object r02, long r12, boolean r32) {
        zzc(r02, r12, r32 ? 1 : 0);
    }

    public static void zza(byte[] r32, long r42, byte r6) {
        zzf.zza(r32, zzi + r42, r6);
    }

    public static void zza(Object r6, long r7, double r9) {
        zzf.zza(r6, r7, r9);
    }

    public static void zza(Object r12, long r22, float r42) {
        zzf.zza(r12, r22, r42);
    }

    public static void zza(Object r12, long r22, int r42) {
        zzf.zza(r12, r22, r42);
    }

    public static boolean zzd() {
        return zzg;
    }

    public static void zza(Object r6, long r7, long r9) {
        zzf.zza(r6, r7, r9);
    }

    public static void zza(Object r12, long r22, Object r42) {
        zzf.zza.putObject(r12, r22, r42);
    }
}
