package com.google.android.gms.internal.fido;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* loaded from: classes.dex */
public final class zzbg extends zzbh implements NavigableMap {
    public static final /* synthetic */ int zzb = 0;
    private static final Comparator zzc = null;
    private static final zzbg zzd = null;
    private final transient zzbu zze;
    private final transient zzaz zzf;
    private final transient zzbg zzg;

    static {
        zzbp r02 = zzbp.zza;
        zzc = r02;
        zzbu r03 = zzbi.zzq(r02);
        int r22 = zzaz.zzd;
        zzd = new zzbg(r03, zzbs.zza, null);
    }

    public zzbg(zzbu r12, zzaz r22, zzbg r32) {
        this.zze = r12;
        this.zzf = r22;
        this.zzg = r32;
    }

    public static /* bridge */ /* synthetic */ zzaz zze(zzbg r02) {
        return r02.zzf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzbg zzf(Map r11) {
        final Comparator r02 = zzc;
        Comparator r12 = r11.comparator();
        int r22 = 1;
        if (r12 != null) goto L5;
        boolean r13 = true;
    L6:
        Set r112 = r11.entrySet();
        Map.Entry[] r32 = zzba.zza;
        if ((r112 instanceof Collection) == true) goto L13;
        Iterator r113 = r112.iterator();
        ArrayList r42 = new ArrayList();
        r113.getClass();
    L10:
        if (r113.hasNext() == false) goto L12;
        r42.add(r113.next());
        goto L10
    L12:
        r112 = r42;
    L13:
        Map.Entry[] r114 = (Map.Entry[]) r112.toArray(r32);
        int r33 = r114.length;
        if (r33 == 0) goto L31;
        int r52 = 0;
        if (r33 == 1) goto L29;
        Object[] r6 = new Object[r33];
        Object[] r7 = new Object[r33];
        if (r13 == false) goto L21;
    L19:
        if (r52 >= r33) goto L36;
        Map.Entry r14 = r114[r52];
        r14.getClass();
        Object r23 = r14.getKey();
        Object r15 = r14.getValue();
        zzas.zza(r23, r15);
        r6[r52] = r23;
        r7[r52] = r15;
        r52 = r52 + 1;
    L36:
        return new zzbg(new zzbu(zzaz.zzh(r6, r33), r02), zzaz.zzh(r7, r33), null);
    L21:
        Arrays.sort(r114, 0, r33, new zzbd(r02));
        Map.Entry r16 = r114[0];
        r16.getClass();
        Object r8 = r16.getKey();
        r6[0] = r8;
        Object r17 = r16.getValue();
        r7[0] = r17;
        zzas.zza(r6[0], r17);
    L22:
        if (r22 >= r33) goto L36;
        Map.Entry r18 = r114[r22 - 1];
        r18.getClass();
        Map.Entry r53 = r114[r22];
        r53.getClass();
        Object r9 = r53.getKey();
        Object r10 = r53.getValue();
        zzas.zza(r9, r10);
        r6[r22] = r9;
        r7[r22] = r10;
        if (r02.compare(r8, r9) == 0) goto L27;
        r22 = r22 + 1;
        r8 = r9;
        goto L22
    L27:
        throw new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(r18) + " and " + String.valueOf(r53));
    L29:
        Map.Entry r115 = r114[0];
        r115.getClass();
        return new zzbg(new zzbu(zzaz.zzj(r115.getKey()), r02), zzaz.zzj(r115.getValue()), null);
    L31:
        return zzg(r02);
    L5:
        r13 = r02.equals(r12);
        goto L6
    }

    public static zzbg zzg(Comparator r32) {
        if (zzbp.zza.equals(r32) == true) goto L5;
        zzbu r33 = zzbi.zzq(r32);
        int r12 = zzaz.zzd;
        return new zzbg(r33, zzbs.zza, null);
    L5:
        return zzd;
    }

    public static /* bridge */ /* synthetic */ zzbu zzk(zzbg r02) {
        return r02.zze;
    }

