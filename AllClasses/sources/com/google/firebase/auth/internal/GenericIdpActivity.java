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
import android.util.Base64;
import android.util.Log;
import c3.C0794f;
import c5.p0;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.p002firebaseauthapi.zza;
import com.google.android.gms.internal.p002firebaseauthapi.zzaeq;
import com.google.android.gms.internal.p002firebaseauthapi.zzaer;
import com.google.android.gms.internal.p002firebaseauthapi.zzaes;
import com.google.android.gms.internal.p002firebaseauthapi.zzagi;
import com.google.android.gms.internal.p002firebaseauthapi.zzagl;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import j3.n;
import j3.r;
import j3.t;
import j3.v;
import j3.w;
import j3.x;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class GenericIdpActivity extends p implements zzaes {

    /* renamed from: E, reason: collision with root package name */
    public static long f10671E;

    /* renamed from: F, reason: collision with root package name */
    public static final /* synthetic */ int f10672F = 0;

    /* renamed from: D, reason: collision with root package name */
    public boolean f10673D;

    static {
        t r02 = t.f12771b;
    }

    public GenericIdpActivity() {
        this.f10673D = false;
    }

    public final Uri.Builder l(Uri.Builder r20, Intent r21, String r22, String r23) {
        String r42 = r21.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String r52 = r21.getStringExtra("com.google.firebase.auth.KEY_PROVIDER_ID");
        String r6 = r21.getStringExtra("com.google.firebase.auth.KEY_TENANT_ID");
        String r7 = r21.getStringExtra("com.google.firebase.auth.KEY_FIREBASE_APP_NAME");
        ArrayList<String> r8 = r21.getStringArrayListExtra("com.google.firebase.auth.KEY_PROVIDER_SCOPES");
        if (r8 != null) goto L5;
    L7:
        String r82 = null;
    L8:
        Bundle r10 = r21.getBundleExtra("com.google.firebase.auth.KEY_PROVIDER_CUSTOM_PARAMS");
        if (r10 != null) goto L11;
        String r102 = null;
    L21:
        String r11 = UUID.randomUUID().toString();
        String r12 = zzaer.zza(this, UUID.randomUUID().toString());
        String r13 = r21.getAction();
        String r24 = r21.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        v r14 = v.f12773a;
        Context r15 = getApplicationContext();
        String r16 = r102;
        String r17 = r82;
        monitor-enter(r14);
        I.e(r22);     // Catch: Throwable -> L42
        I.e(r11);     // Catch: Throwable -> L42
        I.e(r12);     // Catch: Throwable -> L42
        I.e(r7);     // Catch: Throwable -> L42
        SharedPreferences r152 = v.a(r15, r22);     // Catch: Throwable -> L42
        v.b(r152);     // Catch: Throwable -> L42
        SharedPreferences.Editor r153 = r152.edit();     // Catch: Throwable -> L42
        r153.putString("com.google.firebase.auth.internal.EVENT_ID." + r11 + ".SESSION_ID", r12);     // Catch: Throwable -> L42
        r153.putString("com.google.firebase.auth.internal.EVENT_ID." + r11 + ".OPERATION", r13);     // Catch: Throwable -> L42
        r153.putString("com.google.firebase.auth.internal.EVENT_ID." + r11 + ".PROVIDER_ID", r52);     // Catch: Throwable -> L42
        r153.putString("com.google.firebase.auth.internal.EVENT_ID." + r11 + ".FIREBASE_APP_NAME", r7);     // Catch: Throwable -> L42
        r153.putString("com.google.firebase.auth.api.gms.config.tenant.id", r6);     // Catch: Throwable -> L42
        r153.apply();     // Catch: Throwable -> L42
        monitor-exit(r14);
        String r32 = w.a(getApplicationContext(), C0794f.d(r7).e()).b();
        if (TextUtils.isEmpty(r32) == false) goto L30;
        Log.e("GenericIdpActivity", "Could not generate an encryption key for Generic IDP - cancelling flow.");
        m(h.V("Failed to generate/retrieve public encryption key for Generic IDP flow."));
        return null;
    L30:
        if (r12 != null) goto L32;
        return null;
    L32:
        r20.appendQueryParameter("eid", "p").appendQueryParameter("v", "X" + r24).appendQueryParameter("authType", "signInWithRedirect").appendQueryParameter("apiKey", r42).appendQueryParameter("providerId", r52).appendQueryParameter("sessionId", r12).appendQueryParameter("eventId", r11).appendQueryParameter("apn", r22).appendQueryParameter("sha1Cert", r23).appendQueryParameter("publicKey", r32);
        if (TextUtils.isEmpty(r17) == true) goto L36;
        r20.appendQueryParameter("scopes", r17);
    L36:
        if (TextUtils.isEmpty(r16) == true) goto L39;
        r20.appendQueryParameter("customParameters", r16);
    L39:
        if (TextUtils.isEmpty(r6) == true) goto L41;
        r20.appendQueryParameter("tid", r6);
    L41:
        return r20;
    L42:
        th = move-exception;
        throw th;
    L11:
        JSONObject r112 = new JSONObject();
        Iterator<String> r122 = r10.keySet().iterator();     // Catch: JSONException -> L19
    L13:
        if (r122.hasNext() == false) goto L20;
        String r132 = r122.next();     // Catch: JSONException -> L19
        String r142 = r10.getString(r132);     // Catch: JSONException -> L19
        if (TextUtils.isEmpty(r142) == true) goto L13;
        r112.put(r132, r142);     // Catch: JSONException -> L19
    L20:
        r102 = r112.toString();
    L19:
        Log.e("GenericIdpActivity", "Unexpected JSON exception when serializing developer specified custom params");
        goto L20
    L5:
        if (r8.isEmpty() == true) goto L7;
        r82 = TextUtils.join(",", r8);
        goto L8
    }

    public final void m(Status r42) {
        f10671E = 0;
        this.f10673D = false;
        Intent r12 = new Intent();
        HashMap r22 = r.f12770a;
        Parcel r23 = Parcel.obtain();
        r42.writeToParcel(r23, 0);
        byte[] r02 = r23.marshall();
        r23.recycle();
        r12.putExtra("com.google.firebase.auth.internal.STATUS", r02);
        r12.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        a.a(this).b(r12);
        n.a(getApplicationContext(), r42);
        finish();
    }

    public final void n() {
        f10671E = 0;
        this.f10673D = false;
        Intent r02 = new Intent();
        r02.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        r02.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        a.a(this).b(r02);
        n.a(this, h.V("WEB_CONTEXT_CANCELED"));
        finish();
    }

    @Override // M1.p, c.AbstractActivityC0756l, f1.h, android.app.Activity
    public final void onCreate(Bundle r8) {
        super.onCreate(r8);
        String r02 = getIntent().getAction();
        if ("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(r02) == false) goto L5;
    L12:
        long r03 = System.currentTimeMillis();
        if ((r03 - f10671E) >= 30000) goto L16;
        Log.e("GenericIdpActivity", "Could not start operation - already in progress");
        return;
    L16:
        f10671E = r03;
        if (r8 == null) goto L20;
        this.f10673D = r8.getBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN");
        return;
    L20:
        return;
    L5:
        if ("com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(r02) == true) goto L12;
        if ("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(r02) == true) goto L12;
        if ("android.intent.action.VIEW".equals(r02) == true) goto L12;
        Log.e("GenericIdpActivity", "Could not do operation - unknown action: " + r02);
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
        if ("android.intent.action.VIEW".equals(getIntent().getAction()) == false) goto L49;
        Intent r02 = getIntent();
        if (r02.hasExtra("firebaseError") == false) goto L9;
        m(r.a(r02.getStringExtra("firebaseError")));
        return;
    L9:
        if (r02.hasExtra("link") == true) goto L11;
    L46:
        n();
        return;
    L11:
        if (r02.hasExtra("eventId") == false) goto L46;
        String r12 = r02.getStringExtra("link");
        String r22 = r02.getStringExtra("eventId");
        String r32 = getPackageName();
        boolean r03 = r02.getBooleanExtra("encryptionEnabled", true);
        v r42 = v.f12773a;
        monitor-enter(r42);
        I.e(r32);     // Catch: Throwable -> L21
        I.e(r22);     // Catch: Throwable -> L21
        SharedPreferences r33 = v.a(this, r32);     // Catch: Throwable -> L21
        String r10 = "com.google.firebase.auth.internal.EVENT_ID." + r22 + ".SESSION_ID";     // Catch: Throwable -> L21
        String r8 = "com.google.firebase.auth.internal.EVENT_ID." + r22 + ".OPERATION";     // Catch: Throwable -> L21
        String r6 = "com.google.firebase.auth.internal.EVENT_ID." + r22 + ".PROVIDER_ID";     // Catch: Throwable -> L21
        String r23 = "com.google.firebase.auth.internal.EVENT_ID." + r22 + ".FIREBASE_APP_NAME";     // Catch: Throwable -> L21
        String r52 = null;
        String r122 = r33.getString(r10, null);     // Catch: Throwable -> L21
        String r13 = r33.getString(r8, null);     // Catch: Throwable -> L21
        String r14 = r33.getString(r6, null);     // Catch: Throwable -> L21
        String r15 = r33.getString("com.google.firebase.auth.api.gms.config.tenant.id", null);     // Catch: Throwable -> L21
        String r16 = r33.getString(r23, null);     // Catch: Throwable -> L21
        SharedPreferences.Editor r34 = r33.edit();     // Catch: Throwable -> L21
        r34.remove(r10);     // Catch: Throwable -> L21
        r34.remove(r8);     // Catch: Throwable -> L21
        r34.remove(r6);     // Catch: Throwable -> L21
        r34.remove(r23);     // Catch: Throwable -> L21
        r34.apply();     // Catch: Throwable -> L21
        if (r122 == null) goto L23;
        if (r13 == null) goto L23;
        if (r14 == null) goto L23;
        x r24 = new x(r122, r13, r14, r15, r16);     // Catch: Throwable -> L21
        monitor-exit(r42);
    L25:
        if (r24 != null) goto L27;
        n();
    L27:
        if (r03 == false) goto L29;
        r12 = w.a(getApplicationContext(), C0794f.d(r24.f12782e).e()).c(r12);
    L29:
        zzajb r04 = new zzajb(r24, r12);
        String r17 = r24.f12781d;
        String r25 = r24.f12779b;
        r04.zzb(r17);
        if ("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(r25) == false) goto L32;
    L38:
        f10671E = 0;
        this.f10673D = false;
        Intent r35 = new Intent();
        Parcel r62 = Parcel.obtain();
        r04.writeToParcel(r62, 0);
        byte[] r82 = r62.marshall();
        r62.recycle();
        r35.putExtra("com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST", r82);
        r35.putExtra("com.google.firebase.auth.internal.OPERATION", r25);
        r35.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        a.a(this).b(r35);
        SharedPreferences.Editor r36 = getApplicationContext().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        Parcel r43 = Parcel.obtain();
        r04.writeToParcel(r43, 0);
        byte[] r05 = r43.marshall();
        r43.recycle();
        if (r05 == null) goto L42;
        r52 = Base64.encodeToString(r05, 10);
    L42:
        r36.putString("verifyAssertionRequest", r52);
        r36.putString("operation", r25);
        r36.putString("tenantId", r17);
        r36.putLong("timestamp", System.currentTimeMillis());
        r36.commit();
        finish();
        return;
    L32:
        if ("com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(r25) == true) goto L38;
        if ("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(r25) == true) goto L38;
        Log.e("GenericIdpActivity", "unsupported operation: ".concat(r25));
        n();
        return;
    L23:
        monitor-exit(r42);
        r24 = null;
    L21:
        th = move-exception;
        throw th;
    L49:
        if (this.f10673D == true) goto L60;
        String r26 = getPackageName();
        String r37 = b.a(b.c(this, r26)).toLowerCase(Locale.US);     // Catch: PackageManager.NameNotFoundException -> L56
        C0794f r53 = C0794f.d(getIntent().getStringExtra("com.google.firebase.auth.KEY_FIREBASE_APP_NAME"));
        FirebaseAuth r06 = FirebaseAuth.getInstance(r53);
        if (zzagl.zza(r53) == true) goto L55;
        new zzaeq(r26, r37, getIntent(), r53, this).executeOnExecutor(r06.f10668s, new Void[0]);
    L58:
        this.f10673D = true;
        return;
    L55:
        r53.a();
        zza(l(Uri.parse(zzagl.zza(r53.f9839c.f9850a)).buildUpon(), getIntent(), r26, r37).build(), r26, r06.f10665p);
    L56:
        e = move-exception;
        Log.e("GenericIdpActivity", "Could not get package signature: " + r26 + " " + String.valueOf(e));
        zzaer.zzb(this, r26);
        goto L58
    L60:
        n();
    }

    @Override // c.AbstractActivityC0756l, f1.h, android.app.Activity
    public final void onSaveInstanceState(Bundle r32) {
        super.onSaveInstanceState(r32);
        r32.putBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN", this.f10673D);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaes
    public final Uri.Builder zza(Intent r32, String r42, String r52) {
        return l(new Uri.Builder().scheme("https").appendPath("__").appendPath("auth").appendPath("handler"), r32, r42, r52);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaes
    public final String zza(String r32) {
        String r02 = zzagi.zza("firebear.identityToolkit");
        if (TextUtils.isEmpty(r02) == true) goto L7;
        Log.e("GenericIdpActivity", "Found hermetic configuration for identityToolkit URL: " + r02);
        return r02;
    L7:
        return zzagl.zzb(r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaes
    public final HttpURLConnection zza(URL r32) {
        return (HttpURLConnection) zza.zza().zza(r32, "client-firebase-auth-api");
    L4:
        Log.e("GenericIdpActivity", "Error generating URL connection");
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
        p0 r53 = new p0(12, false);
        r53.f10032b = this;
        r53.f10033c = r42;
        r33.addOnCompleteListener(r53);
        return;
    L7:
        throw new ClassCastException();
    }
}
