package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import c3.C0794f;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.RecaptchaActivity;

/* loaded from: classes.dex */
public final class zzafz {
    private final FirebaseAuth zza;
    private final Activity zzb;

    public zzafz(FirebaseAuth r12, Activity r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public final void zza() {
        Intent r02 = new Intent("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
        r02.setClass(this.zzb, RecaptchaActivity.class);
        r02.setPackage(this.zzb.getPackageName());
        C0794f r12 = this.zza.f10652a;
        r12.a();
        r02.putExtra("com.google.firebase.auth.KEY_API_KEY", r12.f9839c.f9850a);
        FirebaseAuth r13 = this.zza;
        Object r22 = r13.f10658h;
        monitor-enter(r22);
        String r14 = r13.f10659i;     // Catch: Throwable -> L11
        monitor-exit(r22);     // Catch: Throwable -> L11
        if (TextUtils.isEmpty(r14) == true) goto L9;
        r02.putExtra("com.google.firebase.auth.KEY_TENANT_ID", this.zza.d());
    L9:
        r02.putExtra("com.google.firebase.auth.internal.CLIENT_VERSION", zzafc.zza().zzb());
        C0794f r15 = this.zza.f10652a;
        r15.a();
        r02.putExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME", r15.f9838b);
        this.zza.getClass();
        r02.putExtra("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN", null);
        this.zzb.startActivity(r02);
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
