package com.google.android.gms.internal.mlkit_code_scanner;

import f5.f;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class zzr implements Map, Serializable {
    private transient zzs zza;
    private transient zzs zzb;
    private transient zzl zzc;

    public zzr() {
    }

    public static zzr zzc(Object r22, Object r32) {
        zzi.zza("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return zzy.zzg(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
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
        return zzb().contains(r22);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return zzf();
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
        return zzz.zza(zzf());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        zzs r02 = this.zzb;
        if (r02 != null) goto L6;
        zzs r03 = zze();
        this.zzb = r03;
        return r03;
    L6:
        return r02;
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
    public final /* bridge */ /* synthetic */ Collection values() {
        return zzb();
    }

    public abstract zzl zza();

    public final zzl zzb() {
        zzl r02 = this.zzc;
        if (r02 != null) goto L6;
        zzl r03 = zza();
        this.zzc = r03;
        return r03;
    L6:
        return r02;
    }

    public abstract zzs zzd();

    public abstract zzs zze();

    public final zzs zzf() {
        zzs r02 = this.zza;
        if (r02 != null) goto L6;
        zzs r03 = zzd();
        this.zza = r03;
        return r03;
    L6:
        return r02;
    }
}
