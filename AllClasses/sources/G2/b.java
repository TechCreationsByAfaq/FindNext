package G2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.common.internal.I;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f2709a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f2710b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f2711c;

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f2712d;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f2713e;

    /* renamed from: f, reason: collision with root package name */
    public static String f2714f;
    public static int g;

    /* renamed from: h, reason: collision with root package name */
    public static Boolean f2715h;

    static {
        f2709a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public static String a(byte[] r52) {
        int r02 = r52.length;
        StringBuilder r22 = new StringBuilder(r02 + r02);
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L6;
        char[] r32 = f2709a;
        r22.append(r32[(r52[r12] & 240) >>> 4]);
        r22.append(r32[r52[r12] & 15]);
        r12 = r12 + 1;
        goto L3
    L6:
        return r22.toString();
    }

    public static String b() {
        if (f2714f != null) goto L34;
        if (Build.VERSION.SDK_INT < 28) goto L7;
        f2714f = d.n();
        goto L34
    L7:
        int r02 = g;
        if (r02 != 0) goto L10;
        r02 = Process.myPid();
        g = r02;
    L10:
        String r32 = null;
        r32 = null;
        r32 = null;
        BufferedReader r33 = null;
        r32 = null;
        if (r02 <= 0) goto L32;
        StringBuilder r52 = new StringBuilder(String.valueOf(r02).length() + 14);     // Catch: Throwable -> L21 IOException -> L29
        r52.append("/proc/");     // Catch: Throwable -> L21 IOException -> L29
        r52.append(r02);     // Catch: Throwable -> L21 IOException -> L29
        r52.append("/cmdline");     // Catch: Throwable -> L21 IOException -> L29
        String r03 = r52.toString();     // Catch: Throwable -> L21 IOException -> L29
        StrictMode.ThreadPolicy r12 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L21 IOException -> L29
        BufferedReader r22 = new BufferedReader(new FileReader(r03));     // Catch: Throwable -> L23
        StrictMode.setThreadPolicy(r12);     // Catch: Throwable -> L21 IOException -> L29
        String r04 = r22.readLine();     // Catch: Throwable -> L19 IOException -> L36
        I.g(r04);     // Catch: Throwable -> L19 IOException -> L36
        r32 = r04.trim();     // Catch: Throwable -> L19 IOException -> L36
        r22.close();     // Catch: IOException -> L37
    L38:
        goto L32
    L19:
        th = th;
        r33 = r22;
    L26:
        if (r33 != null) goto L43;
    L28:
        throw th;
    L43:
        r33.close();     // Catch: IOException -> L35
    L30:
        if (r22 == null) goto L32;
        r22.close();     // Catch: IOException -> L37
        goto L38
    L23:
        th = move-exception;
        StrictMode.setThreadPolicy(r12);     // Catch: Throwable -> L21 IOException -> L29
        throw th;     // Catch: Throwable -> L21 IOException -> L29
    L29:
        r22 = null;
    L21:
        th = th;
    L32:
        f2714f = r32;
    L34:
        return f2714f;
    }

    public static byte[] c(Context r42, String r52) {
        PackageInfo r43 = I2.c.a(r42).B(64, r52);
        Signature[] r53 = r43.signatures;
        if (r53 != null) goto L5;
    L17:
        return null;
    L5:
        if (r53.length != 1) goto L17;
        int r22 = 0;
    L8:
        if (r22 >= 2) goto L12;
        MessageDigest r32 = MessageDigest.getInstance("SHA1");     // Catch: NoSuchAlgorithmException -> L18
        if (r32 == null) goto L11;
    L13:
        if (r32 == null) goto L17;
        return r32.digest(r43.signatures[0].toByteArray());
    L11:
        r22 = r22 + 1;
        goto L8
    L12:
        r32 = null;
        goto L13
    }

    public static boolean d() {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean e(Context r22) {
        PackageManager r02 = r22.getPackageManager();
        if (f2710b != null) goto L6;
        f2710b = Boolean.valueOf(r02.hasSystemFeature("android.hardware.type.watch"));
    L6:
        if (f2710b.booleanValue() == false) goto L10;
        if (Build.VERSION.SDK_INT >= 24) goto L10;
        return true;
    L10:
        if (f2711c != null) goto L13;
        f2711c = Boolean.valueOf(r22.getPackageManager().hasSystemFeature("cn.google"));
    L13:
        if (f2711c.booleanValue() == true) goto L15;
        return false;
    L15:
        if (d() == true) goto L17;
        return true;
    L17:
        if (Build.VERSION.SDK_INT < 30) goto L24;
        return true;
    L24:
        return false;
    }

    public static void f(StringBuilder r42, HashMap r52) {
        r42.append("{");
        Iterator r02 = r52.keySet().iterator();
        boolean r12 = true;
    L4:
        if (r02.hasNext() == false) goto L13;
        String r22 = (String) r02.next();
        if (r12 == true) goto L8;
        r42.append(",");
    L8:
        String r13 = (String) r52.get(r22);
        r42.append("\"");
        r42.append(r22);
        r42.append("\":");
        if (r13 != null) goto L12;
        r42.append("null");
    L11:
        r12 = false;
        goto L4
    L12:
        r42.append("\"");
        r42.append(r13);
        r42.append("\"");
        goto L11
    L13:
        r42.append("}");
    }
}
