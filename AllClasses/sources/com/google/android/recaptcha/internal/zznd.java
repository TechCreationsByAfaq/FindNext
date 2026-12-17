package com.google.android.recaptcha.internal;

import com.google.android.gms.common.api.f;
import com.google.android.recaptcha.internal.zzmx;
import com.google.android.recaptcha.internal.zznd;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class zznd<MessageType extends zznd<MessageType, BuilderType>, BuilderType extends zzmx<MessageType, BuilderType>> extends zzko<MessageType, BuilderType> {
    private static final Map zzb = null;
    protected zzpm zzc;
    private int zzd;

    static {
        zzb = new ConcurrentHashMap();
    }

    public zznd() {
        this.zzd = -1;
        this.zzc = zzpm.zzc();
    }

    public static zznj zzA() {
        return zznx.zzf();
    }

    public static zznk zzB() {
        return zzot.zze();
    }

    public static zznk zzC(zznk r12) {
        int r02 = r12.size();
        return r12.zzd(r02 + r02);
    }

    public static Object zzE(Method r02, Object r12, Object... r22) {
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

    public static Object zzF(zzoi r12, String r22, Object[] r32) {
        return new zzou(r12, r22, r32);
    }

    public static void zzI(Class r12, zznd r22) {
        r22.zzH();
        zzb.put(r12, r22);
    }

    public static final boolean zzK(zznd r42, boolean r52) {
        byte r22 = ((Byte) r42.zzh(1, null, null)).byteValue();
        if (r22 != 1) goto L5;
        return true;
    L5:
        if (r22 != 0) goto L8;
        return false;
    L8:
        boolean r23 = zzos.zza().zzb(r42.getClass()).zzl(r42);
        if (r52 == false) goto L14;
        if (true == r23) goto L12;
        zznd r53 = null;
    L13:
        r42.zzh(2, r53, null);
        goto L14
    L12:
        r53 = r42;
    L14:
        return r23;
    }

    private final int zzf(zzow r22) {
        return zzos.zza().zzb(getClass()).zza(this);
    }

    private static zznd zzg(zznd r12) {
        if (r12 != null) goto L4;
    L8:
        return r12;
    L4:
        if (zzK(r12, true) == true) goto L8;
        throw new zzpk(r12).zza();
    }

    private static zznd zzi(zznd r6, byte[] r7, int r8, int r9, zzmo r10) {
        if (r9 != 0) goto L4;
        return r6;
    L4:
        zznd r62 = r6.zzv();
        zzow r82 = zzos.zza().zzb(r62.getClass());     // Catch: IOException -> L7 zzpk -> L9 zznn -> L11 IndexOutOfBoundsException -> L13
        r82.zzi(r62, r7, 0, r9, new zzkt(r10));     // Catch: IOException -> L7 zzpk -> L9 zznn -> L11 IndexOutOfBoundsException -> L13
        r82.zzf(r62);     // Catch: IOException -> L7 zzpk -> L9 zznn -> L11 IndexOutOfBoundsException -> L13
        return r62;
    L11:
        e = move-exception;
        if (e.zzb() == true) goto L26;
        throw e;
    L26:
        throw new zznn(e);
    L9:
        e = move-exception;
        throw e.zza();
    L7:
        e = move-exception;
        if ((e.getCause() instanceof zznn) == false) goto L20;
        throw ((zznn) e.getCause());
    L20:
        throw new zznn(e);
    L14:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static zznc zzs(zzoi r6, Object r7, zzoi r8, zzng r9, int r10, zzpw r11, Class r12) {
        return new zznc(r6, "", null, new zznb(null, r10, r11, false, false), r12);
    }

    public static /* bridge */ /* synthetic */ zznd zzt(zznd r02, byte[] r12, int r22, int r32, zzmo r42) {
        return zzi(r02, r12, 0, r32, r42);
    }

    public static zznd zzu(Class r42) {
        Map r02 = zzb;
        zznd r12 = (zznd) r02.get(r42);
        if (r12 == null) goto L16;
    L9:
        if (r12 != null) goto L15;
        r12 = (zznd) ((zznd) zzps.zze(r42)).zzh(6, null, null);
        if (r12 == null) goto L14;
        r02.put(r42, r12);
        goto L15
    L14:
        throw new IllegalStateException();
    L15:
        return r12;
    L16:
        Class.forName(r42.getName(), true, r42.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r12 = (zznd) r02.get(r42);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    public static zznd zzw(zznd r32, InputStream r42) {
        if (r42 != null) goto L4;
        byte[] r43 = zznl.zzb;
        int r02 = r43.length;
        zzli r44 = zzli.zzH(r43, 0, 0, false);
    L5:
        int r03 = zzmo.zzb;
        int r04 = zzos.zza;
        zzmo r05 = zzmo.zza;
        zznd r33 = r32.zzv();
        zzow r12 = zzos.zza().zzb(r33.getClass());     // Catch: RuntimeException -> L9 IOException -> L11 zzpk -> L13 zznn -> L15
        r12.zzh(r33, zzlj.zzq(r44), r05);     // Catch: RuntimeException -> L9 IOException -> L11 zzpk -> L13 zznn -> L15
        r12.zzf(r33);     // Catch: RuntimeException -> L9 IOException -> L11 zzpk -> L13 zznn -> L15
        zzg(r33);
        return r33;
    L15:
        e = move-exception;
        if (e.zzb() == true) goto L33;
        throw e;
    L33:
        throw new zznn(e);
    L13:
        e = move-exception;
        throw e.zza();
    L11:
        e = move-exception;
        if ((e.getCause() instanceof zznn) == false) goto L27;
        throw ((zznn) e.getCause());
    L27:
        throw new zznn(e);
    L9:
        e = move-exception;
        if ((e.getCause() instanceof zznn) == true) goto L20;
        throw e;
    L20:
        throw ((zznn) e.getCause());
    L4:
        r44 = new zzlg(r42, 4096, null);
        goto L5
    }

    public static zznd zzx(zznd r32, byte[] r42) {
        int r02 = zzmo.zzb;
        int r03 = zzos.zza;
        zznd r33 = zzi(r32, r42, 0, r42.length, zzmo.zza);
        zzg(r33);
        return r33;
    }

    public static zzni zzy() {
        return zzne.zzf();
    }

    public static zzni zzz(zzni r12) {
        int r02 = r12.size();
        return r12.zzg(r02 + r02);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L9;
        return false;
    L9:
        if (getClass() == r42.getClass()) goto L11;
        return false;
    L11:
        Class<?> r02 = getClass();
        return zzos.zza().zzb(r02).zzk(this, (zznd) r42);
    }

    public final int hashCode() {
        if (zzL() == true) goto L9;
        int r02 = this.zza;
        if (r02 != 0) goto L10;
        int r03 = zzn();
        this.zza = r03;
        return r03;
    L10:
        return r02;
    L9:
        return zzn();
    }

    public final String toString() {
        return zzok.zza(this, super.toString());
    }

    @Override // com.google.android.recaptcha.internal.zzoi
    public final zzoq zzD() {
        return (zzoq) zzh(7, null, null);
    }

    public final void zzG() {
        zzos.zza().zzb(getClass()).zzf(this);
        zzH();
    }

    public final void zzH() {
        this.zzd &= f.API_PRIORITY_OTHER;
    }

    public final void zzJ(int r22) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | f.API_PRIORITY_OTHER;
    }

    public final boolean zzL() {
        if ((this.zzd & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzko
    public final int zza(zzow r42) {
        if (zzL() == false) goto L9;
        int r43 = r42.zza(this);
        if (r43 < 0) goto L8;
        return r43;
    L8:
        throw new IllegalStateException(f5.f.q(r43, "serialized size must be non-negative, was "));
    L9:
        int r02 = this.zzd & f.API_PRIORITY_OTHER;
        if (r02 != Integer.MAX_VALUE) goto L17;
        int r44 = r42.zza(this);
        if (r44 < 0) goto L16;
        this.zzd = (this.zzd & Integer.MIN_VALUE) | r44;
        return r44;
    L16:
        throw new IllegalStateException(f5.f.q(r44, "serialized size must be non-negative, was "));
    L17:
        return r02;
    }

    @Override // com.google.android.recaptcha.internal.zzoi
    public final /* synthetic */ zzoh zzad() {
        return (zzmx) zzh(5, null, null);
    }

    @Override // com.google.android.recaptcha.internal.zzoi
    public final /* synthetic */ zzoh zzae() {
        zzmx r02 = (zzmx) zzh(5, null, null);
        r02.zzh(this);
        return r02;
    }

    @Override // com.google.android.recaptcha.internal.zzoi
    public final void zze(zzln r32) {
        zzos.zza().zzb(getClass()).zzj(this, zzlo.zza(r32));
    }

    public abstract Object zzh(int r12, Object r22, Object r32);

    @Override // com.google.android.recaptcha.internal.zzoj
    public final /* synthetic */ zzoi zzm() {
        return (zznd) zzh(6, null, null);
    }

    public final int zzn() {
        return zzos.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.recaptcha.internal.zzoi
    public final int zzo() {
        if (zzL() == false) goto L9;
        int r02 = zzf(null);
        if (r02 < 0) goto L8;
    L15:
        return r02;
    L8:
        throw new IllegalStateException(f5.f.q(r02, "serialized size must be non-negative, was "));
    L9:
        r02 = this.zzd & f.API_PRIORITY_OTHER;
        if (r02 != Integer.MAX_VALUE) goto L15;
        r02 = zzf(null);
        if (r02 < 0) goto L17;
        this.zzd = (this.zzd & Integer.MIN_VALUE) | r02;
        goto L15
    L17:
        throw new IllegalStateException(f5.f.q(r02, "serialized size must be non-negative, was "));
    }

    @Override // com.google.android.recaptcha.internal.zzoj
    public final boolean zzp() {
        return zzK(this, true);
    }

    public final zzmx zzq() {
        return (zzmx) zzh(5, null, null);
    }

    public final zzmx zzr() {
        zzmx r02 = (zzmx) zzh(5, null, null);
        r02.zzh(this);
        return r02;
    }

    public final zznd zzv() {
        return (zznd) zzh(4, null, null);
    }
}
