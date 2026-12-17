package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzamg<K, V> extends LinkedHashMap<K, V> {
    private static final zzamg<?, ?> zza = null;
    private boolean zzb;

    static {
        zzamg<?, ?> r02 = new zzamg();
        zza = r02;
        ((zzamg) r02).zzb = false;
    }

    private zzamg() {
        this.zzb = true;
    }

    private static int zza(Object r12) {
        if ((r12 instanceof byte[]) == false) goto L7;
        return zzalh.zza((byte[]) r12);
    L7:
        if ((r12 instanceof zzalk) == true) goto L11;
        return r12.hashCode();
    L11:
        throw new UnsupportedOperationException();
    }

    private final void zze() {
        if (this.zzb == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        zze();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (isEmpty() == false) goto L7;
        return Collections.emptySet();
    L7:
        return super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r7) {
        if ((r7 instanceof Map) == false) goto L26;
        Map r72 = (Map) r7;
        if (this != r72) goto L7;
    L23:
        boolean r73 = true;
    L24:
        if (r73 == false) goto L26;
        return true;
    L7:
        if (size() == r72.size()) goto L9;
    L8:
        r73 = false;
        goto L24
    L9:
        Iterator<Map.Entry<K, V>> r22 = entrySet().iterator();
    L11:
        if (r22.hasNext() == false) goto L23;
        Map.Entry<K, V> r32 = r22.next();
        if (r72.containsKey(r32.getKey()) == false) goto L8;
        V r42 = r32.getValue();
        Object r33 = r72.get(r32.getKey());
        if ((r42 instanceof byte[]) == true) goto L18;
    L20:
        boolean r34 = r42.equals(r33);
    L21:
        if (r34 == true) goto L11;
    L18:
        if ((r33 instanceof byte[]) == false) goto L20;
        r34 = Arrays.equals((byte[]) r42, (byte[]) r33);
    L26:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator<Map.Entry<K, V>> r02 = entrySet().iterator();
        int r12 = 0;
    L4:
        if (r02.hasNext() == false) goto L6;
        Map.Entry<K, V> r22 = r02.next();
        int r32 = zza(r22.getKey());
        r12 = r12 + (zza(r22.getValue()) ^ r32);
        goto L4
    L6:
        return r12;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K r12, V r22) {
        zze();
        zzalh.zza(r12);
        zzalh.zza(r22);
        return (V) super.put(r12, r22);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> r32) {
        zze();
        Iterator<? extends K> r02 = r32.keySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        K r12 = r02.next();
        zzalh.zza(r12);
        zzalh.zza(r32.get(r12));
        goto L4
    L6:
        super.putAll(r32);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object r12) {
        zze();
        return (V) super.remove(r12);
    }

    public final zzamg<K, V> zzb() {
        if (isEmpty() == false) goto L7;
        return new zzamg();
    L7:
        return new zzamg(this);
    }

    public final void zzc() {
        this.zzb = false;
    }

    public final boolean zzd() {
        return this.zzb;
    }

    private zzamg(Map<K, V> r12) {
        super(r12);
        this.zzb = true;
    }

    public static <K, V> zzamg<K, V> zza() {
        return (zzamg<K, V>) zza;
    }

    public final void zza(zzamg<K, V> r22) {
        zze();
        if (r22.isEmpty() == true) goto L6;
        putAll(r22);
        return;
    }
}
