package com.google.android.gms.internal.location;

/* loaded from: classes.dex */
final class zzev extends zzet {
    private final zzex zza;

    public zzev(zzex r22, int r32) {
        super(r22.size(), r32);
        this.zza = r22;
    }

    @Override // com.google.android.gms.internal.location.zzet
    public final Object zza(int r22) {
        return this.zza.get(r22);
    }
}
