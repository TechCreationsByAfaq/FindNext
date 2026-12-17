package x2;

import A.AbstractC0028w;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.B;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.C0841a;
import com.google.android.gms.common.api.internal.C0865z;
import com.google.android.gms.common.api.internal.K;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.p000authapi.zbb;
import com.google.android.gms.tasks.TaskCompletionSource;
import m5.C1380c;
import q2.AbstractC1571b;

/* loaded from: classes.dex */
public final class l extends zbb {

    /* renamed from: a, reason: collision with root package name */
    public final RevocationBoundService f16852a;

    public l(RevocationBoundService r22) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
        this.f16852a = r22;
    }

    public final void b() {
        int r02 = Binder.getCallingUid();
        RevocationBoundService r22 = this.f16852a;
        i r32 = I2.c.a(r22);
        r32.getClass();
        AppOpsManager r33 = (AppOpsManager) ((Context) r32.f16851b).getSystemService("appops");     // Catch: SecurityException -> L51
        if (r33 == null) goto L48;
        r33.checkPackage(r02, "com.google.android.gms");     // Catch: SecurityException -> L51
        int r34 = 64;
        PackageInfo r03 = r22.getPackageManager().getPackageInfo("com.google.android.gms", 64);     // Catch: PackageManager.NameNotFoundException -> L44
        com.google.android.gms.common.h r23 = com.google.android.gms.common.h.b(r22);
        r23.getClass();
        if (r03 == null) goto L50;
        if (com.google.android.gms.common.h.c(r03, false) == false) goto L14;
        return;
    L14:
        if (com.google.android.gms.common.h.c(r03, true) == false) goto L50;
        Context r04 = r23.f10326a;
        if (com.google.android.gms.common.g.f10322c == true) goto L38;
        i r24 = I2.c.a(r04);     // Catch: Throwable -> L27 PackageManager.NameNotFoundException -> L29
        if (Build.VERSION.SDK_INT < 28) goto L20;
        r34 = 134217792;
    L20:
        PackageInfo r12 = r24.B(r34, "com.google.android.gms");     // Catch: Throwable -> L27 PackageManager.NameNotFoundException -> L29
        com.google.android.gms.common.h.b(r04);     // Catch: Throwable -> L27 PackageManager.NameNotFoundException -> L29
        if (r12 != null) goto L23;
    L31:
        com.google.android.gms.common.g.f10321b = false;     // Catch: Throwable -> L27 PackageManager.NameNotFoundException -> L29
    L32:
        com.google.android.gms.common.g.f10322c = true;
        goto L38
    L23:
        if (com.google.android.gms.common.h.c(r12, false) == true) goto L31;
        if (com.google.android.gms.common.h.c(r12, true) == false) goto L31;
        com.google.android.gms.common.g.f10321b = true;     // Catch: Throwable -> L27 PackageManager.NameNotFoundException -> L29
    L29:
        e = move-exception;
        Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);     // Catch: Throwable -> L27
        com.google.android.gms.common.g.f10322c = true;
    L38:
        if (com.google.android.gms.common.g.f10321b == false) goto L40;
        return;
    L40:
        if ("user".equals(Build.TYPE) == false) goto L58;
        Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        goto L50
    L58:
        return;
    L27:
        th = move-exception;
        com.google.android.gms.common.g.f10322c = true;
        throw th;
    L45:
        if (Log.isLoggable("UidVerifier", 3) == false) goto L50;
        Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
        goto L50
    L48:
        throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");     // Catch: SecurityException -> L51
    L50:
        throw new SecurityException(AbstractC0028w.o("Calling UID ", Binder.getCallingUid(), " is not Google Play services."));
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int r8, Parcel r9, Parcel r10, int r11) {
        RevocationBoundService r112 = this.f16852a;
        if (r8 != 1) goto L5;
        b();
        C1930b r82 = C1930b.a(r112);
        GoogleSignInAccount r113 = r82.b();
        GoogleSignInOptions r02 = GoogleSignInOptions.f10120p;
        if (r113 == null) goto L11;
        r02 = r82.c();
    L11:
        GoogleSignInOptions r52 = r02;
        I.g(r52);
        w2.a r83 = new w2.a(this.f16852a, null, AbstractC1571b.f14950b, r52, new com.google.android.gms.common.api.l(new C0841a(), Looper.getMainLooper()));
        if (r113 == null) goto L24;
        p r114 = r83.asGoogleApiClient();
        Context r12 = r83.getApplicationContext();
        if (r83.c() != 3) goto L16;
        boolean r84 = true;
    L17:
        h.f16848a.a("Revoking access", new Object[0]);
        String r102 = C1930b.a(r12).e("refreshToken");
        h.a(r12);
        if (r84 == false) goto L22;
        if (r102 != null) goto L21;
        A2.a r85 = RunnableC1931c.f16833c;
        Status r86 = new Status(4, null, null, null);
        I.a("Status code must not be SUCCESS", !r86.b());
        BasePendingResult r103 = new B(r86);
        r103.setResult(r86);
    L23:
        C1380c r87 = new C1380c();
        TaskCompletionSource r115 = new TaskCompletionSource();
        r103.addStatusListener(new D(r103, r115, r87));
        r115.getTask();
    L33:
        return true;
    L21:
        RunnableC1931c r88 = new RunnableC1931c(r102);
        new Thread(r88).start();
        r103 = r88.f16835b;
        goto L23
    L22:
        r103 = ((K) r114).f10202b.doWrite(new C1935g(r114, 1));
        goto L23
    L16:
        r84 = false;
        goto L17
    L24:
        p r116 = r83.asGoogleApiClient();
        Context r13 = r83.getApplicationContext();
        if (r83.c() != 3) goto L27;
        boolean r89 = true;
    L28:
        h.f16848a.a("Signing out", new Object[0]);
        h.a(r13);
        if (r89 == false) goto L31;
        Status r810 = Status.f10158e;
        BasePendingResult r104 = new C0865z(r116);
        r104.setResult(r810);
    L32:
        C1380c r811 = new C1380c();
        TaskCompletionSource r117 = new TaskCompletionSource();
        r104.addStatusListener(new D(r104, r117, r811));
        r117.getTask();
        goto L33
    L31:
        r104 = ((K) r116).f10202b.doWrite(new C1935g(r116, 0));
        goto L32
    L27:
        r89 = false;
        goto L28
    L5:
        if (r8 == 2) goto L7;
        return false;
    L7:
        b();
        i.J(r112).K();
        goto L33
    }
}
