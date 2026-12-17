package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;

/* loaded from: classes.dex */
final class zzh extends zzi {
    private final char zza;

    public zzh(char r12) {
        this.zza = r12;
    }

    public final String toString() {
        char r02 = this.zza;
        char[] r12 = new char[6];
        int r32 = 0;
        r12[0] = '\\';
        r12[1] = 'u';
        r12[2] = 0;
        r12[3] = 0;
        r12[4] = 0;
        r12[5] = 0;
    L3:
        if (r32 >= 4) goto L6;
        r12[5 - r32] = "0123456789ABCDEF".charAt(r02 & 15);
        r02 = (char) (r02 >> 4);
        r32 = r32 + 1;
        goto L3
    L6:
        return f.s("CharMatcher.is('", String.copyValueOf(r12), "')");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzf
    public final boolean zza(char r22) {
        if (r22 != this.zza) goto L6;
        return true;
    L6:
        return false;
    }
}
