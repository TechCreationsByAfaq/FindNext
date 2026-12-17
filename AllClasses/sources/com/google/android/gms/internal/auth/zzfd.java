package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class zzfd extends zzdq implements RandomAccess, zzfe {
    public static final zzfe zza = null;
    private static final zzfd zzb = null;
    private final List zzc;

    static {
        zzfd r02 = new zzfd(10);
        zzb = r02;
        r02.zzb();
        zza = r02;
    }

    public zzfd() {
        this(10);
    }

    private static String zzh(Object r12) {
        if ((r12 instanceof String) == false) goto L7;
        return (String) r12;
    L7:
        if ((r12 instanceof zzee) == false) goto L11;
        return ((zzee) r12).zzm(zzez.zzb);
    L11:
        return zzez.zzh((byte[]) r12);
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int r22, Object r32) {
        zza();
        this.zzc.add(r22, (String) r32);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final boolean addAll(int r22, Collection r32) {
        zza();
        if ((r32 instanceof zzfe) == false) goto L5;
        r32 = ((zzfe) r32).zzg();
    L5:
        boolean r23 = this.zzc.addAll(r22, r32);
        ((AbstractList) this).modCount++;
        return r23;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zza();
        this.zzc.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r12) {
        return zzf(r12);
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r22) {
        zza();
        Object r23 = this.zzc.remove(r22);
        ((AbstractList) this).modCount++;
        return zzh(r23);
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r22, Object r32) {
        zza();
        List r02 = this.zzc;
        return zzh(r02.set(r22, (String) r32));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.gms.internal.auth.zzey
    public final /* bridge */ /* synthetic */ zzey zzd(int r22) {
        if (r22 < size()) goto L7;
        ArrayList r02 = new ArrayList(r22);
        r02.addAll(this.zzc);
        return new zzfd(r02);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.auth.zzfe
    public final zzfe zze() {
        if (zzc() == true) goto L5;
        return this;
    L5:
        return new zzhd(this);
    }

    public final String zzf(int r32) {
        Object r02 = this.zzc.get(r32);
        if ((r02 instanceof String) == false) goto L7;
        return (String) r02;
    L7:
        if ((r02 instanceof zzee) == false) goto L12;
        zzee r03 = (zzee) r02;
        String r12 = r03.zzm(zzez.zzb);
        if (r03.zzh() == false) goto L11;
        this.zzc.set(r32, r12);
    L11:
        return r12;
    L12:
        byte[] r04 = (byte[]) r02;
        String r13 = zzez.zzh(r04);
        if (zzez.zzi(r04) == false) goto L15;
        this.zzc.set(r32, r13);
    L15:
        return r13;
    }

    @Override // com.google.android.gms.internal.auth.zzfe
    public final List zzg() {
        return Collections.unmodifiableList(this.zzc);
    }

    public zzfd(int r22) {
        this.zzc = new ArrayList(r22);
    }

    private zzfd(ArrayList r12) {
        this.zzc = r12;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r22) {
        return addAll(size(), r22);
    }
}
