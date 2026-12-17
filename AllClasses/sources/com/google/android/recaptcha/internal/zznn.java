package com.google.android.recaptcha.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public class zznn extends IOException {
    private boolean zza;

    public zznn(IOException r22) {
        super(r22.getMessage(), r22);
    }

    public final void zza() {
        this.zza = true;
    }

    public final boolean zzb() {
        return this.zza;
    }

    public zznn(String r12) {
        super(r12);
    }
}
