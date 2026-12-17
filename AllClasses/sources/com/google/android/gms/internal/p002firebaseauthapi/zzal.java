package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* loaded from: classes.dex */
public abstract class zzal<K, V> implements Serializable, Map<K, V> {
    private transient zzaq<Map.Entry<K, V>> zza;
    private transient zzaq<K> zzb;
    private transient zzag<V> zzc;

    public zzal() {
    }

    public static <K, V> zzal<K, V> zza(Map<? extends K, ? extends V> r22) {
        if ((r22 instanceof zzal) == true) goto L5;
    L8:
        Set<Map.Entry<? extends K, ? extends V>> r23 = r22.entrySet();
        if ((r23 instanceof Collection) == false) goto L11;
        int r02 = r23.size();
    L12:
        zzao r12 = new zzao(r02);
        r12.zza(r23);
        return r12.zza();
    L11:
        r02 = 4;
        goto L12
    L5:
        if ((r22 instanceof SortedMap) == true) goto L8;
        zzal<K, V> r24 = (zzal) r22;
        r24.zzd();
        return r24;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object r12) {
        if (get(r12) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object r22) {
        return ((zzag) values()).contains(r22);
    }

    @Override // java.util.Map
    public /* synthetic */ Set entrySet() {
        zzaq<Map.Entry<K, V>> r02 = this.zza;
        if (r02 != null) goto L6;
        zzaq<Map.Entry<K, V>> r03 = zzb();
        this.zza = r03;
        return r03;
    L6:
        return r02;
    }

    @Override // java.util.Map
    public boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof Map) == true) goto L8;
        return false;
    L8:
        return entrySet().equals(((Map) r22).entrySet());
    }

    @Override // java.util.Map
    public abstract V get(Object r12);

    @Override // java.util.Map
    public final V getOrDefault(Object r12, V r22) {
        V r13 = get(r12);
        if (r13 == null) goto L5;
        return r13;
    L5:
        return r22;
    }

    @Override // java.util.Map
    public int hashCode() {
        return zzav.zza((zzaq) entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public /* synthetic */ Set keySet() {
        zzaq<K> r02 = this.zzb;
        if (r02 != null) goto L6;
        zzaq<K> r03 = zzc();
        this.zzb = r03;
        return r03;
    L6:
        return r02;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K r12, V r22) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object r12) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        int r02 = size();
        zzae.zza(r02, "size");
        StringBuilder r12 = new StringBuilder((int) Math.min(r02 << 3, 1073741824));
        r12.append('{');
        Iterator<Map.Entry<K, V>> r03 = entrySet().iterator();
        boolean r22 = true;
    L4:
        if (r03.hasNext() == false) goto L9;
        Map.Entry<K, V> r32 = r03.next();
        if (r22 == true) goto L8;
        r12.append(", ");
    L8:
        r12.append(r32.getKey());
        r12.append('=');
        r12.append(r32.getValue());
        r22 = false;
        goto L4
    L9:
        r12.append('}');
        return r12.toString();
    }

    @Override // java.util.Map
    public /* synthetic */ Collection values() {
        zzag<V> r02 = this.zzc;
        if (r02 != null) goto L6;
        zzag<V> r03 = zza();
        this.zzc = r03;
        return r03;
    L6:
        return r02;
    }

    public abstract zzag<V> zza();

    public abstract zzaq<Map.Entry<K, V>> zzb();

    public abstract zzaq<K> zzc();

    public abstract boolean zzd();
}
