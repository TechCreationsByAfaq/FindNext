package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzamb implements zzamj {
    private zzamj[] zza;

    public zzamb(zzamj... r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamj
    public final zzamk zza(Class<?> r6) {
        zzamj[] r02 = this.zza;
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L10;
        zzamj r32 = r02[r22];
        if (r32.zzb(r6) == true) goto L7;
        r22 = r22 + 1;
        goto L3
    L7:
        return r32.zza(r6);
    L10:
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(r6.getName()));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamj
    public final boolean zzb(Class<?> r6) {
        zzamj[] r02 = this.zza;
        int r12 = r02.length;
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L9;
        if (r02[r32].zzb(r6) == true) goto L6;
        r32 = r32 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }
}
