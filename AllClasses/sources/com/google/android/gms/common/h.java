package com.google.android.gms.common;

import B.O;
import B3.C0092q;
import B3.E;
import B3.G;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import c5.p0;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.common.zzad;
import com.google.android.gms.internal.common.zzah;
import com.google.android.gms.internal.common.zzal;
import com.google.android.gms.internal.common.zzr;
import e2.AbstractC1015f;
import e2.C1012c;
import g2.C1127a;
import java.util.Arrays;
import n5.InterfaceC1406a;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static h f10325b;

    /* renamed from: a, reason: collision with root package name */
    public Context f10326a;

    public static h b(Context r22) {
        I.g(r22);
        monitor-enter(h.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f10325b != null) goto L9;
        r.a(r22);     // Catch: Throwable -> L7
        h r12 = new h();     // Catch: Throwable -> L7
        r12.f10326a = r22.getApplicationContext();     // Catch: Throwable -> L7
        f10325b = r12;     // Catch: Throwable -> L7
    L9:
        monitor-exit(h.class);     // Catch: Throwable -> L7
        return f10325b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean c(PackageInfo r10, boolean r11) {
        if (r10 != null) goto L5;
        return false;
    L5:
        if (r11 == true) goto L7;
    L66:
        if (r11 == false) goto L18;
        zzah r22 = q.f10470c;     // Catch: IllegalArgumentException -> L59
    L19:
        int r32 = Build.VERSION.SDK_INT;     // Catch: IllegalArgumentException -> L59
        if (r32 >= 28) goto L29;
        Signature[] r33 = r10.signatures;     // Catch: IllegalArgumentException -> L59
        byte[] r42 = null;
        if (r33 != null) goto L24;
    L26:
        if (r42 == null) goto L28;
        zzah r34 = zzah.zzk(r42);     // Catch: IllegalArgumentException -> L59
    L45:
        if (r34.isEmpty() == true) goto L58;
        zzah r35 = r34.zzh();     // Catch: IllegalArgumentException -> L59
        int r43 = r35.size();     // Catch: IllegalArgumentException -> L59
        int r52 = 0;
    L47:
        if (r52 >= r43) goto L56;
        byte[] r6 = (byte[]) r35.get(r52);     // Catch: IllegalArgumentException -> L59
        zzal r7 = r22.zzr(0);     // Catch: IllegalArgumentException -> L59
    L49:
        int r9 = r52 + 1;     // Catch: IllegalArgumentException -> L59
        if (r7.hasNext() == false) goto L54;
        if (Arrays.equals(r6, (byte[]) r7.next()) == false) goto L49;
        return true;
    L54:
        r52 = r9;
        goto L47
    L56:
        return false;
    L58:
        throw new IllegalArgumentException("Unable to obtain package certificate history.");     // Catch: IllegalArgumentException -> L59
    L28:
        r34 = zzah.zzj();     // Catch: IllegalArgumentException -> L59
        goto L45
    L24:
        if (r33.length != 1) goto L26;
        r42 = r33[0].toByteArray();     // Catch: IllegalArgumentException -> L59
        goto L26
    L29:
        if (r32 < 28) goto L31;
        boolean r36 = true;
    L32:
        zzr.zza(r36);     // Catch: IllegalArgumentException -> L59
        SigningInfo r37 = G2.d.d(r10);     // Catch: IllegalArgumentException -> L59
        if (r37 != null) goto L35;
    L43:
        r34 = zzah.zzj();     // Catch: IllegalArgumentException -> L59
        goto L45
    L35:
        if (G2.d.w(r37) == true) goto L43;
        if (G2.d.y(r37) == null) goto L43;
        int r44 = zzah.zzd;     // Catch: IllegalArgumentException -> L59
        zzad r45 = new zzad();     // Catch: IllegalArgumentException -> L59
        Signature[] r38 = G2.d.y(r37);     // Catch: IllegalArgumentException -> L59
        int r53 = r38.length;     // Catch: IllegalArgumentException -> L59
        int r62 = 0;
    L40:
        if (r62 >= r53) goto L42;
        r45.zzb(r38[r62].toByteArray());     // Catch: IllegalArgumentException -> L59
        r62 = r62 + 1;     // Catch: IllegalArgumentException -> L59
        goto L40
    L42:
        r34 = r45.zzd();     // Catch: IllegalArgumentException -> L59
        goto L45
    L31:
        r36 = false;
        goto L32
    L18:
        r22 = q.f10469b;     // Catch: IllegalArgumentException -> L59
    L59:
        Log.i("GoogleSignatureVerifier", "package info is not set correctly");
        if (r11 == false) goto L62;
        o r102 = d(r10, q.f10468a);
    L63:
        if (r102 == null) goto L65;
        return true;
    L65:
        return false;
    L62:
        r102 = d(r10, new o[]{q.f10468a[0]});
        goto L63
    L7:
        if (d.GOOGLE_PLAY_STORE_PACKAGE.equals(r10.packageName) == false) goto L9;
    L10:
        ApplicationInfo r112 = r10.applicationInfo;
        if (r112 != null) goto L14;
    L12:
        r11 = false;
        goto L66
    L14:
        if ((r112.flags & 129) == 0) goto L12;
        r11 = true;
        goto L66
    L9:
        if ("com.google.android.gms".equals(r10.packageName) == false) goto L66;
        goto L10
    }

    public static o d(PackageInfo r32, o... r42) {
        Signature[] r02 = r32.signatures;
        if (r02 != null) goto L6;
    L17:
        return null;
    L6:
        if (r02.length == 1) goto L9;
        Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
        return null;
    L9:
        int r22 = 0;
        p r03 = new p(r32.signatures[0].toByteArray());
    L11:
        if (r22 >= r42.length) goto L17;
        if (r42[r22].equals(r03) == true) goto L15;
        r22 = r22 + 1;
        goto L11
    L15:
        return r42[r22];
    }

    public C1012c a() {
        Context r02 = this.f10326a;
        if (r02 == null) goto L7;
        C1012c r12 = new C1012c();
        r12.f11202a = C1127a.a(AbstractC1015f.f11209a);
        L3.c r22 = new L3.c(r02, 18);
        r12.f11203b = r22;
        r12.f11204c = C1127a.a(new p0(6, r22, new f2.e(r22, 0)));
        InterfaceC1406a r03 = C1127a.a(new C2.f(new f2.e(r12.f11203b, 1), 18));
        r12.f11205d = r03;
        W3.a r23 = new W3.a();
        L3.c r32 = r12.f11203b;
        O r11 = new O(r32, r03, r23, 27);
        InterfaceC1406a r24 = r12.f11202a;
        InterfaceC1406a r122 = r12.f11204c;
        G r13 = new G(r24, r122, r11, r03, r03, 4);
        E r10 = new E();
        r10.f524a = r32;
        r10.f525b = r122;
        r10.f526c = r03;
        r10.f527d = r11;
        r10.f528e = r24;
        r10.f529f = r03;
        r12.f11206e = C1127a.a(new O(r13, r10, new C0092q(r24, r03, r11, r03, 9), 20));
        return r12;
    L7:
        throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
    }
}
