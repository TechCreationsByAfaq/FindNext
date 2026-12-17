package com.google.android.gms.internal.auth;

import A.AbstractC0028w;
import f5.f;

/* loaded from: classes.dex */
final class zzdy extends zzeb {
    private final int zzc;

    public zzdy(byte[] r12, int r22, int r32) {
        super(r12);
        zzee.zzi(0, r32, r12.length);
        this.zzc = r32;
    }

    @Override // com.google.android.gms.internal.auth.zzeb, com.google.android.gms.internal.auth.zzee
    public final byte zza(int r52) {
        int r02 = this.zzc;
        if (((r02 - (r52 + 1)) | r52) >= 0) goto L10;
        if (r52 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException(f.q(r52, "Index < 0: "));
    L8:
        throw new ArrayIndexOutOfBoundsException(AbstractC0028w.n("Index > length: ", r52, r02, ", "));
    L10:
        return this.zza[r52];
    }

    @Override // com.google.android.gms.internal.auth.zzeb, com.google.android.gms.internal.auth.zzee
    public final byte zzb(int r22) {
        return this.zza[r22];
    }

    @Override // com.google.android.gms.internal.auth.zzeb
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.auth.zzeb, com.google.android.gms.internal.auth.zzee
    public final int zzd() {
        return this.zzc;
    }
}
