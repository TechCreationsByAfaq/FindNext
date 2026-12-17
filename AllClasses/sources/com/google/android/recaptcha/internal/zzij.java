package com.google.android.recaptcha.internal;

import L5.C0316u;
import L5.InterfaceC0315t;
import android.webkit.JavascriptInterface;
import java.util.concurrent.TimeUnit;
import o5.C1514n;

/* loaded from: classes.dex */
public final class zzij {
    final /* synthetic */ zzja zza;
    private Long zzb;
    private final zzjh zzc;

    public zzij(zzja r12) {
        this.zza = r12;
        this.zzc = zzjh.zzb();
    }

    private final void zzb() {
        if (this.zzb != null) goto L6;
        this.zzc.zzf();
        this.zzb = Long.valueOf(this.zzc.zza(TimeUnit.MILLISECONDS));
        return;
    }

    public final Long zza() {
        return this.zzb;
    }

    @JavascriptInterface
    public final void zzlce(String r32) {
        zzja r02 = this.zza;
        if (r02.zzq().zzb != null) goto L8;
        zzen r03 = zzja.zzo(r02);
        if (r03 == null) goto L7;
        r03.zza();
    L7:
        zzja.zzB(this.zza, null);
    L8:
        zzb();
        zzrc r33 = zzrc.zzl(zzbt.zza(r32));
        zztw r04 = zztx.zzi();
        r04.zzf(r33);
        zztx r34 = (zztx) r04.zzi();
        zzja.zzn(this.zza).zze(r34);
    }

    @JavascriptInterface
    public final void zzlsm(String r22) {
        zzb();
        zztw r02 = zztx.zzi();
        r02.zzq(zzrr.zzi(zzbt.zza(r22)));
        zztx r23 = (zztx) r02.zzi();
        zzja.zzn(this.zza).zze(r23);
    }

    @JavascriptInterface
    public final void zzoid(String r32) {
        zzb();
        zzts r33 = zzts.zzg(zzbt.zza(r32));
        r33.zzi().name();
        if (r33.zzi() != zztv.zzb) goto L8;
        this.zza.zzA().hashCode();
        InterfaceC0315t r34 = this.zza.zzA();
        C0316u r35 = (C0316u) r34;
        if (r35.J(C1514n.f14137a) == true) goto L10;
        this.zza.zzA().hashCode();
        return;
    L10:
        return;
    L8:
        r33.zzi().name();
        int r02 = zzbd.zza;
        zzbd r36 = zzbc.zza(r33.zzi());
        this.zza.zzA().hashCode();
        ((C0316u) this.zza.zzA()).X(r36);
    }

    @JavascriptInterface
    public final void zzrp(String r22) {
        zzb();
        zzfo r02 = this.zza.zzb;
        if (r02 != null) goto L5;
        r02 = null;
    L5:
        r02.zza(r22);
    }

    @JavascriptInterface
    public final void zzscd(String r32) {
        zzb();
        zzsi r33 = zzsi.zzi(zzbt.zza(r32));
        r33.toString();
        InterfaceC0315t r02 = (InterfaceC0315t) zzja.zzz(this.zza).remove(r33.zzk());
        if (r02 == null) goto L6;
        ((C0316u) r02).J(r33);
        return;
    }
}
