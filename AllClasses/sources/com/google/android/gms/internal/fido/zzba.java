package com.google.android.gms.internal.fido;

import f5.f;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class zzba implements Map, Serializable {
    static final Map.Entry[] zza = null;
    private transient zzbc zzb;

    static {
        zza = new Map.Entry[0];
    }

    public zzba() {
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object r12) {
        if (get(r12) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object r22) {
        return zza().contains(r22);
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return zzc();
    }

    @Override // java.util.Map
    public final boolean equals(Object r22) {
        if (this != r22) goto L5;
        return true;
    L5:
        if ((r22 instanceof Map) == true) goto L9;
        return false;
    L9:
        return entrySet().equals(((Map) r22).entrySet());
    }

    @Override // java.util.Map
    public abstract Object get(Object r12);

    @Override // java.util.Map
    public final Object getOrDefault(Object r12, Object r22) {
        Object r13 = get(r12);
        if (r13 == null) goto L5;
        return r13;
    L5:
        return r22;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzbx.zza(zzc());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return zzd();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object r12, Object r22) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object r12) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int r02 = size();
        if (r02 < 0) goto L14;
        StringBuilder r22 = new StringBuilder((int) Math.min(r02 * 8, 1073741824));
        r22.append('{');
        Iterator r03 = entrySet().iterator();
        boolean r12 = true;
    L6:
        if (r03.hasNext() == false) goto L11;
        Map.Entry r32 = (Map.Entry) r03.next();
        if (r12 == true) goto L10;
        r22.append(", ");
    L10:
        r22.append(r32.getKey());
        r22.append('=');
        r22.append(r32.getValue());
        r12 = false;
        goto L6
    L11:
        r22.append('}');
        return r22.toString();
    L14:
        throw new IllegalArgumentException(f.q(r02, "size cannot be negative but was: "));
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return zza();
    }

    public zzav zza() {
        throw null;
    }

    public abstract zzbc zzb();

    public final zzbc zzc() {
        zzbc r02 = this.zzb;
        if (r02 != null) goto L6;
        zzbc r03 = zzb();
        this.zzb = r03;
        return r03;
    L6:
        return r02;
    }

    public zzbc zzd() {
        throw null;
    }
}
