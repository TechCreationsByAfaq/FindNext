package com.google.android.gms.internal.fido;

import java.util.Iterator;

/* loaded from: classes.dex */
final class zzbt extends zzbc {
    static final zzbt zza = null;
    private static final Object[] zzd = null;
    final transient Object[] zzb;
    final transient Object[] zzc;
    private final transient int zze;
    private final transient int zzf;
    private final transient int zzg;

    static {
        Object[] r42 = new Object[0];
        zzd = r42;
        zza = new zzbt(r42, 0, r42, 0, 0);
    }

    public zzbt(Object[] r12, int r22, Object[] r32, int r42, int r52) {
        this.zzb = r12;
        this.zze = r22;
        this.zzc = r32;
        this.zzf = r42;
        this.zzg = r52;
    }

    @Override // com.google.android.gms.internal.fido.zzav, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object r52) {
        Object[] r02 = this.zzc;
        if (r52 != null) goto L5;
    L16:
        return false;
    L5:
        if (r02.length == 0) goto L16;
        int r22 = zzau.zza(r52.hashCode());
    L8:
        int r23 = r22 & this.zzf;
        Object r32 = r02[r23];
        if (r32 == null) goto L10;
        if (r32.equals(r52) == true) goto L13;
        r22 = r23 + 1;
        goto L8
    L13:
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.fido.zzbc, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.fido.zzbc, com.google.android.gms.internal.fido.zzav, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzi().zzk(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zza(Object[] r32, int r42) {
        System.arraycopy(this.zzb, 0, r32, 0, this.zzg);
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.fido.zzbc, com.google.android.gms.internal.fido.zzav
    public final zzcb zzd() {
        return zzi().zzk(0);
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final Object[] zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.fido.zzbc
    public final boolean zzg() {
        return true;
    }

    @Override // com.google.android.gms.internal.fido.zzbc
    public final zzaz zzj() {
        return zzaz.zzh(this.zzb, this.zzg);
    }
}
