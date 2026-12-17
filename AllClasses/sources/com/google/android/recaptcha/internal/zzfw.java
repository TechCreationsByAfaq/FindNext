package com.google.android.recaptcha.internal;

import L5.D;
import L5.F;
import android.webkit.WebView;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzfw {
    private final WebView zza;
    private final D zzb;

    public zzfw(WebView r12, D r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public static final /* synthetic */ WebView zza(zzfw r02) {
        return r02.zza;
    }

    public final void zzb(String r32, String... r42) {
        zzfv r02 = new zzfv((String[]) Arrays.copyOf(r42, r42.length), this, r32, null);
        F.x(this.zzb, null, r02, 3);
    }
}
