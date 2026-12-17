package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzams<T> implements zzanb<T> {
    private final zzamm zza;
    private final zzanu<?, ?> zzb;
    private final boolean zzc;
    private final zzakw<?> zzd;

    private zzams(zzanu<?, ?> r12, zzakw<?> r22, zzamm r32) {
        this.zzb = r12;
        this.zzc = r22.zza(r32);
        this.zzd = r22;
        this.zza = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final int zza(T r32) {
        zzanu<?, ?> r02 = this.zzb;
        int r03 = r02.zzb(r02.zzd(r32));
        if (this.zzc == true) goto L5;
        return r03;
    L5:
        return r03 + this.zzd.zza(r32).zza();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final int zzb(T r32) {
        int r02 = this.zzb.zzd(r32).hashCode();
        if (this.zzc == true) goto L5;
        return r02;
    L5:
        return (r02 * 53) + this.zzd.zza(r32).hashCode();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zzd(T r22) {
        this.zzb.zzf(r22);
        this.zzd.zzc(r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final boolean zze(T r22) {
        return this.zzd.zza(r22).zzg();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final boolean zzb(T r32, T r42) {
        if (this.zzb.zzd(r32).equals(this.zzb.zzd(r42)) == true) goto L7;
        return false;
    L7:
        if (this.zzc == true) goto L9;
        return true;
    L9:
        return this.zzd.zza(r32).equals(this.zzd.zza(r42));
    }

    public static <T> zzams<T> zza(zzanu<?, ?> r12, zzakw<?> r22, zzamm r32) {
        return new zzams(r12, r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final T zza() {
        zzamm r02 = this.zza;
        if ((r02 instanceof zzalf) == false) goto L7;
        return (T) ((zzalf) r02).zzo();
    L7:
        return (T) r02.zzq().zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T r22, T r32) {
        zzand.zza(this.zzb, r22, r32);
        if (this.zzc == false) goto L6;
        zzand.zza(this.zzd, r22, r32);
        return;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T r12, zzanc r13, zzaku r14) {
        zzanu<?, ?> r02 = this.zzb;
        zzakw<?> r15 = this.zzd;
        Object r22 = r02.zzc(r12);
        zzakx<T> r32 = r15.zzb(r12);
    L47:
    L15:
        th = move-exception;
        r02.zzb(r12, r22);
        throw th;
    L5:
        if (r13.zzc() == Integer.MAX_VALUE) goto L6;
        int r42 = r13.zzd();     // Catch: Throwable -> L15
        int r7 = 0;
        if (r42 != 11) goto L11;
        Object r43 = null;
        zzajv r6 = null;
    L21:
        if (r13.zzc() == Integer.MAX_VALUE) goto L34;
        int r8 = r13.zzd();     // Catch: Throwable -> L15
        if (r8 == 16) goto L24;
        if (r8 == 26) goto L27;
        if (r8 == 12) goto L34;
        if (r13.zzt() == true) goto L21;
    L27:
        if (r43 != null) goto L28;
        r6 = r13.zzp();     // Catch: Throwable -> L15
        goto L21
    L28:
        r15.zza(r13, r43, r14, r32);     // Catch: Throwable -> L15
        goto L21
    L24:
        r7 = r13.zzj();     // Catch: Throwable -> L15
        r43 = r15.zza(r14, this.zza, r7);     // Catch: Throwable -> L15
    L34:
        if (r13.zzd() != 12) goto L44;
        if (r6 == null) goto L39;
        if (r43 == null) goto L38;
        r15.zza(r6, r43, r14, r32);     // Catch: Throwable -> L15
        goto L39
    L38:
        r02.zza(r22, r7, r6);     // Catch: Throwable -> L15
    L39:
        boolean r44 = true;
    L40:
        if (r44 == true) goto L47;
        r02.zzb(r12, r22);
        return;
    L44:
        throw zzall.zzb();     // Catch: Throwable -> L15
    L11:
        if ((r42 & 7) != 2) goto L18;
        Object r45 = r15.zza(r14, this.zza, r42 >>> 3);     // Catch: Throwable -> L15
        if (r45 == null) goto L17;
        r15.zza(r13, r45, r14, r32);     // Catch: Throwable -> L15
        goto L39
    L17:
        r44 = r02.zza(r22, r13, 0);     // Catch: Throwable -> L15
        goto L40
    L18:
        r44 = r13.zzt();     // Catch: Throwable -> L15
        goto L40
    L6:
        r02.zzb(r12, r22);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T r10, byte[] r11, int r12, int r13, zzaju r14) {
        zzalf r02 = (zzalf) r10;
        zzanx r15 = r02.zzb;
        if (r15 != zzanx.zzc()) goto L5;
        r15 = zzanx.zzd();
        r02.zzb = r15;
    L5:
        ((zzalf.zzd) r10).zza();
        zzalf.zzf r03 = null;
    L6:
        if (r12 >= r13) goto L37;
        int r42 = zzajr.zzc(r11, r12, r14);
        int r22 = r14.zza;
        if (r22 != 11) goto L10;
        int r122 = 0;
        zzajv r23 = null;
    L18:
        if (r42 >= r13) goto L34;
        r42 = zzajr.zzc(r11, r42, r14);
        int r52 = r14.zza;
        int r6 = r52 >>> 3;
        int r7 = r52 & 7;
        if (r6 != 2) goto L22;
        if (r7 != 0) goto L32;
        r42 = zzajr.zzc(r11, r42, r14);
        r122 = r14.zza;
        r03 = (zzalf.zzf) this.zzd.zza(r14.zzd, this.zza, r122);
    L32:
        if (r52 == 12) goto L34;
        r42 = zzajr.zza(r52, r11, r42, r13, r14);
        goto L18
    L22:
        if (r6 != 3) goto L32;
        if (r03 != null) goto L27;
        if (r7 != 2) goto L32;
        r42 = zzajr.zza(r11, r42, r14);
        r23 = (zzajv) r14.zzc;
        goto L18
    L27:
        zzamx.zza();
        throw new NoSuchMethodError();
    L34:
        if (r23 == null) goto L36;
        r15.zza((r122 << 3) | 2, r23);
    L36:
        r12 = r42;
        goto L6
    L10:
        if ((r22 & 7) == 2) goto L11;
        r12 = zzajr.zza(r22, r11, r42, r13, r14);
        goto L6
    L11:
        r03 = (zzalf.zzf) this.zzd.zza(r14.zzd, this.zza, r22 >>> 3);
        if (r03 != null) goto L14;
        r12 = zzajr.zza(r22, r11, r42, r13, r15, r14);
        goto L6
    L14:
        zzamx.zza();
        throw new NoSuchMethodError();
    L37:
        if (r12 != r13) goto L40;
        return;
    L40:
        throw zzall.zzg();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T r6, zzaol r7) {
        Iterator r02 = this.zzd.zza(r6).zzd();
    L4:
        if (r02.hasNext() == false) goto L17;
        Map.Entry r12 = (Map.Entry) r02.next();
        zzakz r22 = (zzakz) r12.getKey();
        if (r22.zzc() != zzaoj.zzi) goto L16;
        if (r22.zze() == true) goto L16;
        if (r22.zzd() == true) goto L16;
        if ((r12 instanceof zzalp) == true) goto L13;
        r7.zza(r22.zza(), r12.getValue());
        goto L4
    L13:
        r7.zza(r22.zza(), ((zzalp) r12).zza().zzb());
    L16:
        throw new IllegalStateException("Found invalid MessageSet item.");
    L17:
        zzanu<?, ?> r03 = this.zzb;
        r03.zza(r03.zzd(r6), r7);
    }
}
