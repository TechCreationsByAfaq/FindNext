package G3;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import c3.C0794f;
import c3.C0798j;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f2736c = null;

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f2737a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2738b;

    static {
        f2736c = new String[]{"*", "FCM", "GCM", ""};
    }

    public c(C0794f r42) {
        r42.a();
        this.f2737a = r42.f9837a.getSharedPreferences("com.google.android.gms.appid", 0);
        r42.a();
        C0798j r02 = r42.f9839c;
        String r12 = r02.f9854e;
        if (r12 != null) goto L16;
        r42.a();
        r12 = r02.f9851b;
        if (r12.startsWith("1:") == false) goto L8;
    L10:
        String[] r43 = r12.split(":");
        if (r43.length == 4) goto L13;
    L12:
        r12 = null;
        goto L16
    L13:
        r12 = r43[1];
        if (r12.isEmpty() == false) goto L16;
    L8:
        if (r12.startsWith("2:") == true) goto L10;
    L16:
        this.f2738b = r12;
    }

    public final String a() {
        SharedPreferences r02 = this.f2737a;
        monitor-enter(r02);
        String r12 = this.f2737a.getString("|S|id", null);     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final String b() {
        SharedPreferences r02 = this.f2737a;
        monitor-enter(r02);
        String r32 = null;
        String r12 = this.f2737a.getString("|S||P|", null);     // Catch: Throwable -> L8
        if (r12 != null) goto L33;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return null;
    L33:
        PublicKey r13 = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(r12, 8)));     // Catch: Throwable -> L8 NoSuchAlgorithmException -> L13 Throwable -> L15 IllegalArgumentException -> L17
    L19:
        if (r13 != null) goto L31;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return null;
    L31:
        byte[] r14 = MessageDigest.getInstance("SHA1").digest(r13.getEncoded());     // Catch: Throwable -> L8 NoSuchAlgorithmException -> L25
        r14[0] = (byte) (((r14[0] & 15) + 112) & 255);     // Catch: Throwable -> L8 NoSuchAlgorithmException -> L25
        r32 = Base64.encodeToString(r14, 0, 8, 11);     // Catch: Throwable -> L8 NoSuchAlgorithmException -> L25
    L26:
        monitor-exit(r02);     // Catch: Throwable -> L8
        return r32;
    L25:
        Log.w("ContentValues", "Unexpected error, device missing required algorithms");     // Catch: Throwable -> L8
    L15:
        e = move-exception;
        Log.w("ContentValues", "Invalid key stored " + e);     // Catch: Throwable -> L8
        r13 = null;
    L8:
        th = move-exception;
        throw th;
    }
}
