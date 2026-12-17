package com.google.android.recaptcha.internal;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* loaded from: classes.dex */
public final class zzjj extends zzjn implements Serializable {
    final int zza;
    private final Queue zzb;

    private zzjj(int r42) {
        if (r42 < 0) goto L7;
        this.zzb = new ArrayDeque(r42);
        this.zza = r42;
        return;
    L7:
        throw new IllegalArgumentException(zzji.zza("maxSize (%s) must >= 0", new Object[]{Integer.valueOf(r42)}));
    }

    public static zzjj zza(int r12) {
        return new zzjj(r12);
    }

    @Override // com.google.android.recaptcha.internal.zzjl, java.util.Collection, java.util.Queue
    public final boolean add(Object r42) {
        r42.getClass();
        if (this.zza != 0) goto L6;
        return true;
    L6:
        if (size() != this.zza) goto L8;
        this.zzb.remove();
    L8:
        this.zzb.add(r42);
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzjl, java.util.Collection
    public final boolean addAll(Collection r42) {
        int r02 = r42.size();
        if (r02 < this.zza) goto L11;
        clear();
        int r03 = r02 - this.zza;
        if (r03 < 0) goto L7;
        boolean r12 = true;
    L8:
        zzjf.zzb(r12, "number to skip cannot be negative");
        return zzjq.zza(this, new zzjp(r42, r03).iterator());
    L7:
        r12 = false;
        goto L8
    L11:
        return zzjq.zza(this, r42.iterator());
    }

    @Override // com.google.android.recaptcha.internal.zzjn, java.util.Queue
    public final boolean offer(Object r12) {
        add(r12);
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzjl, com.google.android.recaptcha.internal.zzjm
    public final /* synthetic */ Object zzb() {
        return this.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzjn, com.google.android.recaptcha.internal.zzjl
    public final /* synthetic */ Collection zzc() {
        return this.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzjn
    public final Queue zzd() {
        return this.zzb;
    }
}
