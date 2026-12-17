package com.google.firebase.auth.internal;

import G2.b;
import K2.h;
import M1.p;
import T1.a;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import c3.C0794f;
import c5.p0;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.p002firebaseauthapi.zza;
import com.google.android.gms.internal.p002firebaseauthapi.zzaeq;
import com.google.android.gms.internal.p002firebaseauthapi.zzaer;
import com.google.android.gms.internal.p002firebaseauthapi.zzaes;
import com.google.android.gms.internal.p002firebaseauthapi.zzafd;
import com.google.android.gms.internal.p002firebaseauthapi.zzagi;
import com.google.android.gms.internal.p002firebaseauthapi.zzagl;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import j3.n;
import j3.r;
import j3.t;
import j3.v;
import j3.w;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;

/* loaded from: classes.dex */
public class RecaptchaActivity extends p implements zzaes {

    /* renamed from: E, reason: collision with root package name */
    public static long f10674E;

    /* renamed from: F, reason: collision with root package name */
    public static final t f10675F = null;

    /* renamed from: D, reason: collision with root package name */
    public boolean f10676D;

    static {
        f10675F = t.f12771b;
    }

    public RecaptchaActivity() {
        this.f10676D = false;
    }

    public final Uri.Builder l(Uri.Builder r12, Intent r13, String r14, String r15) {
        String r02 = r13.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String r16 = UUID.randomUUID().toString();
        String r22 = r13.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        String r132 = r13.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME");
        C0794f r32 = C0794f.d(r132);
        FirebaseAuth r42 = FirebaseAuth.getInstance(r32);
        v r52 = v.f12773a;
        Context r6 = getApplicationContext();
        monitor-enter(r52);
        I.e(r14);     // Catch: Throwable -> L16
        I.e(r16);     // Catch: Throwable -> L16
        SharedPreferences r62 = v.a(r6, r14);     // Catch: Throwable -> L16
        v.b(r62);     // Catch: Throwable -> L16
        SharedPreferences.Editor r63 = r62.edit();     // Catch: Throwable -> L16
        r63.putString("com.google.firebase.auth.internal.EVENT_ID." + r16 + ".OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");     // Catch: Throwable -> L16
        r63.putString("com.google.firebase.auth.internal.EVENT_ID." + r16 + ".FIREBASE_APP_NAME", r132);     // Catch: Throwable -> L16
        r63.apply();     // Catch: Throwable -> L16
        monitor-exit(r52);
        String r33 = w.a(getApplicationContext(), r32.e()).b();
        String r64 = null;
        if (TextUtils.isEmpty(r33) == false) goto L10;
        Log.e("RecaptchaActivity", "Could not generate an encryption key for reCAPTCHA - cancelling flow.");
        m(h.V("Failed to generate/retrieve public encryption key for reCAPTCHA flow."));
        return null;
    L10:
        r42.c();
        if (TextUtils.isEmpty(null) == true) goto L13;
        r42.c();
    L14:
        r12.appendQueryParameter("apiKey", r02).appendQueryParameter("authType", "verifyApp").appendQueryParameter("apn", r14).appendQueryParameter("hl", r64).appendQueryParameter("eventId", r16).appendQueryParameter("v", "X" + r22).appendQueryParameter("eid", "p").appendQueryParameter("appName", r132).appendQueryParameter("sha1Cert", r15).appendQueryParameter("publicKey", r33);
        return r12;
    L13:
        r64 = zzafd.zza();
    L16:
        th = move-exception;
        throw th;
    }

