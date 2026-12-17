package com.google.android.recaptcha.internal;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
abstract class zzjs implements zzjw {
    public zzjs() {
    }

    @Override // com.google.android.recaptcha.internal.zzjw
    public final zzjv zza(CharSequence r42, Charset r52) {
        zzjx r02 = zzb();
        byte[] r43 = r42.toString().getBytes(r52);
        r43.getClass();
        zzjr r12 = (zzjr) r02;
        r12.zza(r43, 0, r43.length);
        return r02.zzb();
    }
}
