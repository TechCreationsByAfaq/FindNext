package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.zzes;
import com.google.android.gms.internal.auth.zzeu;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class zzeu<MessageType extends zzeu<MessageType, BuilderType>, BuilderType extends zzes<MessageType, BuilderType>> extends zzdp<MessageType, BuilderType> {
    private static final Map zzb = null;
    protected zzgz zzc;

    static {
        zzb = new ConcurrentHashMap();
    }

    public zzeu() {
        this.zzc = zzgz.zza();
    }

    public static zzeu zza(Class r42) {
        Map r02 = zzb;
        zzeu r12 = (zzeu) r02.get(r42);
        if (r12 == null) goto L16;
    L9:
        if (r12 != null) goto L15;
        r12 = (zzeu) ((zzeu) zzhi.zze(r42)).zzi(6, null, null);
        if (r12 == null) goto L14;
        r02.put(r42, r12);
        goto L15
    L14:
        throw new IllegalStateException();
    L15:
        return r12;
    L16:
        Class.forName(r42.getName(), true, r42.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r12 = (zzeu) r02.get(r42);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    public static zzeu zzb(zzeu r32, byte[] r42) {
        zzeu r33 = zzj(r32, r42, 0, r42.length, zzek.zza);
        if (r33 == null) goto L17;
        byte r12 = ((Byte) r33.zzi(1, null, null)).byteValue();
        if (r12 == 1) goto L17;
        if (r12 == 0) goto L15;
        boolean r13 = zzge.zza().zzb(r33.getClass()).zzi(r33);
        if (true == r13) goto L11;
        zzeu r43 = null;
    L12:
        r33.zzi(2, r43, null);
        if (r13 == false) goto L15;
    L11:
        r43 = r33;
    L15:
        zzfa r44 = new zzgx(r33).zza();
        r44.zze(r33);
        throw r44;
    L17:
        return r33;
    }

    public static zzey zzc() {
        return zzgf.zze();
    }

    public static Object zze(Method r02, Object r12, Object... r22) {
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

    public static Object zzf(zzfw r12, String r22, Object[] r32) {
        return new zzgg(r12, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", r32);
    }

    public static void zzg(Class r12, zzeu r22) {
        zzb.put(r12, r22);
    }

    private static zzeu zzj(zzeu r6, byte[] r7, int r8, int r9, zzek r10) {
        zzeu r62 = (zzeu) r6.zzi(4, null, null);
        zzgh r82 = zzge.zza().zzb(r62.getClass());     // Catch: IOException -> L8 zzgx -> L10 zzfa -> L12 IndexOutOfBoundsException -> L14
        r82.zzg(r62, r7, 0, r9, new zzds(r10));     // Catch: IOException -> L8 zzgx -> L10 zzfa -> L12 IndexOutOfBoundsException -> L14
        r82.zze(r62);     // Catch: IOException -> L8 zzgx -> L10 zzfa -> L12 IndexOutOfBoundsException -> L14
        if (r62.zza != 0) goto L7;
        return r62;
    L7:
        throw new RuntimeException();     // Catch: IOException -> L8 zzgx -> L10 zzfa -> L12 IndexOutOfBoundsException -> L14
    L12:
        e = move-exception;
        e.zze(r62);
        throw e;
    L10:
        e = move-exception;
        zzfa r72 = e.zza();
        r72.zze(r62);
        throw r72;
    L8:
        e = move-exception;
        if ((e.getCause() instanceof zzfa) == true) goto L19;
        zzfa r83 = new zzfa(e);
        r83.zze(r62);
        throw r83;
    L19:
        throw ((zzfa) e.getCause());
    L14:
        zzfa r73 = zzfa.zzf();
        r73.zze(r62);
        throw r73;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L9;
        return false;
    L9:
        if (getClass() == r42.getClass()) goto L12;
        return false;
    L12:
        return zzge.zza().zzb(getClass()).zzh(this, (zzeu) r42);
    }

    public final int hashCode() {
        int r02 = this.zza;
        if (r02 == 0) goto L5;
        return r02;
    L5:
        int r03 = zzge.zza().zzb(getClass()).zza(this);
        this.zza = r03;
        return r03;
    }

    public final String toString() {
        return zzfy.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.auth.zzfw
    public final /* synthetic */ zzfv zzd() {
        zzes r02 = (zzes) zzi(5, null, null);
        r02.zze(this);
        return r02;
    }

    @Override // com.google.android.gms.internal.auth.zzfx
    public final /* synthetic */ zzfw zzh() {
        return (zzeu) zzi(6, null, null);
    }

    public abstract Object zzi(int r12, Object r22, Object r32);
}
