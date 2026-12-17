package com.google.android.recaptcha.internal;

import android.content.Context;

/* loaded from: classes.dex */
public final class zzid implements zzih {
    private final Context zza;

    public zzid(Context r12) {
        this.zza = r12;
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final /* synthetic */ Object cs(Object[] r12) {
        return zzie.zza(this, r12);
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final Object zza(Object... r32) {
        return this.zza.getSharedPreferences("_GRECAPTCHA", 0);
    }
}
