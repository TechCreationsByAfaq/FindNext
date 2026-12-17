package c2;

import B3.E;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.SparseArray;
import d2.h;
import d2.u;
import d2.v;
import e2.C1010a;
import f2.g;
import f5.f;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import m2.InterfaceC1365a;
import r3.d;

/* renamed from: c2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0788c implements g {

    /* renamed from: a, reason: collision with root package name */
    public final L3.c f9823a;

    /* renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f9824b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f9825c;

    /* renamed from: d, reason: collision with root package name */
    public final URL f9826d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1365a f9827e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1365a f9828f;
    public final int g;

    public C0788c(Context r42, InterfaceC1365a r52, InterfaceC1365a r6) {
        d r02 = new d();
        h.f11079a.configure(r02);
        r02.f15404d = true;
        this.f9823a = new L3.c(r02, 28);
        this.f9825c = r42;
        this.f9824b = (ConnectivityManager) r42.getSystemService("connectivity");
        this.f9826d = b(C0786a.f9815c);
        this.f9827e = r6;
        this.f9828f = r52;
        this.g = 40000;
    }

    public static URL b(String r32) {
        return new URL(r32);
    L4:
        e = move-exception;
        throw new IllegalArgumentException(f.r("Invalid url: ", r32), e);
    }

    public final C1010a a(C1010a r7) {
        NetworkInfo r02 = this.f9824b.getActiveNetworkInfo();
        E r72 = r7.c();
        int r12 = Build.VERSION.SDK_INT;
        HashMap r22 = (HashMap) r72.f529f;
        if (r22 == null) goto L37;
        r22.put("sdk-version", String.valueOf(r12));
        r72.b("model", Build.MODEL);
        r72.b("hardware", Build.HARDWARE);
        r72.b("device", Build.DEVICE);
        r72.b("product", Build.PRODUCT);
        r72.b("os-uild", Build.ID);
        r72.b("manufacturer", Build.MANUFACTURER);
        r72.b("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long r13 = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap r42 = (HashMap) r72.f529f;
        if (r42 == null) goto L35;
        r42.put("tz-offset", String.valueOf(r13));
        int r14 = -1;
        if (r02 != null) goto L9;
        SparseArray r23 = v.f11111a;
        int r24 = -1;
    L10:
        HashMap r43 = (HashMap) r72.f529f;
        if (r43 == null) goto L33;
        r43.put("net-type", String.valueOf(r24));
        if (r02 != null) goto L16;
        SparseArray r03 = u.f11109a;
    L15:
        int r04 = 0;
    L21:
        HashMap r44 = (HashMap) r72.f529f;
        if (r44 == null) goto L31;
        r44.put("mobile-subtype", String.valueOf(r04));
        r72.b("country", Locale.getDefault().getCountry());
        r72.b("locale", Locale.getDefault().getLanguage());
        Context r05 = this.f9825c;
        r72.b("mcc_mnc", ((TelephonyManager) r05.getSystemService("phone")).getSimOperator());
        r14 = r05.getPackageManager().getPackageInfo(r05.getPackageName(), 0).versionCode;     // Catch: PackageManager.NameNotFoundException -> L26
    L28:
        r72.b("application_build", Integer.toString(r14));
        return r72.e();
    L26:
        e = move-exception;
        Log.e("TransportRuntime.".concat("CctTransportBackend"), "Unable to find version code for package", e);
        goto L28
    L31:
        throw new IllegalStateException("Property \"autoMetadata\" has not been set");
    L16:
        r04 = r02.getSubtype();
        if (r04 != (-1)) goto L20;
        SparseArray r06 = u.f11109a;
        r04 = 100;
        goto L21
    L20:
        if (((u) u.f11109a.get(r04)) == null) goto L15;
    L33:
        throw new IllegalStateException("Property \"autoMetadata\" has not been set");
    L9:
        r24 = r02.getType();
        goto L10
    L35:
        throw new IllegalStateException("Property \"autoMetadata\" has not been set");
    L37:
        throw new IllegalStateException("Property \"autoMetadata\" has not been set");
    }
}
