package com.google.android.recaptcha.internal;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
class zzpe extends AbstractMap {
    private Object[] zza;
    private int zzb;
    private Map zzc;
    private boolean zzd;
    private volatile zzpc zze;
    private Map zzf;

    private zzpe() {
        this.zzc = Collections.emptyMap();
        this.zzf = Collections.emptyMap();
    }

    public static /* bridge */ /* synthetic */ int zzb(zzpe r02) {
        return r02.zzb;
    }

    public static /* bridge */ /* synthetic */ Object zze(zzpe r02, int r12) {
        return r02.zzm(r12);
    }

    public static /* bridge */ /* synthetic */ Map zzh(zzpe r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ void zzi(zzpe r02) {
        r02.zzo();
    }

    public static /* bridge */ /* synthetic */ Object[] zzk(zzpe r02) {
        return r02.zza;
    }

    private final int zzl(Comparable r52) {
        int r02 = this.zzb;
        int r12 = r02 - 1;
        int r22 = 0;
        if (r12 < 0) goto L11;
        int r32 = r52.compareTo(((zzpa) this.zza[r12]).zza());
        if (r32 > 0) goto L7;
        if (r32 != 0) goto L11;
        return r12;
    L7:
        return -(r02 + 1);
    L11:
        if (r22 > r12) goto L19;
        int r03 = (r22 + r12) / 2;
        int r33 = r52.compareTo(((zzpa) this.zza[r03]).zza());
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

    private final Object zzm(int r7) {
        zzo();
        Object r02 = ((zzpa) this.zza[r7]).getValue();
        Object[] r12 = this.zza;
        System.arraycopy(r12, r7 + 1, r12, r7, (this.zzb - r7) - 1);
        this.zzb--;
        if (this.zzc.isEmpty() == true) goto L5;
        Iterator r72 = zzn().entrySet().iterator();
        Object[] r13 = this.zza;
        int r22 = this.zzb;
        Map.Entry r42 = (Map.Entry) r72.next();
        r13[r22] = new zzpa(this, (Comparable) r42.getKey(), r42.getValue());
        this.zzb++;
        r72.remove();
    L5:
        return r02;
    }

    private final SortedMap zzn() {
        zzo();
        if (this.zzc.isEmpty() == false) goto L8;
        if ((this.zzc instanceof TreeMap) == true) goto L8;
        TreeMap r02 = new TreeMap();
        this.zzc = r02;
        this.zzf = r02.descendingMap();
    L8:
        return (SortedMap) this.zzc;
    }

    private final void zzo() {
        if (this.zzd == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzo();
        if (this.zzb == 0) goto L6;
        this.zza = null;
        this.zzb = 0;
    L6:
        if (this.zzc.isEmpty() == true) goto L9;
        this.zzc.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object r22) {
        Comparable r23 = (Comparable) r22;
        if (zzl(r23) < 0) goto L5;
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
        this.zze = new zzpc(this, null);
    L6:
        return this.zze;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzpe) == false) goto L8;
        zzpe r82 = (zzpe) r8;
        int r12 = size();
        if (r12 != r82.size()) goto L25;
        int r22 = this.zzb;
        if (r22 != r82.zzb) goto L24;
        int r42 = 0;
    L14:
        if (r42 >= r22) goto L19;
        if (zzg(r42).equals(r82.zzg(r42)) == false) goto L17;
        r42 = r42 + 1;
        goto L14
    L17:
        return false;
    L19:
        if (r22 != r12) goto L21;
        return true;
    L21:
        return this.zzc.equals(r82.zzc);
    L24:
        return entrySet().equals(r82.entrySet());
    L25:
        return false;
    L8:
        return super.equals(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object r22) {
        Comparable r23 = (Comparable) r22;
        int r02 = zzl(r23);
        if (r02 < 0) goto L7;
        return ((zzpa) this.zza[r02]).getValue();
    L7:
        return this.zzc.get(r23);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int r02 = this.zzb;
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r12 >= r02) goto L6;
        r22 = r22 + this.zza[r12].hashCode();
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
        return zzf((Comparable) r12, r22);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object r22) {
        zzo();
        Comparable r23 = (Comparable) r22;
        int r02 = zzl(r23);
        if (r02 < 0) goto L7;
        return zzm(r02);
    L7:
        if (this.zzc.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.zzc.remove(r23);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        int r02 = this.zzb;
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

    public final int zzc() {
        return this.zzb;
    }

    public final Iterable zzd() {
        if (this.zzc.isEmpty() == false) goto L6;
        return Collections.emptySet();
    L6:
        return this.zzc.entrySet();
    }

    public final Object zzf(Comparable r52, Object r6) {
        zzo();
        int r02 = zzl(r52);
        if (r02 >= 0) goto L5;
        zzo();
        if (this.zza != null) goto L9;
        this.zza = new Object[16];
    L9:
        int r03 = -(r02 + 1);
        if (r03 < 16) goto L14;
        return zzn().put(r52, r6);
    L14:
        if (this.zzb != 16) goto L16;
        zzpa r12 = (zzpa) this.zza[15];
        this.zzb = 15;
        zzn().put(r12.zza(), r12.getValue());
    L16:
        Object[] r13 = this.zza;
        int r32 = r13.length;
        System.arraycopy(r13, r03, r13, r03 + 1, 15 - r03);
        this.zza[r03] = new zzpa(this, r52, r6);
        this.zzb++;
        return null;
    L5:
        return ((zzpa) this.zza[r02]).setValue(r6);
    }

    public final Map.Entry zzg(int r22) {
        if (r22 >= this.zzb) goto L7;
        return (zzpa) this.zza[r22];
    L7:
        throw new ArrayIndexOutOfBoundsException(r22);
    }

    public final boolean zzj() {
        return this.zzd;
    }

    public /* synthetic */ zzpe(zzpd r12) {
        this.zzc = Collections.emptyMap();
        this.zzf = Collections.emptyMap();
    }
}