    public final void m(Status r42) {
        f10674E = 0;
        this.f10676D = false;
        Intent r12 = new Intent();
        HashMap r22 = r.f12770a;
        Parcel r23 = Parcel.obtain();
        r42.writeToParcel(r23, 0);
        byte[] r43 = r23.marshall();
        r23.recycle();
        r12.putExtra("com.google.firebase.auth.internal.STATUS", r43);
        r12.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        a.a(this).b(r12);
        f10675F.f12772a.getClass();
        n.b(getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0));
        finish();
    }

    public final void n() {
        f10674E = 0;
        this.f10676D = false;
        Intent r12 = new Intent();
        r12.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        r12.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        a.a(this).b(r12);
        f10675F.f12772a.getClass();
        n.b(getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0));
        finish();
    }

    @Override // M1.p, c.AbstractActivityC0756l, f1.h, android.app.Activity
    public final void onCreate(Bundle r8) {
        super.onCreate(r8);
        String r02 = getIntent().getAction();
        if ("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(r02) == false) goto L5;
    L8:
        long r03 = System.currentTimeMillis();
        if ((r03 - f10674E) >= 30000) goto L12;
        Log.e("RecaptchaActivity", "Could not start operation - already in progress");
        return;
    L12:
        f10674E = r03;
        if (r8 == null) goto L16;
        this.f10676D = r8.getBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW");
        return;
    L16:
        return;
    L5:
        if ("android.intent.action.VIEW".equals(r02) == true) goto L8;
        Log.e("RecaptchaActivity", "Could not do operation - unknown action: " + r02);
        n();
    }

    @Override // M1.p, c.AbstractActivityC0756l, android.app.Activity
    public final void onNewIntent(Intent r12) {
        super.onNewIntent(r12);
        setIntent(r12);
    }

    @Override // M1.p, android.app.Activity
    public final void onResume() {
        super.onResume();
        if ("android.intent.action.VIEW".equals(getIntent().getAction()) == false) goto L34;
        Intent r02 = getIntent();
        if (r02.hasExtra("firebaseError") == false) goto L9;
        m(r.a(r02.getStringExtra("firebaseError")));
        return;
    L9:
        if (r02.hasExtra("link") == true) goto L11;
    L31:
        n();
        return;
    L11:
        if (r02.hasExtra("eventId") == false) goto L31;
        String r32 = r02.getStringExtra("link");
        v r42 = v.f12773a;
        Context r52 = getApplicationContext();
        String r6 = getPackageName();
        String r7 = r02.getStringExtra("eventId");
        monitor-enter(r42);
        I.e(r6);     // Catch: Throwable -> L28
        I.e(r7);     // Catch: Throwable -> L28
        SharedPreferences r53 = v.a(r52, r6);     // Catch: Throwable -> L28
        String r62 = "com.google.firebase.auth.internal.EVENT_ID." + r7 + ".OPERATION";     // Catch: Throwable -> L28
        String r9 = null;
        String r10 = r53.getString(r62, null);     // Catch: Throwable -> L28
        String r72 = "com.google.firebase.auth.internal.EVENT_ID." + r7 + ".FIREBASE_APP_NAME";     // Catch: Throwable -> L28
        String r8 = r53.getString(r72, null);     // Catch: Throwable -> L28
        SharedPreferences.Editor r54 = r53.edit();     // Catch: Throwable -> L28
        r54.remove(r62);     // Catch: Throwable -> L28
        r54.remove(r72);     // Catch: Throwable -> L28
        r54.apply();     // Catch: Throwable -> L28
        if (TextUtils.isEmpty(r10) == false) goto L18;
        monitor-exit(r42);
    L21:
        if (TextUtils.isEmpty(r9) == false) goto L24;
        Log.e("RecaptchaActivity", "Failed to find registration for this event - failing to prevent session injection.");
        m(h.V("Failed to find registration for this reCAPTCHA event"));
    L24:
        if (r02.getBooleanExtra("encryptionEnabled", true) == false) goto L26;
        r32 = w.a(getApplicationContext(), C0794f.d(r9).e()).c(r32);
    L26:
        String r03 = Uri.parse(r32).getQueryParameter("recaptchaToken");
        f10674E = 0;
        this.f10676D = false;
        Intent r12 = new Intent();
        r12.putExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN", r03);
        r12.putExtra("com.google.firebase.auth.internal.OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
        r12.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        a.a(this).b(r12);
        SharedPreferences.Editor r13 = getApplicationContext().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        r13.putString("recaptchaToken", r03);
        r13.putString("operation", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
        r13.putLong("timestamp", System.currentTimeMillis());
        r13.commit();
        finish();
        return;
    L18:
        monitor-exit(r42);
        r9 = r8;
    L28:
        th = move-exception;
        throw th;
    L34:
        if (this.f10676D == true) goto L45;
        Intent r63 = getIntent();
        String r43 = getPackageName();
        String r55 = b.a(b.c(this, r43)).toLowerCase(Locale.US);     // Catch: PackageManager.NameNotFoundException -> L41
        C0794f r73 = C0794f.d(r63.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME"));
        FirebaseAuth r04 = FirebaseAuth.getInstance(r73);
        if (zzagl.zza(r73) == true) goto L40;
        new zzaeq(r43, r55, r63, r73, this).executeOnExecutor(r04.f10668s, new Void[0]);
    L43:
        this.f10676D = true;
        return;
    L40:
        r73.a();
        zza(l(Uri.parse(zzagl.zza(r73.f9839c.f9850a)).buildUpon(), getIntent(), r43, r55).build(), r43, r04.f10665p);
    L41:
        e = move-exception;
        Log.e("RecaptchaActivity", "Could not get package signature: " + r43 + " " + String.valueOf(e));
        zzaer.zzb(this, r43);
        goto L43
    L45:
        n();
    }

    @Override // c.AbstractActivityC0756l, f1.h, android.app.Activity
    public final void onSaveInstanceState(Bundle r32) {
        super.onSaveInstanceState(r32);
        r32.putBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW", this.f10676D);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaes
    public final Uri.Builder zza(Intent r32, String r42, String r52) {
        return l(new Uri.Builder().scheme("https").appendPath("__").appendPath("auth").appendPath("handler"), r32, r42, r52);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaes
    public final String zza(String r32) {
        String r02 = zzagi.zza("firebear.identityToolkit");
        if (TextUtils.isEmpty(r02) == true) goto L7;
        Log.e("RecaptchaActivity", "Found hermetic configuration for identityToolkit URL: " + r02);
        return r02;
    L7:
        return zzagl.zzb(r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaes
    public final HttpURLConnection zza(URL r32) {
        return (HttpURLConnection) zza.zza().zza(r32, "client-firebase-auth-api");
    L4:
        zzaes.zza.c("Error generating connection", new Object[0]);
        return null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaes
    public final void zza(String r12, Status r22) {
        if (r22 != null) goto L5;
        n();
        return;
    L5:
        m(r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaes
    public final void zza(Uri r32, String r42, E3.b r52) {
        if (r52.get() != null) goto L7;
        Task r33 = Tasks.forResult(r32);
        p0 r53 = new p0(13, false);
        r53.f10032b = this;
        r53.f10033c = r42;
        r33.addOnCompleteListener(r53);
        return;
    L7:
        throw new ClassCastException();
    }
}
