package com.google.android.gms.internal.mlkit_code_scanner;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzv extends zzs {
    private final transient zzr zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    public zzv(zzr r12, Object[] r22, int r32, int r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r42;
    }

    public static /* bridge */ /* synthetic */ int zzh(zzv r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ Object[] zzi(zzv r02) {
        return r02.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_code_scanner.zzl, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object r42) {
        if ((r42 instanceof Map.Entry) == false) goto L10;
        Map.Entry r43 = (Map.Entry) r42;
        Object r02 = r43.getKey();
        Object r44 = r43.getValue();
        if (r44 == null) goto L10;
        if (r44.equals(this.zza.get(r02)) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_code_scanner.zzs, com.google.android.gms.internal.mlkit_code_scanner.zzl, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzf().zzh(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_code_scanner.zzl
    public final int zza(Object[] r22, int r32) {
        return zzf().zza(r22, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_code_scanner.zzs, com.google.android.gms.internal.mlkit_code_scanner.zzl
    public final zzaa zzd() {
        return zzf().zzh(0);
    }

    @Override // com.google.android.gms.internal.mlkit_code_scanner.zzs
    public final zzp zzg() {
        return new zzu(this);
    }
}
