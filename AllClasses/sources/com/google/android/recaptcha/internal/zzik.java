package com.google.android.recaptcha.internal;

import L5.C0316u;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import o5.InterfaceC1501a;

/* loaded from: classes.dex */
public final class zzik extends WebViewClient {
    final /* synthetic */ zzja zza;

    public zzik(zzja r12) {
        this.zza = r12;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView r12, String r22) {
        System.currentTimeMillis();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r22, String r32) {
        long r23 = zzja.zzr(this.zza).zza(TimeUnit.MICROSECONDS);
        int r02 = zzbk.zza;
        zzbk.zza(zzbl.zzg.zza(), r23);
    }

    @Override // android.webkit.WebViewClient
    @InterfaceC1501a
    public final void onReceivedError(WebView r12, int r22, String r32, String r42) {
        super.onReceivedError(r12, r22, r32, r42);
        zzbb r33 = zzbb.zzc;
        zzba r23 = (zzba) zzja.zzy(this.zza).get(Integer.valueOf(r22));
        if (r23 != null) goto L5;
        r23 = zzba.zzM;
    L5:
        zzbd r13 = new zzbd(r33, r23, null);
        this.zza.zzA().hashCode();
        r13.getMessage();
        ((C0316u) this.zza.zzA()).X(r13);
    }

    @Override // android.webkit.WebViewClient
    @InterfaceC1501a
    public final WebResourceResponse shouldInterceptRequest(WebView r42, String r52) {
        zzja r02 = this.zza;
        Uri r12 = Uri.parse(r52);
        zzja.zzp(r02);
        l.d(r12);
        if (zzfk.zzc(r12) == false) goto L9;
        if (zzja.zzp(this.zza).zza(r12) == true) goto L9;
        zzbd r43 = new zzbd(zzbb.zzb, zzba.zzQ, null);
        this.zza.zzA().hashCode();
        r12.toString();
        ((C0316u) this.zza.zzA()).X(r43);
        return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
    L9:
        return super.shouldInterceptRequest(r42, r52);
    }
}
