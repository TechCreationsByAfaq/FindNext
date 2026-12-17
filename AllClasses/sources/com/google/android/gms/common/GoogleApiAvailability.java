package com.google.android.gms.common;

import A.AbstractC0028w;
import M1.C0334a;
import M1.z;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import c5.p0;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.C0849i;
import com.google.android.gms.common.api.internal.InterfaceC0854n;
import com.google.android.gms.common.api.internal.L;
import com.google.android.gms.common.api.internal.M;
import com.google.android.gms.common.api.internal.P;
import com.google.android.gms.common.api.internal.h0;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.common.api.internal.l0;
import com.google.android.gms.common.internal.A;
import com.google.android.gms.common.internal.AbstractC0890z;
import com.google.android.gms.common.internal.B;
import com.google.android.gms.common.internal.C;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.base.zad;
import com.google.android.gms.internal.base.zae;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.internal.base.zap;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.errorprone.annotations.RestrictedInheritance;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import f.AbstractC1102c;
import java.util.ArrayList;
import java.util.Arrays;

@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms.*", allowlistAnnotations = {zad.class, zae.class}, explanation = "Sub classing of GMS Core's APIs are restricted to GMS Core client libs and testing fakes.", link = "go/gmscore-restrictedinheritance")
/* loaded from: classes.dex */
public class GoogleApiAvailability extends d {
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 0;
    private static final Object zaa = null;
    private static final GoogleApiAvailability zab = null;
    private String zac;

