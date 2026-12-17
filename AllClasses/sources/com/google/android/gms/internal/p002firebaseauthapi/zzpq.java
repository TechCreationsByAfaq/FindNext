package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;

/* loaded from: classes.dex */
final class zzpq<P> implements Iterator<P> {
    private final Iterator<P> zza;
    private final Iterator<P> zzb;

    public /* synthetic */ zzpq(Iterator r12, Iterator r22, zzpp r32) {
        this(r12, r22);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zza.hasNext() == false) goto L5;
        return true;
    L5:
        if (this.zzb.hasNext() == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.Iterator
    public final P next() {
        if (this.zza.hasNext() == false) goto L7;
        return this.zza.next();
    L7:
        return this.zzb.next();
    }

    private zzpq(Iterator<P> r12, Iterator<P> r22) {
        this.zza = r12;
        this.zzb = r22;
    }
}
