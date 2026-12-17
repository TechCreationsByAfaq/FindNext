package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzajy extends zzaka {
    private int zza;
    private final int zzb;
    private final /* synthetic */ zzajv zzc;

    public zzajy(zzajv r22) {
        Objects.requireNonNull(r22);
        this.zzc = r22;
        this.zza = 0;
        this.zzb = r22.zzb();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zza >= this.zzb) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakb
    public final byte zza() {
        int r02 = this.zza;
        if (r02 >= this.zzb) goto L7;
        this.zza = r02 + 1;
        return this.zzc.zzb(r02);
    L7:
        throw new NoSuchElementException();
    }
}