    private final zzbg zzl(int r42, int r52) {
        if (r42 == 0) goto L4;
    L7:
        if (r42 != r52) goto L11;
        return zzg(this.zze.zza);
    L11:
        return new zzbg(this.zze.zzu(r42, r52), this.zzf.zzg(r42, r52), null);
    L4:
        if (r52 == this.zzf.size()) goto L6;
        r42 = 0;
        goto L7
    L6:
        return this;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object r22) {
        return zzj(r22, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object r12) {
        return zzbn.zza(ceilingEntry(r12));
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.zze.zza;
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet descendingKeySet() {
        return this.zze.zzl();
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        zzbg r02 = this.zzg;
        if (r02 == null) goto L5;
        return r02;
    L5:
        if (isEmpty() == false) goto L12;
        Comparator r03 = this.zze.zza;
        if ((r03 instanceof zzbr) == false) goto L9;
        zzbr r04 = (zzbr) r03;
    L14:
        return zzg(r04.zza());
    L9:
        r04 = new zzat(r03);
        goto L14
    L12:
        return new zzbg((zzbu) this.zze.zzl(), this.zzf.zzf(), this);
    }

    @Override // com.google.android.gms.internal.fido.zzba, java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return zzc();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        if (isEmpty() == false) goto L7;
        return null;
    L7:
        return (Map.Entry) zzc().zzi().get(0);
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.zze.first();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object r22) {
        return zzh(r22, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object r12) {
        return zzbn.zza(floorEntry(r12));
    }

    @Override // com.google.android.gms.internal.fido.zzba, java.util.Map
    public final Object get(Object r42) {
        zzbu r02 = this.zze;
        if (r42 != null) goto L14;
    L4:
        int r43 = -1;
    L8:
        if (r43 != (-1)) goto L12;
        return null;
    L12:
        return this.zzf.get(r43);
    L14:
        r43 = Collections.binarySearch(r02.zzd, r42, r02.zza);     // Catch: ClassCastException -> L13
        if (r43 >= 0) goto L8;
        goto L8
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap headMap(Object r22) {
        return zzh(r22, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object r22) {
        return zzj(r22, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object r12) {
        return zzbn.zza(higherEntry(r12));
    }

    @Override // com.google.android.gms.internal.fido.zzba, java.util.Map
    public final /* synthetic */ Set keySet() {
        return this.zze;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        if (isEmpty() == false) goto L7;
        return null;
    L7:
        return (Map.Entry) zzc().zzi().get(this.zzf.size() - 1);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.zze.last();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object r22) {
        return zzh(r22, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object r12) {
        return zzbn.zza(lowerEntry(r12));
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet navigableKeySet() {
        return this.zze;
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzf.size();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object r32, Object r42) {
        return zzi(r32, true, r42, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap tailMap(Object r22) {
        return zzj(r22, true);
    }

    @Override // com.google.android.gms.internal.fido.zzba, java.util.Map
    public final /* synthetic */ Collection values() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.fido.zzba
    public final zzav zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.fido.zzba
    public final zzbc zzb() {
        if (isEmpty() == false) goto L6;
        return zzbt.zza;
    L6:
        return new zzbf(this);
    }

    @Override // com.google.android.gms.internal.fido.zzba
    public final /* synthetic */ zzbc zzd() {
        return this.zze;
    }

    public final zzbg zzh(Object r32, boolean r42) {
        zzbu r02 = this.zze;
        r32.getClass();
        return zzl(0, r02.zzs(r32, r42));
    }

    public final zzbg zzi(Object r22, boolean r32, Object r42, boolean r52) {
        r22.getClass();
        r42.getClass();
        if (this.zze.zza.compare(r22, r42) > 0) goto L7;
        return zzh(r42, r52).zzj(r22, r32);
    L7:
        throw new IllegalArgumentException(zzaq.zza("expected fromKey <= toKey but %s > %s", new Object[]{r22, r42}));
    }

    public final zzbg zzj(Object r22, boolean r32) {
        zzbu r02 = this.zze;
        r22.getClass();
        return zzl(r02.zzt(r22, r32), this.zzf.size());
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap headMap(Object r12, boolean r22) {
        return zzh(r12, r22);
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap subMap(Object r12, boolean r22, Object r32, boolean r42) {
        return zzi(r12, r22, r32, r42);
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap tailMap(Object r12, boolean r22) {
        return zzj(r12, r22);
    }
}
