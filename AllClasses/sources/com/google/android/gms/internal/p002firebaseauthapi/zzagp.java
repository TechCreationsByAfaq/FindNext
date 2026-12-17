package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzagp extends zzaid {
    private final String zza;
    private final String zzb;

    public zzagp(String r12, String r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof zzaid) == false) goto L22;
        zzaid r53 = (zzaid) r52;
        String r12 = this.zza;
        if (r12 != null) goto L13;
        if (r53.zzb() != null) goto L22;
    L14:
        String r13 = this.zzb;
        if (r13 != null) goto L20;
        if (r53.zza() != null) goto L22;
    L21:
        return true;
    L20:
        if (r13.equals(r53.zza()) == false) goto L22;
    L13:
        if (r12.equals(r53.zzb()) == true) goto L14;
    L22:
        return false;
    }

    public final int hashCode() {
        String r02 = this.zza;
        int r12 = 0;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        int r04 = (r03 ^ 1000003) * 1000003;
        String r22 = this.zzb;
        if (r22 == null) goto L11;
        r12 = r22.hashCode();
    L11:
        return r04 ^ r12;
    L5:
        r03 = r02.hashCode();
        goto L6
    }

    public final String toString() {
        return "RecaptchaEnforcementState{provider=" + this.zza + ", enforcementState=" + this.zzb + "}";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaid
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaid
    public final String zzb() {
        return this.zza;
    }
}
