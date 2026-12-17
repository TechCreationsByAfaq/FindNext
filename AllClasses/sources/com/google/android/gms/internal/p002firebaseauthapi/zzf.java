package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public abstract class zzf {
    public zzf() {
    }

    public int zza(CharSequence r32, int r42) {
        int r02 = r32.length();
        zzu.zza(r42, r02, "index");
    L3:
        if (r42 >= r02) goto L8;
        if (zza(r32.charAt(r42)) == true) goto L6;
        r42 = r42 + 1;
        goto L3
    L6:
        return r42;
    L8:
        return -1;
    }

    public abstract boolean zza(char r12);
}
