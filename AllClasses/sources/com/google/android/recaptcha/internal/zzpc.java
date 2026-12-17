package com.google.android.recaptcha.internal;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzpc extends AbstractSet {
    final /* synthetic */ zzpe zza;

    public /* synthetic */ zzpc(zzpe r12, zzpd r22) {
        this.zza = r12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ /* synthetic */ boolean add(Object r32) {
        Map.Entry r33 = (Map.Entry) r32;
        if (contains(r33) == true) goto L6;
        this.zza.zzf((Comparable) r33.getKey(), r33.getValue());
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object r42) {
        Map.Entry r43 = (Map.Entry) r42;
        Object r02 = r43.getKey();
        Object r03 = this.zza.get(r02);
        Object r44 = r43.getValue();
        if (r03 != r44) goto L5;
        return true;
    L5:
        if (r03 == null) goto L11;
        if (r03.equals(r44) == true) goto L13;
        return false;
    L13:
        return true;
    L11:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzpb(this.zza, null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object r22) {
        Map.Entry r23 = (Map.Entry) r22;
        if (contains(r23) == false) goto L6;
        this.zza.remove(r23.getKey());
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }
}
