package com.google.android.recaptcha.internal;

import K5.f;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.l;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class zzfu {
    private Set zza;
    private Set zzb;
    private Long zzc;
    private int zzd;

    public zzfu() {
    }

    private static final boolean zzc(String r42, Set r52) {
        Iterator r43 = f.y0(r42, new char[]{'.'}).iterator();
        String r12 = "";
    L4:
        if (r43.hasNext() == false) goto L9;
        String r13 = r12.concat(String.valueOf((String) r43.next()));
        if (r52.contains(r13) == true) goto L7;
        r12 = r13.concat(".");
        goto L4
    L7:
        return true;
    L9:
        return false;
    }

    public final void zza(zzrv r22) {
        this.zza = AbstractC1545k.N0(r22.zzf().zzi());
        this.zzb = AbstractC1545k.N0(r22.zzg().zzi());
    }

    public final boolean zzb(String r52) {
        Set r02 = this.zza;
        if (r02 == null) goto L17;
        if (this.zzb == null) goto L17;
        if (r02.isEmpty() == false) goto L10;
        return true;
    L10:
        Set r12 = this.zzb;
        l.e(r12, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
        if (zzc(r52, r12) == false) goto L15;
        return false;
    L15:
        return zzc(r52, r02);
    L17:
        if (this.zzc != null) goto L19;
        this.zzc = Long.valueOf(System.currentTimeMillis());
    L19:
        this.zzd++;
        return true;
    }
}
