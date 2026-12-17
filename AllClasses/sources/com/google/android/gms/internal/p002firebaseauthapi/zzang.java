package com.google.android.gms.internal.p002firebaseauthapi;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
class zzang<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    private Object[] zza;
    private int zzb;
    private Map<K, V> zzc;
    private boolean zzd;
    private volatile zzanm zze;
    private Map<K, V> zzf;

    public /* synthetic */ zzang(zzanl r12) {
        this();
    }

    public static /* bridge */ /* synthetic */ int zza(zzang r02) {
        return r02.zzb;
    }

    public static /* bridge */ /* synthetic */ Map zzb(zzang r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ Map zzc(zzang r02) {
        return r02.zzf;
    }

    public static /* synthetic */ void zzd(zzang r02) {
        r02.zzg();
    }

    public static /* bridge */ /* synthetic */ Object[] zze(zzang r02) {
        return r02.zza;
    }

    private final SortedMap<K, V> zzf() {
        zzg();
        if (this.zzc.isEmpty() == false) goto L8;
        if ((this.zzc instanceof TreeMap) == true) goto L8;
        TreeMap r02 = new TreeMap();
        this.zzc = r02;
        this.zzf = r02.descendingMap();
    L8:
        return (SortedMap) this.zzc;
    }

    private final void zzg() {
        if (this.zzd == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        zzg();
        if (this.zzb == 0) goto L6;
        this.zza = null;
        this.zzb = 0;
    L6:
        if (this.zzc.isEmpty() == true) goto L9;
        this.zzc.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r22) {
        Comparable r23 = (Comparable) r22;
        if (zza(r23) < 0) goto L5;
        return true;
    L5:
        if (this.zzc.containsKey(r23) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.zze != null) goto L6;
        this.zze = new zzanm(this, null);
    L6:
        return this.zze;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzang) == false) goto L8;
        zzang r82 = (zzang) r8;
        int r12 = size();
        if (r12 == r82.size()) goto L12;
        return false;
    L12:
        int r22 = this.zzb;
        if (r22 != r82.zzb) goto L15;
        int r42 = 0;
    L17:
        if (r42 >= r22) goto L22;
        if (zza(r42).equals(r82.zza(r42)) == false) goto L20;
        r42 = r42 + 1;
        goto L17
    L20:
        return false;
    L22:
        if (r22 != r12) goto L24;
        return true;
    L24:
        return this.zzc.equals(r82.zzc);
    L15:
        return entrySet().equals(r82.entrySet());
    L8:
        return super.equals(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object r22) {
        Comparable r23 = (Comparable) r22;
        int r02 = zza(r23);
        if (r02 < 0) goto L7;
        return (V) ((zzank) this.zza[r02]).getValue();
    L7:
        return this.zzc.get(r23);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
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
        return r22 + this.zzc.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public /* synthetic */ Object put(Object r12, Object r22) {
        return zza((Comparable) r12, r22);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object r22) {
        zzg();
        Comparable r23 = (Comparable) r22;
        int r02 = zza(r23);
        if (r02 < 0) goto L7;
        return zzb(r02);
    L7:
        if (this.zzc.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.zzc.remove(r23);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        int r02 = this.zzb;
        return this.zzc.size() + r02;
    }

    private zzang() {
        this.zzc = Collections.emptyMap();
        this.zzf = Collections.emptyMap();
    }

    public static /* synthetic */ Object zza(zzang r02, int r12) {
        return r02.zzb(r12);
    }

    public final int zzb() {
        return this.zzb;
    }

    public final Iterable<Map.Entry<K, V>> zzc() {
        if (this.zzc.isEmpty() == false) goto L7;
        return Collections.emptySet();
    L7:
        return this.zzc.entrySet();
    }

    public final Set<Map.Entry<K, V>> zzd() {
        return new zzanh(this, null);
    }

    public final boolean zze() {
        return this.zzd;
    }

    private final int zza(K r52) {
        int r02 = this.zzb;
        int r12 = r02 - 1;
        if (r12 < 0) goto L11;
        int r22 = r52.compareTo((Comparable) ((zzank) this.zza[r12]).getKey());
        if (r22 <= 0) goto L9;
        int r03 = r02 + 1;
    L8:
        return -r03;
    L9:
        if (r22 != 0) goto L11;
        return r12;
    L11:
        int r04 = 0;
    L12:
        if (r04 > r12) goto L19;
        int r23 = (r04 + r12) / 2;
        int r32 = r52.compareTo((Comparable) ((zzank) this.zza[r23]).getKey());
        if (r32 < 0) goto L15;
        if (r32 <= 0) goto L18;
        r04 = r23 + 1;
        goto L12
    L18:
        return r23;
    L15:
        r12 = r23 - 1;
        goto L12
    L19:
        r03 = r04 + 1;
        goto L8
    }

    private final V zzb(int r6) {
        zzg();
        V r02 = (V) ((zzank) this.zza[r6]).getValue();
        Object[] r12 = this.zza;
        System.arraycopy(r12, r6 + 1, r12, r6, (this.zzb - r6) - 1);
        this.zzb--;
        if (this.zzc.isEmpty() == true) goto L5;
        Iterator<Map.Entry<K, V>> r62 = zzf().entrySet().iterator();
        this.zza[this.zzb] = new zzank(this, r62.next());
        this.zzb++;
        r62.remove();
    L5:
        return r02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V zza(K r52, V r6) {
        zzg();
        int r02 = zza(r52);
        if (r02 >= 0) goto L5;
        zzg();
        if (this.zza != null) goto L9;
        this.zza = new Object[16];
    L9:
        int r03 = -(r02 + 1);
        if (r03 >= 16) goto L12;
        int r12 = this.zzb;
        if (r12 != 16) goto L16;
        zzank r22 = (zzank) this.zza[15];
        this.zzb = r12 - 1;
        zzf().put((Comparable) r22.getKey(), r22.getValue());
    L16:
        Object[] r13 = this.zza;
        System.arraycopy(r13, r03, r13, r03 + 1, (r13.length - r03) - 1);
        this.zza[r03] = new zzank(this, r52, r6);
        this.zzb++;
        return null;
    L12:
        return zzf().put(r52, r6);
    L5:
        return (V) ((zzank) this.zza[r02]).setValue(r6);
    }

    public final Map.Entry<K, V> zza(int r22) {
        if (r22 >= this.zzb) goto L7;
        return (zzank) this.zza[r22];
    L7:
        throw new ArrayIndexOutOfBoundsException(r22);
    }

    public void zza() {
        if (this.zzd == false) goto L5;
        return;
    L5:
        if (this.zzc.isEmpty() == false) goto L7;
        Map<K, V> r02 = Collections.emptyMap();
    L8:
        this.zzc = r02;
        if (this.zzf.isEmpty() == false) goto L11;
        Map<K, V> r03 = Collections.emptyMap();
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
}
