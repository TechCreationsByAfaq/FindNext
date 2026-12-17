package com.google.android.gms.auth.api.signin.internal;

import C.y;
import M1.p;
import R1.a;
import R1.b;
import R1.c;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.Modifier;
import java.util.Set;
import r.C1591I;
import x2.C1930b;
import x2.C1932d;
import x2.i;

/* loaded from: classes.dex */
public class SignInHubActivity extends p {

    /* renamed from: I, reason: collision with root package name */
    public static boolean f10140I = false;

    /* renamed from: D, reason: collision with root package name */
    public boolean f10141D;

    /* renamed from: E, reason: collision with root package name */
    public SignInConfiguration f10142E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f10143F;

    /* renamed from: G, reason: collision with root package name */
    public int f10144G;

    /* renamed from: H, reason: collision with root package name */
    public Intent f10145H;

    public SignInHubActivity() {
        this.f10141D = false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r12) {
        return true;
    }

    public final void l() {
        c r02 = (c) new i(g(), c.f6268d).A(c.class);
        y r12 = new y(this, 25);
        if (r02.f6270c == true) goto L40;
        if (Looper.getMainLooper() != Looper.myLooper()) goto L38;
        C1591I r22 = r02.f6269b;
        a r42 = (a) r22.d(0);
        if (r42 == null) goto L41;
        b r03 = new b(r42.f6262l, r12);
        r42.d(this, r03);
        b r13 = r42.f6264n;
        if (r13 == null) goto L34;
        r42.g(r13);
    L34:
        r42.f6263m = this;
        r42.f6264n = r03;
    L35:
        f10140I = false;
        return;
    L41:
        r02.f6270c = true;     // Catch: Throwable -> L19
        Set r7 = com.google.android.gms.common.api.p.f10312a;     // Catch: Throwable -> L19
        monitor-enter(r7);     // Catch: Throwable -> L19
        monitor-exit(r7);     // Catch: Throwable -> L26
        C1932d r6 = new C1932d(this, r7);     // Catch: Throwable -> L19
        if (C1932d.class.isMemberClass() == true) goto L15;
    L21:
        a r43 = new a(r6);     // Catch: Throwable -> L19
        r22.f(0, r43);     // Catch: Throwable -> L19
        r02.f6270c = false;
        b r04 = new b(r43.f6262l, r12);
        r43.d(this, r04);
        b r14 = r43.f6264n;
        if (r14 == null) goto L25;
        r43.g(r14);
    L25:
        r43.f6263m = this;
        r43.f6264n = r04;
        goto L35
    L15:
        if (Modifier.isStatic(C1932d.class.getModifiers()) == true) goto L21;
        throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + r6);     // Catch: Throwable -> L19
    L26:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        r02.f6270c = false;
        throw th;
    L38:
        throw new IllegalStateException("initLoader must be called on the main thread");
    L40:
        throw new IllegalStateException("Called while creating a loader");
    }

    public final void m(int r32) {
        Status r02 = new Status(r32, null, null, null);
        Intent r33 = new Intent();
        r33.putExtra("googleSignInStatus", r02);
        setResult(0, r33);
        finish();
        f10140I = false;
    }

    @Override // M1.p, c.AbstractActivityC0756l, android.app.Activity
    public final void onActivityResult(int r42, int r52, Intent r6) {
        if (this.f10141D == false) goto L5;
        return;
    L5:
        setResult(0);
        if (r42 == 40962) goto L9;
        return;
    L9:
        if (r6 == null) goto L30;
        SignInAccount r02 = (SignInAccount) r6.getParcelableExtra("signInAccount");
        if (r02 == null) goto L24;
        GoogleSignInAccount r03 = r02.f10136b;
        if (r03 == null) goto L24;
        i r12 = i.J(this);
        GoogleSignInOptions r43 = this.f10142E.f10139b;
        monitor-enter(r12);
        ((C1930b) r12.f16851b).d(r03, r43);     // Catch: Throwable -> L20
        monitor-exit(r12);
        r6.removeExtra("signInAccount");
        r6.putExtra("googleSignInAccount", r03);
        this.f10143F = true;
        this.f10144G = r52;
        this.f10145H = r6;
        l();
        return;
    L20:
        th = move-exception;
        throw th;
    L24:
        if (r6.hasExtra("errorCode") == false) goto L30;
        int r44 = r6.getIntExtra("errorCode", 8);
        if (r44 != 13) goto L28;
        r44 = 12501;
    L28:
        m(r44);
        return;
    L30:
        m(8);
    }

    @Override // M1.p, c.AbstractActivityC0756l, f1.h, android.app.Activity
    public final void onCreate(Bundle r7) {
        super.onCreate(r7);
        Intent r02 = getIntent();
        String r12 = r02.getAction();
        r12.getClass();
        if ("com.google.android.gms.auth.NO_IMPL".equals(r12) == false) goto L7;
        m(12500);
        return;
    L7:
        if (r12.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") == false) goto L9;
    L13:
        Bundle r03 = r02.getBundleExtra("config");
        r03.getClass();
        SignInConfiguration r04 = (SignInConfiguration) r03.getParcelable("config");
        if (r04 != null) goto L17;
        Log.e("AuthSignInClient", "Activity started with invalid configuration.");
        setResult(0);
        finish();
        return;
    L17:
        this.f10142E = r04;
        if (r7 == null) goto L20;
        boolean r05 = r7.getBoolean("signingInGoogleApiClients");
        this.f10143F = r05;
        if (r05 == false) goto L39;
        this.f10144G = r7.getInt("signInResultCode");
        Intent r72 = (Intent) r7.getParcelable("signInResultData");
        r72.getClass();
        this.f10145H = r72;
        l();
        return;
    L39:
        return;
    L20:
        if (f10140I == false) goto L23;
        setResult(0);
        m(12502);
        return;
    L23:
        f10140I = true;
        Intent r06 = new Intent(r12);
        if (r12.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") == false) goto L26;
        r06.setPackage("com.google.android.gms");
    L27:
        r06.putExtra("config", this.f10142E);
        startActivityForResult(r06, 40962);     // Catch: ActivityNotFoundException -> L30
        return;
    L30:
        this.f10141D = true;
        Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
        m(17);
        return;
    L26:
        r06.setPackage(getPackageName());
        goto L27
    L9:
        if (r12.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN") == true) goto L13;
        Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(r02.getAction())));
        finish();
    }

    @Override // M1.p, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f10140I = false;
    }

    @Override // c.AbstractActivityC0756l, f1.h, android.app.Activity
    public final void onSaveInstanceState(Bundle r32) {
        super.onSaveInstanceState(r32);
        r32.putBoolean("signingInGoogleApiClients", this.f10143F);
        if (this.f10143F == false) goto L6;
        r32.putInt("signInResultCode", this.f10144G);
        r32.putParcelable("signInResultData", this.f10145H);
        return;
    }
}
