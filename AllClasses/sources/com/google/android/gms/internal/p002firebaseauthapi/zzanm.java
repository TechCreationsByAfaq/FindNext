package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
class zzanm extends AbstractSet {
    private final /* synthetic */ zzang zza;

    public /* synthetic */ zzanm(zzang r12, zzanl r22) {
        this(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public /* synthetic */ boolean add(Object r32) {
        Map.Entry r33 = (Map.Entry) r32;
        if (contains(r33) == true) goto L6;
        this.zza.zza((Comparable) r33.getKey(), r33.getValue());
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object r32) {
        Map.Entry r33 = (Map.Entry) r32;
        Object r02 = this.zza.get(r33.getKey());
        Object r34 = r33.getValue();
        if (r02 == r34) goto L10;
        if (r02 != null) goto L6;
        return false;
    L6:
        if (r02.equals(r34) == true) goto L13;
        return false;
    L13:
        return true;
    L10:
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new zzanj(this.zza, null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object r22) {
        Map.Entry r23 = (Map.Entry) r22;
        if (contains(r23) == false) goto L6;
        this.zza.remove(r23.getKey());
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.zza.size();
    }

    private zzanm(zzang r12) {
        Objects.requireNonNull(r12);
        this.zza = r12;
    }
}
