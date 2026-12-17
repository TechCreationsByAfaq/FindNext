package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
final class zzy extends zzr {
    static final zzr zza = null;
    final transient Object[] zzb;
    private final transient int zzc;

    static {
        zza = new zzy(null, new Object[0], 0);
    }

    private zzy(Object r12, Object[] r22, int r32) {
        this.zzb = r22;
        this.zzc = r32;
    }

    public static zzy zzg(int r12, Object[] r22, zzq r32) {
        Object r13 = r22[0];
        r13.getClass();
        Object r02 = r22[1];
        r02.getClass();
        zzi.zza(r13, r02);
        return new zzy(null, r22, 1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzr, java.util.Map
    public final Object get(Object r52) {
        Object[] r02 = this.zzb;
        int r12 = this.zzc;
        if (r52 != null) goto L6;
    L4:
        Object r53 = null;
    L10:
        if (r53 != null) goto L12;
        return null;
    L12:
        return r53;
    L6:
        if (r12 != 1) goto L4;
        Object r13 = r02[0];
        r13.getClass();
        if (r13.equals(r52) == false) goto L4;
        r53 = r02[1];
        r53.getClass();
        goto L10
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzr
    public final zzl zza() {
        return new zzx(this.zzb, 1, this.zzc);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzr
    public final zzs zzd() {
        return new zzv(this, this.zzb, 0, this.zzc);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzr
    public final zzs zze() {
        return new zzw(this, new zzx(this.zzb, 0, this.zzc));
    }
}
