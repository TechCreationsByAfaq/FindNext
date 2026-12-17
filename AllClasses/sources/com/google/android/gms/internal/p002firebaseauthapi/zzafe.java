package com.google.android.gms.internal.p002firebaseauthapi;

import D3.d;
import D3.e;
import D3.g;
import S0.r;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import c3.C0794f;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import f5.f;
import java.net.URLConnection;
import n1.n;

/* loaded from: classes.dex */
public final class zzafe {
    private Context zza;
    private zzafx zzb;
    private String zzc;
    private final C0794f zzd;
    private boolean zze;
    private String zzf;

    public zzafe(Context r22, C0794f r32, String r42) {
        this.zze = false;
        I.g(r22);
        this.zza = r22;
        I.g(r32);
        this.zzd = r32;
        this.zzc = f.r("Android/Fallback/", r42);
    }

    private static String zza(C0794f r02) {
        if (FirebaseAuth.getInstance(r02).f10665p.get() != null) goto L7;
        return null;
    L7:
        throw new ClassCastException();
    }

    private static String zzb(C0794f r32) {
        g r33 = (g) FirebaseAuth.getInstance(r32).f10666q.get();
        if (r33 != null) goto L18;
    L17:
        return null;
    L18:
        e r34 = (e) r33;     // Catch: InterruptedException -> L13 Throwable -> L15
        if (Build.VERSION.SDK_INT < 24) goto L7;
        boolean r12 = n.a(r34.f1575b);     // Catch: InterruptedException -> L13 Throwable -> L15
    L8:
        if (r12 == true) goto L10;
        Task r35 = Tasks.forResult("");     // Catch: InterruptedException -> L13 Throwable -> L15
    L11:
        return (String) Tasks.await(r35);
    L10:
        r35 = Tasks.call(r34.f1578e, new d(r34, 0));     // Catch: InterruptedException -> L13 Throwable -> L15
        goto L11
    L7:
        r12 = true;
    L15:
        e = move-exception;
        Log.w("LocalRequestInterceptor", "Unable to get heartbeats: " + e.getMessage());
        goto L17
    }

    public final void zza(URLConnection r42) {
        if (this.zze == false) goto L5;
        String r02 = r.q(this.zzc, "/FirebaseUI-Android");
    L7:
        if (this.zzb != null) goto L9;
        this.zzb = new zzafx(this.zza);
    L9:
        r42.setRequestProperty("X-Android-Package", this.zzb.zzb());
        r42.setRequestProperty("X-Android-Cert", this.zzb.zza());
        r42.setRequestProperty("Accept-Language", zzafd.zza());
        r42.setRequestProperty("X-Client-Version", r02);
        r42.setRequestProperty("X-Firebase-Locale", this.zzf);
        C0794f r03 = this.zzd;
        r03.a();
        r42.setRequestProperty("X-Firebase-GMPID", r03.f9839c.f9851b);
        r42.setRequestProperty("X-Firebase-Client", zzb(this.zzd));
        String r04 = zza(this.zzd);
        if (TextUtils.isEmpty(r04) == true) goto L12;
        r42.setRequestProperty("X-Firebase-AppCheck", r04);
    L12:
        this.zzf = null;
        return;
    L5:
        r02 = r.q(this.zzc, "/FirebaseCore-Android");
        goto L7
    }

    public final void zzb(String r12) {
        this.zzf = r12;
    }

    public zzafe(C0794f r22, String r32) {
        r22.a();
        this(r22.f9837a, r22, r32);
    }

    public final void zza(String r12) {
        this.zze = !TextUtils.isEmpty(r12);
    }
}
