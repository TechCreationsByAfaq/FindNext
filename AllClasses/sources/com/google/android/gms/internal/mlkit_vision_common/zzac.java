package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
final class zzac implements zzah {
    private final int zza;
    private final zzag zzb;

    public zzac(int r12, zzag r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return zzah.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof zzah) == true) goto L8;
        return false;
    L8:
        zzah r53 = (zzah) r52;
        if (this.zza == r53.zza()) goto L11;
    L13:
        return false;
    L11:
        if (this.zzb.equals(r53.zzb()) == false) goto L13;
        return true;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.zza ^ 14552422) + (this.zzb.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.zza + "intEncoding=" + this.zzb + ')';
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzah
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzah
    public final zzag zzb() {
        return this.zzb;
    }
}
