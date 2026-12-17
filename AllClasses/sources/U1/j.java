package U1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import d1.AbstractFutureC0976h;
import d1.C0977i;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final C0977i f7025a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f7026b = null;

    /* renamed from: c, reason: collision with root package name */
    public static D3.f f7027c;

    static {
        f7025a = new C0977i();
        f7026b = new Object();
        f7027c = null;
    }

    public static long a(Context r32) {
        PackageManager r02 = r32.getApplicationContext().getPackageManager();
        if (Build.VERSION.SDK_INT < 33) goto L7;
        return h.a(r02, r32).lastUpdateTime;
    L7:
        return r02.getPackageInfo(r32.getPackageName(), 0).lastUpdateTime;
    }

    public static D3.f b() {
        D3.f r02 = new D3.f(8);
        f7027c = r02;
        C0977i r12 = f7025a;
        r12.getClass();
        if (AbstractFutureC0976h.f11041f.j(r12, null, r02) == false) goto L6;
        AbstractFutureC0976h.c(r12);
    L6:
        return f7027c;
    }

    public static void c(Context r19, boolean r20) {
        if (r20 == false) goto L4;
    L6:
        Object r12 = f7026b;
        monitor-enter(r12);
        if (r20 == false) goto L107;
    L15:
        int r52 = 0;
        AssetFileDescriptor r6 = r19.getAssets().openFd("dexopt/baseline.prof");     // Catch: Throwable -> L13 IOException -> L33
        if (r6.getLength() <= 0) goto L21;
        boolean r02 = true;
    L22:
        r6.close();     // Catch: Throwable -> L13 IOException -> L33
    L34:
        int r62 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L13
        if (r62 >= 28) goto L37;
    L97:
        b();     // Catch: Throwable -> L13
        monitor-exit(r12);     // Catch: Throwable -> L13
        return;
    L37:
        if (r62 == 30) goto L97;
        File r63 = new File(new File("/data/misc/profiles/ref/", r19.getPackageName()), "primary.prof");     // Catch: Throwable -> L13
        long r7 = r63.length();     // Catch: Throwable -> L13
        if (r63.exists() == true) goto L42;
    L44:
        boolean r64 = false;
    L45:
        File r9 = new File(new File("/data/misc/profiles/cur/0/", r19.getPackageName()), "primary.prof");     // Catch: Throwable -> L13
        long r17 = r9.length();     // Catch: Throwable -> L13
        if (r9.exists() == true) goto L48;
    L50:
        boolean r22 = false;
    L110:
        long r15 = a(r19);     // Catch: Throwable -> L13 PackageManager.NameNotFoundException -> L94
        File r32 = new File(r19.getFilesDir(), "profileInstalled");     // Catch: Throwable -> L13
        if (r32.exists() == true) goto L113;
        i r92 = null;
    L61:
        if (r92 != null) goto L63;
    L68:
        if (r02 == true) goto L70;
        r52 = 327680;
    L74:
        if (r20 == false) goto L78;
        if (r22 == false) goto L78;
        if (r52 == 1) goto L78;
        r52 = 2;
    L78:
        if (r92 != null) goto L80;
    L85:
        int r14 = r52;
    L86:
        i r03 = new i(1, r14, r15, r17);     // Catch: Throwable -> L13
        if (r92 != null) goto L89;
    L103:
        r03.b(r32);     // Catch: Throwable -> L13 IOException -> L102
    L91:
        b();     // Catch: Throwable -> L13
        monitor-exit(r12);     // Catch: Throwable -> L13
        return;
    L89:
        if (r92.equals(r03) == true) goto L91;
    L80:
        if (r92.f7022b != 2) goto L85;
        if (r52 != 1) goto L85;
        if (r7 >= r92.f7024d) goto L85;
        r14 = 3;
        goto L86
    L70:
        if (r64 == false) goto L72;
        r52 = 1;
        goto L74
    L72:
        if (r22 == false) goto L74;
        r52 = 2;
        goto L74
    L63:
        if (r92.f7023c != r15) goto L68;
        int r11 = r92.f7022b;     // Catch: Throwable -> L13
        if (r11 == 2) goto L68;
        r52 = r11;
        goto L74
    L113:
        r92 = i.a(r32);     // Catch: Throwable -> L13 IOException -> L56
    L56:
        b();     // Catch: Throwable -> L13
        return;
    L94:
        b();     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    L48:
        if (r17 <= 0) goto L50;
        r22 = true;
        goto L110
    L42:
        if (r7 <= 0) goto L44;
        r64 = true;
        goto L45
    L21:
        r02 = false;
    L24:
        th = move-exception;
        if (r6 == null) goto L115;
        r6.close();     // Catch: Throwable -> L29
        throw th;     // Catch: Throwable -> L13 IOException -> L33
    L29:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L13 IOException -> L33
        throw th;     // Catch: Throwable -> L13 IOException -> L33
    L115:
        throw th;     // Catch: Throwable -> L13 IOException -> L33
    L33:
        r02 = false;
        goto L34
    L107:
        if (f7027c == null) goto L15;
        monitor-exit(r12);     // Catch: Throwable -> L13
        return;
    L4:
        if (f7027c == null) goto L6;
    }
}
