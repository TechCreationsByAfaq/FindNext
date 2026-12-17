package com.google.android.gms.internal.fido;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* loaded from: classes.dex */
public abstract class zzbi extends zzbj implements NavigableSet, zzbz {
    final transient Comparator zza;
    transient zzbi zzb;

    public zzbi(Comparator r12) {
        this.zza = r12;
    }

    public static zzbu zzq(Comparator r22) {
        if (zzbp.zza.equals(r22) == true) goto L5;
        int r12 = zzaz.zzd;
        return new zzbu(zzbs.zza, r22);
    L5:
        return zzbu.zzc;
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object r22) {
        r22.getClass();
        return zzbk.zza(zzp(r22, true), null);
    }

    @Override // java.util.SortedSet, com.google.android.gms.internal.fido.zzbz
    public final Comparator comparator() {
        return this.zza;
    }

    @Override // java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return zzr();
    }

    @Override // java.util.NavigableSet
    public final /* bridge */ /* synthetic */ NavigableSet descendingSet() {
        return zzl();
    }

    @Override // java.util.SortedSet
    public Object first() {
        return zzd().next();
    }

    @Override // java.util.NavigableSet
    public Object floor(Object r22) {
        r22.getClass();
        return zzbm.zza(zzm(r22, true).zzr(), null);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* synthetic */ SortedSet headSet(Object r22) {
        r22.getClass();
        return zzm(r22, false);
    }

    @Override // java.util.NavigableSet
    public Object higher(Object r22) {
        r22.getClass();
        return zzbk.zza(zzp(r22, false), null);
    }

    @Override // com.google.android.gms.internal.fido.zzbc, com.google.android.gms.internal.fido.zzav, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // java.util.SortedSet
    public Object last() {
        return zzr().next();
    }

    @Override // java.util.NavigableSet
    public Object lower(Object r22) {
        r22.getClass();
        return zzbm.zza(zzm(r22, false).zzr(), null);
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object r32, Object r42) {
        return zzn(r32, true, r42, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* synthetic */ SortedSet tailSet(Object r22) {
        r22.getClass();
        return zzp(r22, true);
    }

    @Override // com.google.android.gms.internal.fido.zzbc, com.google.android.gms.internal.fido.zzav
    public abstract zzcb zzd();

    public abstract zzbi zzf();

    public final zzbi zzl() {
        zzbi r02 = this.zzb;
        if (r02 != null) goto L6;
        zzbi r03 = zzf();
        this.zzb = r03;
        r03.zzb = this;
        return r03;
    L6:
        return r02;
    }

    public abstract zzbi zzm(Object r12, boolean r22);

    public final zzbi zzn(Object r22, boolean r32, Object r42, boolean r52) {
        r22.getClass();
        r42.getClass();
        if (this.zza.compare(r22, r42) > 0) goto L5;
        boolean r02 = true;
    L6:
        zzap.zzc(r02);
        return zzo(r22, r32, r42, r52);
    L5:
        r02 = false;
        goto L6
    }

    public abstract zzbi zzo(Object r12, boolean r22, Object r32, boolean r42);

    public abstract zzbi zzp(Object r12, boolean r22);

    public abstract zzcb zzr();

    @Override // java.util.NavigableSet
    public final /* bridge */ /* synthetic */ NavigableSet subSet(Object r12, boolean r22, Object r32, boolean r42) {
        return zzn(r12, r22, r32, r42);
    }

    @Override // java.util.NavigableSet
    public final /* synthetic */ NavigableSet headSet(Object r12, boolean r22) {
        r12.getClass();
        return zzm(r12, r22);
    }

    @Override // java.util.NavigableSet
    public final /* synthetic */ NavigableSet tailSet(Object r12, boolean r22) {
        r12.getClass();
        return zzp(r12, r22);
    }
}
