package com.google.android.recaptcha.internal;

import android.content.Context;

/* loaded from: classes.dex */
public final class zzia implements zzih {
    private final Context zza;

    public zzia(Context r12) {
        this.zza = r12;
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final /* synthetic */ Object cs(Object[] r12) {
        return zzie.zza(this, r12);
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final Object zza(Object... r12) {
        return zzap.zza(this.zza.getContentResolver());
    }
}
