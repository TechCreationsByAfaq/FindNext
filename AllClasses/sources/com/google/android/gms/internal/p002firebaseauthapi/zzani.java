package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzani implements Iterator {
    private int zza;
    private Iterator zzb;
    private final /* synthetic */ zzang zzc;

    public /* synthetic */ zzani(zzang r12, zzanl r22) {
        this(r12);
    }

    private final Iterator zza() {
        if (this.zzb != null) goto L6;
        this.zzb = zzang.zzc(this.zzc).entrySet().iterator();
    L6:
        return this.zzb;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int r02 = this.zza;
        if (r02 <= 0) goto L7;
        if (r02 > zzang.zza(this.zzc)) goto L7;
        return true;
    L7:
        if (zza().hasNext() == true) goto L12;
        return false;
    L12:
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (zza().hasNext() == true) goto L5;
        Object[] r02 = zzang.zze(this.zzc);
        int r12 = this.zza - 1;
        this.zza = r12;
        return (zzank) r02[r12];
    L5:
        return (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    private zzani(zzang r12) {
        Objects.requireNonNull(r12);
        this.zzc = r12;
        this.zza = zzang.zza(r12);
    }
}
