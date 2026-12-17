package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzanj implements Iterator {
    private int zza;
    private boolean zzb;
    private Iterator zzc;
    private final /* synthetic */ zzang zzd;

    public /* synthetic */ zzanj(zzang r12, zzanl r22) {
        this(r12);
    }

    private final Iterator zza() {
        if (this.zzc != null) goto L6;
        this.zzc = zzang.zzb(this.zzd).entrySet().iterator();
    L6:
        return this.zzc;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if ((this.zza + 1) >= zzang.zza(this.zzd)) goto L5;
    L11:
        return true;
    L5:
        if (zzang.zzb(this.zzd).isEmpty() == false) goto L7;
        return false;
    L7:
        if (zza().hasNext() == true) goto L11;
        return false;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.zzb = true;
        int r12 = this.zza + 1;
        this.zza = r12;
        if (r12 >= zzang.zza(this.zzd)) goto L7;
        return (zzank) zzang.zze(this.zzd)[this.zza];
    L7:
        return (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.zzb == false) goto L11;
        this.zzb = false;
        zzang.zzd(this.zzd);
        if (this.zza >= zzang.zza(this.zzd)) goto L8;
        zzang r02 = this.zzd;
        int r12 = this.zza;
        this.zza = r12 - 1;
        zzang.zza(r02, r12);
        return;
    L8:
        zza().remove();
        return;
    L11:
        throw new IllegalStateException("remove() was called before next()");
    }

    private zzanj(zzang r12) {
        Objects.requireNonNull(r12);
        this.zzd = r12;
        this.zza = -1;
    }
}
