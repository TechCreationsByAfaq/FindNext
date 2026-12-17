package com.google.android.gms.internal.fido;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
final class zzbu extends zzbi {
    static final zzbu zzc = null;
    final transient zzaz zzd;

    static {
        int r12 = zzaz.zzd;
        zzc = new zzbu(zzbs.zza, zzbp.zza);
    }

    public zzbu(zzaz r12, Comparator r22) {
        super(r22);
        this.zzd = r12;
    }

    @Override // com.google.android.gms.internal.fido.zzbi, java.util.NavigableSet
    public final Object ceiling(Object r22) {
        int r23 = zzt(r22, true);
        if (r23 != this.zzd.size()) goto L7;
        return null;
    L7:
        return this.zzd.get(r23);
    }

    @Override // com.google.android.gms.internal.fido.zzav, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object r42) {
        if (r42 != null) goto L10;
    L8:
        return false;
    L10:
        if (Collections.binarySearch(this.zzd, r42, this.zza) < 0) goto L8;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection r7) {
        if ((r7 instanceof zzbo) == false) goto L6;
        r7 = ((zzbo) r7).zza();
    L6:
        if (zzca.zza(this.zza, r7) == false) goto L28;
        if (r7.size() <= 1) goto L28;
        zzcc r02 = this.zzd.zzk(0);
        Iterator r72 = r7.iterator();
        if (r02.hasNext() == true) goto L13;
        return false;
    L13:
        Object r32 = r72.next();
        E r42 = r02.next();
    L30:
        int r52 = this.zza.compare(r42, r32);     // Catch: Throwable -> L29
        if (r52 < 0) goto L17;
        if (r52 != 0) goto L26;
        if (r72.hasNext() == false) goto L23;
        r32 = r72.next();     // Catch: Throwable -> L29
        goto L30
    L23:
        return true;
    L17:
        if (r02.hasNext() == false) goto L18;
        r42 = r02.next();     // Catch: Throwable -> L29
        goto L30
    L18:
        return false;
    L26:
        return false;
    L28:
        return super.containsAll(r7);
    }

    @Override // com.google.android.gms.internal.fido.zzbi, java.util.NavigableSet
    public final /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return zzr();
    }

    @Override // com.google.android.gms.internal.fido.zzbc, java.util.Collection, java.util.Set
    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof Set) == true) goto L8;
        return false;
    L8:
        Set r72 = (Set) r7;
        if (this.zzd.size() == r72.size()) goto L12;
        return false;
    L12:
        if (isEmpty() == false) goto L15;
        return true;
    L15:
        if (zzca.zza(this.zza, r72) == false) goto L28;
        Iterator r73 = r72.iterator();
        zzcc r12 = this.zzd.zzk(0);     // Catch: Throwable -> L26
    L18:
        if (r12.hasNext() == false) goto L25;
        E r32 = r12.next();     // Catch: Throwable -> L26
        Object r42 = r73.next();     // Catch: Throwable -> L26
        if (r42 == null) goto L24;
        if (this.zza.compare(r32, r42) == 0) goto L18;
    L24:
        return false;
    L25:
        return true;
    L26:
        return false;
    L28:
        return containsAll(r72);
    }

    @Override // com.google.android.gms.internal.fido.zzbi, java.util.SortedSet
    public final Object first() {
        if (isEmpty() == true) goto L7;
        return this.zzd.get(0);
    L7:
        throw new NoSuchElementException();
    }

    @Override // com.google.android.gms.internal.fido.zzbi, java.util.NavigableSet
    public final Object floor(Object r22) {
        int r23 = zzs(r22, true) - 1;
        if (r23 != (-1)) goto L7;
        return null;
    L7:
        return this.zzd.get(r23);
    }

    @Override // com.google.android.gms.internal.fido.zzbi, java.util.NavigableSet
    public final Object higher(Object r22) {
        int r23 = zzt(r22, false);
        if (r23 != this.zzd.size()) goto L7;
        return null;
    L7:
        return this.zzd.get(r23);
    }

    @Override // com.google.android.gms.internal.fido.zzbi, com.google.android.gms.internal.fido.zzbc, com.google.android.gms.internal.fido.zzav, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.zzd.zzk(0);
    }

    @Override // com.google.android.gms.internal.fido.zzbi, java.util.SortedSet
    public final Object last() {
        if (isEmpty() == true) goto L7;
        return this.zzd.get(r0.size() - 1);
    L7:
        throw new NoSuchElementException();
    }

    @Override // com.google.android.gms.internal.fido.zzbi, java.util.NavigableSet
    public final Object lower(Object r22) {
        int r23 = zzs(r22, false) - 1;
        if (r23 != (-1)) goto L7;
        return null;
    L7:
        return this.zzd.get(r23);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzd.size();
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zza(Object[] r22, int r32) {
        return this.zzd.zza(r22, 0);
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zzb() {
        return this.zzd.zzb();
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zzc() {
        return this.zzd.zzc();
    }

    @Override // com.google.android.gms.internal.fido.zzbi, com.google.android.gms.internal.fido.zzbc, com.google.android.gms.internal.fido.zzav
    public final zzcb zzd() {
        return this.zzd.zzk(0);
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final Object[] zze() {
        return this.zzd.zze();
    }

    @Override // com.google.android.gms.internal.fido.zzbi
    public final zzbi zzf() {
        Comparator r02 = Collections.reverseOrder(this.zza);
        if (isEmpty() == false) goto L6;
        return zzbi.zzq(r02);
    L6:
        return new zzbu(this.zzd.zzf(), r02);
    }

    @Override // com.google.android.gms.internal.fido.zzbc
    public final zzaz zzi() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.fido.zzbi
    public final zzbi zzm(Object r22, boolean r32) {
        return zzu(0, zzs(r22, r32));
    }

    @Override // com.google.android.gms.internal.fido.zzbi
    public final zzbi zzo(Object r12, boolean r22, Object r32, boolean r42) {
        return zzp(r12, r22).zzm(r32, r42);
    }

    @Override // com.google.android.gms.internal.fido.zzbi
    public final zzbi zzp(Object r12, boolean r22) {
        return zzu(zzt(r12, r22), this.zzd.size());
    }

    @Override // com.google.android.gms.internal.fido.zzbi
    public final zzcb zzr() {
        return this.zzd.zzf().zzk(0);
    }

    public final int zzs(Object r32, boolean r42) {
        zzaz r02 = this.zzd;
        r32.getClass();
        int r33 = Collections.binarySearch(r02, r32, this.zza);
        if (r33 < 0) goto L8;
        if (r42 == true) goto L6;
        return r33;
    L6:
        return r33 + 1;
    L8:
        return ~r33;
    }

    public final int zzt(Object r32, boolean r42) {
        zzaz r02 = this.zzd;
        r32.getClass();
        int r33 = Collections.binarySearch(r02, r32, this.zza);
        if (r33 < 0) goto L9;
        if (r42 == false) goto L7;
        return r33;
    L7:
        return r33 + 1;
    L9:
        return ~r33;
    }

    public final zzbu zzu(int r32, int r42) {
        if (r32 == 0) goto L4;
    L7:
        if (r32 >= r42) goto L11;
        return new zzbu(this.zzd.zzg(r32, r42), this.zza);
    L11:
        return zzbi.zzq(this.zza);
    L4:
        if (r42 == this.zzd.size()) goto L6;
        r32 = 0;
        goto L7
    L6:
        return this;
    }
}
