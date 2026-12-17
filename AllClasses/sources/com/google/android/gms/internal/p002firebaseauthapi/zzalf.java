package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;
import com.google.android.gms.internal.firebase-auth-api.zzalf.zzb;
import com.google.android.gms.internal.p002firebaseauthapi.zzalf;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class zzalf<MessageType extends zzalf<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzajm<MessageType, BuilderType> {
    private static Map<Class<?>, zzalf<?, ?>> zzc;
    protected zzanx zzb;
    private int zzd;

    public static class zza<T extends zzalf<T, ?>> extends zzajq<T> {
        public zza(T r12) {
        }
    }

    public static abstract class zzb<MessageType extends zzalf<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzajo<MessageType, BuilderType> {
        protected MessageType zza;
        private final MessageType zzb;

        public zzb(MessageType r22) {
            this.zzb = r22;
            if (r22.zzw() == true) goto L7;
            this.zza = (MessageType) r22.zzo();
            return;
        L7:
            throw new IllegalArgumentException("Default instance must be immutable.");
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public /* synthetic */ Object clone() {
            zzb r02 = (zzb) this.zzb.zza(zze.zze, null, null);
            r02.zza = (MessageType) zzf();
            return r02;
        }

        public final BuilderType zza(MessageType r22) {
            if (this.zzb.equals(r22) == false) goto L6;
            return this;
        L6:
            if (this.zza.zzw() == true) goto L8;
            zzh();
        L8:
            zza(this.zza, r22);
            return this;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final /* synthetic */ zzajo zzb() {
            return (zzb) clone();
        }

        public final MessageType zzc() {
            MessageType r02 = (MessageType) zzf();
            if (r02.zzv() == false) goto L6;
            return r02;
        L6:
            throw new zzanv(r02);
        }

        public MessageType zzd() {
            if (this.zza.zzw() == false) goto L5;
            this.zza.zzt();
            return this.zza;
        L5:
            return this.zza;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaml
        public /* synthetic */ zzamm zze() {
            return zzc();
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaml
        public /* synthetic */ zzamm zzf() {
            return zzd();
        }

        public final void zzg() {
            if (this.zza.zzw() == true) goto L6;
            zzh();
            return;
        }

        public void zzh() {
            MessageType r02 = (MessageType) this.zzb.zzo();
            zza(r02, this.zza);
            this.zza = r02;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamo
        public final /* synthetic */ zzamm zzs() {
            return this.zzb;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamo
        public final boolean zzv() {
            return zzalf.zza(this.zza, false);
        }

        private static <MessageType> void zza(MessageType r12, MessageType r22) {
            zzamx.zza().zza(r12).zza(r12, r22);
        }
    }

    public static final class zzc implements zzakz<zzc> {
        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object r12) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakz
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakz
        public final zzaog zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakz
        public final zzaoj zzc() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakz
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakz
        public final boolean zze() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakz
        public final zzaml zza(zzaml r12, zzamm r22) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakz
        public final zzamr zza(zzamr r12, zzamr r22) {
            throw new NoSuchMethodError();
        }
    }

    public static abstract class zzd<MessageType extends zzd<MessageType, BuilderType>, BuilderType> extends zzalf<MessageType, BuilderType> implements zzamo {
        protected zzakx<zzc> zzc;

        public zzd() {
            this.zzc = zzakx.zzb();
        }

        public final zzakx<zzc> zza() {
            if (this.zzc.zzf() == false) goto L6;
            this.zzc = (zzakx) this.zzc.clone();
        L6:
            return this.zzc;
        }
    }

    public enum zze {
        public static final int zza = 1;
        public static final int zzb = 2;
        public static final int zzc = 3;
        public static final int zzd = 4;
        public static final int zze = 5;
        public static final int zzf = 6;
        public static final int zzg = 7;
        private static final /* synthetic */ int[] zzh = null;

        static {
            zzh = new int[]{1, 2, 3, 4, 5, 6, 7};
        }

        public static int[] zza() {
            return (int[]) zzh.clone();
        }
    }

    public static class zzf<ContainingType extends zzamm, Type> extends zzakr<ContainingType, Type> {
    }

    static {
        zzc = new ConcurrentHashMap();
    }

    public zzalf() {
        this.zzd = -1;
        this.zzb = zzanx.zzc();
    }

    public static /* synthetic */ boolean zza(zzalf r02, boolean r12) {
        return zzb(r02, false);
    }

    private final int zzb(zzanb<?> r12) {
        if (r12 != null) goto L6;
        return zzamx.zza().zza(this).zza(this);
    L6:
        return r12.zza(this);
    }

    public static <E> zzalm<E> zzp() {
        return zzana.zzd();
    }

    public boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L9;
        return false;
    L9:
        if (getClass() == r42.getClass()) goto L12;
        return false;
    L12:
        return zzamx.zza().zza(this).zzb(this, (zzalf) r42);
    }

    public int hashCode() {
        if (zzw() == false) goto L7;
        return zza();
    L7:
        if (this.zza != 0) goto L10;
        this.zza = zza();
    L10:
        return this.zza;
    }

    public String toString() {
        return zzamn.zza(this, super.toString());
    }

    public abstract Object zza(int r12, Object r22, Object r32);

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajm
    public final int zzi() {
        return this.zzd & f.API_PRIORITY_OTHER;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamm
    public final int zzl() {
        return zza(null);
    }

    public final <MessageType2 extends zzalf<MessageType2, BuilderType2>, BuilderType2 extends zzb<MessageType2, BuilderType2>> BuilderType2 zzm() {
        return (BuilderType2) zza(zze.zze, null, null);
    }

    public final BuilderType zzn() {
        return (BuilderType) ((zzb) zza(zze.zze, null, null)).zza(this);
    }

    public final MessageType zzo() {
        return (MessageType) zza(zze.zzd, null, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamm
    public final /* synthetic */ zzaml zzq() {
        return (zzb) zza(zze.zze, null, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamm
    public final /* synthetic */ zzaml zzr() {
        return ((zzb) zza(zze.zze, null, null)).zza(this);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamo
    public final /* synthetic */ zzamm zzs() {
        return (zzalf) zza(zze.zzf, null, null);
    }

    public final void zzt() {
        zzamx.zza().zza(this).zzd(this);
        zzu();
    }

    public final void zzu() {
        this.zzd &= f.API_PRIORITY_OTHER;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamo
    public final boolean zzv() {
        return zzb(this, true);
    }

    public final boolean zzw() {
        if ((this.zzd & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private final int zza() {
        return zzamx.zza().zza(this).zzb(this);
    }

    private static <T extends zzalf<T, ?>> T zzb(T r02, zzajv r12, zzaku r22) {
        zzakh r13 = r12.zzc();
        T r03 = (T) zza(r02, r13, r22);
        r13.zzc(0);
        return r03;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajm
    public final int zza(zzanb r32) {
        if (zzw() == false) goto L10;
        int r33 = zzb(r32);
        if (r33 < 0) goto L8;
        return r33;
    L8:
        throw new IllegalStateException(f5.f.q(r33, "serialized size must be non-negative, was "));
    L10:
        if (zzi() != Integer.MAX_VALUE) goto L12;
        int r34 = zzb(r32);
        zzb(r34);
        return r34;
    L12:
        return zzi();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajm
    public final void zzb(int r32) {
        if (r32 < 0) goto L6;
        int r02 = this.zzd & Integer.MIN_VALUE;
        this.zzd = (r32 & f.API_PRIORITY_OTHER) | r02;
        return;
    L6:
        throw new IllegalStateException(f5.f.q(r32, "serialized size must be non-negative, was "));
    }

    private static final <T extends zzalf<T, ?>> boolean zzb(T r32, boolean r42) {
        byte r02 = ((Byte) r32.zza(zze.zza, null, null)).byteValue();
        if (r02 != 1) goto L5;
        return true;
    L5:
        if (r02 != 0) goto L8;
        return false;
    L8:
        boolean r03 = zzamx.zza().zza(r32).zze(r32);
        if (r42 == false) goto L15;
        int r43 = zze.zzb;
        if (r03 == false) goto L13;
        Object r22 = r32;
    L14:
        r32.zza(r43, r22, null);
        goto L15
    L13:
        r22 = null;
    L15:
        return r03;
    }

    private static <T extends zzalf<T, ?>> T zza(T r12) {
        if (r12 != null) goto L4;
    L8:
        return r12;
    L4:
        if (zzb(r12, true) == true) goto L8;
        zzall r13 = new zzanv(r12).zza();
        r13.getClass();
        throw r13;
    }

    public static <T extends zzalf<?, ?>> T zza(Class<T> r32) {
        zzalf<?, ?> r02 = zzc.get(r32);
        if (r02 == null) goto L16;
    L9:
        if (r02 != null) goto L15;
        r02 = (T) ((zzalf) zzanz.zza(r32)).zza(zze.zzf, null, null);
        if (r02 == null) goto L14;
        zzc.put(r32, r02);
        goto L15
    L14:
        throw new IllegalStateException();
    L15:
        return (T) r02;
    L16:
        Class.forName(r32.getName(), true, r32.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r02 = zzc.get(r32);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    public static <T extends zzalf<T, ?>> T zza(T r02, zzajv r12, zzaku r22) {
        return (T) zza(zzb(r02, r12, r22));
    }

    public static <T extends zzalf<T, ?>> T zza(T r32, InputStream r42, zzaku r52) {
        if (r42 != null) goto L4;
        byte[] r43 = zzalh.zzb;
        zzakh r44 = zzakh.zza(r43, 0, r43.length, false);
    L6:
        return (T) zza(zza(r32, r44, r52));
    L4:
        r44 = new zzakj(r42, 4096, null);
        goto L6
    }

    public static <T extends zzalf<T, ?>> T zza(T r22, byte[] r32, zzaku r42) {
        return (T) zza(zza(r22, r32, 0, r32.length, r42));
    }

    private static <T extends zzalf<T, ?>> T zza(T r12, zzakh r22, zzaku r32) {
        T r13 = (T) r12.zzo();
        zzanb r02 = zzamx.zza().zza(r13);     // Catch: RuntimeException -> L5 IOException -> L7 zzanv -> L9 zzall -> L11
        r02.zza(r13, zzakl.zza(r22), r32);     // Catch: RuntimeException -> L5 IOException -> L7 zzanv -> L9 zzall -> L11
        r02.zzd(r13);     // Catch: RuntimeException -> L5 IOException -> L7 zzanv -> L9 zzall -> L11
        return r13;
    L11:
        e = move-exception;
        if (e.zzl() == true) goto L29;
        throw e;
    L29:
        throw new zzall(e);
    L9:
        e = move-exception;
        zzall r14 = e.zza();
        r14.getClass();
        throw r14;
    L7:
        e = move-exception;
        if ((e.getCause() instanceof zzall) == false) goto L23;
        throw ((zzall) e.getCause());
    L23:
        throw new zzall(e);
    L5:
        e = move-exception;
        if ((e.getCause() instanceof zzall) == true) goto L16;
        throw e;
    L16:
        throw ((zzall) e.getCause());
    }

    private static <T extends zzalf<T, ?>> T zza(T r6, byte[] r7, int r8, int r9, zzaku r10) {
        if (r9 != 0) goto L4;
        return r6;
    L4:
        T r62 = (T) r6.zzo();
        zzanb r82 = zzamx.zza().zza(r62);     // Catch: IOException -> L7 zzanv -> L9 zzall -> L11 IndexOutOfBoundsException -> L13
        r82.zza(r62, r7, 0, r9, new zzaju(r10));     // Catch: IOException -> L7 zzanv -> L9 zzall -> L11 IndexOutOfBoundsException -> L13
        r82.zzd(r62);     // Catch: IOException -> L7 zzanv -> L9 zzall -> L11 IndexOutOfBoundsException -> L13
        return r62;
    L11:
        e = move-exception;
        if (e.zzl() == true) goto L26;
        throw e;
    L26:
        throw new zzall(e);
    L9:
        e = move-exception;
        zzall r63 = e.zza();
        r63.getClass();
        throw r63;
    L7:
        e = move-exception;
        if ((e.getCause() instanceof zzall) == false) goto L20;
        throw ((zzall) e.getCause());
    L20:
        throw new zzall(e);
    L13:
        zzall r64 = zzall.zzj();
        r64.getClass();
        throw r64;
    }

    public static <E> zzalm<E> zza(zzalm<E> r12) {
        return r12.zza(r12.size() << 1);
    }

    public static Object zza(Method r02, Object r12, Object... r22) {
        return r02.invoke(r12, r22);
    L15:
        e = move-exception;
        throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
    L4:
        e = move-exception;
        Throwable r03 = e.getCause();
        if ((r03 instanceof RuntimeException) == true) goto L14;
        if ((r03 instanceof Error) == false) goto L12;
        throw ((Error) r03);
    L12:
        throw new RuntimeException("Unexpected exception thrown by generated accessor method.", r03);
    L14:
        throw ((RuntimeException) r03);
    }

    public static Object zza(zzamm r12, String r22, Object[] r32) {
        return new zzamz(r12, r22, r32);
    }

    public static <T extends zzalf<?, ?>> void zza(Class<T> r12, T r22) {
        r22.zzu();
        zzc.put(r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamm
    public final void zza(zzakn r22) {
        zzamx.zza().zza(this).zza(this, zzakp.zza(r22));
    }
}
