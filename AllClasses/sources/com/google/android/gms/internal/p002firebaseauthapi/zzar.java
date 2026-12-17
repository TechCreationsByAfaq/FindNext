package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzar<K, V> extends zzaq<Map.Entry<K, V>> {
    private final transient zzal<K, V> zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    public zzar(zzal<K, V> r12, Object[] r22, int r32, int r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r42;
    }

    public static /* bridge */ /* synthetic */ int zza(zzar r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ Object[] zzb(zzar r02) {
        return r02.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag, java.util.AbstractCollection, java.util.Collection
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaq, com.google.android.gms.internal.p002firebaseauthapi.zzag, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    public final zzay<Map.Entry<K, V>> zzd() {
        return (zzay) zzc().iterator();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaq
    public final zzah<Map.Entry<K, V>> zzf() {
        return new zzau(this);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    public final int zza(Object[] r22, int r32) {
        return zzc().zza(r22, r32);
    }
}
