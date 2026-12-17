package com.google.android.recaptcha.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzoc extends LinkedHashMap {
    private static final zzoc zza = null;
    private boolean zzb;

    static {
        zzoc r02 = new zzoc();
        zza = r02;
        r02.zzb = false;
    }

    private zzoc() {
        this.zzb = true;
    }

    public static zzoc zza() {
        return zza;
    }

    private static int zzf(Object r22) {
        if ((r22 instanceof byte[]) == false) goto L9;
        byte[] r23 = (byte[]) r22;
        byte[] r02 = zznl.zzb;
        int r03 = r23.length;
        int r24 = zznl.zzb(r03, r23, 0, r03);
        if (r24 != 0) goto L14;
        return 1;
    L14:
        return r24;
    L9:
        if ((r22 instanceof zznf) == true) goto L13;
        return r22.hashCode();
    L13:
        throw new UnsupportedOperationException();
    }

    private final void zzg() {
        if (this.zzb == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzg();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (isEmpty() == false) goto L6;
        return Collections.emptySet();
    L6:
        return super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r52) {
        if ((r52 instanceof Map) == false) goto L25;
        Map r53 = (Map) r52;
        if (this != r53) goto L8;
        return true;
    L8:
        if (size() != r53.size()) goto L34;
        Iterator r02 = entrySet().iterator();
    L12:
        if (r02.hasNext() == false) goto L33;
        Map.Entry r12 = (Map.Entry) r02.next();
        if (r53.containsKey(r12.getKey()) == false) goto L36;
        Object r22 = r12.getValue();
        Object r13 = r53.get(r12.getKey());
        if ((r22 instanceof byte[]) == true) goto L18;
    L20:
        boolean r14 = r22.equals(r13);
    L21:
        if (r14 == true) goto L12;
        return false;
    L18:
        if ((r13 instanceof byte[]) == false) goto L20;
        r14 = Arrays.equals((byte[]) r22, (byte[]) r13);
        goto L21
    L36:
        return false;
    L33:
        return true;
    L34:
        return false;
    L25:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator r02 = entrySet().iterator();
        int r12 = 0;
    L4:
        if (r02.hasNext() == false) goto L6;
        Map.Entry r22 = (Map.Entry) r02.next();
        int r32 = zzf(r22.getKey());
        r12 = r12 + (zzf(r22.getValue()) ^ r32);
        goto L4
    L6:
        return r12;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object r22, Object r32) {
        zzg();
        byte[] r02 = zznl.zzb;
        r22.getClass();
        r32.getClass();
        return super.put(r22, r32);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map r42) {
        zzg();
        Iterator r02 = r42.keySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        Object r12 = r02.next();
        byte[] r22 = zznl.zzb;
        r12.getClass();
        r42.get(r12).getClass();
        goto L4
    L6:
        super.putAll(r42);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object r12) {
        zzg();
        return super.remove(r12);
    }

    public final zzoc zzb() {
        if (isEmpty() == false) goto L6;
        return new zzoc();
    L6:
        return new zzoc(this);
    }

    public final void zzc() {
        this.zzb = false;
    }

    public final void zzd(zzoc r22) {
        zzg();
        if (r22.isEmpty() == true) goto L6;
        putAll(r22);
        return;
    }

    public final boolean zze() {
        return this.zzb;
    }

    private zzoc(Map r12) {
        super(r12);
        this.zzb = true;
    }
}
