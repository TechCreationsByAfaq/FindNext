package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
final class zzae extends zzz {
    private final zzah zza;

    public zzae(zzah r22, int r32) {
        super(r22.size(), r32);
        this.zza = r22;
    }

    @Override // com.google.android.gms.internal.common.zzz
    public final Object zza(int r22) {
        return this.zza.get(r22);
    }
}
