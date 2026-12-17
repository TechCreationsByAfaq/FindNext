package com.google.android.gms.internal.auth;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
class zzgu extends AbstractMap {
    private final int zza;
    private List zzb;
    private Map zzc;
    private boolean zzd;
    private volatile zzgs zze;
    private Map zzf;

    public /* synthetic */ zzgu(int r12, zzgt r22) {
        this.zza = r12;
        this.zzb = Collections.emptyList();
        this.zzc = Collections.emptyMap();
        this.zzf = Collections.emptyMap();
    }

    public static /* bridge */ /* synthetic */ Object zzd(zzgu r02, int r12) {
        return r02.zzl(r12);
    }

    public static /* bridge */ /* synthetic */ List zzf(zzgu r02) {
        return r02.zzb;
    }

    public static /* bridge */ /* synthetic */ Map zzh(zzgu r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ void zzi(zzgu r02) {
        r02.zzn();
    }

    private final int zzk(Comparable r52) {
        int r02 = this.zzb.size();
        int r12 = r02 - 1;
        int r22 = 0;
        if (r12 < 0) goto L11;
        int r32 = r52.compareTo(((zzgo) this.zzb.get(r12)).zza());
        if (r32 > 0) goto L7;
        if (r32 != 0) goto L11;
        return r12;
    L7:
        return -(r02 + 1);
    L11:
        if (r22 > r12) goto L19;
        int r03 = (r22 + r12) / 2;
        int r33 = r52.compareTo(((zzgo) this.zzb.get(r03)).zza());
        if (r33 < 0) goto L14;
        if (r33 <= 0) goto L17;
        r22 = r03 + 1;
        goto L11
    L17:
        return r03;
    L14:
        r12 = r03 - 1;
        goto L11
    L19:
        return -(r22 + 1);
    }

    private final Object zzl(int r6) {
        zzn();
        Object r62 = ((zzgo) this.zzb.remove(r6)).getValue();
        if (this.zzc.isEmpty() == true) goto L5;
        Iterator r02 = zzm().entrySet().iterator();
        List r12 = this.zzb;
        Map.Entry r32 = (Map.Entry) r02.next();
        r12.add(new zzgo(this, (Comparable) r32.getKey(), r32.getValue()));
        r02.remove();
    L5:
        return r62;
    }

    private final SortedMap zzm() {
        zzn();
        if (this.zzc.isEmpty() == false) goto L8;
        if ((this.zzc instanceof TreeMap) == true) goto L8;
        TreeMap r02 = new TreeMap();
        this.zzc = r02;
        this.zzf = r02.descendingMap();
    L8:
        return (SortedMap) this.zzc;
    }

    private final void zzn() {
        if (this.zzd == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzn();
        if (this.zzb.isEmpty() == true) goto L6;
        this.zzb.clear();
    L6:
        if (this.zzc.isEmpty() == true) goto L9;
        this.zzc.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object r22) {
        Comparable r23 = (Comparable) r22;
        if (zzk(r23) < 0) goto L5;
        return true;
    L5:
        if (this.zzc.containsKey(r23) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.zze != null) goto L6;
        this.zze = new zzgs(this, null);
    L6:
        return this.zze;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzgu) == false) goto L8;
        zzgu r82 = (zzgu) r8;
        int r12 = size();
        if (r12 == r82.size()) goto L12;
        return false;
    L12:
        int r22 = zzb();
        if (r22 != r82.zzb()) goto L25;
        int r42 = 0;
    L15:
        if (r42 >= r22) goto L20;
        if (zzg(r42).equals(r82.zzg(r42)) == false) goto L18;
        r42 = r42 + 1;
        goto L15
    L18:
        return false;
    L20:
        if (r22 != r12) goto L22;
        return true;
    L22:
        return this.zzc.equals(r82.zzc);
    L25:
        return entrySet().equals(r82.entrySet());
    L8:
        return super.equals(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object r22) {
        Comparable r23 = (Comparable) r22;
        int r02 = zzk(r23);
        if (r02 < 0) goto L7;
        return ((zzgo) this.zzb.get(r02)).getValue();
    L7:
        return this.zzc.get(r23);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int r02 = zzb();
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r12 >= r02) goto L6;
        r22 = r22 + ((zzgo) this.zzb.get(r12)).hashCode();
        r12 = r12 + 1;
        goto L3
    L6:
        if (this.zzc.size() > 0) goto L8;
        return r22;
    L8:
        return this.zzc.hashCode() + r22;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object r12, Object r22) {
        return zze((Comparable) r12, r22);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object r22) {
        zzn();
        Comparable r23 = (Comparable) r22;
        int r02 = zzk(r23);
        if (r02 < 0) goto L7;
        return zzl(r02);
    L7:
        if (this.zzc.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.zzc.remove(r23);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        int r02 = this.zzb.size();
        return this.zzc.size() + r02;
    }

    public void zza() {
        if (this.zzd == false) goto L5;
        return;
    L5:
        if (this.zzc.isEmpty() == false) goto L7;
        Map r02 = Collections.emptyMap();
    L8:
        this.zzc = r02;
        if (this.zzf.isEmpty() == false) goto L11;
        Map r03 = Collections.emptyMap();
    L12:
        this.zzf = r03;
        this.zzd = true;
        return;
    L11:
        r03 = Collections.unmodifiableMap(this.zzf);
        goto L12
    L7:
        r02 = Collections.unmodifiableMap(this.zzc);
        goto L8
    }

    public final int zzb() {
        return this.zzb.size();
    }

    public final Iterable zzc() {
        if (this.zzc.isEmpty() == false) goto L6;
        return zzgn.zza();
    L6:
        return this.zzc.entrySet();
    }

    public final Object zze(Comparable r52, Object r6) {
        zzn();
        int r02 = zzk(r52);
        if (r02 >= 0) goto L5;
        zzn();
        if (this.zzb.isEmpty() == true) goto L9;
    L11:
        int r03 = -(r02 + 1);
        if (r03 >= this.zza) goto L14;
        int r12 = this.zzb.size();
        int r22 = this.zza;
        if (r12 != r22) goto L18;
        zzgo r13 = (zzgo) this.zzb.remove(r22 - 1);
        zzm().put(r13.zza(), r13.getValue());
    L18:
        this.zzb.add(r03, new zzgo(this, r52, r6));
        return null;
    L14:
        return zzm().put(r52, r6);
    L9:
        if ((this.zzb instanceof ArrayList) == true) goto L11;
        this.zzb = new ArrayList(this.zza);
        goto L11
    L5:
        return ((zzgo) this.zzb.get(r02)).setValue(r6);
    }

    public final Map.Entry zzg(int r22) {
        return (Map.Entry) this.zzb.get(r22);
    }

    public final boolean zzj() {
        return this.zzd;
    }
}