    static {
        zaa = new Object();
        zab = new GoogleApiAvailability();
        GOOGLE_PLAY_SERVICES_VERSION_CODE = d.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    public GoogleApiAvailability() {
    }

    public static GoogleApiAvailability getInstance() {
        return zab;
    }

    public static final Task zai(com.google.android.gms.common.api.q r42, com.google.android.gms.common.api.q... r52) {
        I.h(r42, "Requested API must not be null.");
        int r02 = r52.length;
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L5;
        I.h(r52[r12], "Requested API must not be null.");
        r12 = r12 + 1;
        goto L3
    L5:
        ArrayList r03 = new ArrayList(r52.length + 1);
        r03.add(r42);
        r03.addAll(Arrays.asList(r52));
        Object r43 = C0849i.f10261r;
        monitor-enter(r43);
        I.h(C0849i.f10262s, "Must guarantee manager is non-null before using getInstance");     // Catch: Throwable -> L11
        C0849i r53 = C0849i.f10262s;     // Catch: Throwable -> L11
        monitor-exit(r43);     // Catch: Throwable -> L11
        r53.getClass();
        h0 r44 = new h0(r03);
        zau r54 = r53.f10274n;
        r54.sendMessage(r54.obtainMessage(2, r44));
        return r44.f10256c.getTask();
    L11:
        th = move-exception;
        throw th;
    }

    public Task<Void> checkApiAvailability(com.google.android.gms.common.api.m r12, com.google.android.gms.common.api.m... r22) {
        return zai(r12, r22).onSuccessTask(j.f10454c);
    }

    public int getClientVersion(Context r32) {
        int r02 = g.f10324e;
        String r03 = r32.getPackageName();
        PackageInfo r33 = I2.c.a(r32).B(128, r03);     // Catch: PackageManager.NameNotFoundException -> L5
    L7:
        if (r33 == null) goto L17;
        ApplicationInfo r34 = r33.applicationInfo;
        if (r34 == null) goto L19;
        Bundle r35 = r34.metaData;
        if (r35 != null) goto L14;
        return -1;
    L14:
        return r35.getInt("com.google.android.gms.version", -1);
    L19:
        return -1;
    L17:
        return -1;
    L5:
        r33 = null;
        goto L7
    }

    public Dialog getErrorDialog(Activity r22, int r32, int r42) {
        return getErrorDialog(r22, r32, r42, null);
    }

    @Override // com.google.android.gms.common.d
    public Intent getErrorResolutionIntent(Context r12, int r22, String r32) {
        return super.getErrorResolutionIntent(r12, r22, r32);
    }

    public PendingIntent getErrorResolutionPendingIntent(Context r22, a r32) {
        int r02 = r32.f10148b;
        if (r02 == 0) goto L8;
        PendingIntent r33 = r32.f10149c;
        if (r33 == null) goto L8;
        return r33;
    L8:
        return getErrorResolutionPendingIntent(r22, r02, 0);
    }

    public final String getErrorString(int r22) {
        int r02 = g.f10324e;
        return a.d(r22);
    }

    @Override // com.google.android.gms.common.d
    @ResultIgnorabilityUnspecified
    public int isGooglePlayServicesAvailable(Context r22) {
        return isGooglePlayServicesAvailable(r22, d.GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    public final boolean isUserResolvableError(int r32) {
        int r02 = g.f10324e;
        if (r32 != 1) goto L5;
        return true;
    L5:
        if (r32 != 2) goto L7;
        return true;
    L7:
        if (r32 != 3) goto L9;
        return true;
    L9:
        if (r32 == 9) goto L15;
        return false;
    L15:
        return true;
    }

    public Task<Void> makeGooglePlayServicesAvailable(Activity r42) {
        int r02 = GOOGLE_PLAY_SERVICES_VERSION_CODE;
        if (Looper.getMainLooper() != Looper.myLooper()) goto L10;
        int r03 = isGooglePlayServicesAvailable(r42, r02);
        if (r03 == 0) goto L11;
        P r43 = P.d(r42);
        r43.c(new a(r03, null), 0);
        return r43.f10205e.getTask();
    L11:
        return Tasks.forResult(null);
    L10:
        throw new IllegalStateException("makeGooglePlayServicesAvailable must be called from the main thread");
    }

    public void setDefaultNotificationChannelId(Context r22, String r32) {
        if (G2.b.d() == false) goto L5;
        Object r23 = r22.getSystemService("notification");
        I.g(r23);
        I.g(D3.i.d((NotificationManager) r23, r32));
    L5:
        Object r24 = zaa;
        monitor-enter(r24);
        this.zac = r32;     // Catch: Throwable -> L10
        monitor-exit(r24);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @ResultIgnorabilityUnspecified
    public boolean showErrorDialogFragment(Activity r22, int r32, int r42) {
        return showErrorDialogFragment(r22, r32, r42, null);
    }

    public void showErrorNotification(Context r32, int r42) {
        zae(r32, r42, null, getErrorResolutionPendingIntent(r32, r42, 0, "n"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Dialog zaa(Context r6, int r7, C r8, DialogInterface.OnCancelListener r9, DialogInterface.OnClickListener r10) {
        AlertDialog.Builder r02 = null;
        if (r7 != 0) goto L5;
        return null;
    L5:
        TypedValue r12 = new TypedValue();
        r6.getTheme().resolveAttribute(R.attr.alertDialogTheme, r12, true);
        if ("Theme.Dialog.Alert".equals(r6.getResources().getResourceEntryName(r12.resourceId)) == false) goto L8;
        r02 = new AlertDialog.Builder(r6, 5);
    L8:
        if (r02 != null) goto L10;
        r02 = new AlertDialog.Builder(r6);
    L10:
        r02.setMessage(AbstractC0890z.b(r6, r7));
        if (r9 == null) goto L13;
        r02.setOnCancelListener(r9);
    L13:
        Resources r92 = r6.getResources();
        if (r7 != 1) goto L16;
        String r93 = r92.getString(com.neartrack.familygps.R.string.common_google_play_services_install_button);
    L23:
        if (r93 == null) goto L27;
        if (r8 != null) goto L26;
        r8 = r10;
    L26:
        r02.setPositiveButton(r93, r8);
    L27:
        String r62 = AbstractC0890z.c(r6, r7);
        if (r62 == null) goto L30;
        r02.setTitle(r62);
    L30:
        Log.w("GoogleApiAvailability", f5.f.q(r7, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return r02.create();
    L16:
        if (r7 != 2) goto L18;
        r93 = r92.getString(com.neartrack.familygps.R.string.common_google_play_services_update_button);
        goto L23
    L18:
        if (r7 == 3) goto L20;
        r93 = r92.getString(R.string.ok);
        goto L23
    L20:
        r93 = r92.getString(com.neartrack.familygps.R.string.common_google_play_services_enable_button);
        goto L23
    }

    public final Dialog zab(Activity r42, DialogInterface.OnCancelListener r52) {
        ProgressBar r02 = new ProgressBar(r42, null, R.attr.progressBarStyleLarge);
        r02.setIndeterminate(true);
        r02.setVisibility(0);
        AlertDialog.Builder r12 = new AlertDialog.Builder(r42);
        r12.setView(r02);
        r12.setMessage(AbstractC0890z.b(r42, 18));
        r12.setPositiveButton("", null);
        AlertDialog r03 = r12.create();
        zad(r42, r03, "GooglePlayServicesUpdatingDialog", r52);
        return r03;
    }

    @ResultIgnorabilityUnspecified
    public final M zac(Context r42, L r52) {
        IntentFilter r02 = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        r02.addDataScheme("package");
        M r12 = new M(r52);
        zao.zaa(r42, r12, r02);
        r12.f10203a = r42;
        if (isUninstalledAppPossiblyUpdating(r42, "com.google.android.gms") == true) goto L18;
        j0 r53 = (j0) r52;
        l0 r43 = (l0) r53.f10279b.f10282c;
        r43.f10285b.set(null);
        r43.b();
        Dialog r44 = r53.f10278a;
        if (r44.isShowing() == false) goto L7;
        r44.dismiss();
    L7:
        monitor-enter(r12);
        Context r45 = r12.f10203a;     // Catch: Throwable -> L11
        if (r45 == null) goto L13;
        r45.unregisterReceiver(r12);     // Catch: Throwable -> L11
    L13:
        r12.f10203a = null;     // Catch: Throwable -> L11
        monitor-exit(r12);
        return null;
    L11:
        th = move-exception;
        throw th;
    L18:
        return r12;
    }

    public final void zad(Activity r42, Dialog r52, String r6, DialogInterface.OnCancelListener r7) {
        if ((r42 instanceof M1.p) == false) goto L10;
        z r43 = ((M1.p) r42).j();
        i r22 = new i();
        I.h(r52, "Cannot display null dialog");
        r52.setOnCancelListener(null);
        r52.setOnDismissListener(null);
        r22.f10327i0 = r52;
        if (r7 == null) goto L8;
        r22.f10328j0 = r7;
    L8:
        r22.f3933f0 = false;
        r22.f3934g0 = true;
        r43.getClass();
        C0334a r72 = new C0334a(r43);
        r72.e(0, r22, r6);
        r72.d(false);
        return;
    L10:
        FragmentManager r44 = r42.getFragmentManager();
        b r23 = new b();
        I.h(r52, "Cannot display null dialog");
        r52.setOnCancelListener(null);
        r52.setOnDismissListener(null);
        r23.f10314a = r52;
        if (r7 == null) goto L13;
        r23.f10315b = r7;
    L13:
        r23.show(r44, r6);
    }

    public final void zae(Context r9, int r10, String r11, PendingIntent r12) {
        Log.w("GoogleApiAvailability", AbstractC0028w.o("GMS core API Availability. ConnectionResult=", r10, ", tag=null"), new IllegalArgumentException());
        if (r10 != 18) goto L7;
        zaf(r9);
        return;
    L7:
        if (r12 != null) goto L11;
        if (r10 != 6) goto L66;
        Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
        return;
    L66:
        return;
    L11:
        if (r10 != 6) goto L13;
        String r02 = AbstractC0890z.e(r9, "common_google_play_services_resolution_required_title");
    L15:
        if (r02 != null) goto L17;
        r02 = r9.getResources().getString(com.neartrack.familygps.R.string.common_google_play_services_notification_ticker);
    L17:
        if (r10 != 6) goto L19;
    L22:
        String r112 = AbstractC0890z.d(r9, "common_google_play_services_resolution_required_text", AbstractC0890z.a(r9));
    L23:
        Resources r22 = r9.getResources();
        Object r32 = r9.getSystemService("notification");
        I.g(r32);
        NotificationManager r33 = (NotificationManager) r32;
        f1.k r42 = new f1.k(r9, null);
        r42.f11922l = true;
        r42.c(16);
        r42.f11917e = f1.k.b(r02);
        p0 r03 = new p0(4, false);
        r03.f10033c = f1.k.b(r112);
        r42.d(r03);
        PackageManager r04 = r9.getPackageManager();
        if (G2.b.f2710b != null) goto L27;
        G2.b.f2710b = Boolean.valueOf(r04.hasSystemFeature("android.hardware.type.watch"));
    L27:
        if (G2.b.f2710b.booleanValue() == false) goto L32;
        r42.f11926p.icon = r9.getApplicationInfo().icon;
        r42.f11919h = 2;
        if (G2.b.e(r9) == false) goto L31;
        String r113 = r22.getString(com.neartrack.familygps.R.string.common_open_on_phone);
        r42.f11914b.add(new f1.j(com.neartrack.familygps.R.drawable.common_full_open_on_phone, r113, r12));
    L34:
        if (G2.b.d() == true) goto L37;
    L50:
        Notification r92 = r42.a();
        if (r10 == 1) goto L56;
        if (r10 == 2) goto L56;
        if (r10 == 3) goto L56;
        int r102 = 39789;
    L57:
        r33.notify(r102, r92);
        return;
    L56:
        g.f10320a.set(false);
        r102 = 10436;
        goto L57
    L37:
        if (G2.b.d() == false) goto L63;
        Object r114 = zaa;
        monitor-enter(r114);
        String r122 = this.zac;     // Catch: Throwable -> L59
        monitor-exit(r114);     // Catch: Throwable -> L59
        if (r122 != null) goto L49;
        r122 = "com.google.android.gms.availability";
        NotificationChannel r115 = D3.i.c(r33);
        String r93 = r9.getResources().getString(com.neartrack.familygps.R.string.common_google_play_services_notification_channel_name);
        if (r115 != null) goto L47;
        D3.i.r(r33, D3.i.e(r93));
        goto L49
    L47:
        if (r93.contentEquals(D3.i.i(r115)) == true) goto L49;
        D3.i.q(r115, r93);
        D3.i.r(r33, r115);
    L49:
        r42.f11924n = r122;
    L59:
        th = move-exception;
        throw th;
    L63:
        throw new IllegalStateException();
    L31:
        r42.g = r12;
        goto L34
    L32:
        r42.f11926p.icon = R.drawable.stat_sys_warning;
        String r05 = r22.getString(com.neartrack.familygps.R.string.common_google_play_services_notification_ticker);
        Notification r13 = r42.f11926p;
        r13.tickerText = f1.k.b(r05);
        r42.f11926p.when = System.currentTimeMillis();
        r42.g = r12;
        r42.f11918f = f1.k.b(r112);
        goto L34
    L19:
        if (r10 == 19) goto L22;
        r112 = AbstractC0890z.b(r9, r10);
        goto L23
    L13:
        r02 = AbstractC0890z.c(r9, r10);
        goto L15
    }

    public final void zaf(Context r42) {
        new l(this, r42).sendEmptyMessageDelayed(1, 120000);
    }

    @ResultIgnorabilityUnspecified
    public final boolean zag(Activity r7, InterfaceC0854n r8, int r9, int r10, DialogInterface.OnCancelListener r11) {
        Dialog r82 = zaa(r7, r9, new B(getErrorResolutionIntent(r7, r9, "d"), r8), r11, null);
        if (r82 != null) goto L6;
        return false;
    L6:
        zad(r7, r82, "GooglePlayServicesErrorDialog", r11);
        return true;
    }

    public final boolean zah(Context r6, a r7, int r8) {
        monitor-enter(I2.b.class);
        Context r12 = r6.getApplicationContext();     // Catch: Throwable -> L13
        Context r22 = I2.b.f2995a;     // Catch: Throwable -> L13
        if (r22 == null) goto L15;
        Boolean r42 = I2.b.f2996b;     // Catch: Throwable -> L13
        if (r42 == null) goto L15;
        if (r22 != r12) goto L15;
        boolean r13 = r42.booleanValue();     // Catch: Throwable -> L13
        monitor-exit(I2.b.class);
    L25:
        if (r13 == true) goto L31;
        PendingIntent r14 = getErrorResolutionPendingIntent(r6, r7);
        if (r14 == null) goto L31;
        int r72 = r7.f10148b;
        int r23 = GoogleApiActivity.f10154b;
        Intent r24 = new Intent(r6, GoogleApiActivity.class);
        r24.putExtra("pending_intent", r14);
        r24.putExtra("failing_client_id", r8);
        r24.putExtra("notify_manager", true);
        zae(r6, r72, null, PendingIntent.getActivity(r6, 0, r24, zap.zaa | 134217728));
        return true;
    L31:
        return false;
    L15:
        I2.b.f2996b = null;     // Catch: Throwable -> L13
        if (G2.b.d() == false) goto L35;
        I2.b.f2996b = Boolean.valueOf(D3.i.w(r12.getPackageManager()));     // Catch: Throwable -> L13
    L22:
        I2.b.f2995a = r12;     // Catch: Throwable -> L13
        r13 = I2.b.f2996b.booleanValue();     // Catch: Throwable -> L13
        monitor-exit(I2.b.class);
        goto L25
    L35:
        r6.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");     // Catch: Throwable -> L13 ClassNotFoundException -> L21
        I2.b.f2996b = Boolean.TRUE;     // Catch: Throwable -> L13 ClassNotFoundException -> L21
    L21:
        I2.b.f2996b = Boolean.FALSE;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public Dialog getErrorDialog(Activity r8, int r9, int r10, DialogInterface.OnCancelListener r11) {
        return zaa(r8, r9, new A(getErrorResolutionIntent(r8, r9, "d"), r8, r10, 0), r11, null);
    }

    @Override // com.google.android.gms.common.d
    public int isGooglePlayServicesAvailable(Context r12, int r22) {
        return super.isGooglePlayServicesAvailable(r12, r22);
    }

    @ResultIgnorabilityUnspecified
    public boolean showErrorDialogFragment(Activity r12, int r22, int r32, DialogInterface.OnCancelListener r42) {
        Dialog r23 = getErrorDialog(r12, r22, r32, r42);
        if (r23 != null) goto L6;
        return false;
    L6:
        zad(r12, r23, "GooglePlayServicesErrorDialog", r42);
        return true;
    }

    public Task<Void> checkApiAvailability(com.google.android.gms.common.api.q r12, com.google.android.gms.common.api.q... r22) {
        return zai(r12, r22).onSuccessTask(j.f10453b);
    }

    public void showErrorNotification(Context r32, a r42) {
        PendingIntent r02 = getErrorResolutionPendingIntent(r32, r42);
        zae(r32, r42.f10148b, null, r02);
    }

    public PendingIntent getErrorResolutionPendingIntent(Context r22, int r32, int r42) {
        return getErrorResolutionPendingIntent(r22, r32, r42, null);
    }

    public boolean showErrorDialogFragment(Activity r7, int r8, AbstractC1102c r9, DialogInterface.OnCancelListener r10) {
        Dialog r82 = zaa(r7, r8, null, r10, new k(this, r7, r8, r9));
        if (r82 != null) goto L6;
        return false;
    L6:
        zad(r7, r82, "GooglePlayServicesErrorDialog", r10);
        return true;
    }

    public Dialog getErrorDialog(M1.l r22, int r32, int r42) {
        return getErrorDialog(r22, r32, r42, null);
    }

    public Dialog getErrorDialog(M1.l r8, int r9, int r10, DialogInterface.OnCancelListener r11) {
        Intent r02 = getErrorResolutionIntent(r8.E(), r9, "d");
        return zaa(r8.E(), r9, new A(r02, r8, r10, 1), r11, null);
    }
}
